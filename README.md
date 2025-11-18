# Fila Cirurgica com Branch e Bound

### Universidade Federal de Sergipe - UFS  
**Departamento de Computação - DCOMP**  
**Programa de Pós-Graduação em Ciências da Computação - PROCC**  
**Disciplina:** Projeto e Análise de Algoritmos  
**Professor:** Leonardo Matos  

**Alunos:**  
- Cecília Alemida 
- Liza Evellyn
- Marckson Fábio  

---

## 📌 Descrição do Projeto
Este projeto implementa o Projeto "Mutirão Fila Zero": Otimização de Agendas Cirúrgicas 
**Situação-Problema**
Contexto:
O Ministério da Saúde lança o projeto federal "Mutirão Fila Zero
Ortopedia" para reduzir drasticamente a fila de espera por cirurgias
ortopédicas em todo o país. Um grande hospital de referência foi
designado como piloto e recebeu uma "Super-Equipe" de cirurgiões para
trabalhar em regime de mutirão por uma semana.
Recursos e Restrições:
Equipe: A Super-Equipe tem um total de 200 horas de sala cirúrgica
disponíveis para esta semana de mutirão.
Pacientes: Existe uma lista de centenas de pacientes na fila. O sistema de
gestão do hospital já pré-processou esta lista, gerando os seguintes dados
para cada paciente:
Duração (Peso): O tempo estimado em horas que a cirurgia do paciente
levará (ex: artroscopia de joelho = 3h, prótese de quadril = 6h).
Prioridade (Valor): Uma pontuação de 1 a 100 que combina a urgência
médica do caso e o tempo de espera do paciente na fila.
O Problema (A Pergunta do Gestor):
O gestor do hospital precisa criar o cronograma da semana. Com as 200
horas disponíveis, é impossível operar todos.
A pergunta é: Qual é a combinação exata de pacientes (cirurgias) que
deve ser selecionada para este mutirão, de forma que a SOMA
TOTAL DAS PRIORIDADES seja a maior possível, sem que a
SOMA TOTAL DAS DURAÇÕES ultrapasse as 200 horas
disponíveis?
**O Desafio Computacional (NP-Completo)**
O que é NP-Completo? É a classe dos problemas que são "difíceis de
resolver, mas fáceis de verificar".
Verificação Fácil (NP): Se um gestor lhe entregar uma lista de cirurgias
dizendo "aqui está o cronograma, soma 198 horas e 5.500 pontos de
prioridade", você consegue rapidamente somar as horas e os pontos para
verificar se ele está correto.
Solução Difícil (NP-Difícil): Encontrar a lista ótima (a que dá a
pontuação máxima, ex: 5.720 pontos) é computacionalmente inviável
pela força bruta. Com 100 pacientes, o número de combinações de
"incluir ou não incluir" é $2^{100}$, um número maior que a quantidade
de átomos no universo.
**Fazendo uma analogia ao Problema da Mochila 0/1 (0/1 Knapsack Problem)**
A Mochila: É a Super-Equipe (ou a semana do mutirão).
Capacidade da Mochila: As 200 horas disponíveis.
Itens: São os pacientes/cirurgias.
Peso de cada Item: A duração (horas) de cada cirurgia.
Valor de cada Item: A pontuação de prioridade de cada paciente.
Restrição 0/1: Para cada paciente (item), você só pode tomar uma
decisão: ou ele faz a cirurgia (1) ou não faz (0). Você não pode "fazer
metade da cirurgia".
3. A Solução: Técnica Branch and Bound (B&B)
Como não podemos testar todas as $2^{100}$ combinações, usamos uma
técnica de "busca inteligente" chamada Branch and Bound (B&B). Ela
garante a solução ótima sem usar a força bruta.

**O B&B funciona em três passos:**
1. Branch (Ramificar):
O algoritmo constrói uma "árvore de decisões". Para cada paciente (item),
ele cria dois "galhos":
Galho 1: A cirurgia É INCLUÍDA no cronograma.
Galho 2: A cirurgia NÃO É INCLUÍDA.
Isso cria uma árvore de busca que, se fosse explorada inteiramente, seria
a força bruta.
2. Bound (Limitar):
Aqui está a "mágica". Em cada nó da árvore (cada decisão), o algoritmo
calcula um Limite Superior (Bound). Esse limite é uma estimativa
otimista de qual seria a pontuação máxima de prioridade se ele
continuasse por aquele caminho.
Como calcular o limite? Uma técnica comum é resolver o "Problema da
Mochila Fracionário" (onde você pode pegar "metade" de uma cirurgia).
Para isso, ele ordena os pacientes restantes pela melhor relação prioridade
/ duração e vai "enchendo" a mochila até o limite, mesmo que precise
pegar uma fração do último paciente. Esse valor (ex: 7.200 pontos) é um
"teto" otimista.
3. Prune (Podar):
O B&B mantém um registro da "melhor solução completa encontrada até
agora" (ex: um cronograma que soma 5.500 pontos de prioridade).
O algoritmo está explorando um novo galho (ex: já decidiu incluir os
Pacientes A, B e não incluir o C).
Ele calcula o Limite Superior (Bound) para o resto desse caminho e
descobre que a estimativa otimista é de, no máximo, 5.400 pontos.
A PODA OCORRE AQUI: Como a melhor estimativa (5.400) já é pior
que a solução que ele já tem no bolso (5.500), o algoritmo "poda" (corta)
esse galho inteiro. Ele para de explorar as milhares de combinações
dentro desse caminho, pois sabe que nenhuma delas levará à solução
ótima.

---

## 🎥 Demonstração em Vídeo
Explicação detalhada sobre a problemática e solução com B&B:  
👉 [Assista no YouTube](https://www.youtube.com/watch?v=zcxZomatkRc)

---

## ⚙️ Instruções de Execução
1. Instale o **Java** (preferencialmente a versão mais recente).  
2. Faça o **download da pasta do projeto** ou clone o repositório:  
   ```bash
   git clone https://github.com/ceciliaalmeida/FilaCirurgica.git
3. Compile e execute o projeto dentro da pasta src.
   
demonstracao sobre usabilidade e interatividade com usuario

🚀 Saída Esperada

Ao executar o projeto, o B&B encontra a solução ótima e imprime as cirurgias escolhidas para que alcançem as 200h programadas de acordo com o seus respectivos pesos:
EXEMPLO:

Cronograma Ótimo:
- BURSITE AGUDA | 34,0 h | prioridade 7
- RECONSTRUÇÃO PATELAR | 76,0 h | prioridade 9
- TRATO DE BRAÇO | 56,0 h | prioridade 5

Horas totais: 166,0 / 200,0
Prioridade total: 21

Process finished with exit code 0
