package fr.poa.projet1;

import java.util.ArrayList;
import java.util.List;


public class Panier {
    private List<Vendable> articles;
    public Panier (){
        this.articles = new ArrayList<Vendable>();
    }
    void ajouter(Vendable article){
        this.articles.add(article);
    }

    int total() {
        int total = 0;
        for (Vendable article : articles) {
            total += article.prix();
        }
        return total;
    }

}
