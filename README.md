# 📱 Calculadora de ICMS — Logística Industrial

Este é um aplicativo Android desenvolvido em **Kotlin** que automatiza o cálculo do valor total de uma mercadoria considerando a alíquota interna de ICMS de cada estado brasileiro. O projeto simula um cenário real do setor de logística de uma indústria antes da emissão de notas fiscais.

---

## 🎯 Objetivo do Projeto
Desenvolver uma ferramenta mobile prática, segura e intuitiva para que a equipe de logística valide rapidamente o impacto do imposto estadual sobre o valor dos produtos vendidos.

---

## ⚙️ Regras de Negócio & Alíquotas
O aplicativo utiliza uma estrutura condicional para mapear as alíquotas oficiais de ICMS da tabela fornecida e dos demais estados do território nacional:

| Estados | Alíquota de ICMS |
| :--- | :---: |
| SC, ES, MS, RS | **17,0%** |
| GO | **17,5%** |
| SP, PR (e demais UFs gerais) | **18,0%** |
| RJ | **20,0%** |

### 🧮 Fórmula de Cálculo
ValorTotal = ValorMercadoria + (ValorMercadoria * (PorcentagemICMS / 100))

---

## 📱 Telas e Funcionalidades

* **Captura Inteligente:** Recebe a sigla do estado e o valor bruto da mercadoria.
* **Filtro Automático:** Transforma automaticamente o texto do estado em maiúsculo (`.uppercase()`) para evitar erros de digitação.
* **Validação de Entrada (`Null Safety`):** Uso de `toDoubleOrNull()` para impedir que o aplicativo trave caso valores inválidos ou campos vazios sejam enviados.

---

## 🚨 Desafios Extras Concluídos (Nível Intermediário)

* **🔥 Desafio 1 — Estado Inválido:** Caso o usuário digite uma sigla que não exista, o sistema exibe um alerta informando "Estado inválido".
* **🔥 Desafio 2 — Tratamento de Campos:** Implementação de travas de segurança que validam se os campos estão preenchidos de forma coerente antes de rodar o cálculo.
* **🔥 Desafio 3 — Interface Dinâmica (Troca de Cores):** O painel de resultados altera sua cor de fundo dinamicamente de acordo com o imposto:
  * **Verde** para alíquotas menores ou iguais a **17%**.
  * **Vermelho** para alíquotas maiores (**17,5% e 18%**).

---

## 🧠 Conteúdos Técnicos Trabalhados
* Android Studio (Layout em XML estruturado com `ScrollView` e `LinearLayout`)
* Componentes de UI (`ImageView`, `TextView`, `EditText`, `Button`)
* Linguagem Kotlin
* Estrutura Condicional `when`
* Manipulação e formatação de dados monetários (`NumberFormat` para padrão pt-BR)
* Gestão de strings e boas práticas com `strings.xml`

---

## 🛠️ Como Executar o Projeto

1. Faça o clone ou baixe o repositório.
2. Abra o projeto no **Android Studio**.
3. Aguarde a sincronização do Gradle.
4. Execute o app em um emulador ou dispositivo físico clicando no botão **Run (Play)**.
