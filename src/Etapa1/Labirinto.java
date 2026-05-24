package Etapa1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class Labirinto {
    public static final char PAREDE = 'X';
    public static final char CAMINHO_ABERTO = ' ';
    public static final char SAIDA = 'D';
    public static final char CAMINHO_SOLUCAO = '#';

    private static final char VISITADO = '.';

    private char[][] labirinto;

    public void criaLabirinto(String filename) {
        try {
            List<String> linhas = carregaLinhas(filename);
            if (linhas.isEmpty()) {
                throw new IllegalArgumentException("O arquivo do labirinto esta vazio.");
            }

            int colunas = 0;
            for (String linha : linhas) {
                if (linha.length() > colunas) {
                    colunas = linha.length();
                }
            }

            labirinto = new char[linhas.size()][colunas];
            for (int i = 0; i < linhas.size(); i++) {
                String linha = linhas.get(i);
                for (int j = 0; j < colunas; j++) {
                    labirinto[i][j] = j < linha.length() ? linha.charAt(j) : CAMINHO_ABERTO;
                }
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Nao foi possivel ler o arquivo do labirinto.", e);
        }
    }

    private List<String> carregaLinhas(String filename) throws IOException {
        Path caminho = Path.of(filename);
        if (Files.exists(caminho)) {
            return Files.readAllLines(caminho);
        }

        String recurso = filename.replace('\\', '/');
        List<String> linhas = carregaLinhasRecurso(recurso);
        if (linhas != null) {
            return linhas;
        }

        if (recurso.startsWith("src/")) {
            linhas = carregaLinhasRecurso(recurso.substring(4));
            if (linhas != null) {
                return linhas;
            }
        }

        throw new IOException("Arquivo nao encontrado: " + filename);
    }

    private List<String> carregaLinhasRecurso(String recurso) throws IOException {
        InputStream stream = Labirinto.class.getClassLoader().getResourceAsStream(recurso);
        if (stream == null) {
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().collect(Collectors.toList());
        }
    }

    public boolean percorreLabirinto() {
        if (labirinto == null || labirinto.length == 0 || labirinto[0].length == 0) {
            return false;
        }

        int[] entrada = encontraEntrada();
        if (entrada == null) {
            return false;
        }

        return resolverLabirinto(entrada[0], entrada[1]);
    }

    public void imprimeLabirinto() {
        if (labirinto == null) {
            System.out.println("Labirinto ainda nao foi carregado.");
            return;
        }

        for (char[] linha : labirinto) {
            StringBuilder sb = new StringBuilder();
            for (char posicao : linha) {
                sb.append(posicao == VISITADO ? CAMINHO_ABERTO : posicao);
            }
            System.out.println(sb);
        }
    }

    private boolean resolverLabirinto(int linha, int coluna) {
        if (linha < 0 || linha >= labirinto.length || coluna < 0 || coluna >= labirinto[linha].length) {
            return false;
        }

        char atual = labirinto[linha][coluna];
        if (atual == PAREDE || atual == VISITADO || atual == CAMINHO_SOLUCAO) {
            return false;
        }
        if (atual == SAIDA) {
            return true;
        }

        labirinto[linha][coluna] = CAMINHO_SOLUCAO;

        if (resolverLabirinto(linha - 1, coluna)
                || resolverLabirinto(linha, coluna + 1)
                || resolverLabirinto(linha + 1, coluna)
                || resolverLabirinto(linha, coluna - 1)) {
            return true;
        }

        labirinto[linha][coluna] = VISITADO;
        return false;
    }

    private int[] encontraEntrada() {
        int ultimaLinha = labirinto.length - 1;
        int ultimaColuna = labirinto[0].length - 1;
        int[] saidaNaBorda = null;

        for (int linha = 0; linha <= ultimaLinha; linha++) {
            for (int coluna = 0; coluna <= ultimaColuna; coluna++) {
                if (!ehBorda(linha, coluna, ultimaLinha, ultimaColuna)) {
                    continue;
                }

                char posicao = labirinto[linha][coluna];
                if (posicao == CAMINHO_ABERTO) {
                    return new int[] { linha, coluna };
                }
                if (posicao == SAIDA && saidaNaBorda == null) {
                    saidaNaBorda = new int[] { linha, coluna };
                }
            }
        }

        return saidaNaBorda;
    }

    private boolean ehBorda(int linha, int coluna, int ultimaLinha, int ultimaColuna) {
        return linha == 0 || linha == ultimaLinha || coluna == 0 || coluna == ultimaColuna;
    }
}
