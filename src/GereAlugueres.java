
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


/**
 * Classe que gere as operacoes que impliquem o Aluguer
 */
public class GereAlugueres {
    /**
     * Lista de utilizadores disponiveis
     */
    private List<Utilizador> listaDeUtilizadores;
    /**
     * Lista de veiculos disponiveis
     */
    private List<Veiculo> listaDeVeiculos;
    /**
     * Listas de alugueres existentes
     */
    private List<Aluguer> listaDeAlugueres;
    /**
     * Ficheiro
     */
    private final Ficheiro ficheiro;
    /**
     * Definicao do Servico Adicional capacete
     */
    private final ServicosAdicionais capacete = new ServicosAdicionais("Capacete", 5.00);
    /**
     * Definicao do Servico Adicional luz
     */
    private final ServicosAdicionais luz = new ServicosAdicionais("Luz", 2.50);

    /**
     * Construtor da classe GereAlugueres
     * @throws IOException Execao é propagada para mais tarde ser tratada
     */
    public GereAlugueres() throws IOException{
        this.listaDeUtilizadores = new ArrayList<>();
        this.listaDeVeiculos = new ArrayList<>();
        this.listaDeAlugueres = new ArrayList<>();
        this.ficheiro = new Ficheiro();
        carregarDadosIniciais();
    }

    /**
     * Metodo que carrega os dados iniciais necessarios para o funcionamento da aplicacao
     * @throws IOException Execao é propagada para mais tarde ser tratada
     */
    private void carregarDadosIniciais() throws IOException{
        listaDeUtilizadores = ficheiro.carregarUtilizadores("utilizadores.txt");
        listaDeVeiculos = ficheiro.carregarVeiculos("veiculos.txt");
        listaDeAlugueres = ficheiro.lerFicheiroObjetos("alugueres.obj");
        System.out.println("\nDados iniciais carregados com sucesso.");
        System.out.println("\n");

    }

    /**
     * Metodo que imprime a lista de utilizadores disponiveis para o aluguer
     */
    public void listarUtilizadores(){
        if (listaDeUtilizadores.isEmpty()) {
            System.out.println("Não foi encontrado nenhum utilizador para listar.");
            return;
        }
        System.out.println("Utilizadores disponiveis: ");
        for(Utilizador u: listaDeUtilizadores){
            System.out.println(u.toString());

        }
    }
    /**
     * Metodo que imprime a lista de veiculos disponiveis para o aluguer
     */
    public void listarVeiculos(){
        if (listaDeVeiculos.isEmpty()) {
            System.out.println("Não foi encontrado nenhum veiculo para listar.");
            return;
        }
        System.out.println("Veiculos disponiveis: ");
        for(Veiculo v: listaDeVeiculos){
            System.out.println(v.toString());

        }
    }

