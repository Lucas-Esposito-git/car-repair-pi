package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.api.*;
import com.mycompany.car.repair.pi.model.OsInternaModel;
import com.mycompany.car.repair.pi.ui.*;
import com.mycompany.car.repair.pi.util.AlertUtils;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardView extends JPanel {
    private final StatCard clientes = new StatCard("Clientes", "...", "Total cadastrado");
    private final StatCard veiculos = new StatCard("Veículos", "...", "Total cadastrado");
    private final StatCard pecas = new StatCard("Peças", "...", "Itens no catálogo");
    private final StatCard servicos = new StatCard("Serviços", "...", "Serviços internos");
    private final StatCard os = new StatCard("OS Internas", "...", "Ordens cadastradas");
    private final StatCard abertas = new StatCard("OS Abertas", "...", "Status aberta");
    private final StatCard finalizadas = new StatCard("OS Finalizadas", "...", "Status finalizada");
    private final StatCard valorTotal = new StatCard("Valor em OS", "...", "Soma aproximada");
    private final SimpleBarChart chart = new SimpleBarChart();

    public DashboardView() {
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(8, 30, 28, 30));
        JPanel grid = new JPanel(new GridLayout(2, 4, 18, 18));
        grid.setOpaque(false);
        for (StatCard card : new StatCard[]{clientes, veiculos, pecas, servicos, os, abertas, finalizadas, valorTotal}) {
            grid.add(card);
        }
        RoundedPanel chartPanel = new RoundedPanel(28);
        chartPanel.setLayout(new BorderLayout());
        JLabel title = new JLabel("Comparativo geral");
        title.setFont(Theme.H2_FONT);
        title.setForeground(Theme.TEXT);
        chartPanel.add(title, BorderLayout.NORTH);
        chartPanel.add(chart, BorderLayout.CENTER);
        add(grid, BorderLayout.NORTH);
        add(chartPanel, BorderLayout.CENTER);
        refresh();
    }

    public void refresh() {
        new SwingWorker<Void, Void>() {
            long totalClientes, totalVeiculos, totalPecas, totalServicos, totalOs, abertasQtd, finalizadasQtd;
            BigDecimal soma = BigDecimal.ZERO;
            @Override protected Void doInBackground() throws Exception {
                totalClientes = new ClienteApiClient().listar().getTotalElements();
                totalVeiculos = new VeiculoApiClient().listar().getTotalElements();
                totalPecas = new PecaApiClient().listar().getTotalElements();
                totalServicos = new ServicoInternoApiClient().listar().getTotalElements();
                var osPage = new OsInternaApiClient().listar();
                totalOs = osPage.getTotalElements();
                for (OsInternaModel item : osPage.getContent()) {
                    if (item.getStatus() != null && item.getStatus().equalsIgnoreCase("aberta")) abertasQtd++;
                    if (item.getStatus() != null && item.getStatus().equalsIgnoreCase("finalizada")) finalizadasQtd++;
                    if (item.getValorTotal() != null) soma = soma.add(item.getValorTotal());
                }
                return null;
            }
            @Override protected void done() {
                try { get(); } catch (Exception ex) { AlertUtils.error("Não foi possível carregar o dashboard. Verifique se o back-end está rodando.\n" + ex.getMessage()); }
                clientes.setValue(String.valueOf(totalClientes));
                veiculos.setValue(String.valueOf(totalVeiculos));
                pecas.setValue(String.valueOf(totalPecas));
                servicos.setValue(String.valueOf(totalServicos));
                os.setValue(String.valueOf(totalOs));
                abertas.setValue(String.valueOf(abertasQtd));
                finalizadas.setValue(String.valueOf(finalizadasQtd));
                valorTotal.setValue("R$ " + soma);
                Map<String, Long> data = new LinkedHashMap<>();
                data.put("Clientes", totalClientes);
                data.put("Veículos", totalVeiculos);
                data.put("Peças", totalPecas);
                data.put("Serviços", totalServicos);
                data.put("OS", totalOs);
                chart.setData(data);
            }
        }.execute();
    }
}
