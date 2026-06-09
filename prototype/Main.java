package prototype;

public class Main {
    public static void main(String[] args) {
        Personagem base = new Personagem("Guerreiro Base", "Guerreiro", 1, 100, 15);

        System.out.println("=== Personagem Base ===");
        System.out.println(base);
        System.out.println();

        Personagem clone1 = base.clone();
        Personagem clone2 = base.clone();
        Personagem clone3 = base.clone();

        clone1.setNome("Fernando");
        clone2.setNome("Aline");
        clone3.setNome("Digo");

        System.out.println("=== Personagens Clonados ===");
        System.out.println(clone1);
        System.out.println(clone2);
        System.out.println(clone3);
    }
}