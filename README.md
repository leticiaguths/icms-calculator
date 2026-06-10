# 🏭 Projetos Mobile — Logística e Produção Industrial

Este repositório reúne um conjunto de aplicativos Android desenvolvidos em **Kotlin** voltados para a automação, controle de processos e eficiência no ecossistema industrial. Os projetos simulam cenários reais que vão desde a validação fiscal até o monitoramento de linhas de fabricação em tempo real.

---

## 🛠️ Conteúdos Técnicos Gerais Trabalhados
* **IDE:** Android Studio (2026)
* **Linguagem:** Kotlin
* **Arquiteturas de Layout:** `LinearLayout`, `ScrollView` e `ConstraintLayout` (posicionamento avançado)
* **Componentes de UI:** `ImageView`, `TextView`, `EditText`, `Button`, `Spinner`
* **Navegação e Fluxo:** Transmissão de dados entre telas via `Intent` com empacotamento de parâmetros (`putExtra`)
* **Segurança de Código:** `Null Safety` (`toFloatOrNull()`, `toDoubleOrNull()`) para prevenção de crashes
* **Formatação Padrão BR:** Manipulação de dados monetários com `NumberFormat` localizados para `pt-BR`

---

## 📈 Projetos Integrados

### 📱 1. Calculadora de ICMS (Logística Industrial)
* **Objetivo:** Automatizar o cálculo do valor total de uma mercadoria considerando a alíquota interna de ICMS de cada estado brasileiro antes da emissão da nota fiscal.
* **Layout Base:** `ScrollView` + `LinearLayout`
* **Regras de Negócio & Alíquotas:**
  * SC, ES, MS, RS: **17,0%**
  * GO: **17,5%**
  * SP, PR (e demais UFs): **18,0%**
  * RJ: **20,0%**

#### 🚨 Desafios Extras Concluídos (Nível Intermediário)
* **Validação de Estados:** Exibição de alertas pop-up informando "Estado inválido" caso a sigla digitada não exista.
* **Interface Dinâmica (Feedback Visual):** O container de resultados altera sua cor de fundo dinamicamente:
  * **Verde** para alíquotas econômicas (menores ou iguais a 17%).
  * **Vermelho** para alíquotas elevadas (acima de 17%).

---

### 📱 2. Calculadora de Frete Industrial (Distribuição Logística)
* **Objetivo:** Permitir ao setor de logística simular e calcular rapidamente o custo de frete e o preço final consolidado de uma entrega com base na região macroeconômica do Brasil.
* **Layout Base:** Estrutura otimizada e limpa (Foco em dados corporativos, sem distrações visuais).
* **Tabela de Alíquotas de Frete:**
  * **Sul:** 5%
  * **Sudeste:** 7%
  * **Centro-Oeste:** 8%
  * **Nordeste:** 10%
  * **Norte:** 12%

#### 🧮 Fórmulas Aplicadas
* $ValorFrete = ValorMercadoria \times PercentualRegiao$
* $ValorTotal = ValorMercadoria + ValorFrete$

---

### 📱 3. Controle de Produção Industrial (Duas Telas - Intent)
* **Objetivo:** Substituir relatórios em papel por um sistema mobile ágil de input de dados de manufatura, gerando relatórios de eficiência e indicadores de rejeição instantâneos para supervisores.
* **Requisito Obrigatório de Layout:** Interface 100% estruturada em **`ConstraintLayout`**, aplicando alinhamentos estritos e margens responsivas sem layouts lineares principais.

#### 🔄 Fluxo de Navegação (Duas Activities)
1. **Tela 1 — Registro da Produção:** O operador insere o Nome da Máquina, Quantidade Produzida, Peças Rejeitadas e seleciona o Turno de Produção através de um componente `Spinner`. Ao disparar o cálculo, as regras de negócio entram em ação.
2. **Tela 2 — Relatório de Produção:** Os dados consolidados são repassados por meio de uma `Intent` com parâmetros e exibidos em uma tela exclusiva de fechamento de relatório.

#### 📊 Regras de Negócio e Indicadores de Qualidade
* **Peças Aprovadas:** $Produzidas - Rejeitadas$
* **Percentual de Rejeição:** $\frac{Rejeitadas \times 100}{Produzidas}$
* **Classificação de Situação (KPI de Qualidade):**
  * Até 3% de rejeição $\rightarrow$ **Excelente**
  * Até 7% de rejeição $\rightarrow$ **Atenção**
  * Acima de 7% de rejeição $\rightarrow$ **Crítica**

---

## 🛠️ Como Executar Qualquer um dos Projetos

1. Faça o clone deste repositório para sua máquina local.
2. Abra o **Android Studio** e importe a pasta do projeto correspondente.
3. Aguarde a indexação e sincronização dos arquivos do **Gradle**.
4. Certifique-se de que as Activities secundárias estão devidamente registradas no arquivo `AndroidManifest.xml`.
5. Execute o aplicativo em um emulador cadastrado (ex: Pixel 8) ou dispositivo físico conectado clicando no botão **Run (Play)**.
