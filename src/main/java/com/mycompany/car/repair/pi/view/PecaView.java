package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.api.PecaApiClient;
import com.mycompany.car.repair.pi.model.PecaModel;

public class PecaView extends BaseCrudView<PecaModel> {
    private final PecaApiClient api = new PecaApiClient();
    public PecaView() {
        super(new String[]{"ID", "Nome", "Fabricante", "Valor", "Estoque", "ID Fornecedor"},
                new String[][]{{"nomePeca","Nome da peça"},{"fabricante","Fabricante"},{"valorUnitario","Valor unitário"},{"quantidadeEstoque","Estoque"},{"fornecedorId","ID Fornecedor"}});
        loadData();
    }
    @Override protected void loadData(){ loadRowsAsync(() -> api.listar().getContent()); }
    @Override protected Object[] toRow(PecaModel i){ return new Object[]{i.getId(), i.getNomePeca(), i.getFabricante(), i.getValorUnitario(), i.getQuantidadeEstoque(), i.getFornecedorId()}; }
    @Override protected void onTableSelected(PecaModel i){ selectedId=i.getId(); setText("nomePeca",i.getNomePeca()); setText("fabricante",i.getFabricante()); setText("valorUnitario",i.getValorUnitario()); setText("quantidadeEstoque",i.getQuantidadeEstoque()); setText("fornecedorId",i.getFornecedorId()); }
    @Override protected PecaModel readForm(){ PecaModel p=new PecaModel(); p.setNomePeca(text("nomePeca")); p.setFabricante(text("fabricante")); p.setValorUnitario(toBigDecimal(text("valorUnitario"))); p.setQuantidadeEstoque(toInteger(text("quantidadeEstoque"))); p.setFornecedorId(toLong(text("fornecedorId"))); return p; }
    @Override protected void create(PecaModel item)throws Exception{ api.salvar(item); }
    @Override protected void update(Long id, PecaModel item)throws Exception{ api.atualizar(id,item); }
    @Override protected void delete(Long id)throws Exception{ api.excluir(id); }
}
