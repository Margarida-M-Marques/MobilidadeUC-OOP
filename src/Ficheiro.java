import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe responsável pela gestão de ficheiros de dados do sistema MobilidadeUC
 *
 */
public class Ficheiro {
    /**
     * Carrega utilizadores a partir do ficheiro utilizadores.txt

     * @param nomeArquivo Nome do ficheiro a carregar
     * @return Lista de utilizadores carregados
     * @throws IOException Excecao se houver erro na leitura do ficheiro
     */
    public List<Utilizador> carregarUtilizadores(String nomeArquivo) throws IOException {
        List<Utilizador> utilizadores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            int numeroLinha = 0;

            while ((linha = reader.readLine()) != null) {
                numeroLinha++;

                // Ignorar linhas vazias ou comentários
                if (linha.trim().isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                try {
                    Utilizador utilizador = criarUtilizador(linha);
                    utilizadores.add(utilizador);

                } catch (Exception e) {
                    System.err.println("Erro na linha " + numeroLinha + ": " + linha);
                    System.err.println("Detalhes: " + e.getMessage());
                }
            }
        }

        System.out.println("Carregados " + utilizadores.size() + " utilizadores do ficheiro " + nomeArquivo);
        return utilizadores;
    }

    /**
     * Carrega veículos a partir do ficheiro veiculos.txt
     *
     * @param nomeArquivo nome do ficheiro a carregar
     * @return lista de veículos carregados
     * @throws IOException se houver erro na leitura do ficheiro
     */
    public List<Veiculo> carregarVeiculos(String nomeArquivo) throws IOException {
        List<Veiculo> veiculos = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            int numeroLinha = 0;

            while ((linha = reader.readLine()) != null) {
                numeroLinha++;

                // Ignorar linhas vazias ou comentários
                if (linha.trim().isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                try {
                    Veiculo veiculo = criarVeiculo(linha);
                    veiculos.add(veiculo);

                } catch (Exception e) {
                    System.err.println("Erro na linha " + numeroLinha + ": " + linha);
                    System.err.println("Detalhes: " + e.getMessage());
                }
            }
        }

        System.out.println("Carregados " + veiculos.size() + " veículos do ficheiro " + nomeArquivo);
        return veiculos;
    }

    /**
     * Cria utilizador a partir de uma linha do ficheiro
     *
     * @param linha linha do ficheiro
     * @return utilizador criado ou null se inválido
     */
    private Utilizador criarUtilizador(String linha) {
        String[] partes = linha.split(",");

        if (partes.length < 5) {
            throw new IllegalArgumentException("Linha deve ter pelo menos 5 campos separados por vírgula");
        }

        String tipo = partes[0].trim().toUpperCase();
        int numMecanografico = Integer.parseInt(partes[1].trim());
        MetodoPagamento metodoPagamento = MetodoPagamento.valueOf(partes[2].trim().toUpperCase());
        String campo1 = partes[3].trim();
        String campo2 = partes[4].trim();

        switch (tipo) {
            case "ESTUDANTE":
                return new Estudante(numMecanografico, metodoPagamento, campo1, campo2);

            case "DOCENTE":
                int anoContrato = Integer.parseInt(campo1);
                ArrayList<String> listaFaculdades = new ArrayList<>(Arrays.asList(campo2.split(";")));
                return new Docente(numMecanografico, metodoPagamento, anoContrato, listaFaculdades);

            case "NAO_DOCENTE":
                int anoContratoND = Integer.parseInt(campo1);
                return new NaoDocente(numMecanografico, metodoPagamento, anoContratoND, campo2);

            default:
                throw new IllegalArgumentException("Tipo de utilizador desconhecido: " + tipo);
        }
    }

