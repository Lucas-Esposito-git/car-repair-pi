package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.api.ClienteApiClient;
import com.mycompany.car.repair.pi.api.OsInternaApiClient;
import com.mycompany.car.repair.pi.api.PecaApiClient;
import com.mycompany.car.repair.pi.api.ServicoInternoApiClient;
import com.mycompany.car.repair.pi.api.VeiculoApiClient;
import com.mycompany.car.repair.pi.model.ClienteModel;
import com.mycompany.car.repair.pi.model.OsInternaModel;
import com.mycompany.car.repair.pi.model.PecaModel;
import com.mycompany.car.repair.pi.model.ServicoInternoModel;
import com.mycompany.car.repair.pi.model.VeiculoModel;
import com.mycompany.car.repair.pi.ui.RoundedButton;
import com.mycompany.car.repair.pi.util.AlertUtils;
import com.mycompany.car.repair.pi.ui.RoundedComboBox;
import com.mycompany.car.repair.pi.util.DateUtils;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class OsInternaView extends BaseCrudView<OsInternaModel> {
    private final OsInternaApiClient api = new OsInternaApiClient();
    private final ClienteApiClient clienteApi = new ClienteApiClient();
    private final VeiculoApiClient veiculoApi = new VeiculoApiClient();
    private final PecaApiClient pecaApi = new PecaApiClient();
    private final ServicoInternoApiClient servicoApi = new ServicoInternoApiClient();

    private final RoundedComboBox<ClienteModel> comboClientes = new RoundedComboBox<>();
    private final RoundedComboBox<VeiculoModel> comboVeiculos = new RoundedComboBox<>();

    public OsInternaView() {
        super(new String[]{"ID", "Abertura", "Fechamento", "Status", "Valor", "Cliente", "Veículo", "Observações"},
                new String[][]{{"dataAbertura","Data abertura (dd-MM-yyyy)"},{"dataFechamento","Data fechamento (dd-MM-yyyy)"},{"status","Status"},{"observacoes","Observações"},{"clienteId","Cliente"},{"veiculoId","Veículo"}});

        comboClientes.setFocusable(false);
        comboVeiculos.setFocusable(false);
        replaceInput("clienteId", comboClientes);
        replaceInput("veiculoId", comboVeiculos);

        JPanel extra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        extra.setOpaque(false);

        RoundedButton adicionarServico = new RoundedButton("Adicionar Serviço");
        RoundedButton adicionarPeca = new RoundedButton("Adicionar Peça");
        RoundedButton finalizar = new RoundedButton("Finalizar OS");
        RoundedButton cancelar = RoundedButton.secondary("Cancelar OS");

        adicionarServico.addActionListener(e -> adicionarServicoSelecionada());
        adicionarPeca.addActionListener(e -> adicionarPecaSelecionada());
        finalizar.addActionListener(e -> finalizarSelecionada());
        cancelar.addActionListener(e -> cancelarSelecionada());

        extra.add(adicionarServico);
        extra.add(adicionarPeca);
        extra.add(finalizar);
        extra.add(cancelar);
        add(extra, BorderLayout.SOUTH);

        carregarClientesEVeiculos();
        loadData();
    }

    private void carregarClientesEVeiculos() {
        new SwingWorker<Void, Void>() {
            private List<ClienteModel> clientes = new ArrayList<>();
            private List<VeiculoModel> veiculos = new ArrayList<>();

            @Override protected Void doInBackground() throws Exception {
                clientes = clienteApi.listar().getContent();
                veiculos = veiculoApi.listar().getContent();
                return null;
            }

            @Override protected void done() {
                try {
                    get();
                    comboClientes.removeAllItems();
                    comboVeiculos.removeAllItems();
                    for (ClienteModel cliente : clientes) comboClientes.addItem(cliente);
                    for (VeiculoModel veiculo : veiculos) comboVeiculos.addItem(veiculo);
                } catch (Exception ex) {
                    AlertUtils.error("Não foi possível carregar clientes/veículos: " + (ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage()));
                }
            }
        }.execute();
    }

    @Override
    protected void loadData() {
        loadRowsAsync(() -> api.listar().getContent());
    }

    @Override
    protected Object[] toRow(OsInternaModel i) {
        return new Object[]{
                i.getId(),
                DateUtils.apiToView(i.getDataAbertura()),
                DateUtils.apiToView(i.getDataFechamento()),
                i.getStatus(),
                i.getValorTotal(),
                nomeCliente(i.getClienteId()),
                nomeVeiculo(i.getVeiculoId()),
                i.getObservacoes()
        };
    }

    @Override
    protected void onTableSelected(OsInternaModel i) {
        selectedId = i.getId();
        setText("dataAbertura", DateUtils.apiToView(i.getDataAbertura()));
        setText("dataFechamento", DateUtils.apiToView(i.getDataFechamento()));
        setText("status", i.getStatus());
        setText("observacoes", i.getObservacoes());
        selecionarClientePorId(i.getClienteId());
        selecionarVeiculoPorId(i.getVeiculoId());
    }

    @Override
    protected OsInternaModel readForm() {
        ClienteModel cliente = (ClienteModel) comboClientes.getSelectedItem();
        VeiculoModel veiculo = (VeiculoModel) comboVeiculos.getSelectedItem();
        if (cliente == null || cliente.getId() == null) throw new IllegalArgumentException("Selecione um cliente.");
        if (veiculo == null || veiculo.getId() == null) throw new IllegalArgumentException("Selecione um veículo.");

        OsInternaModel os = new OsInternaModel();
        os.setDataAbertura(DateUtils.viewToApi(text("dataAbertura")));
        os.setDataFechamento(text("dataFechamento").isBlank() ? null : DateUtils.viewToApi(text("dataFechamento")));
        os.setStatus(text("status").isBlank() ? "aberta" : text("status"));
        os.setObservacoes(text("observacoes"));
        os.setClienteId(cliente.getId());
        os.setVeiculoId(veiculo.getId());
        return os;
    }

    @Override protected void create(OsInternaModel item) throws Exception { api.salvar(item); }
    @Override protected void update(Long id, OsInternaModel item) throws Exception { api.atualizar(id,item); }
    @Override protected void delete(Long id) throws Exception { api.excluir(id); }

    private void adicionarServicoSelecionada() {
        if (selectedId == null) { AlertUtils.error("Selecione uma OS interna na tabela."); return; }
        new SwingWorker<List<ServicoInternoModel>, Void>() {
            @Override protected List<ServicoInternoModel> doInBackground() throws Exception { return servicoApi.listar().getContent(); }
            @Override protected void done() {
                try { abrirDialogServico(get()); }
                catch (Exception ex) { AlertUtils.error("Não foi possível carregar serviços: " + (ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage())); }
            }
        }.execute();
    }

    private void adicionarPecaSelecionada() {
        if (selectedId == null) { AlertUtils.error("Selecione uma OS interna na tabela."); return; }
        new SwingWorker<List<PecaModel>, Void>() {
            @Override protected List<PecaModel> doInBackground() throws Exception { return pecaApi.listar().getContent(); }
            @Override protected void done() {
                try { abrirDialogPeca(get()); }
                catch (Exception ex) { AlertUtils.error("Não foi possível carregar peças: " + (ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage())); }
            }
        }.execute();
    }

    private void abrirDialogServico(List<ServicoInternoModel> servicos) {
        if (servicos == null || servicos.isEmpty()) { AlertUtils.error("Nenhum serviço interno cadastrado."); return; }
        RoundedComboBox<ServicoInternoModel> combo = new RoundedComboBox<>();
        for (ServicoInternoModel servico : servicos) combo.addItem(servico);
        JSpinner quantidade = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));

        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.add(new JLabel("Serviço interno:"));
        panel.add(combo);
        panel.add(new JLabel("Quantidade:"));
        panel.add(quantidade);

        int result = JOptionPane.showConfirmDialog(this, panel, "Adicionar serviço à OS", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        ServicoInternoModel servico = (ServicoInternoModel) combo.getSelectedItem();
        if (servico == null) return;
        Long osId = selectedId;
        Integer qtd = (Integer) quantidade.getValue();
        runAsync("Serviço adicionado à OS com sucesso.", () -> api.adicionarServico(osId, servico.getId(), qtd), () -> { clearForm(); loadData(); });
    }

    private void abrirDialogPeca(List<PecaModel> pecas) {
        if (pecas == null || pecas.isEmpty()) { AlertUtils.error("Nenhuma peça cadastrada."); return; }
        RoundedComboBox<PecaModel> combo = new RoundedComboBox<>();
        for (PecaModel peca : pecas) combo.addItem(peca);
        JSpinner quantidade = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));

        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.add(new JLabel("Peça:"));
        panel.add(combo);
        panel.add(new JLabel("Quantidade:"));
        panel.add(quantidade);

        int result = JOptionPane.showConfirmDialog(this, panel, "Adicionar peça à OS", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        PecaModel peca = (PecaModel) combo.getSelectedItem();
        if (peca == null) return;
        Long osId = selectedId;
        Integer qtd = (Integer) quantidade.getValue();
        runAsync("Peça adicionada à OS com sucesso.", () -> api.adicionarPeca(osId, peca.getId(), qtd), () -> { clearForm(); loadData(); });
    }

    private void finalizarSelecionada() {
        if (selectedId == null) { AlertUtils.error("Selecione uma OS interna na tabela."); return; }
        Long osId = selectedId;
        runAsync("OS finalizada com sucesso.", () -> api.finalizar(osId), () -> { clearForm(); loadData(); });
    }

    private void cancelarSelecionada() {
        if (selectedId == null) { AlertUtils.error("Selecione uma OS interna na tabela."); return; }
        Long osId = selectedId;
        runAsync("OS cancelada com sucesso.", () -> api.cancelar(osId), () -> { clearForm(); loadData(); });
    }

    private void selecionarClientePorId(Long id) {
        if (id == null) return;
        for (int i = 0; i < comboClientes.getItemCount(); i++) {
            ClienteModel cliente = comboClientes.getItemAt(i);
            if (id.equals(cliente.getId())) { comboClientes.setSelectedIndex(i); return; }
        }
    }

    private void selecionarVeiculoPorId(Long id) {
        if (id == null) return;
        for (int i = 0; i < comboVeiculos.getItemCount(); i++) {
            VeiculoModel veiculo = comboVeiculos.getItemAt(i);
            if (id.equals(veiculo.getId())) { comboVeiculos.setSelectedIndex(i); return; }
        }
    }

    private String nomeCliente(Long id) {
        if (id == null) return "";
        for (int i = 0; i < comboClientes.getItemCount(); i++) {
            ClienteModel cliente = comboClientes.getItemAt(i);
            if (id.equals(cliente.getId())) return cliente.toString();
        }
        return String.valueOf(id);
    }

    private String nomeVeiculo(Long id) {
        if (id == null) return "";
        for (int i = 0; i < comboVeiculos.getItemCount(); i++) {
            VeiculoModel veiculo = comboVeiculos.getItemAt(i);
            if (id.equals(veiculo.getId())) return veiculo.toString();
        }
        return String.valueOf(id);
    }
}
