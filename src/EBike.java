
/**
 * Classe que gere a EBike.
 * EBike é um tipo de Veiculo Eletrico.
 */
public class EBike extends VeiculoEletrico{
    /**
     * Atributo que armazena se a ebike tem ou não uma bateria fixa.
     * Se não tem bateria fixa assumimos que tem bateria removivel.
     */
    private boolean temBateriaFixa;

    /**
     * Construtor da classe EBike
     * @param identificador Identificador associado a EBike
     * @param latitude Latitude associado a EBike
     * @param longitude Longitude associado a EBike
     * @param nivelBateria Nivel da Bateria da EBike
     * @param temBateriaFixa Bateria Fixa da EBike
     */
    public EBike(int identificador, double latitude, double longitude, double nivelBateria, boolean temBateriaFixa) {
        super(identificador, latitude, longitude, nivelBateria);
        this.temBateriaFixa = temBateriaFixa;
    }

    //getter's e setter's

    /**
     * Metodo que devolve a bateria Fixa da EBike
     * @return Bateria Fixa da EBike
     */
    public boolean isTemBateriaFixa() {
        return temBateriaFixa;
    }

    /**
     * Metodo que altera a bateria Fixa da EBike
     * @param temBateriaFixa Bateria Fixa da EBike
     */
    public void setTemBateriaFixa(boolean temBateriaFixa) {
        this.temBateriaFixa = temBateriaFixa;
    }
    //metodos

    //que depende do tipo de veiculo e do tipo de utilizador
    //possivelmente defenir de forma generica em Veiculo
    //e em cada tipo de veiculo calcular de acordo com a tabela
    //do enunciado

    /**
     * Metodo que calcula o custo da utilizacao de uma EBike
     * por hora baseado no tipo de utilizador.
     * @param utilizador Utilizador da EBike
     * @return Custo da utilizacao de uma EBike
     */
    @Override
    public double calcularCustoHora(Utilizador utilizador) {
        if (temBateriaFixa) {
            return utilizador.custoEBikeComBateriaFixa();
        } else {
            return utilizador.custoEBikeSemBateriaFixa();
        }
    }
}
