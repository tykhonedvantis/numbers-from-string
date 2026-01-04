package core.basesyntax;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindNumbers {

    public int[] getAllNumbers(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Text must contain numbers.");
        }

        text = text.replaceAll("-+(?=\\d)", "-");
        String[] parts = text.split("[^0-9-]+");

        List<Integer> list = new ArrayList<>();

        for (String p : parts) {
            if (p.isEmpty() || "-".equals(p)) continue;

            if (p.indexOf('-', 1) >= 0) {
                for (String s : p.split("(?=-)")) {
                    if (!s.isEmpty() && !"-".equals(s)) {
                        list.add(Integer.parseInt(s));
                    }
                }
            } else {
                list.add(Integer.parseInt(p));
            }
        }

        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

        Arrays.setAll(result, i -> result[i] * 2);
        return result;
    }
}
