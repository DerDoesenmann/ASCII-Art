package core;

public class testColors {
    public static void main(){

        //print all supported colors
        for(ColorValues v : ColorValues.values()){
            System.out.println(v);
        }

        //print all red values
        for(ColorValues v : ColorValues.values()){
            System.out.println(v.getRGB());
            //System.out.println(ColorValues.RED.getAnsi() + "Hello World!" + "\u001B[0m");
        }
    } 
}