    /**
     * Metodo responsavel por criar um novo aluguer, para tal, pede os dados ao utilizador e faz
     * as verificacoes necessarias
     */
    public void criarAluguer(){
        System.out.println("..................Criar Aluguer..................");
        Utilizador utilizadorEncontrado = null;
        Veiculo veiculoEncontrado = null;
        LocalDateTime dataInicio = null;
        LocalDateTime dataFim = null;
        DateTimeFormatter formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        Scanner sc = new Scanner(System.in);

        //Data de Inicio do Aluguer

        do {
            System.out.print("Insira a data e hora de início do aluguer (DD/MM/AAAA HH:MM): ");
            String dataInicioStr = sc.nextLine();
            try {
                dataInicio = LocalDateTime.parse(dataInicioStr, formatoDataHora);
            } catch (DateTimeParseException e) {
                System.out.println("ERRO: Formato de data e hora inválido! Use o formato DD/MM/AAAA HH:MM.");
                dataInicio = null;
            }
        } while (dataInicio == null);

        //Data de Fim do Aluguer
        do {
            System.out.print("Insira a data e hora de fim do aluguer (DD/MM/AAAA HH:MM): ");
            String dataFimStr = sc.nextLine();
            try {
                dataFim = LocalDateTime.parse(dataFimStr, formatoDataHora);

                // Validação: Data de fim deve ser estritamente posterior à de início
                if (dataFim.isBefore(dataInicio) || dataFim.isEqual(dataInicio)) {
                    System.out.println("ERRO: A data de fim deve ser posterior à data de início.");
                    dataFim = null;
                }
            } catch (DateTimeParseException e) {
                System.out.println("ERRO: Formato de data e hora inválido! Use o formato DD/MM/AAAA HH:MM.");
                dataFim = null;
            }
        } while (dataFim == null);

        //Utilizador
        do {
            listarUtilizadores();
            System.out.print("Insira o numero mecanografico do utilizador: ");

            if (sc.hasNextInt()) {
                int numMecanograficoInserido = sc.nextInt();
                sc.nextLine();
                utilizadorEncontrado = procuraUtilizador(numMecanograficoInserido);

                if (utilizadorEncontrado == null) {
                    System.out.println("ERRO: Utilizador não encontrado. Insira um dos números mecanograficos presente na lista de utilizadores.");
                }
            } else {
                System.out.println("ERRO: Entrada inválida. Insira um dos números mecanograficos presente na lista de utilizadores.");
                sc.next();
            }
        } while (utilizadorEncontrado == null);

        //Veiculo

        do {
            listarVeiculos();
            System.out.print("Insira o identificador do veiculo: ");

            if (sc.hasNextInt()) {
                int identificadorVeiculoInserido = sc.nextInt();
                sc.nextLine();
                veiculoEncontrado = procuraVeiculo(identificadorVeiculoInserido);

                if (veiculoEncontrado == null) {
                    System.out.println("ERRO: Veículo não encontrado. Insira um dos identificadores presente na lista de veiculos.");
                } else if (!veiculoEncontrado.isDisponivel()) {
                    System.out.println("ERRO: O veículo que selecionou está indisponível no momento. Escolha outro veiculo.");
                    veiculoEncontrado = null;
                } else if(existeSobreposicaoAluguer(veiculoEncontrado, dataInicio, dataFim)){
                    System.out.println("ERRO: O veículo " + veiculoEncontrado.getIdentificador() + " está ocupado no período selecionado.");
                    System.out.println("Escolha outro veiculo ou altere as datas de início e fim do aluguer.");
                    veiculoEncontrado = null;
                }
            } else {
                System.out.println("ERRO: Entrada inválida. Insira um dos identificadores presente na lista de veiculos.");
                sc.next();
            }
        } while (veiculoEncontrado == null);


        List<ServicosAdicionais> servicosAdicionaisEscolhidos = new ArrayList<>();

        // Servico Adicional - capacete
        ServicosAdicionais capaceteSelecionado = selecionaServicosAdicionais(sc, capacete);
        if (capaceteSelecionado != null) {
            servicosAdicionaisEscolhidos.add(capaceteSelecionado);
        }

        // Servico Adicional - luz
        ServicosAdicionais luzSelecionada = selecionaServicosAdicionais(sc, luz);
        if (luzSelecionada != null) {
            servicosAdicionaisEscolhidos.add(luzSelecionada);
        }

        Aluguer novoAluguer = new Aluguer(utilizadorEncontrado, veiculoEncontrado, dataInicio, dataFim, servicosAdicionaisEscolhidos);


        listaDeAlugueres.add(novoAluguer);

        System.out.println("Aluguer criado com sucesso!");
        System.out.println("| Custo: "+novoAluguer.calculaCustoTotal()+" € | Utilizador: "+utilizadorEncontrado.getNumMecanografico()+" | Veiculo: "+veiculoEncontrado.getIdentificador()+" | ");

    }

