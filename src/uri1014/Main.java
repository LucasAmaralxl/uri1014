package uri1014;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		int dis;
		double com, res;
		
		dis = sc.nextInt();
		com = sc.nextDouble();
		
		res = dis / com;
		
		System.out.printf("%.3 km/l",res);
		
		sc.close();

	}

}
