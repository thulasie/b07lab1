import java.util.Arrays;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;




class Polynomial{

    private double[] ce;        // array for coefficents and exponents
    private int[] exponents;

    
    public Polynomial(){        // no-arg constructor that sets polynomial to 0

    }



    public Polynomial(double[] ce, int[] exponents){

        this.ce=ce;
        this.exponents=exponents;       

    }



    public Polynomial(File file){

        try{
            BufferedReader input = new BufferedReader(new FileReader(file));
            String line = input.readLine();
            input.close();

            line = line.replace("-", "+-");

            String regex = "[\\+]";

            String[] items = line.split(regex);

            int counter = 0;
            double ce2;
            int e2;
            String regex2 = "x";

            for(String item: items){
                if(!item.isEmpty()){
                    counter = counter + 1;
                }
            }

            ce = new double[counter];
            exponents = new int[counter];


            int indicator = 0;
            for (String item : items) {
                if(item.isEmpty()){
                    continue;
                }

                


                if(item.contains(regex2)){
                    String[] component = item.split(regex2);

                    if(component[0].equals("") || component[0].equals("+")){
                        ce2 = 1.0;
                    } 
                    else if(component[0].equals("-")){
                        ce2 = -1.0;
                    }
                    else{
                        ce2 = Double.parseDouble(component[0]);
                    }
                    if(component.length == 1 || component[1].equals("")){
                        e2 = 1; 
                    } 
                    else{
                        e2 = Integer.parseInt(component[1]);
                    }

                }
                else{
                    ce2 = Double.parseDouble(item); 
                    e2 = 0;
                }

                ce[indicator] = ce2;
                exponents[indicator] = e2;
                indicator = indicator+1;
            }

        }
        catch (IOException e){
            System.out.println("Error");

        }

        //line = line.replace("-", "+-");

        

    }



    public Polynomial add(Polynomial polynomial){ 
        
        
        int maximum = polynomial.ce.length + this.ce.length;
        double[] ce1 = new double[maximum];
        int[] exponents1 = new int[maximum];
    
        int indicator = 0;
        boolean match = false;
        boolean added = false;
        

    
        for(int i=0;i<this.ce.length;i++){


            for(int j=0; j<polynomial.ce.length;j++){
                if(this.exponents[i] == polynomial.exponents[j]){
                    ce1[indicator] = this.ce[i] + polynomial.ce[j];
                    exponents1[indicator] = this.exponents[i];
                    match = true;
                    break;


                }
            }
            if(match==false){ 
                ce1[indicator] = this.ce[i];
                exponents1[indicator] = this.exponents[i];
            }


            indicator = indicator + 1;
        }
    
        for(int j=0;j<polynomial.ce.length; j++){
            for(int k=0; k<indicator; k++){
                if(exponents1[k] == polynomial.exponents[j]){
                    added = true;
                    break;
                }
            }
            if(added==false){

                ce1[indicator] = polynomial.ce[j];
                exponents1[indicator] = polynomial.exponents[j];
                indicator = indicator + 1;
            }
        }

        double[] ceAns = new double[indicator];
        int[] exponentsAns = new int[indicator];
    
        
        for(int i=0; i<indicator; i++){
            ceAns[i] = ce1[i];
            exponentsAns[i] = exponents1[i];

            
        }

        Polynomial answer = new Polynomial(ceAns, exponentsAns);
    
        return answer;


   }




    public double evaluate(double value){           

        
        double result = 0;

        for(int i=0; i< this.exponents.length; i++){
            result += (Math.pow(value, this.exponents[i])) * this.ce[i];

        }


        return result;
    }




    public boolean hasRoot(double value){

        if(evaluate(value)==0){
            return true;
        }

        return false;
    }


    public Polynomial multiply(Polynomial polynomial){

        int answerLen = ce.length + polynomial.ce.length -1;
        double[] c = new double[answerLen];
        int[] e = new int[answerLen];

        for(int i=0; i<answerLen; i++){
            e[i]=i;
        }

        for(int i=0; i<this.ce.length; i++){
            for(int j=0; j<polynomial.ce.length; j++){
                double c2 = this.ce[i] * polynomial.ce[j];
                int e2 = this.exponents[i]+ polynomial.exponents[j];


                for(int k=0; k<answerLen; k++){
                    if(e[k] == e2){
                        c[k] = c[k] + c2;
                        break;
                    }
                    else if((e[k]==0) && (c[k] == 0)){
                        e[k] = e2;
                        c[k] = c2;
                        break;

                    }
                }

            }
        }


        Polynomial result = new Polynomial(c, e);

        return result;



    }

    public void saveToFile(String fileName){

        String str = "";

      

        for(int i=0; i<this.ce.length; i++){
            if((this.exponents[i] != 0) && (this.ce[i] > 0)){
                //array[i]= (Double.toString(ce[i]) + "x" + Integer.toString(exponents[i]));
                str = str + " " + "+" + " " + (Double.toString(this.ce[i]) + "x" + Integer.toString(this.exponents[i]));    
            }
            else if((this.exponents[i] != 0) && (this.ce[i] < 0)){
                str = str + " " + (Double.toString(this.ce[i]) + "x" + Integer.toString(this.exponents[i]));    
            }
            else if((this.exponents[i] == 0) && (this.ce[i] > 0)){
                //array[i] = Double.toString(ce[i]);
                str = str + " " + "+" + " " + Double.toString(this.ce[i]);
            }
            else{
                str = str + Double.toString(this.ce[i]);
            }

        }

        

        try{
            FileWriter file = new FileWriter(fileName);
            file.write(str);
            file.close();  
        }
        catch(IOException e){
            System.out.println("Error.");
        }

        



    }




    //@Override
    public String toString() {
        return Arrays.toString(ce) + Arrays.toString(exponents);
    }



}



