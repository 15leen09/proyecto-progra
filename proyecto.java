import java.util.Scanner;

// Clase abstracta
abstract class Personaje {

    // Estados
    protected int ataque;
    protected int vida;
    protected int escudo;
    protected String arma;

    // Constructor
    public Personaje(int ataque, int vida, int escudo, String arma) {
        this.ataque = ataque;
        this.vida = vida;
        this.escudo = escudo;
        this.arma = arma;
    }

    // Métodos

    public int atacar() {
        int daño = ataque + (int)(Math.random() * 10);
        return daño;
    }

    public void curarse() {
        int cura = 20;
        vida += cura;
        if (vida > 100) vida = 100;
        System.out.println("Se curó " + cura + " puntos.");
    }

    public void esconderse() {
        escudo += 10;
        System.out.println("Se escondió. Escudo aumentado.");
    }

    public int poderCamuflaje() {
        int daño = ataque * 2;
        System.out.println("¡Ataque con camuflaje!");
        return daño;
    }

    public void recibirDaño(int daño) {
        int dañoReal = daño - escudo;
        if (dañoReal < 0) dañoReal = 0;

        vida -= dañoReal;
        if (vida < 0) vida = 0;

        escudo = 0; // se reinicia
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public int getVida() {
        return vida;
    }
}

// Clase heredada
class Jugador extends Personaje {

    public Jugador(int ataque, int vida, int escudo, String arma) {
        super(ataque, vida, escudo, arma);
    }
}

// Clase principal
public class proyecto {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Personaje jugador = new Jugador(20, 100, 5, "Espada");
        Personaje enemigo = new Jugador(18, 100, 5, "Garras");

        while (jugador.estaVivo() && enemigo.estaVivo()) {

            System.out.println("\n--- TU TURNO ---");
            System.out.println("1. Atacar");
            System.out.println("2. Curarse");
            System.out.println("3. Esconderse");
            System.out.println("4. Camuflaje");

            int opcion = sc.nextInt();

            switch (opcion) {

                case 1 -> {
                    int daño = jugador.atacar();
                    enemigo.recibirDaño(daño);
                    System.out.println("Atacaste con " + daño);
                }

                case 2 -> jugador.curarse();

                case 3 -> jugador.esconderse();

                case 4 -> {
                    int daño = jugador.poderCamuflaje();
                    enemigo.recibirDaño(daño);
                }

                default -> System.out.println("Opción inválida");
            }

            if (!enemigo.estaVivo()) break;

            // Turno enemigo
            System.out.println("\n--- TURNO ENEMIGO ---");

            int accion = (int)(Math.random() * 4) + 1;

            switch (accion) {

                case 1 -> {
                    int daño = enemigo.atacar();
                    jugador.recibirDaño(daño);
                    System.out.println("El enemigo ataca con " + daño);
                }

                case 2 -> enemigo.curarse();

                case 3 -> enemigo.esconderse();

                case 4 -> {
                    int daño = enemigo.poderCamuflaje();
                    jugador.recibirDaño(daño);
                }
            }

            System.out.println("\nVida jugador: " + jugador.getVida());
            System.out.println("Vida enemigo: " + enemigo.getVida());
        }

        if (jugador.estaVivo()) {
            System.out.println("¡Ganaste!");
        } else {
            System.out.println("Perdiste...");
        }

        sc.close();
    }
}