import java.io.IOException;
import java.util.Scanner;
/**
 * Classe que vai inicializar o programa
 */
public class MobilidadeUC{
    /**
     * Instancia da classe GereAlugueres
     */
    private static GereAlugueres gestorAlugueres = null;

    /**
     * Metodo responsavel por executar as funcionalidades da aplicacao
     */
    private static void executarMenu() {
        boolean terminar = false;
        Scanner sc = new Scanner(System.in);
        try {
            gestorAlugueres = new GereAlugueres();
        } catch (IOException e) {
            System.err.println("*************************************************");
            System.err.println("ERRO: "+ e.getMessage());
            System.err.println("O programa vai ser encerrado.");
            System.err.println("*************************************************");
            System.exit(1);
        }

        do {
            System.out.println("***************** MobilidadeUC ******************");
            System.out.print("*                                               *\n" +
                    "*  Escolha uma das seguintes opçoes:            *\n" +
                    "*  1. Criar Aluguer                             *\n" +
                    "*  2. Listar Alugueres                          *\n" +
                    "*  3. Terminar                                  *\n" +
                    "*                                               *\n" +
                    "*************************************************\n" +
                    "   Insira a opção: ");

            int opcaoSelecionada = sc.nextInt();
            System.out.println("*************************************************\n");


            switch (opcaoSelecionada) {
                case 1:
                    gestorAlugueres.criarAluguer();
                    break;
                case 2:
                    gestorAlugueres.listarAlugueres();
                    break;
                case 3:
                    gestorAlugueres.salvarDados();
                    terminar= true;
                    break;
                default:
                    System.out.println("\nOpção inválida. Por favor, insira uma das opções 1, 2 ou 3.");
                    sc.next();
                    break;
            }

        } while(!terminar);
        sc.close();
    }
    /**
     * Metodo main que inicializa a funcao executarMenu
     * @param args Array de strings, contem os argumentos da linha de comando
     */
    public static void main(String [] args){
        executarMenu();
    }


}