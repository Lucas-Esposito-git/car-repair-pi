# Como rodar o Car Repair com Swing

## 1. Primeiro rode o back-end
No NetBeans, execute a classe principal:

`com.mycompany.car.repair.pi.CarRepairPi`

A API precisa estar rodando em:

`http://localhost:9081`

Teste no navegador:

`http://localhost:9081/clientes`

## 2. Depois rode a interface Swing
Execute a classe:

`com.mycompany.car.repair.pi.view.SwingLauncher`

Ou dê dois cliques no arquivo:

`run-swing.bat`

## 3. Telas criadas

- Dashboard
- Clientes
- Veículos
- Peças
- Serviços Internos
- OS Internas

## 4. Observação

O Swing não acessa o banco diretamente. Ele chama a API Spring Boot usando `HttpClient` do Java 21.

Fluxo:

Swing → ApiClient → Spring Boot → Supabase/PostgreSQL
