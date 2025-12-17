package core.basesyntax;

import java.util.ArrayList;
import java.util.List;

public class FindNumbers {

    public int[] getAllNumbers(String text) {
        if (text.isEmpty()) {
            throw new NumberFormatException("Input string is empty. Expected text containing numbers.");
        }

        List<Integer> numbersList = new ArrayList<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isDigit(c)
                    || (c == '-') && i + 1 < text.length()
                    && Character.isDigit(text.charAt(i + 1))) {
                int start = i;
                if (c == '-') {
                    i++;
                }
                while (i < text.length() && Character.isDigit(text.charAt(i))) {
                    i++;
                }

                int number = Integer.parseInt(text.substring(start, i));
                numbersList.add(number * 2);
            }
        }

        int[] result = new int[numbersList.size()];
        for (int i = 0; i < numbersList.size(); i++) {
            result[i] = numbersList.get(i);
        }

        return result;
    }
}
