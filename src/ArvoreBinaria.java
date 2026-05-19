import java.util.Objects;

public class ArvoreBinaria {
    No raiz;

    public ArvoreBinaria() {
        this.raiz = new No(null);
        System.out.println("Árvore Binária criada com sucesso!");
    }

    public void inserir(Integer conteudo) {
        No novoNo = new No(conteudo);

        if(estaVazia()) {
            this.raiz = novoNo;
        } else {
            inserirRecursivo(novoNo, this.raiz);
        }
    }

    public void inserirRecursivo(No novoNo, No atual) {
        if (atual.getConteudo() > novoNo.getConteudo()) {
            if (atual.getEsquerda() == null) {
                atual.setEsquerda(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
                return;
            } else {
                inserirRecursivo(novoNo, atual.getEsquerda());
            }
        } else if (Objects.equals(atual.getConteudo(), novoNo.getConteudo())) {
            System.out.println("Não é possível informar nós repetidos.");
            return;
        } else {
            if (atual.getDireita() == null) {
                atual.setDireita(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
                return;
            } else {
                inserirRecursivo(novoNo, atual.getDireita());
            }
        }
    }

    public boolean estaVazia() {
        return this.raiz.getConteudo() == null;
    }

    private void preOrdem(No no) {
        if(no == null) {
            return;
        }
        System.out.println(no.getConteudo());
        preOrdem(no.getEsquerda());
        preOrdem(no.getDireita());
    }

    private void emOrdem(No no) {
        if(no == null) {
            return;
        }
        emOrdem(no.getEsquerda());
        System.out.println(no.getConteudo());
        emOrdem(no.getDireita());
    }

    private void posOrdem(No no) {
        if(no == null) {
            return;
        }
        posOrdem(no.getEsquerda());
        posOrdem(no.getDireita());
        System.out.println(no.getConteudo());
    }

    public void exibir(String percurso) {
        switch (percurso){
            case("Pre"):
                preOrdem(this.raiz);
                break;
            case("Em"):
                emOrdem(this.raiz);
                break;
            case("Pos"):
                posOrdem(this.raiz);
                break;
        }
    }

    public No buscar(Integer conteudo) {
        if (estaVazia()) {
            return null;
        }

        No atual = raiz;

        while (atual != null) {

            if (Objects.equals(conteudo, atual.getConteudo())) {
                System.out.println("Nó " + atual.getConteudo() + " encontrado.");
                return atual;
            }

            if (conteudo < atual.getConteudo()) {
                atual = atual.getEsquerda();
            } else {
                atual = atual.getDireita();
            }
        }

        System.out.println("Valor não encontrado.");
        return null;
    }

    private boolean noFolha(No no) {
        return no != null &&
                no.getEsquerda() == null &&
                no.getDireita() == null;
    }

    private boolean noComUmFilho(No no) {
        return no != null &&
                (
                        (no.getEsquerda() != null && no.getDireita() == null)
                                ||
                                (no.getEsquerda() == null && no.getDireita() != null)
                );
    }

    private boolean noComDoisFilhos(No no) {
        return no != null &&
                no.getEsquerda() != null &&
                no.getDireita() != null;
    }

    private boolean noPai(No no) {
        return no != null &&
                (no.getEsquerda() != null || no.getDireita() != null);
    }

    public void remover(Integer conteudo) {
        raiz = removerRecursivo(raiz, conteudo);
    }

    private No removerRecursivo(No atual, Integer conteudo) {

        if (atual == null) {
            System.out.println("Valor não encontrado.");
            return null;
        }

        if (conteudo < atual.getConteudo()) {
            atual.setEsquerda(
                    removerRecursivo(atual.getEsquerda(), conteudo)
            );
        }

        else if (conteudo > atual.getConteudo()) {
            atual.setDireita(
                    removerRecursivo(atual.getDireita(), conteudo)
            );
        }

        else {

            if (noFolha(atual)) {
                return null;
            }

            if (atual.getEsquerda() == null) {
                return atual.getDireita();
            }

            if (atual.getDireita() == null) {
                return atual.getEsquerda();
            }

            No menorValor = menorNo(atual.getDireita());

            atual.setConteudo(menorValor.getConteudo());

            atual.setDireita(
                    removerRecursivo(
                            atual.getDireita(),
                            menorValor.getConteudo()
                    )
            );
        }

        return atual;
    }

    private No menorNo(No no) {
        No atual = no;

        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }

        return atual;
    }
}