import java.util.Scanner;

// O programa deverá obrigatoriamente utilizar subprogramas para:
// •	gerar os valores estimados das relíquias;
// •	gerar os lances do computador;
// •	inicializar a rodada de leilão;
// •	realizar uma disputa;
// •	atualizar os créditos disponíveis;
// •	verificar se a rodada terminou;
// •	outros a critério do programador.





public class TRABALHO {

private static Scanner tec = new Scanner(System.in);

private static int creditos = 500;
private static int disputas = 5;
private static int creditosderrota = 50;

private void gerarValoresEstimados(int[] reliquias, boolean[] situacaoReliquia) {
        for (int i = 0; i < reliquias.length; i++) {
            reliquias[i] = (int) (Math.random() * 121) + 80;
            situacaoReliquia[i] = false;
        }
    }

private void gerarLancesComputador(int[] lanceComputador) {
        for (int i = 0; i < lanceComputador.length; i++) {
            lanceComputador[i] = (int) (Math.random() * 131) + 20;
        }
    }


private void iniciarleicao (int[] reliquias, int[] lanceComputador, boolean[] situacaoReliquia) {
    
    int rodadas = 0;

    gerarValoresEstimados(reliquias, situacaoReliquia);
    gerarLancesComputador(lanceComputador);
    System.out.println("creditos: " + creditos);

    System.out.println("Escolhe a reliquia de 0 a 9");
    int escolha = tec.nextInt();

    disputa(escolha);



}

public static void main(String[] args) {
    TRABALHO exetraba = new TRABALHO();
    int opcao = 0;

    int reliquias[] = new int[10];
    int lanceComputador[] = new int[10];
    boolean situacaoReliquia[] = new boolean[10];


    int reliquiasMinhas = 0;
    int reliquiasMaq = 0;




    
    do {
        System.out.println("\n"); 
        System.out.println("Menu Principal:");
        System.out.println("------------------");
        System.out.println("1- Iniciar leilão");
        System.out.println("2- Encerrar jogo");
        System.out.println("------------------");
        opcao = tec.nextInt();

        switch (opcao) {
            case 1 :
                exetraba.iniciarleilao(reliquias, lanceComputador, situacaoReliquia);
                break;

            case 2 : 
                exetraba.exibirResumoFinal();

            break;
        }
            
    } while (opcao != 2);
}
}