    /**
     * Cria veículo a partir de uma linha do ficheiro
     *
     * @param linha linha do ficheiro veiculos que corresponde as caracteristicas de um veiculo
     * @return veículo criado ou null se inválido
     */
    private Veiculo criarVeiculo(String linha) {
        String [] partes = linha.split(",");

        if (partes.length < 4) {
            throw new IllegalArgumentException("Linha inválida. Formato mínimo requerido: Tipo de Veiculo,Identificador,Latitude,Longitude");
        }

        String tipo = partes[0].trim().toUpperCase();
        int identificador = Integer.parseInt(partes[1].trim());
        if (!validarIdentificador(identificador)) {
            throw new IllegalArgumentException("ERRO: Identificador de veículo inválido. Deve ter 4 dígitos (1000-9999). Inserido: " + identificador);
        }

        double latitude = Double.parseDouble(partes[2].trim());
        double longitude = Double.parseDouble(partes[3].trim());

        if (!validarCoordenadas(latitude, longitude)) {
            throw new IllegalArgumentException("Coordenadas GPS inválidas. Latitude deve ser [-90, 90] e Longitude [-180, 180]. Recebido: (" + latitude + ", " + longitude + ")");
        }

        switch (tipo) {
            case "BICICLETA":
                if (partes.length < 5) {
                    throw new IllegalArgumentException("o veiculo BICICLETA requer 5 campos: BICICLETA, Identificador, Latitude, Longitude, Numero de Pessoas");
                }
                int numPessoas = Integer.parseInt(partes[4].trim());

                if (numPessoas < 1 || numPessoas > 2) {
                    throw new IllegalArgumentException(
                            "Número de pessoas inválido para o veiculo BICICLETA. Introduza um valor entre 1 e 2 (Foi introduzio o seguinte valor: " + numPessoas + ")"
                    );
                }
                return new Bicicleta(identificador, latitude, longitude, numPessoas);
            case "TROTINETE":
                if (partes.length < 6) {
                    throw new IllegalArgumentException("o veiculo TROTINETE requer 6 campos: TROTINETE, Identificador, Latitude, Longitude, Nivel da Bateria, se tem LCD (boolean)");
                }
                double nivelBateriaTrotinete = Double.parseDouble(partes[4].trim());
                boolean temLCD = Boolean.parseBoolean(partes[5].trim());
                return new TrotineteEletrica(identificador, latitude, longitude, nivelBateriaTrotinete, temLCD);

            case "EBIKE":
                if (partes.length < 6) {
                    throw new IllegalArgumentException("o veiculo EBIKE requer 6 campos: EBIKE, Identificador, Latitude, Longitude, Nivel da Bateria, se tem Bateria Fixa (boolen)");
                }
                double nivelBateriaEBike = Double.parseDouble(partes[4].trim());
                boolean temBateriaFixa = Boolean.parseBoolean(partes[5].trim());
                return new EBike(identificador, latitude, longitude, nivelBateriaEBike, temBateriaFixa);

            default:
                throw new IllegalArgumentException("Tipo de veículo desconhecido: " + tipo);
        }
    }

    /**
     * Valida se o identificador de um veículo tem 4 dígitos
     *
     * @param identificador identificador a validar
     * @return true se válido
     */
    private boolean validarIdentificador(int identificador) {
        return identificador >= 1000 && identificador <= 9999;
    }

    /**
     * Valida se as coordenadas GPS são válidas
     *
     * @param latitude  latitude a validar
     * @param longitude longitude a validar
     * @return true se válidas
     */
    private boolean validarCoordenadas(double latitude, double longitude) {
        return (latitude >= -90 && latitude <= 90) && (longitude >= -180 && longitude <= 180);
    }

    /**
     * Metodo que le os objetos do ficheiro de ojetos
     *
     * @param nomeFicheiroObjetos Nome do ficheiro de objetos a ler
     * @return Retorna uma lista, em que cada elemento é do tipo Aluguer
     */
    public List<Aluguer> lerFicheiroObjetos(String nomeFicheiroObjetos){
        File f = new File(nomeFicheiroObjetos);
        List<Aluguer> alugueres = new ArrayList<>();
        if (!f.exists()) {
            return alugueres;
        }
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            alugueres = (ArrayList<Aluguer>) ois.readObject();
            ois.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Erro a abrir ficheiro: "+ ex.getMessage());
        } catch (IOException ex) {
            System.out.println("Erro a ler ficheiro: "+ ex.getMessage());
        } catch (ClassNotFoundException ex) {
            System.out.println("Erro a converter objeto: "+ ex.getMessage());
        }
        return alugueres;
    }

    /**
     * Metodo que escreve os dados dos alugueres num ficheiro de objetos "alugueres.obj"
     * @param listaDeAlugueres Lista de Alugueres a escrever no ficheiro de objetos
     * @param nomeFicheiroObjetos Nome do ficheiro de objetos a abrir/criar que vai conter a lista de Alugueres
     */
    public void escreverFicheiroObjetos(List<Aluguer> listaDeAlugueres, String nomeFicheiroObjetos){
        File f = new File(nomeFicheiroObjetos);
        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(listaDeAlugueres);
            oos.close();
            System.out.println(" Dados carregados com sucesso para o ficheiro: " + nomeFicheiroObjetos);

        } catch (FileNotFoundException ex) {
            System.out.println("Erro a criar ficheiro: "+ex.getMessage());
        } catch (IOException ex) {
            System.out.println("Erro a escrever para o ficheiro: "+ex.getMessage());
        }
    }

}



