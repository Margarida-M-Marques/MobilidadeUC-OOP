/**
 * Classe VeiculoEletrico é abstrata porque não instanciamos um
 * objeto do tipo VeiculoEletrico, mas sim dos tipos: EBike e Trotinete Eletrica.
 * VeiculoEletrico é um tipo de Veiculo
 */
public abstract class VeiculoEletrico extends Veiculo{
    /**
     * Nivel da bateria do veiculo eletrico, pode ser um numero de 0 a 100
     */
    protected double nivelBateria;

    /**
     * Construtor da classe VeiculoELetrico
     * @param identificador Identificador do veiculo eletrico
     * @param latitude Latitude do veiculo eletrico
     * @param longitude Longitude do veiculo eletrico
     * @param nivelBateria Nivel da bateria do veiculo eletrico
     */
    public VeiculoEletrico(int identificador, double latitude, double longitude, double nivelBateria){
        super(identificador, latitude, longitude);
        this.nivelBateria=nivelBateria;
    }
    /**
     * Metodo que devolve o nivel da bateria do veiculo eletrico
     * @return Nivel da bateria do veiculo eletrico
     */
    public double getNivelBateria() {
        return nivelBateria;
    }

    /**
     * Metodo que altera o nivel da bateria do veiculo eletrico
     * @param nivelBateria Nivel da bateria do veiculo eletrico
     */
    public void setNivelBateria(double nivelBateria) {
        this.nivelBateria = nivelBateria;
    }
}
