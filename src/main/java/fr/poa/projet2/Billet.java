package fr.poa.projet2;

public sealed interface Billet permits BilletStandard, BilletEtudiant, BilletVIP, Invitation  {



}
