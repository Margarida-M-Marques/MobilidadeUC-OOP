/**
 * Classe para gerir o Funcionario. É abstrata porque não pode haver um
 * objeto do tipo funcionario, mas sim dos tipos: funcioario docente
 * e funcionario não docente.
 * Funcionario é um tipo de Utilizador
 */
public abstract class Funcionario extends Utilizador{
    /**
     * Ano do contrato do funcionario
     */
    protected int anoContrato;

    /**
     * Construtor da classe Funcionario
     * @param numMecanografico Numero mecanografico associado ao funcionario
     * @param metodoPagamento Metodo de pagamente associado ao funcionario
     * @param anoContrato Ano de contrato associado ao funcionario
     */
    public Funcionario(int numMecanografico, MetodoPagamento metodoPagamento, int anoContrato){
        super(numMecanografico, metodoPagamento);
        this.anoContrato=anoContrato;
    }

    //getter's e setter's

    /**
     * Metodo que devolve o ano de contrato do funcionario
     * @return Ano de contrato do funcionario
     */
    public int getAnoContrato() {
        return anoContrato;
    }

    /**
     * Metodo que altera o ano de contrato do funcionario
     * @param anoContrato Ano de contrato do funcionario
     */
    public void setAnoContrato(int anoContrato) {
        this.anoContrato = anoContrato;
    }

    //metodos
    /**
     * Metodo que devolve o custo de uma bicicleta com capacidade para uma pessoa para o funcionario
     * @return Custo de uma bicicleta com capacidade para uma pessoa para o funcionario
     */
    @Override
    public double custoBicicletaUmaPessoa(){
        return 2.00;
    };
    /**
     * Metodo que devolve o custo de uma bicicleta com capacidade para duas pessoas para o funcionario
     * @return Custo de uma bicicleta com capacidade para duas pessoas para o funcionario
     */
    @Override
    public double custoBicicletaDuasPessoas(){
        return 3.00;
    };
    /**
     * Metodo que devolve o custo de uma trotinete com LCD para o funcionario
     * @return Custo de uma trotinete com LCD para o funcionario
     */
    @Override
    public double custoTrotineteComEcraLCD(){
        return 2.60;
    };
    /**
     * Metodo que devolve o custo de uma trotinete sem LCD para o funcionario
     * @return Custo de uma trotinete sem LCD para o funcionario
     */
    @Override
    public double custoTrotineteSemEcraLCD(){
        return 2.50;
    };
    /**
     * Metodo que devolve o custo de uma EBike com bateria fixa para o funcionario
     * @return Custo de uma EBike com bateria fixa para o funcionario
     */
    @Override
    public double custoEBikeComBateriaFixa(){
        return 2.75;
    };
    /**
     * Metodo que devolve o custo de uma EBike sem bateria fixa e com bateria removivel, para o funcionario
     * @return Custo de uma EBike sem bateria fixa e com bateria removivel, para o funcionario
     */
    @Override
    public double custoEBikeSemBateriaFixa(){
        return 3.00;
    };

}

