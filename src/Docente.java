import java.util.ArrayList;

/**
 * Classe que gere o Docente
 */
public class Docente extends Funcionario{
    /**
     * Lista de faculdades em que o docente leciona
     */
    private ArrayList<String> listaFaculdades;

    /**
     * Construtor da classe Docente
     * @param numMecanografico Numero mecanografico associado ao docente
     * @param metodoPagamento Metodo de pagamente associado ao docente
     * @param anoContrato Ano de contrato associado ao docente
     * @param listaFaculdades Lista de faculdades em que o docente leciona
     */
    public Docente(int numMecanografico, MetodoPagamento metodoPagamento, int anoContrato, ArrayList<String> listaFaculdades){
        super(numMecanografico, metodoPagamento, anoContrato);
        this.listaFaculdades=listaFaculdades;
    }

    //getter's e setter's

    /**
     * Metodo que devolve a de faculdades em que o docente leciona
     * @return Lista de faculdades em que o docente leciona
     */
    public ArrayList<String> getListaFaculdades() {
        return listaFaculdades;
    }

    /**
     * Metodo que altera a de faculdades em que o docente leciona
     * @param listaFaculdades Lista de faculdades em que o docente leciona
     */
    public void setListaFaculdades(ArrayList<String> listaFaculdades) {
        this.listaFaculdades = listaFaculdades;
    }

}
