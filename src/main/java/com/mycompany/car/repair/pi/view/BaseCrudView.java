package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.ui.*;
import com.mycompany.car.repair.pi.util.AlertUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseCrudView<T> extends JPanel {
    protected final Map<String, RoundedTextField> fields = new LinkedHashMap<>();
    protected final Map<String, JComponent> inputComponents = new LinkedHashMap<>();
    protected final JTable table;
    protected final DefaultTableModel tableModel;
    protected final List<T> currentItems = new ArrayList<>();
    protected Long selectedId;

    public BaseCrudView(String[] columns, String[][] formFields) {
        setOpaque(false);
        setLayout(new BorderLayout(0, 18));
        setBorder(BorderFactory.createEmptyBorder(8, 30, 28, 30));

        RoundedPanel form = new RoundedPanel(26);
        form.setLayout(new BorderLayout(12, 12));
        JPanel fieldsPanel = new JPanel(new GridLayout(0, 3, 14, 12));
        fieldsPanel.setOpaque(false);
        for (String[] f : formFields) {
            JPanel box = new JPanel(new BorderLayout(0, 4));
            box.setOpaque(false);
            JLabel label = new JLabel(f[1]);
            label.setFont(Theme.SMALL_FONT.deriveFont(Font.BOLD));
            label.setForeground(Theme.TEXT_MUTED);
            RoundedTextField input = new RoundedTextField();
            fields.put(f[0], input);
            inputComponents.put(f[0], input);
            box.add(label, BorderLayout.NORTH);
            box.add(input, BorderLayout.CENTER);
            fieldsPanel.add(box);
        }
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        RoundedButton limpar = RoundedButton.secondary("Limpar");
        RoundedButton salvar = new RoundedButton("Salvar");
        RoundedButton excluir = RoundedButton.danger("Excluir");
        RoundedButton atualizar = RoundedButton.secondary("Atualizar");
        limpar.addActionListener(e -> clearForm());
        salvar.addActionListener(e -> saveSelected());
        excluir.addActionListener(e -> deleteSelected());
        atualizar.addActionListener(e -> loadData());
        actions.add(limpar); actions.add(salvar); actions.add(excluir); actions.add(atualizar);
        form.add(fieldsPanel, BorderLayout.CENTER);
        form.add(actions, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(columns, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        table = new JTable(tableModel);
        table.setRowHeight(34);
        table.setFont(Theme.BODY_FONT);
        table.getTableHeader().setFont(Theme.SMALL_FONT.deriveFont(Font.BOLD));
        table.getTableHeader().setBackground(Theme.LAVENDER_LIGHT);
        table.getTableHeader().setForeground(Theme.LAVENDER_DARK);
        table.setSelectionBackground(Theme.LAVENDER_LIGHT);
        table.setSelectionForeground(Theme.TEXT);
        table.setGridColor(Theme.BORDER);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int row = table.convertRowIndexToModel(table.getSelectedRow());
                onTableSelected(currentItems.get(row));
            }
        });
        RoundedPanel tableCard = new RoundedPanel(26);
        tableCard.setLayout(new BorderLayout());
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        tableCard.add(scroll, BorderLayout.CENTER);

        add(form, BorderLayout.NORTH);
        add(tableCard, BorderLayout.CENTER);
    }

    protected String text(String key) {
        JComponent component = inputComponents.get(key);
        if (component instanceof JTextField textField) {
            return textField.getText().trim();
        }
        Object selected = selectedValue(key);
        return selected == null ? "" : String.valueOf(selected);
    }

    protected void setText(String key, Object value) {
        JComponent component = inputComponents.get(key);
        if (component instanceof JTextField textField) {
            textField.setText(value == null ? "" : String.valueOf(value));
        }
    }

    protected Object selectedValue(String key) {
        JComponent component = inputComponents.get(key);
        if (component instanceof JComboBox<?> comboBox) {
            return comboBox.getSelectedItem();
        }
        return null;
    }

    protected void replaceInput(String key, JComponent newComponent) {
        JComponent oldComponent = inputComponents.get(key);
        if (oldComponent == null || oldComponent.getParent() == null) return;
        Container parent = oldComponent.getParent();
        parent.remove(oldComponent);
        parent.add(newComponent, BorderLayout.CENTER);
        inputComponents.put(key, newComponent);
        parent.revalidate();
        parent.repaint();
    }
    protected Long toLong(String value) { return value == null || value.isBlank() ? null : Long.valueOf(value.trim()); }
    protected Integer toInteger(String value) { return value == null || value.isBlank() ? null : Integer.valueOf(value.trim()); }
    protected java.math.BigDecimal toBigDecimal(String value) { return value == null || value.isBlank() ? null : new java.math.BigDecimal(value.trim().replace(",", ".")); }

    protected void setRows(List<T> rows) {
        currentItems.clear(); currentItems.addAll(rows);
        tableModel.setRowCount(0);
        for (T item : rows) tableModel.addRow(toRow(item));
    }

    protected void clearForm() {
        selectedId = null;
        for (JComponent component : inputComponents.values()) {
            if (component instanceof JTextField textField) {
                textField.setText("");
            } else if (component instanceof JComboBox<?> comboBox) {
                comboBox.setSelectedIndex(comboBox.getItemCount() > 0 ? 0 : -1);
            }
        }
        table.clearSelection();
    }

    protected void runAsync(String successMessage, WorkerAction action, Runnable after) {
        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() throws Exception { action.execute(); return null; }
            @Override protected void done() {
                try {
                    get();
                    if (successMessage != null && !successMessage.isBlank()) AlertUtils.info(successMessage);
                    if (after != null) after.run();
                } catch (Exception ex) {
                    AlertUtils.error(ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage());
                }
            }
        }.execute();
    }

    protected void loadRowsAsync(DataLoader<T> loader) {
        new SwingWorker<List<T>, Void>() {
            @Override protected List<T> doInBackground() throws Exception { return loader.load(); }
            @Override protected void done() {
                try { setRows(get()); }
                catch (Exception ex) { AlertUtils.error(ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage()); }
            }
        }.execute();
    }

    protected abstract void loadData();
    protected abstract Object[] toRow(T item);
    protected abstract void onTableSelected(T item);
    protected abstract T readForm();
    protected abstract void create(T item) throws Exception;
    protected abstract void update(Long id, T item) throws Exception;
    protected abstract void delete(Long id) throws Exception;

    private void saveSelected() {
        try {
            T item = readForm();
            if (selectedId == null) runAsync("Registro cadastrado com sucesso.", () -> create(item), () -> { clearForm(); loadData(); });
            else runAsync("Registro atualizado com sucesso.", () -> update(selectedId, item), () -> { clearForm(); loadData(); });
        } catch (Exception ex) { AlertUtils.error("Verifique os campos: " + ex.getMessage()); }
    }

    private void deleteSelected() {
        if (selectedId == null) { AlertUtils.error("Selecione um registro na tabela."); return; }
        if (!AlertUtils.confirm("Deseja excluir o registro selecionado?")) return;
        runAsync("Registro excluído com sucesso.", () -> delete(selectedId), () -> { clearForm(); loadData(); });
    }

    @FunctionalInterface
    protected interface WorkerAction { void execute() throws Exception; }

    @FunctionalInterface
    protected interface DataLoader<R> { List<R> load() throws Exception; }
}