    /**
     * Metodo responsavel por tratar de pedir ao utilizador os dados necessarios para adicionar os servicos adicionais ao aluguer
     * @param sc Scanner usado
     * @param servico Tipo de servico adicional
     * @return Retorna o servico adicional escolhido
     */
    private ServicosAdicionais selecionaServicosAdicionais(Scanner sc, ServicosAdicionais servico){
        String resposta;
        do {
            System.out.print("Deseja adicionar o serviço adicional "+servico.getNomeServicoAdicional()+" ("+ servico.getCustoDiario() + "€ por dia)? (S/N): ");
            resposta = sc.nextLine().trim();
            if (!resposta.equalsIgnoreCase("S") && !resposta.equalsIgnoreCase("N")) {
                System.out.println("ERRO: Resposta inválida. Insira 'S' para SIM ou 'N' para NÃO.");
            }
        } while (!resposta.equalsIgnoreCase("S") && !resposta.equalsIgnoreCase("N"));

        if (resposta.equalsIgnoreCase("S")) {
            return servico;
        }
        return null;
    }

    /**
     * Metodo responsavel por procurar um utilizador com base no numero mecanografico
     * @param numMec Numero mecanografico a ser procurado na lista de utilizadores
     * @return Utilizador encontrado que tem o numero mecanografico inserido
     */
    private Utilizador procuraUtilizador(int numMec){
        for(Utilizador u: listaDeUtilizadores){
            if(u.getNumMecanografico()==numMec){
                return u;
            }
        }
        return null;
    }

    /**
     * Metodo responsavel por procurar um veiculo com base no identificador
     * @param id Identificador a ser procurado na lista de veiculos
     * @return Veiculo encontrado que tem o identificador inserido
     */
    private Veiculo procuraVeiculo(int id){
        for(Veiculo v: listaDeVeiculos){
            if(v.getIdentificador()==id){
                return v;
            }
        }
        return null;
    }

    /**
     * Metodo que verifica se é possivel marcar um aluguer para uma determinada data e hora ou se já existe outro aluguer
     * marcado com essa data e hora para um dado veiculo
     * @param veiculo Veiculo associado ao aluguer
     * @param dataInicio Data de inicio para procurar se esta disponivel
     * @param dataFim Data de fim para procurar se esta disponivel
     * @return Retorna true se já existe um aluguer marcado para a mesma data e hora para um dado veiculo, retorna false caso contrario
     */
    public boolean existeSobreposicaoAluguer(Veiculo veiculo, LocalDateTime dataInicio, LocalDateTime dataFim) {
        for (Aluguer aluguerExistente : listaDeAlugueres) {
            if (aluguerExistente.getVeiculo().getIdentificador() == veiculo.getIdentificador()) {
                LocalDateTime dataInicioAluguerExistente = aluguerExistente.getDataInicio();
                LocalDateTime dataFimAluguerExistente = aluguerExistente.getDataFim();

                boolean sobreposicaoAlugueres = dataInicio.isBefore(dataFimAluguerExistente) && dataFim.isAfter(dataInicioAluguerExistente);

                if (sobreposicaoAlugueres) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Metodo que mostra a lista de alugueres gardada bem como o custo total de todos os alugueres
     */

    public void listarAlugueres(){
        System.out.println("...............Lista de Alugueres................");
        if (listaDeAlugueres.isEmpty()) {
            System.out.println("Não foi encontrado nenhum aluguer para listar.");
            return;
        }
        double custoTotalTodosAlugueres = 0.0;
        for(Aluguer a: listaDeAlugueres){
            System.out.println(a.toString());
            custoTotalTodosAlugueres+=a.calculaCustoTotal();
        }

        System.out.printf(" Valor Total dos Alugueres: %.2f €\n", custoTotalTodosAlugueres);

    }

    /**
     * Metodo responsavel por salvar os alugueres no ficheiro de objetos
     */
    public void salvarDados() {
        ficheiro.escreverFicheiroObjetos(this.listaDeAlugueres, "alugueres.obj");

    }
}
