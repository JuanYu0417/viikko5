import java.util.List;

public class IntStats {

    public int min(List<Integer> luvut) {
        if (luvut == null || luvut.isEmpty()) {
            return 0;
        }
        int pienin = luvut.get(0);
        for (int i = 1; i < luvut.size(); i++) {
            int luku = luvut.get(i);
            if (luku < pienin) {
                pienin = luku;
            }
        }
        return pienin;
    }

    public int max(List<Integer> luvut) {
        if (luvut == null || luvut.isEmpty()) {
            return 0;
        }
        int suurin = luvut.get(0);
        for (int i = 1; i < luvut.size(); i++) {
            int luku = luvut.get(i);
            if (luku > suurin) {
                suurin = luku;
            }
        }
        return suurin;
    }

    public double avg(List<Integer> luvut) {
        if (luvut == null || luvut.isEmpty()) {
            return 0;
        }
        int  summa = 0;
        for (int i = 0; i < luvut.size(); i++) {
            summa += luvut.get(i);
        }
        double keskiarvo = (double) summa / luvut.size();
        return Math.round(keskiarvo * 100.0) / 100.0;
    }
}
