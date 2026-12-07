
public class Texto implements Observador {
    private final PreciosCarburantes datos;
    private final double eurosPorCaracter;

    public Texto(PreciosCarburantes datos) {
        this(datos, 10.0);
    }

    public Texto(PreciosCarburantes datos, double eurosPorCaracter) {
        if (eurosPorCaracter <= 0 || !Double.isFinite(eurosPorCaracter)) {
            throw new IllegalArgumentException("La escala debe ser un número positivo.");
        }
        this.datos = datos;
        this.eurosPorCaracter = eurosPorCaracter;
    }

    @Override
    public void actualizar() {
        System.out.println("REPRESENTACION TEXTUAL DE LOS PRECIOS");
        imprimirBarra('a', datos.getGasolina95E5());
        imprimirBarra('b', datos.getGasolina95E10());
        imprimirBarra('A', datos.getGasoleoA());
        imprimirBarra('B', datos.getGasoleoB());
        imprimirBarra('M', datos.getGasoleoMaritimo());
        System.out.println();
    }

    private void imprimirBarra(char simbolo, double precio) {
        int cantidad = (int) Math.floor(precio / eurosPorCaracter);
        cantidad = Math.min(cantidad, 500);
        System.out.println(String.valueOf(simbolo).repeat(cantidad));
    }
}
