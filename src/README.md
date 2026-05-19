# Relatório – Árvore Binária em Java

## Introdução

Este projeto consiste na implementação de uma Árvore Binária de Busca (BST) em Java, contendo operações de inserção, busca, remoção e percursos da árvore.

---

## Implementação Recursiva

Os métodos abaixo foram implementados de forma recursiva:

* `inserirRecursivo()`
* `preOrdem()`
* `emOrdem()`
* `posOrdem()`
* `removerRecursivo()`

A recursão foi escolhida porque árvores binárias possuem uma estrutura naturalmente recursiva, onde cada nó possui subárvores esquerda e direita. Isso torna o código mais organizado, simples e próximo da lógica teórica da estrutura.

A remoção também foi feita recursivamente para facilitar o tratamento dos casos de:

* nó folha
* nó com um filho
* nó com dois filhos

---

## Implementação Iterativa

O método `buscar()` foi implementado de forma iterativa utilizando `while`.

A abordagem iterativa foi escolhida por ser mais simples e eficiente para apenas localizar um elemento na árvore, evitando chamadas recursivas desnecessárias.

---

## Conclusão

Foram utilizadas abordagens recursivas e iterativas de acordo com a necessidade de cada operação. A recursão trouxe melhor organização nas operações estruturais da árvore, enquanto a iteração deixou a busca mais simples e eficiente.
