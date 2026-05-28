import java.time.LocalDate;
import java.util.*;

public class App {

    public static void main(String[] args) {

        List<Prenda> prendas =
                new ArrayList<>();

        List<Lote> lotes =
                new ArrayList<>();

        try {

            Prenda p1 =
                    new Prenda(
                            "Camisa",
                            "Algodon",
                            500,
                            "masculino",
                            "verano");

            Prenda p2 =
                    new Prenda(
                            "Vestido",
                            "Seda",
                            700,
                            "femenino",
                            "primavera");

            prendas.add(p1);
            prendas.add(p2);

            Lote l1 =
                    new Lote(
                            "L001",
                            100,
                            LocalDate.now(),
                            p1);

            lotes.add(l1);

            ArchivoPrenda ap =
                    new ArchivoPrenda();

            ArchivoLote al =
                    new ArchivoLote();

            ap.guardarPrenda(p1);
            ap.guardarPrenda(p2);

            al.guardarLote(l1);

            System.out.println(
                    ap.leerPrendas());

            System.out.println(
                    al.leerLotes());

            Collections.sort(prendas);

            Collections.sort(
                    prendas,
                    new ComparadorPorCosto());

            System.out.println(prendas);

        } catch (Exception e) {

            System.out.println(
                    "Error: " +
                    e.getMessage());
        }
    }
}