package fr.poa.projet4;

public record LigneDeClassement(String equipe, int points, int difference) implements Comparable<LigneDeClassement> {
    @Override
    public int compareTo(LigneDeClassement autre) {
        int cmpPoints = Integer.compare(autre.points, this.points);
        if (cmpPoints != 0) {
            return cmpPoints;
        }
        int cmpDiff = Integer.compare(autre.difference, this.difference);
        if (cmpDiff != 0) {
            return cmpDiff;
        }
        return this.equipe.compareTo(autre.equipe);
    }


}
