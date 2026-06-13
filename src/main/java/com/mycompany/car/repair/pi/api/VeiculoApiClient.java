package com.mycompany.car.repair.pi.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.mycompany.car.repair.pi.model.PageResponse;
import com.mycompany.car.repair.pi.model.VeiculoModel;

public class VeiculoApiClient extends ApiClient {
    public PageResponse<VeiculoModel> listar() throws Exception { return read(get("/veiculos"), new TypeReference<PageResponse<VeiculoModel>>(){}); }
    public VeiculoModel salvar(VeiculoModel model) throws Exception { return read(post("/veiculos", model), new TypeReference<VeiculoModel>(){}); }
    public VeiculoModel atualizar(Long id, VeiculoModel model) throws Exception { return read(put("/veiculos/" + id, model), new TypeReference<VeiculoModel>(){}); }
    public void excluir(Long id) throws Exception { delete("/veiculos/" + id); }
}
