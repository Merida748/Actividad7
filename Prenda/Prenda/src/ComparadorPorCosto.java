import java.util.Comparator;

public class ComparadorPorCosto
        implements Comparator<Prenda> {

    @Override
    public int compare(Prenda a,
                       Prenda b) {

        return Double.compare(
                a.getCostoProduccion(),
                b.getCostoProduccion());
    }
}