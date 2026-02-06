import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Classe que gere o Aluguer
 */
public class Aluguer implements Serializable {
    /**
     * Utilizador associado ao aluguer
     */
    private Utilizador utilizador;
    /**
     * Veiculo associado ao aluguer
     */
    private Veiculo veiculo;
    /**
     * Data e hora de inicio do aluguer
     */
    private LocalDateTime dataInicio;
    /**
     * Data e hora de fim do aluguer
     */
    private LocalDateTime dataFim;

    /**
     * Lista de servicos adicionais associados ao aluguer que pode conter capacete e luz,
     * ou capacete ou luz
     */
    private List<ServicosAdicionais> servicosAdicionais;

    /**
     * Construtor da classe Aluguer
     * @param utilizador Utilizador associado ao aluguer
     * @param veiculo Veiculo associado ao aluguer
     * @param dataInicio Data e hora de inicio do aluguer
     * @param dataFim Data e hora de fim do aluguer
     * @param servicosAdicionais lista de servico adicionais associada ao aluguer
     */
    public Aluguer(Utilizador utilizador, Veiculo veiculo, LocalDateTime dataInicio, LocalDateTime dataFim, List<ServicosAdicionais> servicosAdicionais){
        this.utilizador=utilizador;
        this.veiculo=veiculo;
        this.dataInicio=dataInicio;
        this.dataFim=dataFim;
        this.servicosAdicionais=servicosAdicionais;
    }

    //getter's e setter's

    /**
     * Metodo que devolve o utilizador associado ao aluguer
     * @return Utilizador associado ao aluguer
     */
    public Utilizador getUtilizador() {
        return utilizador;
    }

    /**
     * Metodo que altera o utilizador associado ao aluguer
     * @param utilizador Utilizador associado ao aluguer
     */
    public void setUtilizador(Utilizador utilizador) {
        this.utilizador = utilizador;
    }

    /**
     * Metodo que devolve o veiculo associado ao aluguer
     * @return Veiculo associado ao aluguer
     */
    public Veiculo getVeiculo() {
        return veiculo;
    }

    /**
     * Metodo que altera o veiculo associado ao aluguer
     * @param veiculo Veiculo associado ao aluguer
     */
    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    /**
     * Metodo que devolve data e hora de inicio do aluguer
     * @return Data e hora de inicio do aluguer
     */
    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    /**
     * Metodo que altera data e hora de inicio do aluguer
     * @param dataInicio Data e hora de inicio do aluguer
     */
    public void setDataInicio(LocalDateTime dataInicio) {
        this.dataInicio = dataInicio;
    }

    /**
     * Metodo que devolve data e hora de fim do aluguer
     * @return Data e hora de fim do aluguer
     */
    public LocalDateTime getDataFim() {
        return dataFim;
    }

    /**
     * Metodo que altera data e hora de fim do aluguer
     * @param dataFim Data e hora de fim do aluguer
     */
    public void setDataFim(LocalDateTime dataFim) {
        this.dataFim = dataFim;
    }

    /**
     * Metodo que devolve a lista de servicos adicionais
     * @return Lista de servicos adicionais
     */
    public List<ServicosAdicionais> getServicosAdicionais() {
        return servicosAdicionais;
    }

    /**
     * Metodo que altera a lista de servicos adicionais
     * @param servicosAdicionais Lista de servicos adicionais
     */
    public void setServicosAdicionais(List<ServicosAdicionais> servicosAdicionais) {
        this.servicosAdicionais = servicosAdicionais;
    }

    //metodos

    /**
     * Metodo que calcula a duracao do aluguer. Se o aluguer tiver menos de 24h,
     * retorna a duracao em horas sendo que é no minimo uma hora, e arredonda sempre para a proxima
     * hora, ou seja, o custo do aluguer é por cada hora. Por exemplo para o caso em que o utilizador
     * apenas use o veiculo 28 minutos, vai pagar uma hora de utilizacao. Se o aluguer tiver uma
     * duracao superior a 24 horas, vai calcular o numero de dias completos e definir esses
     * dias com 8h e adicionar as horas restantes.
     * @return duracao do aluguer
     */
    private double duracaoAluguer(){
        if (dataInicio == null || dataFim == null || dataFim.isBefore(dataInicio)) {
            return 0.0;
        }

        Duration duracao = Duration.between(dataInicio, dataFim);
        double duracaoHoras = duracao.toMinutes() / 60.0;

        if (duracaoHoras<=24){
            return Math.max(1.0, Math.ceil(duracaoHoras));
        }

        int diasCompletos = (int) (duracaoHoras/24);
        double horasRestantes = duracaoHoras % 24;
        return diasCompletos * 8 + Math.ceil(horasRestantes);
    }

    /**
     * Metodo que calcula a duracao em dias do aluguer.
     * Vai assumir que um dia tem 24h e a partir dai vai calcular o numero
     * de dias a ser contabilizados para calcular o custo dos servicos adicionais.
     * @return Numero de dias do aluguer
     */
    private long duracaoAluguerEmDias() {
        Duration duracao = Duration.between(dataInicio, dataFim);
        double duracaoHoras = duracao.toMinutes() / 60.0;
        return (long) Math.ceil(duracaoHoras / 24.0);
    }

    /**
     * Metodo que calcula o custo de todos os servicos adicionais escolhidos,
     * tendo em conta o numero de dias do aluguer, assumindo que um dia
     * corresponde a 24h.
     * @param dias Numero de dias do aluguer
     * @return Custo dos servicos adicionais escolhidos
     */
    private double calcularCustoServicos(long dias) {
        double custo = 0.0;
        for (ServicosAdicionais servico : servicosAdicionais) {
            custo += dias * servico.getCustoDiario();
        }
        return custo;
    }


    /**
     * Metodo que calcula o custo total do aluguer. Vai contabilizar o custo do veiculo pelo tipo de
     * utilizador, o custo dos servicos adicionais e a duracao do aluguer. Por fim aplica o desconto
     * no custo do aluguer, caso se aplique, de acordo com o tipo de utilizador.
     * @return Custo total do aluguer
     */
    public double calculaCustoTotal(){

        double horasAluguer = duracaoAluguer();
        long dias = duracaoAluguerEmDias();
        double custoVeiculo = 0.0;
        double descontoUtilizador = 0.0;
        if (veiculo != null && utilizador != null) {
            custoVeiculo = horasAluguer*veiculo.calcularCustoHora(utilizador);
            descontoUtilizador = utilizador.calculaDesconto();
        }

        double custoServicos = calcularCustoServicos(dias);

        double custoTotalSemDesconto = custoVeiculo + custoServicos;
        double custoTotalComDesconto = custoTotalSemDesconto * (1-descontoUtilizador);

        return custoTotalComDesconto;
    }

    /**
     * Metodo toString da classe Aluguer
     * @return Caracteristicas do aluguer
     */
    @Override
    public String toString() {
        return "| ALUGUER: " +
                " Custo: " + calculaCustoTotal() +
                " | " + utilizador +
                " | " + veiculo +
                " | Data de Inicio: " + dataInicio +
                " | Data de Fim: " + dataFim +
                " |  Serviços Adicionais: " + getServicosAdicionais() +
                "|";
    }
}
