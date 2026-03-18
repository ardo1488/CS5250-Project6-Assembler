package org.example;

import java.io.FileNotFoundException;
import java.io.File;
import java.io.PrintWriter;

public class Assembler {
    public static void main(String[] args) throws FileNotFoundException {
        String inputFileName = "pong/Pong.asm";

        Parser parser = new Parser(inputFileName);
        SymbolTable symbolTable = new SymbolTable();
        int instructionAddress = 0;
        while(parser.hasMoreCommands()){

            parser.advance();

            if (parser.getCurrentCommand() == null) {
                continue;
            }

            if(parser.commandType() == CommandType.L_COMMAND){
                String symbol = parser.symbol();

                if(!symbolTable.contains(symbol)){
                    symbolTable.addEntry(symbol, instructionAddress);
                }
            }
            else{
                instructionAddress++;
            }
        }

        parser = new Parser(inputFileName);
        File inputFile = new File(inputFileName);
        String outputFileName = inputFileName.replace(".asm", ".hack");
        PrintWriter writer = new PrintWriter(outputFileName);
        int nextVariableAddress = 16;

        while (parser.hasMoreCommands()){

            parser.advance();

            if(parser.getCurrentCommand() == null){
                continue;
            }

            CommandType commandType = parser.commandType();

            if(commandType == CommandType.A_COMMAND){
                int numValue;
                if(!(Character.isDigit(parser.symbol().charAt(0)))) {
                    if(!symbolTable.contains(parser.symbol())) {
                        symbolTable.addEntry(parser.getCurrentCommand().substring(1), nextVariableAddress);
                        nextVariableAddress++;
                    }
                    numValue = symbolTable.getAddress(parser.symbol());
                }
                else {
                    String address = parser.symbol();
                    numValue = Integer.parseInt(address);


                }
                String binary = String.format("%16s", Integer.toBinaryString(numValue)).replace(' ', '0');
                writer.println(binary);
            }
            else if (commandType == CommandType.C_COMMAND) {
                String compBits = Code.comp(parser.comp());
                String destBits = Code.dest(parser.dest());
                String jumpBits = Code.jump(parser.jump());

                String binary = "111" + compBits + destBits + jumpBits;
                writer.println(binary);
            }

        }
        writer.close();
    }
}