# Front Swing refinado

Alterações desta versão:

- Em `VeiculoView`, o campo `ID Cliente` foi substituído por uma lista de clientes cadastrados.
- Em `OsInternaView`, os campos `ID Cliente` e `ID Veículo` foram substituídos por listas.
- Em `OsInternaView`, os botões `Adicionar Serviço` e `Adicionar Peça` agora abrem uma janela com lista de serviços/peças cadastrados.
- O usuário escolhe pelo nome/descrição, mas o sistema envia o ID correto para a API.
- Foram adicionados `toString()` nos models para exibir nomes amigáveis nos combos.

Fluxo correto:

1. Rode o back-end pela classe `CarRepairPi`.
2. Rode o front pela classe `SwingLauncher`.
3. Para criar veículo, selecione o cliente na lista.
4. Para criar OS interna, selecione cliente e veículo nas listas.
5. Para adicionar serviço/peça à OS, selecione a OS na tabela e use os botões inferiores.

## Refinamento visual v5

- Adicionado componente `RoundedComboBox` para padronizar listas de seleção com a estética Soft UI.
- Aplicado em Veículos para seleção de Cliente.
- Aplicado em OS Internas para seleção de Cliente e Veículo.
- Aplicado nos diálogos de Adicionar Serviço e Adicionar Peça.
- O usuário continua selecionando nomes/descrições, enquanto o sistema envia os IDs internamente para a API.
