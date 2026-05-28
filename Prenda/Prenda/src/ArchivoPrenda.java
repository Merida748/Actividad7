import java.io.*;
import java.util.*;

public class ArchivoPrenda {

    private static final String ARCHIVO =
            "prendas.txt";

    public void guardarPrenda(Prenda p)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(
                                ARCHIVO, true));

        bw.write(
                p.getModelo() + "," +
                p.getCostoProduccion());

        bw.newLine();
        bw.close();
    }

    public List<String> leerPrendas()
            throws IOException {

        List<String> lista =
                new ArrayList<>();

        BufferedReader br =
                new BufferedReader(
                        new FileReader(
                                ARCHIVO));

        String linea;

        while ((linea = br.readLine())
                != null) {

            lista.add(linea);
        }

        br.close();

        return lista;
    }
}