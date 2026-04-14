import java.util.ArrayList;
import java.util.Iterator;

class Personaje {
    private String nombre;
    private int nivel;
    private int hp;

    public Personaje(String nombre, int nivel, int hp) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.hp = hp;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    @Override
    public String toString() {
        return "[Nv." + nivel + "] " + nombre + " | HP:" + hp;
    }
}

class GremioRPG {

    private Personaje[] equipoPrincipal;
    private Personaje[][] dungeon;
    private ArrayList<Personaje> espera;
    private String nombreGremio;

    public GremioRPG(String nombre) {
        this.nombreGremio = nombre;
        this.equipoPrincipal = new Personaje[6];
        this.dungeon = new Personaje[3][3];
        this.espera = new ArrayList<>();
    }

    public boolean unirseAlEquipo(Personaje p) {
        for (int i = 0; i < equipoPrincipal.length; i++) {
            if (equipoPrincipal[i] == null) {
                equipoPrincipal[i] = p;
                System.out.println(p.getNombre() + " se unió al equipo.");
                return true;
            }
        }
        espera.add(p);
        System.out.println(p.getNombre() + " en lista de espera.");
        return false;
    }

    public void colocarEnDungeon(Personaje p, int fila, int col) {
        if (dungeon[fila][col] == null) {
            dungeon[fila][col] = p;
        } else {
            System.out.println("Celda [" + fila + "][" + col + "] ocupada.");
        }
    }

    public void limpiarCaidos() {
        for (int i = 0; i < equipoPrincipal.length; i++) {
            if (equipoPrincipal[i] != null && equipoPrincipal[i].getHp() == 0) {
                System.out.println(equipoPrincipal[i].getNombre() + " ha caído.");
                equipoPrincipal[i] = null;
            }
        }

        Iterator<Personaje> it = espera.iterator();
        while (it.hasNext()) {
            Personaje p = it.next();
            if (p.getHp() == 0) {
                it.remove();
            }
        }
    }

    public void reporteGremio() {
        int activos = 0;
        int hpTotal = 0;

        for (Personaje p : equipoPrincipal) {
            if (p != null) {
                activos++;
                hpTotal += p.getHp();
            }
        }

        System.out.println("\nGREMIO: " + nombreGremio + " ");
        System.out.println("Equipo activo: " + activos + "/6");
        System.out.println("HP total equipo: " + hpTotal);
        System.out.println("En espera: " + espera.size());
    }
    public void imprimirDungeon() {
        System.out.println("\n DUNGEON ");
        for (int i = 0; i < dungeon.length; i++) {
            for (int j = 0; j < dungeon[i].length; j++) {
                if (dungeon[i][j] != null) {
                    System.out.print(dungeon[i][j] + " | ");
                } else {
                    System.out.print("[ vacío ] | ");
                }
            }
            System.out.println();
        }
    }

   
    public double promedioNivel() {
        int suma = 0;
        int count = 0;

        for (Personaje p : equipoPrincipal) {
            if (p != null) {
                suma += p.getNivel();
                count++;
            }
        }

        return count > 0 ? (double) suma / count : 0;
    }
}


public class Main {
    public static void main(String[] args) {

        GremioRPG g = new GremioRPG("Heroes del Norte");

        Personaje p1 = new Personaje("Thor", 10, 120);
        Personaje p2 = new Personaje("Merlin", 8, 90);
        Personaje p3 = new Personaje("Legolas", 9, 100);
        Personaje p4 = new Personaje("Frodo", 5, 70);
        Personaje p5 = new Personaje("Gandalf", 15, 150);
        Personaje p6 = new Personaje("Aragorn", 12, 130);
        Personaje p7 = new Personaje("Gimli", 7, 110);
        Personaje p8 = new Personaje("Boromir", 6, 95);

        g.unirseAlEquipo(p1);
        g.unirseAlEquipo(p2);
        g.unirseAlEquipo(p3);
        g.unirseAlEquipo(p4);
        g.unirseAlEquipo(p5);
        g.unirseAlEquipo(p6);
        g.unirseAlEquipo(p7);
        g.unirseAlEquipo(p8);

        g.colocarEnDungeon(p1, 0, 0);
        g.colocarEnDungeon(p2, 1, 1);
        g.colocarEnDungeon(p3, 2, 2);
        g.colocarEnDungeon(p4, 0, 2);

        p1.setHp(0);
        p2.setHp(0);

        g.limpiarCaidos();
        g.reporteGremio();
        g.imprimirDungeon();

        System.out.println("Promedio de nivel: " + g.promedioNivel());
    }
}