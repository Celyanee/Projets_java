package fr.poa.projet1;

            //question 1
public class Concert {
    private final String nom;
        private final int capacite;
            private int placesv;

                //constructor
            public Concert(String nom, int capacite) {
                if (capacite <= 0) {
                    throw new IllegalArgumentException("capacité invalide" + capacite);
                }
                this.nom = nom;
                this.capacite = capacite;
                }
            public int placesRestantes() {
                return capacite - placesv;

            }

                //question2
            public void vendrePlace() {
                if (placesRestantes() == 0) {
                    throw new IllegalStateException("les places sont fini" + nom);
                }
                placesv++;

            }

                //question3
            public void annulerPlace() {
                if (placesv == 0) {
                    throw new IllegalStateException("aucune place dispo");
                }
                placesv--;
            }


}


