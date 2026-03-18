package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Parser {

    private Scanner scanner;
    private String currentCommand;

    Parser(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        scanner = new Scanner(file);

    }

    String getCurrentCommand(){
        return currentCommand;
    }

    boolean hasMoreCommands() throws FileNotFoundException {
        return scanner.hasNextLine();
    }

    void advance() throws FileNotFoundException {
        if(hasMoreCommands()){
            currentCommand = scanner.nextLine();
        }

        int commentIndex = currentCommand.indexOf("//");
        if (commentIndex != -1) {
            currentCommand = currentCommand.substring(0, commentIndex);
        }

        currentCommand = currentCommand.trim();

        if(currentCommand.isEmpty() || currentCommand.startsWith("//")){
            currentCommand = null;
        }

    }

    CommandType commandType() {
        if (currentCommand.startsWith("@")) {
            return CommandType.A_COMMAND;
        }
        else if (currentCommand.startsWith("(") && currentCommand.endsWith(")")) {
            return CommandType.L_COMMAND;
        }
        else {
            return CommandType.C_COMMAND;
        }
    }

    String symbol(){
        String symbol = null;
       if (commandType() == CommandType.A_COMMAND ) {
           symbol = currentCommand.substring(1);
       }
       else if (commandType() == CommandType.L_COMMAND) {
           symbol = currentCommand.substring(1, currentCommand.length()-1);
       }
       return symbol;
    }

    String dest()  throws FileNotFoundException {
        int eqIndex = currentCommand.indexOf('=');

        if (eqIndex != -1) {
            return currentCommand.substring(0, eqIndex);
        }

        return null;
    }

    String comp()   throws FileNotFoundException {
        int eqIndex = currentCommand.indexOf('=');
        int semicolonIndex = currentCommand.indexOf(';');
        if (eqIndex != -1 && semicolonIndex != -1) {
            return currentCommand.substring(eqIndex + 1, semicolonIndex);
        }
        else if (eqIndex != -1) {
            return currentCommand.substring(eqIndex + 1);
        }
        else if (semicolonIndex != -1) {
            return currentCommand.substring(0, semicolonIndex);
        }
        else {
            return currentCommand;
        }
    }

    String jump()  throws FileNotFoundException {
        int semicolonIndex = currentCommand.indexOf(';');
        if(semicolonIndex != -1) {
            return currentCommand.substring(semicolonIndex+1);
        }

        return null;
    }


}
