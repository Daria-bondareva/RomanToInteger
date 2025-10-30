package chnu.edu.kn.bondareva;

/*
  @author   User
  @project   Default (Template) Project
  @class  ${NAME}
  @version  1.0.0 
  @since 30.10.2025 - 21.43
*///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Map;
import java.util.HashMap;

public class RomanConverter {

    private static final Map<Character, Integer> romanValues = new HashMap<>();
    static {
        romanValues.put('I', 1);
        romanValues.put('V', 5);
        romanValues.put('X', 10);
        romanValues.put('L', 50);
        romanValues.put('C', 100);
        romanValues.put('D', 500);
        romanValues.put('M', 1000);
    }

    public int romanToInt(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }

        int total = 0;
        int prevValue = 0;


        for (int i = s.length() - 1; i >= 0; i--) {
            char currentChar = s.charAt(i);
            Integer currentValue = romanValues.get(currentChar);

            if (currentValue == null) {
                throw new IllegalArgumentException("Invalid Roman numeral character: " + currentChar);
            }

            if (currentValue < prevValue) {
                total -= currentValue;
            } else {
                total += currentValue;
            }
            prevValue = currentValue;
        }
        return total;
    }
}