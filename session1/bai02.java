import java.util.Scanner;


class bai02
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
        System.out.println("chieu dai");
        int cd = sc.nextInt();
        System.out.println("chieu rong");
        int cr = sc.nextInt();
        int cv = (cd + cr)*2;
        int dt = cd*cr;

        System.out.println("chu vi hcn = " + cv + ", dien tich = " + dt + ", canh nho = " + Math.min(cd, cr));
        sc.close();

	}
}