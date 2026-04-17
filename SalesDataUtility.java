
public class SalesDataUtility {
	
 static double getTotal(double [][]array){
	 double total=0.0;
	 for (int i=0; i<array.length; i++)
	 {
		for (int j=0; j<array[i].length; j++)
		{
			total+=array[i][j];
		}
		
	 }
return total;
}
 static double getAverage(double[][]array){
double average=0.0;
double sum=0;
int count=0;
for(int i =0; i<array.length; i++)
{
	for (int j=0; j<array[i].length; j++)
	{
		sum+=array[i][j];
		count++;
	}
}
average =sum/count;

return average;
}
static double getRowTotal(double[][] array, int row){
double rowTotal=0.0;	
for (int a=0; a<array[row].length; a++)
{
	rowTotal+=array[row][a];
}
return rowTotal;

}
static double getColumnTotal(double[][] array, int col){
double colTotal=0.0;
for (int a=0; a<array.length; a++)
{	if(col<array[a].length) {
	colTotal+=array[a][col];
	}
}
return colTotal;
}
static double getHighestInRow(double[][] array, int row){
double highest=array[row][0];

	for(int j=0; j<array[row].length; j++) {
		if(array[row][j]> highest) {
			highest= array [row][j];
		}
	
}
return highest;
}
static double getLowestInRow(double[][] array, int row){
double lowest=array[row][0];
for(int k=0; k<array[row].length; k++) {
	if(array[row][k]< lowest) {
		lowest= array [row][k];
	}
	}
return lowest;
}
static double getHighestInArray(double[][] array){
double arrayHighest=array[0][0];

for(int i=0; i<array.length; i++)
	
{for (int j=0; j< array[i].length; j++ ) {
	if(array[i][j]> arrayHighest)
	{
		arrayHighest= array[i][j];
	}
	
}
	
	}
return arrayHighest;

}
static double getLowestInArray(double[][] array){
double arrayLowest=array[0][0];
for (int i=0; i< array.length; i++){
	for(int j=0; j< array[i].length; j++) {
		if( array[i][j]< arrayLowest) {
			arrayLowest=array[i][j];
		}
	}
	}
return arrayLowest;
}

}
