# Calculadora de Emissões de Transporte — ESII (2.º ano)

Biblioteca em **Java** que calcula as **emissões de gases com efeito de estufa (CO2e)** de cadeias de transporte de mercadorias, com base nos fatores de emissão da metodologia **GLEC**. Projeto da unidade curricular de **Engenharia de Software II** (2.º ano), com foco em qualidade de software: testes automáticos, cobertura, análise estática e integração contínua.

## O que faz

- **Importa dados de ficheiros CSV:** empresas, veículos, hubs logísticos, fatores energéticos e cadeias de transporte (`src/main/resources`).
- **Modela cadeias de transporte** como sequências de elementos: operações de transporte (um veículo a percorrer uma distância com uma carga) e operações em hubs (o tempo que a carga passa num hub logístico, com o consumo de energia desse hub).
- **Calcula as emissões** de cada elemento e da cadeia completa, considerando o tipo de veículo (camião, carro, vagão, navio), o combustível (diesel, gasolina, elétrico), o modo de transporte (rodoviário, ferroviário, marítimo), a carga, a distância e o consumo.
- **Gera relatórios** por tipo de operação, por elemento da cadeia (TCE), por característica e um resumo global, com exportação para CSV.

## Qualidade de software

| Prática | Como está feita |
|---|---|
| Testes | **199 testes** em JUnit 5, unitários e de integração (importação → cálculo → relatórios) |
| Cobertura | **JaCoCo**: cerca de 89% das linhas e 77% dos ramos |
| Análise estática | **PMD** com regras próprias (`src/main/resources/java/pmd-ruleset.xml`); a build falha se houver violações |
| Integração contínua | **GitHub Actions**: a cada push corre a build, os testes, o PMD e a cobertura, e guarda os relatórios |
| Desenho | Padrão **Strategy** para o cálculo (`CalculoTransporte`, `CalculoHub`) e interfaces para importação, geração e exportação de relatórios |

## Estrutura

| Pacote (`pt.ipp.estg`) | Responsabilidade |
|---|---|
| `datahandler` | Importação dos ficheiros CSV |
| `datamapping` | Modelo: empresas, veículos, hubs, cadeias e operações |
| `calculo` | Cálculo das emissões |
| `reports` | Geração e exportação de relatórios |
| `interfaces`, `enums` | Contratos e tipos do domínio |

## Tecnologias

Java 21 · Gradle · JUnit 5 · JaCoCo · PMD · OpenCSV · GitHub Actions

## Como correr

O projeto é uma biblioteca, por isso a forma de o executar é através dos testes:

```bash
# Windows
gradlew.bat build jacocoTestReport

# Linux / macOS
./gradlew build jacocoTestReport
```

Relatórios gerados:
- Testes: `build/reports/tests/test/index.html`
- Cobertura: `build/reports/jacoco/index.html`
- PMD: `build/reports/pmd/main.html`
