package ejercicio1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TanqueAgua t = new TanqueAgua(50);
        t.agregarAgua(20);
        t.sacarAgua(10);
        System.out.println(t.cantidadAgua());
        System.out.println(t);
        // t.sacarAgua(15);
        // t.agregarAgua(45);
    }
}
