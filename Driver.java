import org.jline.jansi.AnsiConsole;

enum ProcessingDriver{
    JANSI, RAW
}

public class Driver {
    public static void main(String[] args) {
        ImageToAscii asciiImage = new ImageToAscii(args[0]);

        AnsiConsole.systemInstall();
        asciiImage.printAsciiMatrixColor();
        AnsiConsole.systemUninstall();
    }
}
