import java.util.ArrayList;
import java.util.Scanner;

public class Robot {
    String nombre;
    Integer energia;
    Integer daño;
    Integer reparaciones;

    public Robot(String nombre, Integer energia, Integer daño) {
        this.nombre = nombre;
        this.energia = energia;
        this.daño = daño;
        this.reparaciones = 2;
    }

    public void atacar(Robot robot) {
        Integer vidaFinal = robot.energia - this.daño;
        System.out.print(this.nombre + " ataco a " + robot.nombre + " y le hizo " + this.daño + " de daño y lo dejo a " + vidaFinal + " de vida");
    }
    
    public void reparar() {
        if (reparaciones > 0) {
            energia += 20;
            reparaciones--;

            System.out.print(nombre + " se reparo y ahora tiene " + energia + " de vida"); 
        } else {
            System.out.print(nombre + " ya no tiene reparaciones disponibles");
        }
    }

    public void mostrarEstatus() {
        System.out.println("nombre: " + nombre + "vida: " + energia + "daño: " + daño + " reparaciones: " + reparaciones);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Robot> arena = new ArrayList<>();

        System.out.print("cuantos robots desea agregar?: ");
        Integer cantidad = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < cantidad; i++) {
            System.out.print("robot " + (i + 1));

            System.out.print("nombre: ");
            String nombre = sc.nextLine();

            System.out.print("vida: ");
            Integer energia = sc.nextInt();

            System.out.print("daño: ");
            Integer daño = sc.nextInt();
            sc.nextLine();

            Robot r = new Robot(nombre, energia, daño);
            arena.add(r);
        }

        Integer turno = 1;

        while (arena.size() > 1) {
            System.out.print("-- turno " + turno + " --");

            for(int i = 0; i < arena.size(); i++) {
                System.out.print(i + ", ");
                arena.get(i).mostrarEstatus();
            }

            turno++;
        }

        System.out.print("numero del robot que juega: ");
        Integer jugador = sc.nextInt();

        System.out.print("1. atacar");
        System.out.print("2. reparar");

        System.out.print("opcion: ");
        Integer opcion = sc.nextInt();

        if(opcion == 1) {
            System.out.print("numero del robot que desea atacar: ");
            Integer objetivo = sc.nextInt();

            arena.get(jugador).atacar(arena.get(objetivo));
            
        } else if(opcion == 2) {
            arena.get(jugador).reparar();
        }

        sc.close();
    }


}
