# Car Repair PI - Testes no Postman

## Ordem recomendada
1. POST /clientes
2. POST /veiculos
3. POST /funcionarios
4. POST /fornecedores
5. POST /pecas
6. POST /prestadores
7. POST /servicos-internos
8. POST /servicos-externos
9. POST /servicos-internos/{id}/funcionarios
10. POST /os-internas
11. POST /os-internas/{id}/servicos
12. POST /os-internas/{id}/pecas
13. PATCH /os-internas/{id}/finalizar ou /cancelar
14. POST /os-externas
15. POST /os-externas/{id}/servicos
16. PATCH /os-externas/{id}/finalizar ou /cancelar

## Exemplos JSON

### Cliente
POST /clientes
```json
{
  "nome": "João Pereira",
  "cpf": "12345678901",
  "telefone": "62999990001",
  "email": "joao@email.com",
  "endereco": "Rua A, Goiânia - GO"
}
```

### Veículo
POST /veiculos
```json
{
  "placa": "ABC1D23",
  "modelo": "Gol G5",
  "marca": "Volkswagen",
  "ano": 2012,
  "cor": "Prata",
  "clienteId": 1
}
```

### Funcionário
POST /funcionarios
```json
{
  "nome": "Carlos Silva",
  "cpf": "11122233344",
  "cargo": "Mecânico",
  "telefone": "62988880001",
  "salario": 2500.00
}
```

### Fornecedor
POST /fornecedores
```json
{
  "razaoSocial": "Auto Peças Goiás LTDA",
  "cnpj": "12345678000199",
  "telefone": "6233330001",
  "email": "contato@autopecasgoias.com",
  "endereco": "Av. Central, Goiânia - GO"
}
```

### Peça
POST /pecas
```json
{
  "nomePeca": "Filtro de óleo",
  "fabricante": "Tecfil",
  "valorUnitario": 35.90,
  "quantidadeEstoque": 20,
  "fornecedorId": 1
}
```

### Prestador
POST /prestadores
```json
{
  "razaoSocial": "Retífica Motor Forte LTDA",
  "cnpj": "98765432000188",
  "telefone": "6233330002",
  "email": "contato@motorforte.com",
  "endereco": "Av. Oeste, Goiânia - GO"
}
```

### Serviço interno
POST /servicos-internos
```json
{
  "descricao": "Troca de óleo",
  "valorMaoObra": 80.00,
  "prazoServicoInterno": 1
}
```

### Serviço externo
POST /servicos-externos
```json
{
  "descricao": "Retífica de motor",
  "valor": 1500.00,
  "prazoServicoExterno": 7,
  "prestadorId": 1
}
```

### Vincular funcionário ao serviço interno
POST /servicos-internos/1/funcionarios
```json
{
  "funcionarioId": 1
}
```

### OS interna
POST /os-internas
```json
{
  "dataAbertura": "2026-06-01",
  "status": "aberta",
  "observacoes": "Cliente solicitou revisão básica.",
  "clienteId": 1,
  "veiculoId": 1
}
```

### Adicionar serviço na OS interna
POST /os-internas/1/servicos
```json
{
  "servicoInternoId": 1,
  "quantidade": 1
}
```

### Adicionar peça na OS interna
POST /os-internas/1/pecas
```json
{
  "pecaId": 1,
  "quantidade": 1
}
```

### OS externa
POST /os-externas
```json
{
  "dataAbertura": "2026-06-02",
  "status": "ativa",
  "observacoes": "Serviço terceirizado de retífica.",
  "clienteId": 1,
  "veiculoId": 1,
  "prestadorId": 1
}
```

### Adicionar serviço na OS externa
POST /os-externas/1/servicos
```json
{
  "servicoExternoId": 1,
  "quantidade": 1
}
```

## Camadas
- entity: representa as tabelas do banco.
- dto: objetos usados na entrada e saída da API.
- mapper: converte Entity para DTO e DTO para Entity.
- repository: comunicação com o banco usando Spring Data JPA.
- service: regras de negócio e validações.
- controller: endpoints REST acessados pelo Postman/front-end.
- exceptions: tratamento de erros padronizado.
- enums: status permitidos das ordens de serviço.
