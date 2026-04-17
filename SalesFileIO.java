import java.io.*;
import java.util.*;

public class SalesFileIO {


public static double[][] readSalesData(String filename) throws FileNotFoundException{
	
	Scanner scan = new Scanner(new File(filename));
	
	ArrayList<double[]> row= new ArrayList<>();
	
	while (scan.hasNextLine()){
		String line= scan.nextLine();
		Scanner lineScanner= new Scanner(line);
		
		ArrayList<Double> col= new ArrayList<>();
	if(!line.equals(null))	{
	while (lineScanner.hasNextDouble()) {
		col.add(lineScanner.nextDouble());
	}
	}
	double[] rows = new double[col.size()];
	for (int i=0; i<col.size(); i++)
	{
		rows[i]=col.get(i);
	}
	if(col.size()>0) {
	row.add(rows);
	}
	lineScanner.close();
	}
	double[][]data = new double[row.size()][];
	for (int i=0; i<row.size(); i++) {
		data[i]=row.get(i);
	
	}
	
	
	
	return data;
}



public static void writeSummary(String filename, double[][] data) throws IOException{
	try (PrintWriter output = new PrintWriter(filename)){
		output.printf("===============================================\n");
		output.printf("Sales Summary: \n");
		output.printf("===============================================\n");
		output.println();
		output.printf(String.format("Total sales: $%.2f%n", SalesDataUtility.getTotal(data)));
		output.printf(String.format("Average sales: $%.2f%n", SalesDataUtility.getAverage(data)));
		//For rows
		for (int i=0; i< data.length; i++) {
			output.printf(String.format("Row %d total: $%.2f%n", i ,SalesDataUtility.getRowTotal(data, i)));
		}
		output.println();
		//For columns
		int maxCols=0;
		for(int i=0; i<data.length; i++) {
			if(data[i].length>maxCols) {
				maxCols=data[i].length;
			}
		}
		for (int j=0; j< maxCols; j++) {
		output.printf(String.format("Col %d total: $%.2f%n", j ,SalesDataUtility.getColumnTotal(data, j)));
			}
			
	}
	catch(FileNotFoundException e){
		System.out.println("File not found: " + filename);
	}
}
}
