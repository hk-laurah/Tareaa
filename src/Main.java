public class Main {
    public static void main(String[] args) {
        Motor v8 = new Motor("V8");
        Auto miAuto = new Auto("Ford", 2);

        miAuto.mostrar();
        System.out.println("Equipado con motor: " + v8.getTipo());
    }
}











