/**
 * Classe que gere a TrotineteEletrica
 * Trotinete Eletrica é um tipo de Veiculo Eletrico
 */
public class TrotineteEletrica extends VeiculoEletrico{
    /**
     * Atributo que armazena se a trotinete eletrica tem ou nao ecra LCD
     */
    private boolean temEcraLCD;

    /**
     * Construtor da classe TrotineteEletrica
     * @param identificador Identificador da trotinete eletrica
     * @param latitude Latitude da trotinete eletrica
     * @param longitude Longitude da trotinete eletrica
     * @param nivelBateria Nivel de Bateria da trotinete eletrica
     * @param temEcraLCD Ecra LCD da trotinete eletrica
     */
    public TrotineteEletrica(int identificador, double latitude, double longitude, double nivelBateria, boolean temEcraLCD) {
        super(identificador, latitude, longitude, nivelBateria);
        this.temEcraLCD = temEcraLCD;
    }

    /**
     * Metodo que devolve se a trotinete eletrica tem ecra LCD ou nao
     * @return Ecra LCD da trotinete eletrica
     */
    public boolean isTemEcraLCD() {
        return temEcraLCD;
    }

    /**
     * Metodo que altera se a trotinete eletrica tem ecra LCD ou nao
     * @param temEcraLCD Ecra LCD da trotinete eletrica
     */
    public void setTemEcraLCD(boolean temEcraLCD) {
        this.temEcraLCD = temEcraLCD;
    }

    //metodos

    /**
     * Metodo que calcula o custo da utilizacao de uma TrotineteEletrica
     * por hora baseado no tipo de utilizador.
     * @param utilizador Utilizador da Trotinete Eletrica
     * @return Custo da utilizacao de uma Trotinete Eletrica
     */
    @Override
    public double calcularCustoHora(Utilizador utilizador) {
        if (temEcraLCD) {
            return utilizador.custoTrotineteComEcraLCD();
        } else {
            return utilizador.custoTrotineteSemEcraLCD();
        }
    }

}
