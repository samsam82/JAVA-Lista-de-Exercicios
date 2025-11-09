package SamuelFelix;
import java.util.Scanner;
public class SFL33 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 33. Login com senha usando do...while");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        String senha;

	        do {
	            System.out.print("Digite a senha: ");
	            senha = sc.nextLine();
	            if (!senha.equals("1234"))
	                System.out.println("Senha incorreta!");
	        } while (!senha.equals("1234"));

	        System.out.println("Acesso liberado!");
	        sc.close();
	    }
	}

}
