

public class Driver {
    public static void main(String [] args) {
        

        // Polynomial #1: 6x^2 + 4x + 2 + 4x^3
        double[] ce1 = {6, 4, 2, 4};
        int[] ex1 = {2, 1, 0, 3};
        Polynomial p1 = new Polynomial(ce1, ex1);

        // Polynomial #2: 3x - 6
        double[] ce2 = {3, -6};
        int[] ex2 = {1, 0};
        Polynomial p2 = new Polynomial(ce2, ex2);

        // Polynomial #3: 4x^2 + 2x
        double[] ce3 = {4, 2};
        int[] ex3 = {2, 1};
        Polynomial p3 = new Polynomial(ce3, ex3);

        // Adding Polynomial #1 and Polynomial #2:
            // resulting polynomial should be: [6.0, 4.0, 7.0, -4.0][2, 3, 1, 0]       // doesn't work
        Polynomial sum = p1.add(p2);
        System.out.println("The sum of p1 and p2 is: " + sum);



        // Multiplying Polynomial #2 and Polynomial #3:
            // resulting polynomial should be: [12.0, -12.0, -18.0][3, 1, 2]
        Polynomial product = p2.multiply(p3);
        System.out.println("The product of p2 and p3 is: " + product);


        // Evaluating the product from above when value = 3:
            // resulting double value should be: 126.0
        System.out.println("The result is: " + product.evaluate(3)); 


        // Checking if when value = 8, Polynomial #1 has a root:
            // result should be: Not a root.
        if(p1.hasRoot(8)){
            System.out.println("A root.");
        }
        else{
            System.out.println("Not a root.");
        }


        // Saving Polynomial #3 into a txt file titled "Polynomial.txt"
            // result should be: "File saved." output printed and  + 4.0x2 + 2.0x1 on file.
        p3.saveToFile("Polynomial.txt");
        System.out.println("File saved.");
        






        

        
    }
}