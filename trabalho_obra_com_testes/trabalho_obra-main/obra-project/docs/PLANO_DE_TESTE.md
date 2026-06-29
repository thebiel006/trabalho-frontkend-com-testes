# Plano de Teste - Calculadora de Materiais para Obra Residencial

## Objetivo
Validar se o sistema permite cadastrar uma solicitação de orçamento, calcular materiais e custos, salvar os dados no banco e consultar orçamentos por identificador.

## Ambiente previsto
- Java 17
- Maven
- Spring Boot
- Banco H2 em memória
- Jakarta Faces para tela web

## Casos de teste

| ID | Funcionalidade | Entrada | Resultado esperado | Tipo |
|----|----------------|---------|--------------------|------|
| CT01 | Cálculo de orçamento | 2 paredes, tijolo 0,19 x 0,39, concreto R$450, tijolo R$1,20, lucro 20% | Área, volume, quantidade de tijolos, custo, lucro e valor final calculados corretamente | Automatizado |
| CT02 | Cadastro de orçamento | Dados válidos do cliente e paredes | Orçamento salvo no banco com número identificador | Automatizado |
| CT03 | Busca por número | Número de orçamento existente | Sistema retorna o orçamento correspondente | Automatizado |
| CT04 | Busca por número inexistente | Número inexistente | Sistema retorna erro informando que não encontrou | Automatizado |
| CT05 | Validação de campos | Lista de paredes vazia | Sistema bloqueia cadastro | Automatizado |
| CT06 | Validação de medidas | Comprimento, altura ou espessura menor/igual a zero | Sistema bloqueia cadastro | Automatizado |
| CT07 | Cálculo de área com abertura | Parede com porta/janela | Sistema desconta a área da abertura | Automatizado |
| CT08 | Área negativa | Abertura maior que parede | Área calculada fica 0, não negativa | Automatizado |
| CT09 | Cálculo de concreto | Comprimento, altura e espessura | Volume calculado pela fórmula comprimento x altura x espessura | Automatizado |
| CT10 | Cálculo de tijolos | Área total e tamanho do tijolo | Quantidade arredondada para cima | Automatizado |

## Como executar
No terminal, dentro da pasta `obra-project`, execute:

```bash
mvn test
```

## Evidências esperadas
- Saída do Maven mostrando `BUILD SUCCESS`.
- Relatórios gerados em `target/surefire-reports`.
- Arquivos de teste em `src/test/java`.
