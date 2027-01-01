package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day5 {

    //    List<String> buttons = Arrays.asList("[*9]", "[bksp]", "[oct]", "[/2]", "[9]", "[0->1]", "[*7]", "[5]", "[1->9]");
    List<String> buttons = Arrays.asList("[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]");

    void execute() {
        //need to make sure that combos start with a number press
        List<List<String>> combos = generateCombos();
        System.out.println();
    }

    private List<List<String>> generateCombos() {
        List<List<String>> combos = new ArrayList<>();
        generateCombos(0, new ArrayList<>(), combos);
        return combos;
    }

    private void generateCombos(int index, List<String> currentCombo, List<List<String>> combos) {
        if (!currentCombo.isEmpty() && !isNumber(currentCombo.get(0))) {
            if (currentCombo.size() <= 3) {
                combos.add(currentCombo);
                if (currentCombo.size() == 3) {
                    return;
                }
            }

            for (int i = 0; i < buttons.size(); i++) {
                currentCombo.add(buttons.get(i));
                generateCombos(index + 1, new ArrayList<>(currentCombo), combos);
                currentCombo.removeLast();
            }
        }
    }

    private boolean isNumber(String s) {
        Pattern number = Pattern.compile("\\[(\\d){1}\\]");
        Matcher match = number.matcher(s);
        return match.find();
    }
}
