package com.mycompany.car.repair.pi.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.mycompany.car.repair.pi.model.ClienteModel;
import com.mycompany.car.repair.pi.model.PageResponse;

public class ClienteApiClient extends ApiClient {
    public PageResponse<ClienteModel> listar() throws Exception { return read(get("/clientes"), new TypeReference<PageResponse<ClienteModel>>(){}); }
    public ClienteModel salvar(ClienteModel model) throws Exception { return read(post("/clientes", model), new TypeReference<ClienteModel>(){}); }
    public ClienteModel atualizar(Long id, ClienteModel model) throws Exception { return read(put("/clientes/" + id, model), new TypeReference<ClienteModel>(){}); }
    public void excluir(Long id) throws Exception { delete("/clientes/" + id); }
}
