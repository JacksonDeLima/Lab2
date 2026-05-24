package Etapa2;

public class OrdenarCandidatos {
    public static void ordenaCandidatosPorNome(Candidato[] candidatos) {
        for (int i = 1; i < candidatos.length; i++) {
            Candidato atual = candidatos[i];
            int j = i - 1;

            while (j >= 0 && compararPorNome(candidatos[j], atual) > 0) {
                candidatos[j + 1] = candidatos[j];
                j--;
            }
            candidatos[j + 1] = atual;
        }
    }

    public static void ordenaCandidatosPorVotos(Candidato[] candidatos) {
        for (int i = 1; i < candidatos.length; i++) {
            Candidato atual = candidatos[i];
            int j = i - 1;

            while (j >= 0 && compararPorVotos(candidatos[j], atual) > 0) {
                candidatos[j + 1] = candidatos[j];
                j--;
            }
            candidatos[j + 1] = atual;
        }
    }

    public static void ordenaCandidatosPorPartido(Candidato[] candidatos) {
        for (int i = 1; i < candidatos.length; i++) {
            Candidato atual = candidatos[i];
            int j = i - 1;

            while (j >= 0 && compararPorPartido(candidatos[j], atual) > 0) {
                candidatos[j + 1] = candidatos[j];
                j--;
            }
            candidatos[j + 1] = atual;
        }
    }

    public static int pesquisaBinariaCandidatos(Candidato[] candidatos, String nome) {
        int inicio = 0;
        int fim = candidatos.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            int comparacao = candidatos[meio].getNome().compareToIgnoreCase(nome);

            if (comparacao == 0) {
                while (meio > 0 && candidatos[meio - 1].getNome().equalsIgnoreCase(nome)) {
                    meio--;
                }
                return meio;
            }

            if (comparacao < 0) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        return -1;
    }

    private static int compararPorNome(Candidato primeiro, Candidato segundo) {
        return primeiro.getNome().compareToIgnoreCase(segundo.getNome());
    }

    private static int compararPorVotos(Candidato primeiro, Candidato segundo) {
        return Integer.compare(segundo.getIntencoesVotos(), primeiro.getIntencoesVotos());
    }

    private static int compararPorPartido(Candidato primeiro, Candidato segundo) {
        return primeiro.getPartido().compareToIgnoreCase(segundo.getPartido());
    }
}
