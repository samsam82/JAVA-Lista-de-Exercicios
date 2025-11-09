package SamuelFelix;
import java.util.Scanner;
public class SFL37 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 37. Menu interativo com do...while");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int opcao;

	        do {
	            System.out.println("\nMenu:");
	            System.out.println("1 - Dizer Olá");
	            System.out.println("2 - Mostrar data");
	            System.out.println("3 - Sair");
	            System.out.print("Escolha: ");
	            opcao = sc.nextInt();

	            switch (opcao) {
	                case 1 -> System.out.println("Olá, Samuel!");
	                case 2 -> System.out.println("Data atual: " + java.time.LocalDate.now());
	                case 3 -> System.out.println("Saindo...");
	                default -> System.out.println("Opção inválida!");
	            }
	        } while (opcao != 3);

	        sc.close();
	    }
	}

}
