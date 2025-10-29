import java.util.Scanner;
public class Dropki {

	public static void main(String[] args) {
		int n1, n2, n1prim, n2prim;
		Scanner tastatura=new Scanner(System.in);
		System.out.println("Vnesete broitel: ");
		n1=tastatura.nextInt();
		System.out.println("Vnesete imeniteli: ");
		n2=tastatura.nextInt();
		n1prim=n1;
		n2prim=n2;
		while(n1!=n2) {
			if(n1>n2) {
				n1=n1-n2;
			}else {
				n2=n2-n1;
			}
		}
		int nzd=n1;
		System.out.println("\n NZD na broevite e "+nzd);
		System.out.println("Skratenata dropka e: " + n1prim/nzd / +nzd );
	}

}