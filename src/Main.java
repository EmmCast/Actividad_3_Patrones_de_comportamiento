
public class Main {
    public static void main(String[] args) {
        PreciosCarburantes datos = new PreciosCarburantes();

        Observador instantaneo = new Instantaneo(datos);
        Observador estadisticas = new Estadisticas(datos);
        Observador texto = new Texto(datos);

        datos.registrarObservador(instantaneo);
        datos.registrarObservador(estadisticas);
        datos.registrarObservador(texto);

        datos.establecerEstado(100, 200, 10, 5, 2);
        datos.establecerEstado(200, 230, 10, 55, 10);
        datos.establecerEstado(270, 280, 110, 95, 110);
        datos.establecerEstado(350, 325, 300, 100, 110);


    }
}
