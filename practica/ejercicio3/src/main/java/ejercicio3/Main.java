package ejercicio3;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {
        Rifa r = new Rifa(500);
        // r.reservar("Alan",400);
        r.reservar("Alan",1000);
        r.reservar("Barbara", 2000);
        r.reservar("Grace", 1500);
        System.out.println(r.totalRecaudado());
        r.rifar();
    }
}
