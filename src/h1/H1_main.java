package h1;

public class H1_main {
	  public static void main(String[] args) {
		
		  int[] myArray = {5, 6, 7, 10};
		  int[] reversed = new int[myArray.length];  

		  for (int i = 0; i < myArray.length; i++) {
	            reversed[i] = myArray[myArray.length - 1 - i];
	        }
		  for (int value : reversed) {
	            System.out.print(value + " ");
		  }
	  }
}
