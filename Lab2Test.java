import java.util.Arrays;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;



public class Lab2Test {

    

    public static void main(String[] args){

        double[] ce = {3, 2, 5, 6};
        int[] exponents = {3, 2, 1, 0};

        


        //String[] array = new String[ce.length]; 

        String str = "";

        //  3x^3 + 2x^2 + 5x + 6:
            // [3, 2, 5, 6]
            // [3, 2, 1, 0]

        for(int i=0; i<ce.length; i++){
            if((exponents[i] != 0) && (ce[i] > 0)){
                //array[i]= (Double.toString(ce[i]) + "x" + Integer.toString(exponents[i]));
                str = str + " " + "+" + " " + (Double.toString(ce[i]) + "x" + Integer.toString(exponents[i]));    // for positive numbers, adding the "+"
            }
            else if((exponents[i] != 0) && (ce[i] < 0)){
                str = str + " " + (Double.toString(ce[i]) + "x" + Integer.toString(exponents[i]));    // for negative numbers
            }
            else if((exponents[i] == 0) && (ce[i] > 0)){
                //array[i] = Double.toString(ce[i]);
                str = str + " " + "+" + " " + Double.toString(ce[i]);
            }
            else{
                str = str + Double.toString(ce[i]);
            }

        }

        
        System.out.println(str);

        try{
            FileWriter file = new FileWriter("yes!Girl.txt");
            file.write(str);
            file.close();  // must close manually
            System.out.println("Successfully wrote to the file.");
          }
          catch(IOException e){
            System.out.println("An error occurred.");
            //e.printStackTrace();
          }

        



    }
    
}
