package SamuelFelix;
import java.util.Scanner;
public class SFL30 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 30. Menu até escolher sair");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int opcao = 0;

	        while (opcao != 3) {
	            System.out.println("\nMenu:");
	            System.out.println("1 - Dizer olá");
	            System.out.println("2 - Mostrar hora");
	            System.out.println("3 - Sair");
	            System.out.print("Escolha: ");
	            opcao = sc.nextInt();

	            if (opcao == 1)
	                System.out.println("Olá, Samuel!");
	            else if (opcao == 2)
	                System.out.println("Hora atual: " + java.time.LocalTime.now());
	            else if (opcao != 3)
	                System.out.println("Opção inválida!");
	        }

	        System.out.println("Programa encerrado!");
	        sc.close();
	    }
	}

}
