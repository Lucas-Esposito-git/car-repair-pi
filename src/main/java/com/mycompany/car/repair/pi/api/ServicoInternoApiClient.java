package com.mycompany.car.repair.pi.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.mycompany.car.repair.pi.model.PageResponse;
import com.mycompany.car.repair.pi.model.ServicoInternoModel;

public class ServicoInternoApiClient extends ApiClient {
    public PageResponse<ServicoInternoModel> listar() throws Exception { return read(get("/servicos-internos"), new TypeReference<PageResponse<ServicoInternoModel>>(){}); }
    public ServicoInternoModel salvar(ServicoInternoModel model) throws Exception { return read(post("/servicos-internos", model), new TypeReference<ServicoInternoModel>(){}); }
    public ServicoInternoModel atualizar(Long id, ServicoInternoModel model) throws Exception { return read(put("/servicos-internos/" + id, model), new TypeReference<ServicoInternoModel>(){}); }
    public void excluir(Long id) throws Exception { delete("/servicos-internos/" + id); }
}
