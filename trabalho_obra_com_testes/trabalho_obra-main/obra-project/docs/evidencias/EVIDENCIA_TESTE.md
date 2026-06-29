# Evidências dos Testes

## Testes automatizados criados
Foram adicionados testes automatizados JUnit para validar as principais regras do sistema.

### Arquivos criados
- `src/test/java/com/exemplo/obra/service/OrcamentoServiceTest.java`
- `src/test/java/com/exemplo/obra/entity/ArestaEntityTest.java`
- `src/test/java/com/exemplo/obra/service/ServicosMateriaisTest.java`

### Casos cobertos
- Criação de orçamento com cálculo de materiais e lucro.
- Busca de orçamento por número.
- Tratamento de orçamento inexistente.
- Validação de orçamento sem paredes/arestas.
- Validação de medidas inválidas.
- Cálculo da área da parede.
- Desconto de porta ou janela.
- Impedimento de área negativa.
- Cálculo de volume de concreto.
- Cálculo e arredondamento da quantidade de tijolos.

## Tentativa de execução nesta entrega
Comando previsto:

```bash
mvn test
```

Resultado obtido no ambiente de montagem do arquivo:

```text
bash: line 1: mvn: command not found
```

Conclusão: os testes foram implementados no projeto e estão prontos para execução. Para gerar a evidência final de execução, abra o projeto em um computador com Maven instalado e execute `mvn test`. O resultado ficará na pasta `target/surefire-reports`.

## Resultado esperado ao executar com Maven
- Todos os testes devem passar.
- O Maven deve exibir `BUILD SUCCESS`.
