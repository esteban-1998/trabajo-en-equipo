

public class objvehiculo {
    private String tipo;
    private String marca;
    private int cilindraje;
    private int numCelda;
    private double pagoActual;
    private double pagoAnterior;
    public objvehiculo() {
    }
    public objvehiculo(String tipo, String marca, int cilindraje, int numCelda, double pagoActual,
            double pagoAnterior) {
        this.tipo = tipo;
        this.marca = marca;
        this.cilindraje = cilindraje;
        this.numCelda = numCelda;
        this.pagoActual = pagoActual;
        this.pagoAnterior = pagoAnterior;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public int getCilindraje() {
        return cilindraje;
    }
    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }
    public int getNumCelda() {
        return numCelda;
    }
    public void setNumCelda(int numCelda) {
        this.numCelda = numCelda;
    }
    public double getPagoActual() {
        return pagoActual;
    }
    public void setPagoActual(double pagoActual) {
        this.pagoActual = pagoActual;
    }
    public double getPagoAnterior() {
        return pagoAnterior;
    }
    public void setPagoAnterior(double pagoAnterior) {
        this.pagoAnterior = pagoAnterior;
    } 



    
}
