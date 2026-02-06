import java.io.Serializable;

/**
 * Classe para gerir o os Servicos Adicionais como o capacete e a luz
 */

public class ServicosAdicionais implements Serializable {
    /**
     * Nome do servico adicional, pode ser capacete ou luz
     */
    private String nomeServicoAdicional;
    /**
     * Custo diario associado ao serviço adicional
     */
    private double custoDiario;

    /**
     * Construtor da classe ServicosAdicionais
     * @param nomeServicoAdicional - nome do servico adicional
     * @param custoDiario - custo diario do servico adicional
     */
    public ServicosAdicionais(String nomeServicoAdicional, double custoDiario){
        this.nomeServicoAdicional=nomeServicoAdicional;
        this.custoDiario=custoDiario;
    }

    //getter's e setter's

    /**
     * Metodo que devolve o nome do servico adicional
     * @return nome do servico adicional
     */
    public String getNomeServicoAdicional() {
        return nomeServicoAdicional;
    }
    /**
     * Metodo para alterar o nome do servico adicional
     * @param nomeServicoAdicional Nome do servico adicional
     */
    public void setNomeServicoAdicional(String nomeServicoAdicional) {
        this.nomeServicoAdicional = nomeServicoAdicional;
    }

    /**
     * Metodo que devolve o custo diario do servico adicional
     * @return custo diario do servico adicional
     */
    public double getCustoDiario() {
        return custoDiario;
    }

    /**
     * Metodo para alterar o custo diario do servico adicional
     * @param custoDiario - custo diario do servico adicional
     */
    public void setCustoDiario(double custoDiario) {
        this.custoDiario = custoDiario;
    }
    //metodos

    /**
     * Metodo toString para os Servicos Adicionais
     * @return Nome do servico adicional e o seu custo diario
     */
    public String toString() {
        return "Tipo: " + nomeServicoAdicional +
                " com Custo diario: " + custoDiario;
    }
}
