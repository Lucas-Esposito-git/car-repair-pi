# Front-end Swing implementado

Foram adicionadas telas Swing modernas consumindo a API REST local em `http://localhost:9081`.

## Classe para abrir o Swing

`com.mycompany.car.repair.pi.view.SwingLauncher`

## Fluxo correto para testar

1. Rode o back-end Spring Boot pela classe:

`com.mycompany.car.repair.pi.CarRepairPi`

2. Confirme no navegador:

`http://localhost:9081/clientes`

3. Rode a interface Swing pela classe:

`com.mycompany.car.repair.pi.view.SwingLauncher`

ou execute:

`run-swing.bat`

## Telas criadas

- Dashboard
- Clientes
- Veículos
- Peças
- Serviços Internos
- OS Internas

## Pacotes adicionados

- `view`: telas Swing
- `ui`: componentes visuais modernos
- `api`: consumo da API REST com HttpClient
- `model`: models usados pelo Swing
- `util`: mensagens e utilidades

## Observação

O Swing não acessa o banco diretamente. Ele chama os endpoints do Spring Boot.

## Atualização - OS Internas

A tela de OS Internas foi atualizada para permitir vincular itens à ordem de serviço:

- Botão **Adicionar Serviço**: chama `POST /os-internas/{id}/servicos`.
- Botão **Adicionar Peça**: chama `POST /os-internas/{id}/pecas`.
- Após adicionar serviço ou peça, a tabela é recarregada e o campo `valorTotal` da OS é atualizado conforme a regra de negócio do back-end.

### Fluxo para atualizar valor da OS

1. Cadastre ou selecione uma OS Interna.
2. Selecione a OS na tabela.
3. Clique em **Adicionar Serviço**.
4. Informe o ID do serviço interno e a quantidade.
5. Clique em **Adicionar Peça**.
6. Informe o ID da peça e a quantidade.
7. A tela recarrega a OS e mostra o novo valor total.

### Formato de data na tela

Agora a interface usa o formato visual:

```txt
dd-MM-yyyy
```

Exemplo:

```txt
28-02-2026
```

Internamente o Swing converte para o formato aceito pelo Spring Boot:

```txt
yyyy-MM-dd
```
