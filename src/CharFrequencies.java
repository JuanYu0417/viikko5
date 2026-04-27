import java.util.HashMap;
import java.util.Map;

public class CharFrequencies {

    public Map<Character, Integer> frequencies(String s) {
        Map<Character, Integer> tulos = new HashMap<>();
        if (s == null || s.isEmpty()) {
            return tulos;
        }

        String pienennetty = s.toLowerCase();
        for (int i = 0; i < pienennetty.length(); i++) {
            char c = pienennetty.charAt(i);
            if (!Character.isLetter(c)) {
                continue;
            }
            Integer nykyinen = tulos.get(c);
            if (nykyinen == null) {
                tulos.put(c, 1);
            } else {
                tulos.put(c, nykyinen + 1);
            }
        }
        return tulos;
    }
}
