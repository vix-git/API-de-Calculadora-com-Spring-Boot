# API de Calculadora com Spring Boot

API REST desenvolvida para a atividade de Desenvolvimento de Sistemas Corporativos do IFRN. As operações são implementadas no `CalculadoraController`, sem banco de dados.

## Executar

Requisitos: Java 17 ou superior e Maven.

```bash
mvn spring-boot:run
```

A aplicação fica disponível em `http://localhost:8080`. Para compilar e gerar o pacote, execute `mvn package`.

## Swagger

Com a aplicação em execução, acesse [Swagger UI](http://localhost:8080/swagger-ui.html) para consultar e testar os endpoints. Selecione uma operação, clique em **Try it out**, informe os parâmetros e clique em **Execute**. A especificação OpenAPI em JSON está disponível em `http://localhost:8080/v3/api-docs`.

## Endpoints

Exemplos de requisições GET (podem ser abertos no navegador):

- Soma: `http://localhost:8080/calculadora/somar/10/5`
- Subtração: `http://localhost:8080/calculadora/subtrair?numero1=20&numero2=8`
- Cálculo genérico: `http://localhost:8080/calculadora/calcular/dividir?numero1=10&numero2=3&casasDecimais=2` — operações: `somar`, `subtrair`, `multiplicar` e `dividir`. `casasDecimais` é opcional e vale 2 por padrão; valores negativos são rejeitados.
- Paridade: `http://localhost:8080/calculadora/par-ou-impar/7`
- Análise: `http://localhost:8080/calculadora/analisar/7`
- Média: `http://localhost:8080/calculadora/media?nota1=7&nota2=8&nota3=6`

Na análise e na paridade, o número deve ser inteiro. Nos demais cálculos, são aceitos números decimais usando ponto como separador. Parâmetros obrigatórios ausentes geram resposta HTTP 400.
