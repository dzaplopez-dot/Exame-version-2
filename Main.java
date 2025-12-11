public class Main {

    public static void main(String[] args) {
        GestorReservas gestor = new GestorReservas(4);

        SalaTradicional sala1 = new SalaTradicional("3456", "Avatar", 10000, 120);
        SalaTradicional sala2 = new SalaTradicional("5467", "Titanic", 15000, 110);
        Sala3D salacine1 = new Sala3D("4567", "Love", 11000, 5000);
        Sala3D salacine2 = new Sala3D("8976", "El Grinch", 10000, 5000);


        gestor.agregarReserva(sala1);
        gestor.agregarReserva(sala2);
        gestor.agregarReserva(salacine1);
        gestor.agregarReserva(salacine2);

        gestor.obtenerDetalles();
        gestor.calcularCostoTotal();
    }
}
