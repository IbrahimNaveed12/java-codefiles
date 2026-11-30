import java.util.Scanner;
import java.util.Arrays;
public class main
{
	public static void main(String[] args)
	{
		Scanner obj = new Scanner (System.in);
		String[] names = new String[3];
		String[] items = new String[3];
		int[] quantitys = new int[3];
		double[] bills = new double[3];
		String name;
		String item;
		int quantity;
		double bill;
		int count = 0;
		for (int i = 0; i < names.length ; i++)
		{
			System.out.print("Please enter the Customer Name : ");
			name = obj.nextLine();
			names[i] = name;
			
			System.out.print("Dear " + names[i] + " What you want to purchase : ");
			item = obj.nextLine();
			items[i] = item;
			System.out.print("Enter Quantity of " + items[i] + " You want to Purchase : " );
			quantity = obj.nextInt();
			quantitys[i] = quantity;
			System.out.print("Enter Total Bill of " + items[i] + " Please! : " );
			bill = obj.nextDouble();
			bills[i] = bill;
			obj.nextLine();
			if (bill > 500)
			{
				(bill * (10/100))
			count ++
			}
		}
		
		double[] backup = new double[bills.length];
		System.arraycopy(bills, 0, backup, 0, bills.length);
		bills[0] = 500;
		System.out.println("Updated Original Bills: " + Arrays.toString(bills));
		System.out.println("Saved Backup Bills: " + Arrays.toString(backup));
		bills[0] = backup[0];
		System.out.println("The number of bills that are greater than this threshold of 500 are " +count);
	}
}