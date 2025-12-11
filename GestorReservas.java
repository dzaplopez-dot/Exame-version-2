public class GestorReservas {

    private Reserva[] reservas;
    private int indice;

    public GestorReservas(int cantidad) {
        reservas = new Reserva[cantidad];
        indice = 0;
    }

    public void agregarReserva(Reserva reserva) {
        if (indice < reservas.length) {
            reservas[indice] = reserva;
            indice = indice + 1;
        } else {
            System.out.print("No se puede agregar otro reserva ");
        }
    }

    public void obtenerDetalles() {
        System.out.println("\n==RESERVAS==");
        for (int i = 0; i < indice; i++) {
            System.out.println(reservas[i].obtenerDetalles());

        }
    }

    public void calcularCostoTotal() {
        double total = 0;
        System.out.println("\n==COSTO TOTAL DE LA RESERVA==");
        for (int i = 0; i < indice; i++) {
            total = total + reservas[i].calcularCostoTotal();
        }
        System.out.println("\nEl costo total de las entradas es de: " + total);

    }

}
