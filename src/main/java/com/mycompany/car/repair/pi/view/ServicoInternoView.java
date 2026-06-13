package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.api.ServicoInternoApiClient;
import com.mycompany.car.repair.pi.model.ServicoInternoModel;

public class ServicoInternoView extends BaseCrudView<ServicoInternoModel> {
    private final ServicoInternoApiClient api = new ServicoInternoApiClient();
    public ServicoInternoView() {
        super(new String[]{"ID", "Descrição", "Valor mão de obra", "Prazo"},
                new String[][]{{"descricao","Descrição"},{"valorMaoObra","Valor mão de obra"},{"prazoServicoInterno","Prazo em dias"}});
        loadData();
    }
    @Override protected void loadData(){ loadRowsAsync(() -> api.listar().getContent()); }
    @Override protected Object[] toRow(ServicoInternoModel i){ return new Object[]{i.getId(), i.getDescricao(), i.getValorMaoObra(), i.getPrazoServicoInterno()}; }
    @Override protected void onTableSelected(ServicoInternoModel i){ selectedId=i.getId(); setText("descricao",i.getDescricao()); setText("valorMaoObra",i.getValorMaoObra()); setText("prazoServicoInterno",i.getPrazoServicoInterno()); }
    @Override protected ServicoInternoModel readForm(){ ServicoInternoModel s=new ServicoInternoModel(); s.setDescricao(text("descricao")); s.setValorMaoObra(toBigDecimal(text("valorMaoObra"))); s.setPrazoServicoInterno(toInteger(text("prazoServicoInterno"))); return s; }
    @Override protected void create(ServicoInternoModel item)throws Exception{ api.salvar(item); }
    @Override protected void update(Long id, ServicoInternoModel item)throws Exception{ api.atualizar(id,item); }
    @Override protected void delete(Long id)throws Exception{ api.excluir(id); }
}
