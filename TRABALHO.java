import java.util.Scanner;

// Falta fazer: subprograma da disputa, da mudança do crédito de uma rodada pra outra, o início do leilão e a mudança dos dados acumulados ao decorrer das rodadas

// As partes que contém nota com A na frente foram feitas pelo Arthur, as com P foram feitas pelo Piske
// O programa deverá obrigatoriamente utilizar subprogramas para:
// •	gerar os valores estimados das relíquias(FEITO);
// •	gerar os lances do computador(FEITO);
// •	inicializar a rodada de leilão;
// •	realizar uma disputa;
// •	atualizar os créditos disponíveis;
// •	verificar se a rodada terminou;
// •	outros a critério do programador.

public class TRABALHO {

private static Scanner tec = new Scanner(System.in);

// ===================== DEFINIÇÕES (Constantes e Estatísticas) =====================

//A: Abaixo seguem as constantes, esses valores não mudam no decorrer do código, por isso já estão definidos aqui:
static int reliquias = 10;
static int creditosiniciais = 500;
static int limitecreditos = 500;
static int disputas = 5;
static int bonusporderrota = 50;

//A: Aqui estão dados que são acumulados ao decorrer do jogo, e que também farão parte da saída de texto ao fim do jogo:
static int totalleiloes = 0;
static int totalreliquiasadquiridas = 0;
static int totalDisputas = 0;
static int totalVitorias = 0;
static int maiorpatrimonio = 0;
static int leiloesencerradossemcreditos = 0;


// ======================= SUBPROGRAMAS =======================

//P: Subprograma usado pra gerar um valor estimativo pra relíquia da rodada, seguindo a fórmula do enúnciado (int valor = (int)(Math.random() * 121) + 80)
private void gerarValoresEstimados(int[] valores) {
    for (int i = 0; i < reliquias; i++) {
        int valor = (int)(Math.random() * 121) + 80;
        valores[i] = valor;
    }
}

//P: Subprograma usado pra gerar um lance aleatório pelo computador, seguindo a fórmula do enúnciado (int lance = (int)(Math.random() * 131) + 20)
private int gerarLancesComputador(int[] lances) {
    for (int i = 0; i < reliquias; i++) {
        int lance = (int)(Math.random() * 131) + 20;
        lances[i] = lance;
    }
    return creditosiniciais;
}

//A: Subprograma pra começar um novo leilão, os créditos serão disponibilizados, os valores também serão gerados=e todas as relíquias começam disponíveis
private int inicializacao(int[] valores, int [] lances, boolean[] situacaoReliquia){
        gerarValoresEstimados(valores);
        gerarLancesComputador(lances);

        for (int i = 0; i < reliquias; i++) {
            situacaoReliquia[i] = false;
        }

        return creditosiniciais;
}

//A: Subprograma pra verificar se a relíquia ainda está disponível, além de estipular o valor estimado
static int escolherReliquia(int[] valores, boolean[] situacaoReliquia) {
        int posicao;
        boolean jaDisputada;

        do {
            System.out.print("Informe a posição da relíquia que deseja disputar (0 a 9): ");
            posicao = tec.nextInt();

            jaDisputada = situacaoReliquia[posicao];
            if (jaDisputada == true) {
                System.out.println("Essa relíquia já foi disputada! Escolha outra posição.");
            }

        } while (jaDisputada);

        return posicao;
    }

//P:
private void iniciarleilao (int[] reliquias, int[] lanceComputador, boolean[] situacaoReliquia) {

    inicializacao(reliquias, lanceComputador, situacaoReliquia);
    System.out.println("creditos: " + creditosiniciais);


    do {
        int posicao = escolherReliquia(reliquias, situacaoReliquia);
        disputa(posicao, reliquias, lanceComputador, situacaoReliquia, creditosiniciais);

    } while (disputas > 0 && creditosiniciais > 0);

    if (disputas == 0) {
        System.out.println("O leilão terminou! Você disputou todas as relíquias.");
    } else if (creditosiniciais <= 0) {
        System.out.println("O leilão terminou! Você ficou sem créditos.");
        leiloesencerradossemcreditos++;
    }
    
    

        
    


}

//P:
private void creditosQuandoGanha(int creditos, int lance) {
    creditosiniciais -= lance;
    System.out.println("Créditos restantes: " + creditosiniciais);
}


//P:
private void creditosQuandoPerde(int creditos, int lance) {
    creditosiniciais += bonusporderrota;
    
    if (creditosiniciais > limitecreditos) {
        creditosiniciais = limitecreditos;
    }

    System.out.println("Créditos restantes: " + creditosiniciais);
}




//P:
private void disputa (int posicao, int[] reliquias, int[] lanceComputador, boolean[] situacaoReliquia, int creditosIniciais) {
    
    System.out.println("Você escolheu a relíquia " + posicao);
    System.out.println("Valor estimado: " + reliquias[posicao]);
    System.out.println("Creditos "+ creditosiniciais);

    System.out.println("Qual é o seu lance?");
    int meuLance = tec.nextInt();

    if (meuLance > creditosiniciais || meuLance < 0) {
        System.out.println("Você não tem créditos suficientes para fazer esse lance.");
        iniciarleilao(reliquias, lanceComputador, situacaoReliquia);
        
    }

    if (meuLance <= lanceComputador[posicao]) {
        System.out.println("O computador venceu a disputa com um lance de " + lanceComputador[posicao]);
        creditosQuandoPerde(creditosiniciais, meuLance);
        totalDisputas++;
        situacaoReliquia[posicao] = true;
        iniciarleilao(reliquias, lanceComputador, situacaoReliquia);

    } else if (meuLance > lanceComputador[posicao]) {
        System.out.println("Você venceu a disputa com um lance de " + meuLance);
        System.out.println("O computador fez um lance de " + lanceComputador[posicao]);

        creditosQuandoGanha(creditosiniciais, meuLance);

        totalVitorias++;
        totalreliquiasadquiridas++;
        situacaoReliquia[posicao] = true;

        iniciarleilao(reliquias, lanceComputador, situacaoReliquia);
    } 



    // Aqui você pode adicionar a lógica para comparar os lances e determinar o vencedor da disputa
    
}

// ESBOÇO DA TELA DE SAÍDA DO LEILÃO

static void exibirResumoFinal() {
        double percentualVitorias = 0;

        if (totalDisputas > 0) {
            percentualVitorias = (double) totalVitorias / totalDisputas * 100;
            percentualVitorias = Math.round(percentualVitorias * 100) / 100.0; // 2 casas decimais
        }

        System.out.println();
        System.out.println("===== RESUMO DO JOGO =====");
        System.out.println("Leilões realizados: " + totalleiloes);
        System.out.println("Relíquias adquiridas pelo participante: " + totalreliquiasadquiridas);
        System.out.println("Percentual de disputas vencidas: " + percentualVitorias + "%");
        System.out.println("Maior patrimônio em um leilão: " + maiorpatrimonio);
        System.out.println("Leilões encerrados antes das " + totalDisputas
                + " disputas por falta de créditos: " + leiloesencerradossemcreditos);
        System.out.println("Jogo encerrado. Obrigado por participar!");
    }

public static void main(String[] args) {
    TRABALHO exetraba = new TRABALHO();
    int opcao = 0;

    int reliquias[] = new int[10];
    int lanceComputador[] = new int[10];
    boolean situacaoReliquia[] = new boolean[10];


    int reliquiasMinhas = 0;
    int reliquiasMaq = 0;




 //A|P: Tela de início do jogo, aqui você escolhe se quer começar a jogar ou não   
    do {
        System.out.println("\n"); 
        System.out.println("BEM VINDO AO JOGO DO LEILÃO");
        System.out.println("------------------");
        System.out.println("1- Iniciar leilão");
        System.out.println("2- Encerrar jogo");
        System.out.println("Escolha sua opção:");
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
