import java.util.Scanner;

public class Exp66_2 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		String[] items= {
				"みかんジュース",
				"緑茶",
				"コーヒー"
		};
		
		System.out.println("===商品一覧===");
		for(int i=0; i<items.length; i++) {
			System.out.println(i+1+"："+items[i]);
		}
		
		System.out.print("購入番号を入力：");
		String input=sc.nextLine();
		System.out.println();
		
		try {
			int choice = Integer.parseInt(input);
			System.out.println("購入した商品："+items[choice-1]);
		} catch (NumberFormatException e) {
			System.out.println("数字を入力してください");
		} catch (Exception e){
			System.out.println("例外が発生しました");
		}
		
		sc.close();
	}
}
