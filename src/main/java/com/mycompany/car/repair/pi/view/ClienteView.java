package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.api.ClienteApiClient;
import com.mycompany.car.repair.pi.model.ClienteModel;

public class ClienteView extends BaseCrudView<ClienteModel> {
    private final ClienteApiClient api = new ClienteApiClient();
    public ClienteView() {
        super(new String[]{"ID", "Nome", "CPF", "Telefone", "E-mail", "Endereço"},
                new String[][]{{"nome","Nome"},{"cpf","CPF"},{"telefone","Telefone"},{"email","E-mail"},{"endereco","Endereço"}});
        loadData();
    }
    @Override protected void loadData(){ loadRowsAsync(() -> api.listar().getContent()); }
    @Override protected Object[] toRow(ClienteModel i){ return new Object[]{i.getId(), i.getNome(), i.getCpf(), i.getTelefone(), i.getEmail(), i.getEndereco()}; }
    @Override protected void onTableSelected(ClienteModel i){ selectedId=i.getId(); setText("nome",i.getNome()); setText("cpf",i.getCpf()); setText("telefone",i.getTelefone()); setText("email",i.getEmail()); setText("endereco",i.getEndereco()); }
    @Override protected ClienteModel readForm(){ ClienteModel c=new ClienteModel(); c.setNome(text("nome")); c.setCpf(text("cpf")); c.setTelefone(text("telefone")); c.setEmail(text("email")); c.setEndereco(text("endereco")); return c; }
    @Override protected void create(ClienteModel item)throws Exception{ api.salvar(item); }
    @Override protected void update(Long id, ClienteModel item)throws Exception{ api.atualizar(id,item); }
    @Override protected void delete(Long id)throws Exception{ api.excluir(id); }
}
