import java.util.Scanner;

public class Exp66_DivisionProgram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String total;
		String people;
		
		try {
			System.out.println("===利用金額と人数を入力してください===");
			System.out.print("利用金額：");
			total=sc.nextLine();
			
			System.out.print("人数：");
			people=sc.nextLine();
			System.out.println();
			System.out.println("入力された金額："+total);
			System.out.println("入力された人数："+people);
			System.out.println();
			
			int result=(Integer.parseInt(total))/(Integer.parseInt(people));
			
			System.out.println("1人あたりの金額："+result+"円");
		} catch (NumberFormatException e) {
			System.out.println("人数と金額は数字で入力してください");
		} catch (ArithmeticException e) {
			System.out.println("人数は0人にできません");
		} catch (RuntimeException e) {
			System.out.println("計算を強制終了します");
		}
	}

}
