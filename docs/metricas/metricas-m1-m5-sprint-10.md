# Registro de métricas — Sprint 10

| | |
|---|---|
| **Período previsto** | Sprint 10 (26/11 a 02/12/2026) |
| **Plano de referência** | [Documento de Visão](../documento-de-visao.md), seção 5.1 (GQM) |
| **Fontes dos dados** | [Milestone Sprint 10](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/milestone/6), issues, pull requests, GitHub Actions e [relatório de execução dos testes da Sprint 10](../testes/relatorio-sprint-10.md) |
| **Data do registro** | 30/11/2026, às 18h50; os valores marcados como "a confirmar" são atualizados na Review de 02/12 |

Este documento registra os valores das métricas M1 a M5 do GQM (BASILI; CALDIERA; ROMBACH, 1994) na Sprint 10, a última do projeto, e os compara com as metas da seção 5.1 do Documento de Visão. As métricas M6 a M12 dependem das rodadas de usabilidade; a rodada 2 foi cancelada (#204), e o único ponto de coleta continua sendo a [rodada 1](rodada-1-usabilidade.md).

## 1. Valores coletados

**Quadro 1 – Valores das métricas M1 a M5 na Sprint 10**

| Métrica | Meta | Sprint 10 (30/11) | Situação |
|---|---|---|---|
| M1 – Histórias concluídas | ≥ 80% | 80% (4 de 5) | Atingida, no limite; depende das correções da M5 |
| M2 – Tarefas concluídas | ≥ 80% | 86,1% (31 de 36 fechadas) | Atingida; só as concluídas, 75% (27 de 36) |
| M3 – Defeitos por sprint | Queda a partir da Sprint 9 | 2 (D1 e D2), contra 4 na Sprint 9 | Atingida, se as issues dos dois forem abertas |
| M4 – Aprovação dos testes na CI | Nenhum PR integrado com a CI falhando | 100% (16 de 16 execuções) | Atingida |
| M5 – Correção de defeitos | 100% antes da Review | 0% integrado (0 de 2); 100% com as correções prontas | **Não atingida até integrar as correções** |

*Fonte: elaborado pelo grupo (2026), com dados do GitHub.*

## 2. Como cada valor foi obtido

**Quadro 2 – Origem e cálculo de cada valor**

| Métrica | Origem do dado | Cálculo |
|---|---|---|
| M1 | Histórias da milestone: US06a ([#86](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/86)), US06b ([#250](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/250)), US11 ([#248](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/248)) e US12 ([#249](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/249)), aceitas pelo PO em 30/11; US13b ([#156](https://github.com/FGA0138-MDS-Ajax/2026.2-T03-Torvalds/issues/156)), retirada do escopo | (4 ÷ 5) × 100 = 80%. Sem a US13b no denominador, por ter sido retirada: 100% |
| M2 | Issues com a label `tarefa` na milestone Sprint 10 (36). Fechadas: 31, sendo 27 concluídas e 4 não planejadas (#216, #220, #226 e #228). Abertas: #166, #206, #212, #218 e #224 | (31 ÷ 36) × 100 = 86,1% |
| M3 | Issues `bug` abertas no período. A #200 e a #201 foram abertas em 26/11, à noite, e já constam na M3 da Sprint 9. Novos nesta sprint: D1 e D2 do relatório de testes, ainda sem issue | 2 defeitos |
| M4 | Execuções do workflow `CI` em pull requests para a `developer` de 26/11 a 30/11 (execuções 88 a 110) | (16 ÷ 16) × 100 = 100% |
| M5 | D1 e D2 do [relatório de testes da Sprint 10](../testes/relatorio-sprint-10.md#3-defeitos-encontrados); correções prontas e testadas, ainda fora da `developer` | 0 de 2 integrados |

*Fonte: elaborado pelo grupo (2026).*

## 3. Análise

### O1 – Progresso do desenvolvimento

**M1.** As quatro histórias planejadas e mantidas no escopo foram aceitas pelo PO em 30/11. A US13b saiu do escopo na mesma data, porque a criação de disciplinas passou ao Administrador (US12). Contada no denominador, a M1 fica exatamente na meta (80%).

**Ressalva:** os aceites foram registrados antes da execução dos casos de teste, e o D2 afeta os critérios 4 e 5 da US11. Pela interpretação da M5 ("defeito aberto impede o aceite da história"), a US11 só se sustenta como aceita com a correção do D2 integrada. Sem ela, a M1 cai para 60% (3 de 5).

**M2.** A Sprint 10 teve 36 tarefas, o maior número do projeto, das quais 31 já estavam fechadas em 30/11. Das 5 abertas:

| Tarefa | Situação | Fecha quando |
|---|---|---|
| #224 – Executar CT-01 a CT-14 | Relatório pronto (este PR) | Merge do relatório |
| #206 – Métricas, Review e Retrospectiva | Este registro; faltam as reuniões | Retrospectiva |
| #212 – Roteiro e ensaio da apresentação | Roteiro publicado (`docs/testes/roteiro-apresentacao-final.md`) | Ensaio feito |
| #218 – Release v1.0.0 | Preparada no PR #247; falta o PR `developer` → `main`, a tag e as notas | Publicação da release |
| #166 – Ata da Planning da Sprint 9 | **Pendência da Sprint 9**, sem PR | Publicar a ata ou fechar com justificativa |

Se as quatro primeiras fecharem até a Review, a M2 sobe para 97,2% (35 de 36). A #166 é a única sem entrega em andamento.

### O2 – Qualidade técnica

**M3.** A execução completa dos casos de teste encontrou dois defeitos:
- **D1:** o CT-06 pede uma vista com as anotações de todas as matérias, que a tela não tinha.
- **D2:** os avisos de recusa da US11 saíam como "Acesso negado.".

São 2 defeitos, contra 4 na Sprint 9: queda, como pede a meta. Pela seção 6.1 da Visão, cada um precisa de uma issue com a label `bug`. Sem as issues, a M3 fica sem registro no GitHub.

**M4.** Todas as 16 execuções da CI em PRs para a `developer` passaram. Os PRs #233 a #239 foram abertos contra outras branches e, por isso, não rodaram a CI. O código deles entrou na `developer` pelo PR #243, cuja CI passou. Nenhum código foi integrado com a CI falhando.

**M5.** As correções do D1 (front-end, 5 testes novos) e do D2 (back-end, 2 testes novos) estão prontas, com lint, Prettier, 324 testes do front-end e 199 do back-end passando, e cobertura JaCoCo atendida. **Enquanto não forem integradas à `developer`, a M5 é 0%**, e a meta pede 100% antes da Review de 02/12.

## 4. Limitações da coleta e ações

**Quadro 3 – Limitações e ações**

| Limitação ou pendência | Ação | Responsável | Quando |
|---|---|---|---|
| D1 e D2 sem correção integrada (M5 = 0%) | Integrar as duas correções na `developer` e publicar | Pedro Lucas e revisor | Antes da Review (02/12) |
| D1 e D2 sem issue `bug` (M3 sem registro) | Abrir uma issue para cada defeito, ligada ao caso e à história | Analista de Qualidade | Antes da Review |
| Aceite da US11 registrado antes do D2 | Registrar no aceite a correção do D2 ou reavaliar o critério 4 e 5 | Product Owner | Depois da integração |
| #166 aberta desde a Sprint 9 | Publicar a ata ou fechar como não planejada, com justificativa | Scrum Master | Antes da Review |
| CT-08 espera 200 na conclusão, mas a API devolve 204 | Ajustar o texto do caso na Visão | Analista de Qualidade | Visão v1.8, se houver |
| M6 a M12 sem nova coleta | Registrar na Review que o projeto encerra com uma rodada de usabilidade (#204) | Product Owner | Review |
| Execução dos casos de teste feita localmente | Repetir no ambiente publicado o passo 5 do CT-06 e a recusa do CT-13 depois da integração | Analista de Qualidade | Antes da Review |

*Fonte: elaborado pelo grupo (2026).*

## Referências

BASILI, V. R.; CALDIERA, G.; ROMBACH, H. D. The Goal Question Metric approach. In: MARCINIAK, J. J. (ed.). **Encyclopedia of Software Engineering**. New York: John Wiley & Sons, 1994. p. 528-532.
