import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[10];


        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º nome: ");
            nomes[i] = sc.nextLine();
        }

        System.out.print("digite um nome para buscar: ");
        String novoNome = sc.nextLine();

        boolean achei = false;
        for (String nome : nomes) {
            if (nome.equalsIgnoreCase(novoNome)) {
                achei = true;
                break;
            }
        }

        if (achei) {
            System.out.println("achei");
        } else {
            System.out.println("não achei");
        }

        sc.close();
    }
}
