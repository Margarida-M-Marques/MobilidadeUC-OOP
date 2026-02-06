import java.io.Serializable;

/**
 * Classe que gere o Veiculo, é abstrata porque não instanciamos nenhum objeto do tipo
 * Veiculo, mas sim dos tipos: Bicicleta, EBike e Trotinete Eletrica
 */
public abstract class Veiculo implements Serializable {
    /**
     * Identificador associado ao veiculo
     */
    protected int identificador;
    /**
     * Latitude associada ao veiculo. Latitude é uma caracteristica do GPS
     */
    protected double latitude;
    /**
     * Longitude associada ao veiculo. Longitude é uma caracteristica do GPS
     */
    protected double longitude;
    /**
     * Disponibilidade do veiculo
     */
    protected boolean disponivel;

    /**
     * Construtor da classe Veiculo
     * @param identificador Identificador associado ao veiculo
     * @param latitude Latitude associada ao veiculo
     * @param longitude Longitude associada ao veiculo
     */
    public Veiculo(int identificador, double latitude, double longitude) {
        if (identificador < 1000 || identificador > 9999) {
            throw new IllegalArgumentException("Identificador deve ter 4 dígitos");
        }
        this.identificador = identificador;
        this.latitude = latitude;
        this.longitude = longitude;
        this.disponivel = true; // Por defeito, o veículo está disponível
    }

    //getter's e setter's

    /**
     * Metodo que devolve o identificador associado ao veiculo
     * @return Identificador associado ao veiculo
     */
    public int getIdentificador() {
        return identificador;
    }

    /**
     * Metodo que altera o identificador associado ao veiculo
     * @param identificador Identificador associado ao veiculo
     */
    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    /**
     * Metodo que devolve a latitude associada ao veiculo.
     * @return Latitude associada ao veiculo.
     */
    public double getLatitude() {
        return latitude;
    }

    /**
     * Metodo que altera a latitude associada ao veiculo
     * @param latitude Latitude associada ao veiculo
     */
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    /**
     * Metodo que devolve a longitude associada ao veiculo
     * @return Longitude associada ao veiculo
     */
    public double getLongitude() {
        return longitude;
    }

    /**
     * Metodo que altera a longitude associada ao veiculo.
     * @param longitude Longitude associada ao veiculo.
     */
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    /**
     * Metodo que devolve a disponibilidade do veiculo
     * @return Disponibilidade do veiculo
     */
    public boolean isDisponivel() {
        return disponivel;
    }

    /**
     * Metodo que altera a disponibilidade do veiculo
     * @param disponivel Disponibilidade do veiculo
     */
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    /**
     * Metodo que calcula o custo  da utilizacao de um veiculo
     * por hora baseado no tipo de utilizador.
     * É implementado de forma especifica nas subclasses.
     */
    public abstract double calcularCustoHora(Utilizador utilizador);

    /**
     * Metodo toString da classe Veiculo
     * @return Caracteristicas do Veiculo
     */
    @Override
    public String toString() {
        return "VEICULO: Identificador: " + identificador +
                ", Coordenadas de GPS (Latitude: " + latitude +
                ", Longitude: " + longitude +
                ")";
    }
}
