public class Main {
    public static void main(String[] args) {

        Caneta c1 = new Caneta("Azul", "Bic", 0.7f, true);
        Caneta c2 = new Caneta("Preto", "Pilot", 0.5f, false);

        System.out.println("Minha caneta é: ");
        System.out.print(c1.getMarca() + " ");
        System.out.print(c1.getCor() + " ");
        System.out.println(c1.getPonta() + " ");
        System.out.println(c1.escrever());
        System.out.println(" ");

        System.out.println("Minha caneta é: ");
        System.out.print(c2.getMarca() + " ");
        System.out.print(c2.getCor() + " ");
        System.out.println(c2.getPonta() + " ");
        System.out.println(c2.escrever());
    }
}