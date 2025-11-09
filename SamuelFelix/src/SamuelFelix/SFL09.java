package SamuelFelix;
import java.util.Scanner;
import java.util.Arrays;
public class SFL09 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 09. Ordem crescente");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int[] nums = new int[3];

	        for (int i = 0; i < 3; i++) {
	            System.out.print("Digite o " + (i + 1) + "º número: ");
	            nums[i] = sc.nextInt();
	        }

	        Arrays.sort(nums);

	        System.out.println("Ordem crescente: " + nums[0] + ", " + nums[1] + ", " + nums[2]);

	        sc.close();
	    }
	}

}
