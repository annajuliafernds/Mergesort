# Seminário — MergeSort

## Identificação
- **Grupo:** Anna Julia, Marcos Alexandre e Victor Olympio
- **Tema:** MergeSort (método de ordenação por divisão e conquista)
- **Linguagem da solução:** Java

## Sobre o projeto
Este repositório apresenta os conceitos do MergeSort e uma aplicação prática em um problema de classificação de equipes de uma maratona de programação.

O MergeSort divide o vetor em partes menores, ordena recursivamente cada parte e depois intercala os subvetores em ordem. Sua complexidade de tempo é `O(n log n)` nos melhores, médios e piores casos. Na implementação apresentada, o espaço auxiliar é `O(n)`.

## Situação-problema: Ranking da Maratona
Uma competição recebeu `N` equipes. Cada equipe possui um nome (sem espaços) e uma pontuação inteira. O programa deve produzir o ranking seguindo estas regras:

1. Maior pontuação aparece primeiro.
2. Se duas equipes tiverem a mesma pontuação, seus nomes são ordenados alfabeticamente, sem diferenciar maiúsculas de minúsculas.

A solução utiliza MergeSort para ordenar os objetos `Equipe`, aplicando os dois critérios durante a intercalação.

## Estrutura
```text
Projeto_MergeSort/
├── README.md
├── src/
│   └── Main.java
└── docs/
    └── fala_apresentacao.md
```

## Como compilar e executar
É necessário ter o JDK instalado e o comando `javac` disponível no terminal.

Na pasta raiz do projeto:

```bash
javac -encoding UTF-8 -d out src/Main.java
java -cp out Main
```

## Formato da entrada
A primeira linha contém o número `N` de equipes. Em seguida, cada linha contém o nome da equipe e sua pontuação, separados por espaço.

## Exemplo

### Entrada
```text
5
Lobos 85
ByteGirls 92
CodeX 85
Alpha 100
DevTeam 92
```

### Saída
```text
1. Alpha — 100
2. ByteGirls — 92
3. DevTeam — 92
4. CodeX — 85
5. Lobos — 85
```

## Como a solução funciona
1. `mergeSort` encontra o meio do intervalo e chama a si mesma para ordenar as duas metades.
2. Quando o intervalo contém zero ou um elemento, a recursão termina.
3. `intercalar` compara as equipes que estão no início de cada metade e coloca primeiro a que deve aparecer antes no ranking.
4. Os elementos restantes são copiados para o vetor auxiliar e, ao final, o trecho ordenado retorna ao vetor original.

## Complexidade
- **Tempo:** `O(n log n)` em todos os casos.
- **Espaço auxiliar:** `O(n)` para o vetor temporário usado na intercalação.

## Artefatos do seminário
- **Apresentação:** `Seminario_MergeSort_Apresentacao.pptx` (entregue separadamente).
- **Código executável:** `src/Main.java`.
- **Roteiro de fala:** `docs/fala_apresentacao.md`.
