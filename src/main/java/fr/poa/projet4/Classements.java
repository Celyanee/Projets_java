package fr.poa.projet4;

import java.util.ArrayList;
import java.util.List;

public class Classements {
        public static <T extends Comparable<T>> List<T> premiers(List<T> elements, int n) {
            if (elements == null) {
                throw new NullPointerException();
            }
            if (n < 0) {
                throw new IllegalArgumentException();
            }
            List<T> copie = new ArrayList<>(elements);
            copie.sort(null);
            int limite = Math.min(n, copie.size());
            return List.copyOf(copie.subList(0, limite));
        }

}
