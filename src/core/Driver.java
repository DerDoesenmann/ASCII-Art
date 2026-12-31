package core;

//import org.fusesource.jansi.AnsiConsole; // jansi 2.x
import java.io.IOException;
import org.jline.jansi.AnsiConsole;
// & "C:\Program Files\Java\jdk-25\bin\java.exe" --enable-native-access=ALL-UNNAMED -cp ".;lib\jansi-4.7.1.jar" Test

public class Driver {
    public static void main(String[] args) {
        if(args.length == 0){
            System.out.println("No arguments given! Enter filename (+ processing driver)[optional]");
            return;
        }

        ImageToAscii asciiImage = new ImageToAscii(args[0]);
        //ColorType colorMode = (args.length > 2) ? args[2] : ColorType.NONE;
        ProcessingDriver driver;
        ColorType colorMode;

        if(args.length < 2){
            asciiImage.printAsciiMatrix();
            System.out.println("No processing driver given -> printed regular black and white matrix");
            return;
        }

        try{
            driver = ProcessingDriver.valueOf(args[1].toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Unknown processing driver: " + args[1]);
            return;
        }

        if(args.length > 2){
            try{
                colorMode = ColorType.valueOf(args[2].toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Unknow color mode: " + args[2]);
                return;
            }
        } else {
            colorMode = ColorType.NONE;
        }

        if(driver == ProcessingDriver.JANSI){
            try{
                System.out.println("Processing mode: JANSI");
                System.out.println("Color mode: " + colorMode);

                AnsiConsole.systemInstall();

                if(colorMode == ColorType.SINGLE){
                    asciiImage.printAsciiMatrixColor(driver);
                } else if(colorMode == ColorType.MIXED){
                    asciiImage.printAsciiMatrixFullColored(driver);
                } else if(colorMode == ColorType.NONE){
                    asciiImage.printAsciiMatrix();
                } else {
                    System.out.println("Error occured while trying to print in color-mode");
                }
            } finally {
                AnsiConsole.systemUninstall();
            }
        } else if (driver == ProcessingDriver.RAW){
            System.out.println("Processing mode: RAW");
            asciiImage.printAsciiMatrixColor(driver);
        }
    }

    /// Several print methods for raw mode
    ///

    // /!\ no consideration of special chars like e.g.{&, |, <, >}
    public static void printC_echo(String s){
        try{
            new ProcessBuilder("cmd", "/c", "echo " + s).inheritIO().start().waitFor();
        } catch (InterruptedException|IOException e){
            throw new RuntimeException(e);
        }
    }

    // TODO not workable due to closed stream while injecting new data
    public static void printC_more(String s){
        try{
            Process p = new ProcessBuilder("cmd", "/c", "more").inheritIO().start();

            p.getOutputStream().write((s + System.lineSeparator()).getBytes());
            p.getOutputStream().close();
            p.waitFor();
        } catch (InterruptedException|IOException e){
            throw new RuntimeException(e);
        }
    }

    // just prints the ANSI escape sequences to the terminal => might not display real color on several windows versions
    public static void printC_raw(String s){
        System.out.print(s);
    }
}
