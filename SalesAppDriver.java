/*
 * Class: CMSC203 31222
 * Instructor:Ahmed Tarek
 * Description: This program read sales from a file,
 *  calculate totals, averages and min/max values 
 *  and displays and saves the results through a console
 *  and JavaFx interface 
 * Due: 04/16/2026
 * Platform/compiler:Eclipse IDE
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Samuel Eliseo Miranda Zuniga
*/
import java.io.FileNotFoundException;
import java.io.IOException;

public class SalesAppDriver {

	public static void main(String[] args) {
		String inputFile = "salesdata.txt";
        String outputFile = "sales_summary.txt";

        try {
            double[][] data = SalesFileIO.readSalesData(inputFile);

            System.out.println("Data loaded from " + inputFile);
            System.out.printf("Total sales: $%.2f%n", SalesDataUtility.getTotal(data));
            System.out.printf("Average sales: $%.2f%n", SalesDataUtility.getAverage(data));
            System.out.printf("Highest sale: $%.2f%n", SalesDataUtility.getHighestInArray(data));
            System.out.printf("Lowest sale: $%.2f%n", SalesDataUtility.getLowestInArray(data));

            for (int i = 0; i < data.length; i++) {
                System.out.printf("Row %d total: $%.2f%n", i, SalesDataUtility.getRowTotal(data, i));
            }

            int maxCols = 0;
            for (int i = 0; i < data.length; i++) {
                if (data[i].length > maxCols) {
                    maxCols = data[i].length;
                }
            }

            for (int col = 0; col < maxCols; col++) {
                System.out.printf("Col %d total: $%.2f%n", col, SalesDataUtility.getColumnTotal(data, col));
            }

            SalesFileIO.writeSummary(outputFile, data);
            System.out.println("Summary written to " + outputFile);

        } catch (FileNotFoundException e) {
            System.out.println("Error: Input file not found.");
        } catch (IOException e) {
            System.out.println("Error writing summary file.");
        }
    


	}

}
