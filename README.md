Projeto LIMPO (sem EvoSuite automático no Maven).

Motivo: evitar erro de dependência do Maven Central.

### Rodar testes manuais
mvn test

### Rodar mutation (PIT)
mvn org.pitest:pitest-maven:mutationCoverage

### Usar EvoSuite manualmente (recomendado)
Baixe o jar direto:
https://github.com/EvoSuite/evosuite/releases

Depois rode:

mvn -DskipTests package
java -jar evosuite-1.2.0.jar -class com.example.calculator.Calculator -projectCP target/classes -criterion BRANCH

Copie os testes gerados para src/test/java e rode mvn test.
