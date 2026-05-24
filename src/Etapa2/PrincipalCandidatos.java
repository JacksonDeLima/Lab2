package Etapa2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class PrincipalCandidatos {
    private static final Random RANDOM = new Random(42);

    public static void main(String[] args) {
        try {
            List<String> nomes = carregarLinhasApoio("src/Etapa2/nomes.txt");
            List<String> partidos = carregarLinhasApoio("src/Etapa2/partidos.txt");

            Candidato[] candidatos = criarCandidatos(nomes, partidos);

            System.out.println("===========================================================================");
            System.out.println("RELATORIO DE VOTACAO");
            System.out.println("===========================================================================");

            Candidato[] porPartido = copiarArray(candidatos);
            OrdenarCandidatos.ordenaCandidatosPorPartido(porPartido);
            System.out.println("Candidatos ordenados por partido:");
            imprimirCandidatos(porPartido);

            Candidato[] porVotos = copiarArray(candidatos);
            OrdenarCandidatos.ordenaCandidatosPorVotos(porVotos);
            System.out.println("Candidatos ordenados por votos:");
            imprimirCandidatos(porVotos);

            Candidato[] porNome = copiarArray(candidatos);
            OrdenarCandidatos.ordenaCandidatosPorNome(porNome);
            System.out.println("Candidatos ordenados por nome:");
            imprimirCandidatos(porNome);

            Candidato[] rankingEstavel = copiarArray(candidatos);
            OrdenarCandidatos.ordenaCandidatosPorNome(rankingEstavel);
            OrdenarCandidatos.ordenaCandidatosPorVotos(rankingEstavel);
            OrdenarCandidatos.ordenaCandidatosPorPartido(rankingEstavel);
            System.out.println("Candidatos ordenados com estabilidade (partido, votos e nome):");
            imprimirCandidatos(rankingEstavel);

            if (porNome.length > 0) {
                System.out.println("Primeiro candidato: " + porNome[0]);
                System.out.println("Ultimo candidato: " + porNome[porNome.length - 1]);
            }

            String nomeBusca = args.length > 0 ? args[0] : porNome[Math.max(0, porNome.length / 2)].getNome();
            int posicao = OrdenarCandidatos.pesquisaBinariaCandidatos(porNome, nomeBusca);

            if (posicao >= 0) {
                System.out.println("[OK] Candidato encontrado na posicao " + posicao + ": " + porNome[posicao]);
            } else {
                System.out.println("[NOK] Nenhum candidato encontrado com o nome: " + nomeBusca);
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar arquivos de apoio: " + e.getMessage());
        }
    }

    private static List<String> carregarLinhasApoio(String filename) throws IOException {
        Path caminho = Path.of(filename);
        if (Files.exists(caminho)) {
            return Files.readAllLines(caminho);
        }

        String recurso = filename.replace('\\', '/');
        List<String> linhas = carregarLinhasRecurso(recurso);
        if (linhas != null) {
            return linhas;
        }

        if (recurso.startsWith("src/")) {
            linhas = carregarLinhasRecurso(recurso.substring(4));
            if (linhas != null) {
                return linhas;
            }
        }

        throw new IOException("Arquivo nao encontrado: " + filename);
    }

    private static List<String> carregarLinhasRecurso(String recurso) throws IOException {
        InputStream stream = PrincipalCandidatos.class.getClassLoader().getResourceAsStream(recurso);
        if (stream == null) {
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().collect(Collectors.toList());
        }
    }

    private static Candidato[] criarCandidatos(List<String> nomes, List<String> partidos) {
        int quantidade = RANDOM.nextInt(100) + 1;
        Candidato[] candidatos = new Candidato[quantidade];

        for (int i = 0; i < quantidade; i++) {
            String nome = nomes.get(RANDOM.nextInt(nomes.size()));
            String partido = partidos.get(RANDOM.nextInt(partidos.size()));
            int votos = RANDOM.nextInt(1000) + 1;
            candidatos[i] = new Candidato(nome, partido, votos);
        }

        return candidatos;
    }

    private static Candidato[] copiarArray(Candidato[] candidatos) {
        Candidato[] copia = new Candidato[candidatos.length];
        for (int i = 0; i < candidatos.length; i++) {
            copia[i] = candidatos[i];
        }
        return copia;
    }

    private static void imprimirCandidatos(Candidato[] candidatos) {
        System.out.printf("%-15s %-8s %s%n", "Nome", "Partido", "Votos");
        for (Candidato candidato : candidatos) {
            System.out.println(candidato);
        }
        System.out.println("---------------------------------------------------------------------------");
    }
}
