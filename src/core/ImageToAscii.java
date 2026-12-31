package core;
import java.awt.Color;

public class ImageToAscii {

    // `^\”,:;Il!i~+_-?][}{1)(|\\/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$
    private ImageProcessor processor;
    private static final String ASCIICHARS = "`^\",:;Il!i~+_-?][}{1)(|\\/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$";

    public ImageToAscii(String imgFullPath){
        processor = new ImageProcessor(imgFullPath);
    }

    //Print ASCII Art
    public void printAsciiMatrix(){
        char[][] pxs = setAsciiMatrix(processor.getBrightnessMatrix());

        //loop through each ascii char in matrix
        for(int i=0; i<pxs.length; i++){
            for(int j=0; j<pxs[0].length; j++){
                for(int k=0; k<3;k++){
                    System.out.print(pxs[i][j]); //print ascii letter
                }
            }
            System.out.println(); //next line
        }
    }

    
    //Print ASCII Art in Color
    public void printAsciiMatrixColor(ProcessingDriver driver){
        char[][] pxs = setAsciiMatrix(processor.getBrightnessMatrix());

        //loop through each ascii char in matrix
        for(int i=0; i<pxs.length; i++){
            
            StringBuilder line = new StringBuilder();

            for(int j=0; j<pxs[0].length; j++){
                for(int k=0; k<3;k++){

                    switch(driver){
                        case JANSI:
                            System.out.print(ANSIColor.getColor(Color.GREEN) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using jansi lib
                            break;
                        case RAW:
                            line.append(ANSIColor.getColor(Color.GREEN)).append(pxs[i][j]).append(ANSIColor.ANSI_RESET);
                            //Driver.printC(ANSIColor.getColor(Color.GREEN) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using driver method without jansi lib
                            break;
                        default:
                            System.out.println("Unknown driver parameter by using color mode: " + driver);
                            break;
                    }
                    /* 
                    if(driver == ProcessingDriver.JANSI){
                        System.out.print(ANSIColor.getColor(Color.GREEN) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using jansi lib
                    } else if(driver == ProcessingDriver.RAW){
                        Driver.printC(ANSIColor.getColor(Color.GREEN) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using driver method without jansi lib
                    } else {
                        System.out.println("Unknown driver parameter by using color mode: " + driver);
                    }*/
                }
            }
            if(driver == ProcessingDriver.RAW){
                Driver.printC_more(line.toString()); // TODO: switch-case processing of raw selection with different print methods in Driver
            } else {
                System.out.println();
            }
        }
    }

    //Print ASCII Art with mixed colors
    public void printAsciiMatrixFullColored(ProcessingDriver driver){
        char[][] pxs = setAsciiMatrix(processor.getBrightnessMatrix());
        ColorValues[][] pxColors = processor.getColorMatrix();

        //loop through each ascii char in matrix
        for(int i=0; i<pxs.length; i++){
            
            StringBuilder line = new StringBuilder();

            for(int j=0; j<pxs[0].length; j++){
                for(int k=0; k<3;k++){

                    ColorValues c = pxColors[i][j];

                    switch(driver){
                        case JANSI:
                            System.out.print(ANSIColor.getColor(c) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using jansi lib
                            break;
                        case RAW:
                            line.append(ANSIColor.getColor(c)).append(pxs[i][j]).append(ANSIColor.ANSI_RESET);
                            //Driver.printC(ANSIColor.getColor(Color.GREEN) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using driver method without jansi lib
                            break;
                        default:
                            System.out.println("Unknown driver parameter by using color mode: " + driver);
                            break;
                    }
                    /*
                    if(driver == ProcessingDriver.JANSI){
                        System.out.print(ANSIColor.getColor(Color.GREEN) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using jansi lib
                    } else if(driver == ProcessingDriver.RAW){
                        Driver.printC(ANSIColor.getColor(Color.GREEN) + pxs[i][j] + ANSIColor.ANSI_RESET); //print ascii letter using driver method without jansi lib
                    } else {
                        System.out.println("Unknown driver parameter by using color mode: " + driver);
                    }*/
                }
            }
            if(driver == ProcessingDriver.RAW){
                Driver.printC_more(line.toString()); // TODO: switch-case processing of raw selection with different print methods in Driver
            } else {
                System.out.println();
            }
        }
    }


    //Create ascii matrix based on given brightness matrix
    private static char[][] setAsciiMatrix(int[][] brightnessMatrix){
        char[][] asciiMatrix = new char[brightnessMatrix.length][];
        int rowCount = 0;

        //loop through each brightness value in brightness matrix
        for(int[] row : brightnessMatrix){
            char[] asciiRow = new char[row.length];
            int cellCount = 0;

            for(int cell : row){
                asciiRow[cellCount] = convertToAscii(cell);
                cellCount++;
            }
            asciiMatrix[rowCount] = asciiRow;
            rowCount++;
        }
        return asciiMatrix;
    }

    //Convert brightness value to proper ascii char
    private static char convertToAscii(int brightnessValue){
        char asciiValue;
        int asciiIndex;

        //scale brightness value to an index in the allowed ASCII characters string
        asciiIndex = (int) ((ASCIICHARS.length() /2 /* oder -1 -> größer */) * (brightnessValue / 255.0));
        //use the index above to get proper ascii char from allowedChar String
        asciiValue = ASCIICHARS.charAt(asciiIndex);
     
        return asciiValue; 
    }
}