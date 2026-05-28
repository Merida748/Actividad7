import java.time.LocalDate;
import java.util.Objects;

public class Lote {

    private String numeroLote;
    private int numeroPiezas;
    private LocalDate fecha;
    private Prenda prenda;

    public Lote(String numeroLote,
                int numeroPiezas,
                LocalDate fecha,
                Prenda prenda)

            throws NumeroPiezasException {

        validarPiezas(numeroPiezas);

        this.numeroLote = numeroLote;
        this.numeroPiezas = numeroPiezas;
        this.fecha = fecha;
        this.prenda = prenda;
    }

    private void validarPiezas(int piezas)
            throws NumeroPiezasException {

        if (piezas < 50 || piezas > 350) {
            throw new NumeroPiezasException(
                    "Numero de piezas invalido");
        }
    }

    public double calcularCostoLote() {
        return numeroPiezas *
               prenda.getCostoProduccion();
    }

    public double calcularMontoRecuperacion() {

        double precio =
                prenda.getCostoProduccion() * 1.05;

        return numeroPiezas * precio;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Lote))
            return false;

        Lote l = (Lote) obj;

        return numeroLote.equals(l.numeroLote);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroLote);
    }

    @Override
    public String toString() {
        return numeroLote + "," + numeroPiezas;
    }
}