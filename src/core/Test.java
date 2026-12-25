package core;

import org.jline.jansi.AnsiConsole;

public class Test {
    public static void main(String[] args) {
        AnsiConsole.systemInstall();

        System.out.println("\u001B[31mRot\u001B[0m");
        System.out.println("\u001B[32mGrün\u001B[0m");

        AnsiConsole.systemUninstall();
    }
}