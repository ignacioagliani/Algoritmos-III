package ejercicio3;

public class Main {
    public static void main(String[] args) {
        Rifa r = new Rifa(500);
        // r.reservar("Alan",400);
        System.out.println(r.reservar("Alan",1000));
        System.out.println(r.reservar("Barbara", 2000));
        System.out.println(r.reservar("Grace", 1500));
        System.out.println(r.totalRecaudado());
        System.out.println(r.rifar());
    }
}
