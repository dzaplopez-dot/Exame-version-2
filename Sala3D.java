public class Sala3D extends Reserva {

    private double valorLentes;

    public Sala3D(String codigo, String nombrePelicula, double costoBase, double valorLentes) {
        super(codigo, nombrePelicula, costoBase);
        this.valorLentes = valorLentes;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + "\nEl valor de los lentes es de: $" + valorLentes;
    }

    @Override
    public double calcularCostoTotal() {
        return super.calcularCostoTotal() + valorLentes;
    }
    

}
