import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class PreciosCarburantes implements Sujeto {
    private final List<Observador> observadores = new ArrayList<>();

    private double gasolina95E5;
    private double gasolina95E10;
    private double gasoleoA;
    private double gasoleoB;
    private double gasoleoMaritimo;

    @Override
    public void registrarObservador(Observador o) {
        Objects.requireNonNull(o, "El observador no puede ser null");
        if (!observadores.contains(o)) {
            observadores.add(o);
        }
    }

    @Override
    public void borrarObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificar() {
        System.out.println("Notificando ...");

        for (Observador observador : new ArrayList<>(observadores)) {
            observador.actualizar();
        }
    }


    public void establecerEstado(double gasolina95E5, double gasolina95E10,
                                 double gasoleoA, double gasoleoB,
                                 double gasoleoMaritimo) {
        validarPrecio(gasolina95E5);
        validarPrecio(gasolina95E10);
        validarPrecio(gasoleoA);
        validarPrecio(gasoleoB);
        validarPrecio(gasoleoMaritimo);

        this.gasolina95E5 = gasolina95E5;
        this.gasolina95E10 = gasolina95E10;
        this.gasoleoA = gasoleoA;
        this.gasoleoB = gasoleoB;
        this.gasoleoMaritimo = gasoleoMaritimo;
        notificar();
    }

    private void validarPrecio(double precio) {
        if (!Double.isFinite(precio) || precio < 0) {
            throw new IllegalArgumentException("El precio debe ser un número finito y no negativo.");
        }
    }

    public double getGasolina95E5() { return gasolina95E5; }
    public double getGasolina95E10() { return gasolina95E10; }
    public double getGsolina95E10() { return getGasolina95E10(); }
    public double getGasoleoA() { return gasoleoA; }
    public double getGasoleoB() { return gasoleoB; }
    public double getGasoleoMaritimo() { return gasoleoMaritimo; }

    public void setGasolina95E5(double precio) {
        validarPrecio(precio); this.gasolina95E5 = precio; notificar();
    }
    public void setGasolina95E10(double precio) {
        validarPrecio(precio); this.gasolina95E10 = precio; notificar();
    }
    public void setGasoleoA(double precio) {
        validarPrecio(precio); this.gasoleoA = precio; notificar();
    }
    public void setGasoleoB(double precio) {
        validarPrecio(precio); this.gasoleoB = precio; notificar();
    }
    public void setGasoleoMaritimo(double precio) {
        validarPrecio(precio); this.gasoleoMaritimo = precio; notificar();
    }

    public List<Observador> getObservadores() {
        return Collections.unmodifiableList(observadores);
    }
}

