package SamuelFelix;
import java.util.Scanner;
public class SFL08 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 08. Login simples");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Usuário: ");
	        String user = sc.nextLine();

	        System.out.print("Senha: ");
	        String senha = sc.nextLine();

	        if (user.equals("admin") && senha.equals("1234"))
	            System.out.println("Login bem-sucedido!");
	        else
	            System.out.println("Usuário ou senha incorretos.");

	        sc.close();
	    }
	}

}
