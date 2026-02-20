public class Auto extends Vehiculo {
    private int puertas;

    public Auto(String marca, int puertas) {
        super(marca);
        this.puertas = puertas;
    }

    public void mostrar() {
        System.out.println("Vehículo: " + marca + " | Puertas: " + puertas);
    }
}