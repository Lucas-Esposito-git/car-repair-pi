package com.mycompany.car.repair.pi.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.mycompany.car.repair.pi.model.PageResponse;
import com.mycompany.car.repair.pi.model.PecaModel;

public class PecaApiClient extends ApiClient {
    public PageResponse<PecaModel> listar() throws Exception { return read(get("/pecas"), new TypeReference<PageResponse<PecaModel>>(){}); }
    public PecaModel salvar(PecaModel model) throws Exception { return read(post("/pecas", model), new TypeReference<PecaModel>(){}); }
    public PecaModel atualizar(Long id, PecaModel model) throws Exception { return read(put("/pecas/" + id, model), new TypeReference<PecaModel>(){}); }
    public void excluir(Long id) throws Exception { delete("/pecas/" + id); }
}
