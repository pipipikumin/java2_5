
public class Exp5_2 {

	public static void main(String[] args) {
		if(args.length<3) {
			System.out.println("整数を3つ指定してください");
			System.out.println("プログラムを終了します");
			return;
			
		}
		int arg;
		int sum=0;
		
		for(int i=0; i<args.length; i++) {
			arg = Integer.parseInt(args[i]);
			sum = sum + arg;
		}
		System.out.println("合計は："+sum+"です。");
	}

}
