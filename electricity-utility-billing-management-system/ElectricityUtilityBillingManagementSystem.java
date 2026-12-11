import java.util.Scanner;
public class ElectricityUtilityBillingManagementSystem
{
	public static double calculateBaseBill(int units, String category)
	{
	double bill;
	if (category.equals("domestic"))
	{
		if (units <= 100)
		{
			bill = units * 15;
		}
		else if (units > 100 && units <= 300)
		{
			bill = (100 * 15) + ((units - 100) * 25);
		}
		else
		{
			bill = (100 * 15) + (200 * 25) + (units - 300) * 35;
		}
	}
	else
	{
		if (units <= 100)
		{
			bill = units * 25;
		}
		else if (units >= 100 && units <= 300)
		{
			bill = (100 * 25) + ((units - 100) * 35);
		}
		else
		{
			bill = (100 * 25) + (200 * 35) + (units - 300) * 50;
		}
	}
		return bill;
	}
	public static double calculateFinalBill(double baseBill, int units)
	{
		double finalbill;
		finalbill = baseBill + (baseBill * 10.0/100);
		if(units > 500)
		{
			finalbill = finalbill + 1500;
		}
	return finalbill;
	}
	public static void displayFinalSummary(
        String officerName,
        String category,
        int totalBlocks,
        int totalHouses,
        int highConsumptionHouses,
        int totalUnits,
        double totalRevenue,
        double highestBill)
		{

    System.out.println("\n========== FINAL BILLING SUMMARY ==========");
    System.out.println("Billing Officer : " + officerName);
    System.out.println("Category        : " + category.toUpperCase());
    System.out.println("Total Blocks    : " + totalBlocks);
    System.out.println("Total Houses    : " + totalHouses);
    System.out.println("High Usage (>500): " + highConsumptionHouses);
    System.out.println("Total Units     : " + totalUnits);
    System.out.printf("Total Revenue   : PKR %.2f%n", totalRevenue);
    System.out.printf("Highest Bill    : PKR %.2f%n", highestBill);
    System.out.println("============================================");
		}
	public static void main(String[] args)
	{
		Scanner obj = new Scanner (System.in);
		System.out.print("Enter the billing officer's full name : ");
		String name = obj.nextLine().trim().toUpperCase();
		String category;

		do
		{
		System.out.print("Enter your category either Domestic or Commercial : ");
		category = obj.nextLine().trim().toLowerCase();
		}while(!category.equals("domestic") && !category.equals("commercial") );
		int blocks;
		do
		{
		System.out.print("Enter the number of residential blocks to process (1–5) : ");
		blocks = obj.nextInt();

		}while(blocks < 1 || blocks > 5);

		int houses;
		String MtrID;
		int units = 0;
		double baseBill;
		double finalbill = 0.0;
		int totalHouses = 0;
		int highConsumptionHouses = 0;
		int totalUnits = 0;
		double totalRevenue = 0.0;
		double highestBill = 0.0;

		for (int i = 0; i < blocks ; i++)
		{
			int blockUnits = 0;
			double blockBill = 0.0;

			do
				{
				System.out.println("Enter the number of houses (1–10)");
				houses = obj.nextInt();
				obj.nextLine();
				}while (houses < 1 || houses > 10);
			for (int j = 0; j < houses; j++)
			{
				System.out.println("Enter your meter id : ");
				MtrID = obj.nextLine();
				do
				{
					System.out.println("Enter the Number of Units consumed(0–2000)");
					units = obj.nextInt();
					obj.nextLine();
				}while(units < 0 || units > 2000);
				baseBill = calculateBaseBill(units,category);
				finalbill = calculateFinalBill(baseBill, units);
				System.out.println("MTR ID: " + MtrID);
				System.out.printf("Base Bill: PKR %.2f%n", baseBill);
				System.out.printf("Final Bill: PKR %.2f%n", finalbill);

				blockUnits = blockUnits + units;
				blockBill = blockBill + finalbill;
				totalHouses++;
				totalUnits = totalUnits + units;
				totalRevenue = totalRevenue + finalbill;
				if (units > 500)
				{
					highConsumptionHouses++;
				}
				highestBill = Math.max(highestBill, finalbill);
			}
			System.out.println("Units consumed by block " + (i + 1) + ": " + blockUnits);
			System.out.printf("Final Bill of block %d: PKR %.2f%n", (i + 1), blockBill);
		}

		displayFinalSummary(
			name,
			category,
			blocks,
			totalHouses,
			highConsumptionHouses,
			totalUnits,
			totalRevenue,
			highestBill
		);

	}
}