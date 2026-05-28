import java.io.*;
import java.util.*;

public class ArchivoLote {

    private static final String ARCHIVO =
            "lotes.txt";

    public void guardarLote(Lote l)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(
                                ARCHIVO, true));

        bw.write(l.toString());

        bw.newLine();
        bw.close();
    }

    public List<String> leerLotes()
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