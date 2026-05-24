package Etapa4;

import java.lang.reflect.Field;

public class ValidadorEtapa4MRK {
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_ORANGE = "\u001B[38;5;208m";

    private static int totalTestes = 0;
    private static int acertos = 0;

    public static void main(String[] args) {
        imprimeLinha("+----------------------------------------------------------+");
        imprimeLinha("|                Etapa 4 | Validador com Nota              |");
        imprimeLinha("+----------------------------------------------------------+");

        validaClasse("Node");
        validaAtributo("Node", "element");
        validaAtributo("Node", "next");

        validaClasse("Stack");
        validaClasse("Queue");

        validaClasse("LinkedStack");
        validaMetodo("LinkedStack", "push", Object.class);
        validaMetodo("LinkedStack", "pop");
        validaMetodo("LinkedStack", "top");
        validaMetodo("LinkedStack", "isEmpty");
        validaMetodo("LinkedStack", "isFull");
        validaMetodo("LinkedStack", "numElements");

        validaClasse("LinkedQueue");
        validaMetodo("LinkedQueue", "enqueue", Object.class);
        validaMetodo("LinkedQueue", "dequeue");
        validaMetodo("LinkedQueue", "first");
        validaMetodo("LinkedQueue", "front");
        validaMetodo("LinkedQueue", "back");
        validaMetodo("LinkedQueue", "isEmpty");
        validaMetodo("LinkedQueue", "isFull");
        validaMetodo("LinkedQueue", "numElements");

        validaClasse("PrincipalEtapa4");

        imprimeLinha("+----------------------------------------------------------+");
        double nota = totalTestes > 0 ? 1.5 * ((double) acertos / totalTestes) : 0.0;
        System.out.printf(ANSI_ORANGE + "| %-56s |%n",
                String.format("Nota final: %.2f/1.50 (%d acertos em %d testes)", nota, acertos, totalTestes));
        imprimeLinha("+----------------------------------------------------------+");
    }

    private static void contabiliza(boolean sucesso) {
        totalTestes++;
        if (sucesso) {
            acertos++;
        }
    }

    private static void validaClasse(String nomeClasse) {
        try {
            Class.forName("Etapa4." + nomeClasse);
            System.out.println(formatar("[OK] Classe " + nomeClasse + " encontrada.", true));
            contabiliza(true);
        } catch (ClassNotFoundException e) {
            System.out.println(formatar("[NOK] Classe " + nomeClasse + " nao encontrada.", false));
            contabiliza(false);
        }
    }

    private static void validaMetodo(String nomeClasse, String nomeMetodo, Class<?>... parametros) {
        try {
            Class<?> classe = Class.forName("Etapa4." + nomeClasse);
            classe.getDeclaredMethod(nomeMetodo, parametros);
            System.out.println(formatar("[OK] Metodo " + nomeMetodo + " encontrado em " + nomeClasse + ".", true));
            contabiliza(true);
        } catch (Exception e) {
            System.out.println(formatar("[NOK] Metodo " + nomeMetodo + " nao encontrado em " + nomeClasse + ".",
                    false));
            contabiliza(false);
        }
    }

    private static void validaAtributo(String nomeClasse, String nomeAtributo) {
        try {
            Class<?> classe = Class.forName("Etapa4." + nomeClasse);
            Field campo = classe.getDeclaredField(nomeAtributo);
            if (campo != null) {
                System.out.println(
                        formatar("[OK] Atributo " + nomeAtributo + " encontrado em " + nomeClasse + ".", true));
                contabiliza(true);
            }
        } catch (Exception e) {
            System.out.println(
                    formatar("[NOK] Atributo " + nomeAtributo + " nao encontrado em " + nomeClasse + ".", false));
            contabiliza(false);
        }
    }

    private static String formatar(String mensagem, boolean ok) {
        return (ok ? ANSI_GREEN : ANSI_RED) + "| " + String.format("%-56s", mensagem) + " |" + ANSI_RESET;
    }

    private static void imprimeLinha(String linha) {
        System.out.println(ANSI_ORANGE + linha + ANSI_RESET);
    }
}
