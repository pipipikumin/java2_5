import java.util.Random;
import java.util.Scanner;

public class Exp5_3 {
	public static void main(String[] args) {
		System.out.println("サイコロを振りますか？");
		System.out.println("振る（Y）　振らない（N）");
		
		Scanner scanner = new Scanner(System.in);
		String moji = scanner.nextLine();
		
		if(moji.equals("Y")) {
			Random random = new Random();
			int randomValue = random.nextInt(6)+1;
			System.out.println("出た目は"+randomValue+"です。");
			
			
		}else if(moji.equals("N")) {
			System.out.println("サイコロを振らずに終了します。");
			
		}else {
			System.out.println("YかNを入力してください");
			
		}
		scanner.close();
	}

}
