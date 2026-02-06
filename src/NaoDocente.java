/**
 * Classe que gere o NaoDocente.
 * Não Docente é um tipo de Funcionario
 */
public class NaoDocente extends Funcionario{
    /**
     * Servico onde o nao docente trabalha
     */
    private String servico;

    /**
     * Construtor da classe NaoDocente
     * @param numMecanografico Numero mecanografico associado ao nao docente
     * @param metodoPagamento Metodo de pagamente associado ao nao docente
     * @param anoContrato Ano de contrato associado ao nao docente
     * @param servico Servico onde o nao docente trabalha
     */
    public NaoDocente(int numMecanografico, MetodoPagamento metodoPagamento, int anoContrato, String servico){
        super(numMecanografico, metodoPagamento, anoContrato);
        this.servico=servico;
    }

    //getter's e setter's

    /**
     * Metodo que devolve o servico onde o nao docente trabalha
     * @return Servico onde o nao docente trabalha
     */
    public String getServico() {
        return servico;
    }

    /**
     * Metodo que altera o servico onde o nao docente trabalha
     * @param servico Servico onde o nao docente trabalha
     */
    public void setServico(String servico) {
        this.servico = servico;
    }

    //metodos

    /**
     * Metodo calculaDesconto vai retornar o valor do desconto
     * para os funcionarios não Docentes
     * @return Valor do desconto a aplicar sobre o preco do aluguer
     */
    @Override
    public double calculaDesconto(){
        return 0.5;
    }
}
