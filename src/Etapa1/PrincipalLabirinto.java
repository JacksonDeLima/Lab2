package Etapa1;

public class PrincipalLabirinto {
    private static final String CAMINHO_PADRAO = "src/Etapa1/labirinto.txt";

    public static void main(String[] args) {
        Labirinto labirinto = new Labirinto();
        String caminhoLabirinto = args.length > 0 ? args[0] : CAMINHO_PADRAO;
        labirinto.criaLabirinto(caminhoLabirinto);

        System.out.println("Labirinto original:");
        labirinto.imprimeLabirinto();

        boolean encontrouSaida = labirinto.percorreLabirinto();
        if (encontrouSaida) {
            System.out.println("Solu\u00E7\u00E3o encontrada");
        } else {
            System.out.println("Nao foi possivel encontrar a saida.");
        }

        System.out.println("Labirinto resolvido:");
        labirinto.imprimeLabirinto();
    }
}
