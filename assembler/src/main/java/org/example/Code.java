package org.example;

import java.io.FileNotFoundException;
import java.util.HashMap;

public class Code {
    static HashMap<String,String> compTranslations = new HashMap<>();
    static HashMap<String,String> destTranslations = new HashMap<>();
    static HashMap<String,String> jumpTranslations = new HashMap<>();



    static {
        compTranslations.put("0", "0101010");
        compTranslations.put("1", "0111111");
        compTranslations.put("-1", "0111010");
        compTranslations.put("D", "0001100");
        compTranslations.put("A", "0110000");
        compTranslations.put("!D", "0001101");
        compTranslations.put("!A", "0110001");
        compTranslations.put("-D", "0001111");
        compTranslations.put("-A", "0110011");
        compTranslations.put("D+1", "0011111");
        compTranslations.put("A+1", "0110111");
        compTranslations.put("D-1", "0001110");
        compTranslations.put("A-1", "0110010");
        compTranslations.put("D+A", "0000010");
        compTranslations.put("D-A", "0010011");
        compTranslations.put("A-D", "0000111");
        compTranslations.put("D&A", "0000000");
        compTranslations.put("D|A", "0010101");
        compTranslations.put("M", "1110000");
        compTranslations.put("!M", "1110001");
        compTranslations.put("-M", "1110011");
        compTranslations.put("M+1", "1110111");
        compTranslations.put("M-1", "1110010");
        compTranslations.put("D+M", "1000010");
        compTranslations.put("D-M", "1010011");
        compTranslations.put("M-D", "1000111");
        compTranslations.put("D&M", "1000000");
        compTranslations.put("D|M", "1010101");
        destTranslations.put(null, "000");
        destTranslations.put("M", "001");
        destTranslations.put("D", "010");
        destTranslations.put("MD", "011");
        destTranslations.put("A", "100");
        destTranslations.put("AM", "101");
        destTranslations.put("AD", "110");
        destTranslations.put("AMD", "111");
        jumpTranslations.put(null, "000");
        jumpTranslations.put("JGT", "001");
        jumpTranslations.put("JEQ", "010");
        jumpTranslations.put("JGE", "011");
        jumpTranslations.put("JLT", "100");
        jumpTranslations.put("JNE", "101");
        jumpTranslations.put("JLE", "110");
        jumpTranslations.put("JMP", "111");
    }

    public Code() throws FileNotFoundException {



    }

    static String dest(String mnemonic) {
        return destTranslations.get(mnemonic);
    }

    static String comp(String mnemonic) {
        return compTranslations.get(mnemonic);
    }

    static String jump(String mnemonic) {
        return jumpTranslations.get(mnemonic);
    }


}
