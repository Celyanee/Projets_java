package fr.poa.projet4;

import java.util.*;

public class Tournoi {
    private final List<Equipe> team = new ArrayList<>();
    private final Queue<Match> match = new ArrayDeque<>();
    private final Queue<Resultat> res = new ArrayDeque<>();
    Map<String, Integer> s= new TreeMap<>();
    public void inscrire(Equipe equipe){
        if(team.contains(equipe)) {
            throw new IllegalStateException("l'equipe est deja inscrite");
        }
        if(equipe == null){
            throw new NullPointerException("l'equipe est vide");}
        if(!equipe.estComplete()){
            throw new IllegalStateException("l'equipe est complete");
        }
        for(Equipe e : team){
            for(String a : equipe.joueurs()){
                if(e.joueurs().contains(a)){
                    throw new IllegalStateException("le joueur joue pour une autre equipe");
                }
            }
        }


        team.add(equipe);
    }
    public List<Equipe> equipes(){
        return List.copyOf(team);
    }
    public void programmer(Equipe domicile, Equipe exterieur){
        if(domicile == null|| exterieur ==null){
            throw new NullPointerException("il manque une equipe ou deux");
        }
        if(!team.contains(domicile) || !team.contains(exterieur)){
            throw new IllegalArgumentException("le match est deja programé");
        }
        Match a = new Match(domicile, exterieur);
        match.add(a);
    }
    public List<Match> matchsAJouer(){
        return List.copyOf(match);
    }
    public Resultat jouerProchainMatch(int butsDomicile, int butsExterieur){
        if(match.peek() == null){throw new IllegalStateException("ïl n'y a pas de match");}
        if(butsDomicile<0 || butsExterieur < 0){throw new IllegalArgumentException("un score ne peut etre negatif");}
        Resultat a = new Resultat(match.peek(), butsDomicile, butsExterieur);
        res.add(a);
        match.poll();
        return a;
    }
    public List<Resultat> resultats(){
        return List.copyOf(res);
    }
    public Map<String, Integer> points(){
        for(Equipe e: team)
            s.put(e.nom(), 0);
        for(Resultat a : resultats()){
            s.replace(a.match().domicile().nom(), a.pointsDe(a.match().domicile())+ s.get(a.match().domicile().nom())) ;
            s.replace(a.match().exterieur().nom(), a.pointsDe(a.match().exterieur()) + s.get(a.match().exterieur().nom()));
        }
        return Collections.unmodifiableMap(s);
    }
    public List<LigneDeClassement> classement(){
        Map<String, Integer> pts = points();
        List<LigneDeClassement> lignes = new ArrayList<>();

        for(Equipe e : team){
            int a = 0;

            for(Resultat i: res){
                if(i.match().concerne(e)){
                    a += i.differenceDe(e);
            }
            }
            LigneDeClassement g = new LigneDeClassement(e.nom(), pts.get(e.nom()), a);
            lignes.add(g);

        }
        Collections.sort(lignes);
        return List.copyOf(lignes);

    }
    public int declarerForfait(Equipe equipe){
        if(equipe == null|| !team.contains(equipe)){
            throw new IllegalArgumentException();
        }
        int cmpt = 0;
        Iterator<Match> it = match.iterator();
        while (it.hasNext()) {
            if(it.next().concerne(equipe)){
                it.remove();
                cmpt+=1;
        }
        }
        return cmpt;

    }

}
