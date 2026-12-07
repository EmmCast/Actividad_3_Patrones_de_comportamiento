
public class Estadisticas implements Observador {
    private final PreciosCarburantes datos;

    private double gasolina95E5Anterior;
    private double gasolina95E10Anterior;
    private double gasoleoAAnterior;
    private double gasoleoBAnterior;
    private double gasoleoMaritimoAnterior;

    public Estadisticas(PreciosCarburantes datos) {
        this.datos = datos;
    }

    @Override
    public void actualizar() {
        imprimirCambio("Gasolina 95 E5", gasolina95E5Anterior, datos.getGasolina95E5());
        imprimirCambio("Gasolina 95 E10", gasolina95E10Anterior, datos.getGasolina95E10());
        imprimirCambio("Gasóleo A", gasoleoAAnterior, datos.getGasoleoA());
        imprimirCambio("Gasóleo B", gasoleoBAnterior, datos.getGasoleoB());
        imprimirCambio("Gasóleo marítimo", gasoleoMaritimoAnterior, datos.getGasoleoMaritimo());
        System.out.println();

        gasolina95E5Anterior = datos.getGasolina95E5();
        gasolina95E10Anterior = datos.getGasolina95E10();
        gasoleoAAnterior = datos.getGasoleoA();
        gasoleoBAnterior = datos.getGasoleoB();
        gasoleoMaritimoAnterior = datos.getGasoleoMaritimo();
    }

    private void imprimirCambio(String nombre, double anterior, double actual) {
        double incremento = actual - anterior;
        System.out.println(nombre + " pasa de " + anterior + " a " + actual
                + " incremento de " + incremento);
    }
}

