public class SalaTradicional extends Reserva {
    
    private int duracionMin;

    public SalaTradicional(String codigo, String nombrePelicula, double costoBase, int duracionMin) {
        super(codigo, nombrePelicula, costoBase);
        this.duracionMin = duracionMin;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + "\nLa duración de la pelicula es de: " + duracionMin + " Min";
    }

    @Override
    public double calcularCostoTotal() {
        return super.calcularCostoTotal();
    }


}
