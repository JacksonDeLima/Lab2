package Etapa1;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ValidadorEtapa1EstudanteMRK {
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_ORANGE = "\u001B[38;5;208m";

    private static int totalTestes = 0;
    private static int acertos = 0;

    public static void main(String[] args) {
        imprimeLinha("+---------------------------------------------------------------------------+");
        imprimeLinha("|                Validador Etapa 1 Estudante                                |");
        imprimeLinha("+---------------------------------------------------------------------------+");

        validaClasse("Labirinto");
        Object instanciaLabirinto = criaInstanciaClasse("Labirinto");
        boolean labirintoCriado = validaExecucaoMetodoComParametro(instanciaLabirinto, "criaLabirinto",
                "src/Etapa1/labirinto.txt");

        if (labirintoCriado) {
            System.out.println(ANSI_ORANGE + "[OK] Labirinto criado com sucesso. Tentando percorrer..." + ANSI_RESET);
            contabiliza(true);
            validaExecucaoMetodo(instanciaLabirinto, "percorreLabirinto");
        } else {
            System.out.println(ANSI_RED + "[NOK] Nao foi possivel criar o labirinto." + ANSI_RESET);
            contabiliza(false);
        }

        validaMetodo("Labirinto", "imprimeLabirinto");
        validaAtributo("Labirinto", "PAREDE");
        validaAtributo("Labirinto", "CAMINHO_ABERTO");
        validaAtributo("Labirinto", "SAIDA");
        validaAtributo("Labirinto", "CAMINHO_SOLUCAO");
        validaClasse("PrincipalLabirinto");
        validaExecucaoClassePrincipal("PrincipalLabirinto", "Solução encontrada");
        validaMetodoPrivado("Labirinto", "resolverLabirinto", int.class, int.class);
        validaTryCatch("Labirinto", "criaLabirinto");

        imprimeLinha("+---------------------------------------------------------------------------+");
        double notaFinal = totalTestes > 0 ? 1.5 * ((double) acertos / totalTestes) : 0.0;
        System.out.printf(ANSI_ORANGE + "| Nota final: %.2f/1.50 (%d acertos em %d testes)                           |%n",
                notaFinal, acertos, totalTestes);
        imprimeLinha("+---------------------------------------------------------------------------+");
    }

    private static Object criaInstanciaClasse(String nomeClasse) {
        try {
            Class<?> classe = Class.forName("Etapa1." + nomeClasse);
            return classe.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Erro ao criar instancia de " + nomeClasse + ": " + e.getMessage()
                    + ANSI_RESET);
            return null;
        }
    }

    private static void contabiliza(boolean sucesso) {
        totalTestes++;
        if (sucesso) {
            acertos++;
        }
    }

    private static void validaClasse(String nomeClasse) {
        try {
            Class.forName("Etapa1." + nomeClasse);
            System.out.println(ANSI_GREEN + "[OK] Classe " + nomeClasse + " encontrada." + ANSI_RESET);
            contabiliza(true);
        } catch (ClassNotFoundException e) {
            System.out.println(ANSI_RED + "[NOK] Classe " + nomeClasse + " nao encontrada." + ANSI_RESET);
            contabiliza(false);
        }
    }

    private static void validaMetodo(String nomeClasse, String nomeMetodo, Class<?>... parametros) {
        try {
            Class<?> classe = Class.forName("Etapa1." + nomeClasse);
            classe.getDeclaredMethod(nomeMetodo, parametros);
            System.out.println(ANSI_GREEN + "[OK] Metodo " + nomeMetodo + " encontrado." + ANSI_RESET);
            contabiliza(true);
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Metodo " + nomeMetodo + " nao encontrado." + ANSI_RESET);
            contabiliza(false);
        }
    }

    private static void validaMetodoPrivado(String nomeClasse, String nomeMetodo, Class<?>... parametros) {
        try {
            Class<?> classe = Class.forName("Etapa1." + nomeClasse);
            Method metodo = classe.getDeclaredMethod(nomeMetodo, parametros);
            if (java.lang.reflect.Modifier.isPrivate(metodo.getModifiers())) {
                System.out.println(ANSI_GREEN + "[OK] Metodo privado " + nomeMetodo + " encontrado." + ANSI_RESET);
                contabiliza(true);
            } else {
                System.out.println(ANSI_RED + "[NOK] Metodo " + nomeMetodo + " deveria ser privado." + ANSI_RESET);
                contabiliza(false);
            }
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Metodo privado " + nomeMetodo + " nao encontrado." + ANSI_RESET);
            contabiliza(false);
        }
    }

    private static void validaAtributo(String nomeClasse, String nomeAtributo) {
        try {
            Class<?> classe = Class.forName("Etapa1." + nomeClasse);
            Field campo = classe.getDeclaredField(nomeAtributo);
            if (campo != null) {
                System.out.println(ANSI_GREEN + "[OK] Atributo " + nomeAtributo + " encontrado." + ANSI_RESET);
                contabiliza(true);
            }
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Atributo " + nomeAtributo + " nao encontrado." + ANSI_RESET);
            contabiliza(false);
        }
    }

    private static boolean validaExecucaoMetodoComParametro(Object instancia, String nomeMetodo, String parametro) {
        if (instancia == null) {
            contabiliza(false);
            return false;
        }

        try {
            Method metodo = instancia.getClass().getDeclaredMethod(nomeMetodo, String.class);
            metodo.invoke(instancia, parametro);
            System.out.println(ANSI_GREEN + "[OK] Metodo " + nomeMetodo + " executado com sucesso." + ANSI_RESET);
            contabiliza(true);
            return true;
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Erro ao executar " + nomeMetodo + ": " + e.getMessage() + ANSI_RESET);
            contabiliza(false);
            return false;
        }
    }

    private static void validaExecucaoMetodo(Object instancia, String nomeMetodo) {
        if (instancia == null) {
            contabiliza(false);
            return;
        }

        try {
            Method metodo = instancia.getClass().getDeclaredMethod(nomeMetodo);
            Object resultado = metodo.invoke(instancia);
            boolean sucesso = resultado instanceof Boolean && (Boolean) resultado;
            System.out.println((sucesso ? ANSI_GREEN : ANSI_RED)
                    + (sucesso ? "[OK] " : "[NOK] ") + "Metodo " + nomeMetodo
                    + (sucesso ? " executado com sucesso." : " nao encontrou a saida.") + ANSI_RESET);
            contabiliza(sucesso);
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Erro ao executar " + nomeMetodo + ": " + e.getMessage() + ANSI_RESET);
            contabiliza(false);
        }
    }

    private static void validaExecucaoClassePrincipal(String nomeClasse, String textoEsperado) {
        try {
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.io.PrintStream ps = new java.io.PrintStream(baos);
            java.io.PrintStream original = System.out;
            System.setOut(ps);

            Class<?> classe = Class.forName("Etapa1." + nomeClasse);
            Method metodoMain = classe.getMethod("main", String[].class);
            metodoMain.invoke(null, (Object) new String[] {});

            System.out.flush();
            System.setOut(original);

            String saida = baos.toString();
            boolean sucesso = saida.contains(textoEsperado);
            System.out.println((sucesso ? ANSI_GREEN : ANSI_RED)
                    + (sucesso ? "[OK] " : "[NOK] ") + "Classe " + nomeClasse
                    + (sucesso ? " executada com sucesso." : " nao exibiu a mensagem esperada.") + ANSI_RESET);
            contabiliza(sucesso);
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Erro ao executar classe principal: " + e.getMessage() + ANSI_RESET);
            contabiliza(false);
        }
    }

    private static void validaTryCatch(String nomeClasse, String nomeMetodo) {
        try {
            Class<?> classe = Class.forName("Etapa1." + nomeClasse);
            Object instancia = classe.getDeclaredConstructor().newInstance();
            Method metodo = classe.getDeclaredMethod(nomeMetodo, String.class);

            try {
                metodo.invoke(instancia, "arquivo_inexistente.txt");
                System.out.println(ANSI_RED + "[NOK] O metodo deveria ter tratado a excecao." + ANSI_RESET);
                contabiliza(false);
            } catch (Exception e) {
                boolean sucesso = e.getCause() instanceof IllegalArgumentException;
                System.out.println((sucesso ? ANSI_GREEN : ANSI_RED)
                        + (sucesso ? "[OK] " : "[NOK] ")
                        + "Tratamento de excecao em " + nomeMetodo
                        + (sucesso ? " validado." : " nao corresponde ao esperado.") + ANSI_RESET);
                contabiliza(sucesso);
            }
        } catch (Exception e) {
            System.out.println(ANSI_RED + "[NOK] Falha ao validar try-catch: " + e.getMessage() + ANSI_RESET);
            contabiliza(false);
        }
    }

    private static void imprimeLinha(String linha) {
        System.out.println(ANSI_ORANGE + linha + ANSI_RESET);
    }
}
