package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.api.ClienteApiClient;
import com.mycompany.car.repair.pi.api.VeiculoApiClient;
import com.mycompany.car.repair.pi.model.ClienteModel;
import com.mycompany.car.repair.pi.model.VeiculoModel;
import com.mycompany.car.repair.pi.util.AlertUtils;
import com.mycompany.car.repair.pi.ui.RoundedComboBox;

import javax.swing.*;
import java.util.List;

public class VeiculoView extends BaseCrudView<VeiculoModel> {
    private final VeiculoApiClient api = new VeiculoApiClient();
    private final ClienteApiClient clienteApi = new ClienteApiClient();
    private final RoundedComboBox<ClienteModel> comboClientes = new RoundedComboBox<>();

    public VeiculoView() {
        super(new String[]{"ID", "Placa", "Modelo", "Marca", "Ano", "Cor", "Cliente"},
                new String[][]{{"placa","Placa"},{"modelo","Modelo"},{"marca","Marca"},{"ano","Ano"},{"cor","Cor"},{"clienteId","Cliente"}});
        comboClientes.setFocusable(false);
        replaceInput("clienteId", comboClientes);
        carregarClientes();
        loadData();
    }

    private void carregarClientes() {
        new SwingWorker<List<ClienteModel>, Void>() {
            @Override protected List<ClienteModel> doInBackground() throws Exception {
                return clienteApi.listar().getContent();
            }
            @Override protected void done() {
                try {
                    comboClientes.removeAllItems();
                    for (ClienteModel cliente : get()) comboClientes.addItem(cliente);
                } catch (Exception ex) {
                    AlertUtils.error("Não foi possível carregar a lista de clientes: " + (ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage()));
                }
            }
        }.execute();
    }

    @Override protected void loadData(){ loadRowsAsync(() -> api.listar().getContent()); }

    @Override protected Object[] toRow(VeiculoModel i){
        return new Object[]{i.getId(), i.getPlaca(), i.getModelo(), i.getMarca(), i.getAno(), i.getCor(), nomeCliente(i.getClienteId())};
    }

    @Override protected void onTableSelected(VeiculoModel i){
        selectedId=i.getId();
        setText("placa",i.getPlaca());
        setText("modelo",i.getModelo());
        setText("marca",i.getMarca());
        setText("ano",i.getAno());
        setText("cor",i.getCor());
        selecionarClientePorId(i.getClienteId());
    }

    @Override protected VeiculoModel readForm(){
        ClienteModel clienteSelecionado = (ClienteModel) comboClientes.getSelectedItem();
        if (clienteSelecionado == null || clienteSelecionado.getId() == null) {
            throw new IllegalArgumentException("Selecione um cliente.");
        }
        VeiculoModel v=new VeiculoModel();
        v.setPlaca(text("placa"));
        v.setModelo(text("modelo"));
        v.setMarca(text("marca"));
        v.setAno(toInteger(text("ano")));
        v.setCor(text("cor"));
        v.setClienteId(clienteSelecionado.getId());
        return v;
    }

    private void selecionarClientePorId(Long id) {
        if (id == null) return;
        for (int i = 0; i < comboClientes.getItemCount(); i++) {
            ClienteModel cliente = comboClientes.getItemAt(i);
            if (id.equals(cliente.getId())) {
                comboClientes.setSelectedIndex(i);
                return;
            }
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

    @Override protected void create(VeiculoModel item)throws Exception{ api.salvar(item); }
    @Override protected void update(Long id, VeiculoModel item)throws Exception{ api.atualizar(id,item); }
    @Override protected void delete(Long id)throws Exception{ api.excluir(id); }
}
