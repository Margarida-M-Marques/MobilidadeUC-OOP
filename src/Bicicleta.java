/**
 * Classe que gere a Bicicleta, que é um tipo de veiculo.
 */
public class Bicicleta extends Veiculo{
    /**
     * Numero de pessoas da bicicleta. Pode ser um numero entre 1 e 2.
     */
    private int numPessoas;

    /**
     * Construtor da classe Bicicleta
     * @param identificador Identificador da bicicleta
     * @param latitude Latitude da bicicleta
     * @param longitude Longitude da bicicleta
     * @param numPessoas Numero de pessoas da bicicleta
     */
    public Bicicleta(int identificador,  double latitude, double longitude, int numPessoas) {
        super(identificador, latitude, longitude);
        this.numPessoas = numPessoas;
    }

    //getter's e setter's

    /**
     * Metodo que devolve o numero de pessoas da bicicleta
     * @return Numero de pessoas da bicicleta
     */
    public int getNumPessoas() {
        return numPessoas;
    }

    /**
     * Metodo que altera o numero de pessoas da bicicleta
     * @param numPessoas Numero de pessoas da bicicleta
     */
    public void setNumPessoas(int numPessoas) {
        this.numPessoas = numPessoas;
    }

    //metodos


    /**
     * Metodo que calcula o custo da utilizacao de uma bicicleta
     * por hora baseado no tipo de utilizador.
     * @param utilizador Utilizador da bicicleta
     * @return Custo da utilizacao da bicicleta
     */
    @Override
    public double calcularCustoHora(Utilizador utilizador) {
        if (numPessoas==1) {
            return utilizador.custoBicicletaUmaPessoa();
        } else {
            return utilizador.custoBicicletaDuasPessoas();
        }
    }

}
