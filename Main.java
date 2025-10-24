import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();
        int opcao;

        do {
            System.out.println("\n===== MENU LISTA DUPLAMENTE ENCADEADA =====");
            System.out.println("1 - Inserir no final");
            System.out.println("2 - Inserir no início");
            System.out.println("3 - Inserir em posição específica");
            System.out.println("4 - Remover do início");
            System.out.println("5 - Remover do fim");
            System.out.println("6 - Remover por posição");
            System.out.println("7 - Verificar se elemento está na lista");
            System.out.println("8 - Exibir lista");
            System.out.println("9 - Esvaziar lista");
            System.out.println("10 - Exibir tamanho");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor a inserir no final: ");
                    String valFim = sc.nextLine();
                    lista.inserir(valFim);
                    break;

                case 2:
                    System.out.print("Digite o valor a inserir no início: ");
                    String valIni = sc.nextLine();
                    lista.inserirInicio(valIni);
                    break;

                case 3:
                    System.out.print("Digite o valor a inserir: ");
                    String valPos = sc.nextLine();
                    System.out.print("Digite a posição: ");
                    int pos = sc.nextInt();
                    lista.inserirPosicao(valPos, pos);
                    break;

                case 4:
                    lista.removerInicio();
                    System.out.println("Removido do início!");
                    break;

                case 5:
                    lista.removerFim();
                    System.out.println("Removido do fim!");
                    break;

                case 6:
                    System.out.print("Digite a posição a remover: ");
                    int posRem = sc.nextInt();
                    lista.removerPosicao(posRem);
                    System.out.println("Removido da posição " + posRem + "!");
                    break;

                case 7:
                    System.out.print("Digite o valor para verificar: ");
                    String busca = sc.nextLine();
                    System.out.println(lista.contem(busca) ? "Está na lista!" : "Não está na lista.");
                    break;

                case 8:
                    System.out.println("Conteúdo da lista:");
                    lista.exibir();
                    break;

                case 9:
                    lista.esvaziar();
                    System.out.println("Lista esvaziada!");
                    break;

                case 10:
                    System.out.println("Tamanho atual: " + lista.tamanho());
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}

class No {
    String valor;
    No anterior;
    No proximo;

    public No(String valor) {
        this.valor = valor;
        this.anterior = null;
        this.proximo = null;
    }
}

class ListaDuplamenteEncadeada {
    private No inicio;
    private No fim;
    private int tamanho;

    public ListaDuplamenteEncadeada() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void inserir(String valor) {
        No novo = new No(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    public void inserirInicio(String valor) {
        No novo = new No(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
        tamanho++;
    }

    public void inserirPosicao(String valor, int pos) {
        if (pos <= 0) {
            inserirInicio(valor);
            return;
        } else if (pos >= tamanho) {
            inserir(valor);
            return;
        }
        No novo = new No(valor);
        No atual = inicio;
        for (int i = 0; i < pos; i++) {
            atual = atual.proximo;
        }
        novo.anterior = atual.anterior;
        novo.proximo = atual;
        atual.anterior.proximo = novo;
        atual.anterior = novo;
        tamanho++;
    }

    public void removerInicio() {
        if (inicio == null) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
        tamanho--;
    }

    public void removerFim() {
        if (fim == null) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
        tamanho--;
    }

    public void removerPosicao(int pos) {
        if (pos < 0 || pos >= tamanho) return;
        if (pos == 0) {
            removerInicio();
            return;
        } else if (pos == tamanho - 1) {
            removerFim();
            return;
        }
        No atual = inicio;
        for (int i = 0; i < pos; i++) {
            atual = atual.proximo;
        }
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        tamanho--;
    }

    public boolean contem(String valor) {
        No atual = inicio;
        while (atual != null) {
            if (atual.valor.equals(valor)) return true;
            atual = atual.proximo;
        }
        return false;
    }

    public void exibir() {
        if (inicio == null) {
            System.out.println("(lista vazia)");
            return;
        }
        No atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

    public void esvaziar() {
        inicio = fim = null;
        tamanho = 0;
    }

    public int tamanho() {
        return tamanho;
    }
}
