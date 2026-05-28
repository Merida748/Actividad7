import java.util.Objects;

public class Prenda implements Comparable<Prenda> {

    private String modelo;
    private String tela;
    private double costoProduccion;
    private String genero;
    private String temporada;

    private static final double LIMITE_COSTO = 1000;

    public Prenda(String modelo,
                   String tela,
                   double costoProduccion,
                   String genero,
                   String temporada)

            throws GeneroInvalidoException,
                   TemporadaInvalidaException,
                   CostoExcedidoException {

        validarGenero(genero);
        validarTemporada(temporada);
        validarCosto(costoProduccion);

        this.modelo = modelo;
        this.tela = tela;
        this.costoProduccion = costoProduccion;
        this.genero = genero;
        this.temporada = temporada;
    }

    private void validarGenero(String genero)
            throws GeneroInvalidoException {

        if (!genero.equalsIgnoreCase("masculino") &&
            !genero.equalsIgnoreCase("femenino") &&
            !genero.equalsIgnoreCase("mixto")) {

            throw new GeneroInvalidoException(
                    "Genero invalido");
        }
    }

    private void validarTemporada(String temporada)
            throws TemporadaInvalidaException {

        if (!temporada.equalsIgnoreCase("primavera") &&
            !temporada.equalsIgnoreCase("verano") &&
            !temporada.equalsIgnoreCase("otoño") &&
            !temporada.equalsIgnoreCase("invierno")) {

            throw new TemporadaInvalidaException(
                    "Temporada invalida");
        }
    }

    private void validarCosto(double costo)
            throws CostoExcedidoException {

        if (costo > LIMITE_COSTO) {
            throw new CostoExcedidoException(
                    "Costo excedido");
        }
    }

    public double calcularPrecioVenta() {
        return costoProduccion * 1.15;
    }

    public String getModelo() {
        return modelo;
    }

    public double getCostoProduccion() {
        return costoProduccion;
    }

    @Override
    public int compareTo(Prenda p) {
        return modelo.compareTo(p.modelo);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Prenda))
            return false;

        Prenda p = (Prenda) obj;

        return modelo.equals(p.modelo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelo);
    }

    @Override
    public String toString() {
        return modelo + " - " + costoProduccion;
    }
}