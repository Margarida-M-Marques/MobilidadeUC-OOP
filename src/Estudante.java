/**
 * Classe que gere o Estudante
 */
public class Estudante extends Utilizador{
    /**
     * Curso que em que o estudante esta matriculado
     */
    private String curso;
    /**
     * Polo universitário que o estudante mais frequenta
     */
    private String poloUC;

    /**
     * Construtor da classe Estudante
     * @param numMecanografico Numero mecanografico associado ao estudante
     * @param metodoPagamento Metodo de pagamente associado ao estudante
     * @param curso Curso que em que o estudante esta matriculado
     * @param poloUC Polo universitário que o estudante mais frequenta
     */
    public Estudante(int numMecanografico, MetodoPagamento metodoPagamento, String curso, String poloUC){
        super(numMecanografico, metodoPagamento);
        this.curso=curso;
        this.poloUC=poloUC;
    }

    //getter's e setter's

    /**
     * Metodo que devolve o curso que em que o estudante esta matriculado
     * @return Curso que em que o estudante esta matriculado
     */
    public String getCurso() {
        return curso;
    }

    /**
     * Metodo que altera o curso que em que o estudante esta matriculado
     * @param curso Curso que em que o estudante esta matriculado
     */
    public void setCurso(String curso) {
        this.curso = curso;
    }

    /**
     * Metodo que devolve o polo universitário que o estudante mais frequenta
     * @return Polo universitário que o estudante mais frequenta
     */
    public String getPoloUC() {
        return poloUC;
    }

    /**
     * Metodo que altera o polo universitário que o estudante mais frequenta
     * @param poloUC Polo universitário que o estudante mais frequenta
     */
    public void setPoloUC(String poloUC) {
        this.poloUC = poloUC;
    }

    //metodos

    /**
     * Metodo que devolve o custo de uma bicicleta com capacidade para uma pessoa para o estudante
     * @return Custo de uma bicicleta com capacidade para uma pessoa para o estudante
     */
    @Override
    public double custoBicicletaUmaPessoa(){
        return 1.00;
    };

    /**
     * Metodo que devolve o custo de uma bicicleta com capacidade para duas pessoas para o estudante
     * @return Custo de uma bicicleta com capacidade para duas pessoas para o estudante
     */
    @Override
    public double custoBicicletaDuasPessoas(){
        return 2.00;
    };

    /**
     * Metodo que devolve o custo de uma trotinete com LCD para o estudante
     * @return Custo de uma trotinete com LCD para o estudante
     */
    @Override
    public double custoTrotineteComEcraLCD(){
        return 1.10;
    };

    /**
     * Metodo que devolve o custo de uma trotinete sem LCD para o estudante
     * @return Custo de uma trotinete sem LCD para o estudante
     */
    @Override
    public double custoTrotineteSemEcraLCD(){
        return 1.0;
    };

    /**
     * Metodo que devolve o custo de uma EBike com bateria fixa para o estudante
     * @return Custo de uma EBike com bateria fixa para o estudante
     */
    @Override
    public double custoEBikeComBateriaFixa(){
        return 1.25;
    };

    /**
     * Metodo que devolve o custo de uma EBike sem bateria fixa e com bateria removivel, para o estudante
     * @return Custo de uma EBike sem bateria fixa e com bateria removivel, para o estudante
     */
    @Override
    public double custoEBikeSemBateriaFixa(){
        return 1.50;
    };
}
