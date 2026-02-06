import java.io.Serializable;

/**
 * Classe para gerir o Utilizador. É abstrata porque não pode haver um
 * objeto do tipo utilizador, mas sim dos tipos: Estudante e Funcionario Docente e Funcionario Nao Docente.
 */
public abstract class Utilizador implements Serializable {
    /**
     * Numero mecanografico do utilizador
     */
    protected int numMecanografico;
    /**
     * Metodo de pagamento do utilizador
     */
    protected MetodoPagamento metodoPagamento;

    /**
     * Construtor vazio da classe Utilizador
     */
    public Utilizador(){}

    /**
     * Construtor da classe Utilizador
     * @param numMecanografico Numero mecanografico associado ao utilizador
     * @param metodoPagamento Metodo de pagamente associado ao utilizador
     */
    public Utilizador(int numMecanografico, MetodoPagamento metodoPagamento){
        this.numMecanografico=numMecanografico;
        this.metodoPagamento=metodoPagamento;
    }

    //getter's e setter's

    /**
     * Metodo que devolve o numero mecanografico do utilizador
     * @return Numero mecanografico do utilizador
     */
    public int getNumMecanografico() {
        return numMecanografico;
    }

    /**
     * Metodo que altera o numero mecanografico do utilizador
     * @param numMecanografico Numero mecanografico do utilizador
     */
    public void setNumMecanografico(int numMecanografico) {
        this.numMecanografico = numMecanografico;
    }

    /**
     * Metodo que devolve o metodo de pagamento do utilizador
     * @return Metodo de pagamento do utilizador
     */
    public MetodoPagamento getMetodoPagamento() {
        return metodoPagamento;
    }

    /**
     * Metodo que altera o metodo de pagamento do utilizador
     * @param metodoPagamento Metodo de pagamento do utilizador
     */
    public void setMetodoPagamento(MetodoPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    //metodos

    /**
     * Metodo calculaDesconto vai definir como zero o desconto
     * para os utilizadores e suas subclasses que não implementem
     * o seu proprio metodo de calcularDesconto
     * @return valor do desconto
     */
    public double calculaDesconto(){
        return 0.0;
    }

    /**
     * Metodo que devolve o custo de uma bicicleta com capacidade para uma pessoa para o utilizador
     * @return Custo de uma bicicleta com capacidade para uma pessoa para o utilizador
     */
    public abstract double custoBicicletaUmaPessoa();
    /**
     * Metodo que devolve o custo de uma bicicleta com capacidade para duas pessoas para o utilizador
     * @return Custo de uma bicicleta com capacidade para duas pessoas para o utilizador
     */
    public abstract double custoBicicletaDuasPessoas();
    /**
     * Metodo que devolve o custo de uma trotinete com LCD para o utilizador
     * @return Custo de uma trotinete com LCD para o utilizador
     */
    public abstract double custoTrotineteComEcraLCD();
    /**
     * Metodo que devolve o custo de uma trotinete sem LCD para o utilizador
     * @return Custo de uma trotinete sem LCD para o utilizador
     */
    public abstract double custoTrotineteSemEcraLCD();
    /**
     * Metodo que devolve o custo de uma EBike com bateria fixa para o utilizador
     * @return Custo de uma EBike com bateria fixa para o utilizador
     */
    public abstract double custoEBikeComBateriaFixa();

    /**
     * Metodo que devolve o custo de uma EBike sem bateria fixa e com bateria removivel, para o utilizador
     * @return Custo de uma EBike sem bateria fixa e com bateria removivel, para o utilizador
     */
    public abstract double custoEBikeSemBateriaFixa();

    /**
     * Metodo toString da classe Utilizador
     * @return String que descreve o utilizador, inclui o número mecanográfico e o método de pagamento
     */
    @Override
    public String toString() {
        return "UTILIZADOR: Numero mecanografico: " + numMecanografico +
                " e Metodo de pagamento: " + metodoPagamento;
    }
}
