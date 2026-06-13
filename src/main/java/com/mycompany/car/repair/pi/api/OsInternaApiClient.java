package com.mycompany.car.repair.pi.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.mycompany.car.repair.pi.model.OsInternaModel;
import com.mycompany.car.repair.pi.model.AdicionarPecaModel;
import com.mycompany.car.repair.pi.model.AdicionarServicoInternoModel;
import com.mycompany.car.repair.pi.model.PageResponse;

public class OsInternaApiClient extends ApiClient {
    public PageResponse<OsInternaModel> listar() throws Exception { return read(get("/os-internas"), new TypeReference<PageResponse<OsInternaModel>>(){}); }
    public OsInternaModel salvar(OsInternaModel model) throws Exception { return read(post("/os-internas", model), new TypeReference<OsInternaModel>(){}); }
    public OsInternaModel atualizar(Long id, OsInternaModel model) throws Exception { return read(put("/os-internas/" + id, model), new TypeReference<OsInternaModel>(){}); }
    public void excluir(Long id) throws Exception { delete("/os-internas/" + id); }
    public OsInternaModel finalizar(Long id) throws Exception { return read(patch("/os-internas/" + id + "/finalizar"), new TypeReference<OsInternaModel>(){}); }
    public OsInternaModel cancelar(Long id) throws Exception { return read(patch("/os-internas/" + id + "/cancelar"), new TypeReference<OsInternaModel>(){}); }

    public OsInternaModel adicionarServico(Long osId, Long servicoInternoId, Integer quantidade) throws Exception {
        return read(post("/os-internas/" + osId + "/servicos", new AdicionarServicoInternoModel(servicoInternoId, quantidade)), new TypeReference<OsInternaModel>(){});
    }

    public OsInternaModel adicionarPeca(Long osId, Long pecaId, Integer quantidade) throws Exception {
        return read(post("/os-internas/" + osId + "/pecas", new AdicionarPecaModel(pecaId, quantidade)), new TypeReference<OsInternaModel>(){});
    }
}
