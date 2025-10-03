package com.observer.obs;


public class Application { 
    public static void main(String[] args) { 
        // Création du sujet
        ObservableImpl observable = new ObservableImpl();  
        
        // Création des observateurs
        ObserverImpl1 o1 = new ObserverImpl1(); 
        ObserverImpl2 o2 = new ObserverImpl2(); 
        
        // ---- Étape 1 : Changement avant l'abonnement ----
        System.out.println("---- Changement d'etat (avant abonnement) -----");
        // Le changement d'état notifie l'absence d'observateurs si setEtat est appelé ici
        observable.setEtat(70); 
        
        // Enregistrer les observateurs
        observable.addObserver(o1);  
        observable.addObserver(o2); 
        
        // ---- Étape 2 : Changement d'état après abonnement ----
        System.out.println("---- Changement d'etat (avec abonnement) -----");
        // Les observateurs o1 et o2 sont notifiés et affichent 90.
        observable.setEtat(90); 
        
        // Supprimer un observateur
        observable.removeObsever(o1); 
        
        // ---- Étape 3 : Changement d'état après désabonnement ----
        System.out.println("---- Changement d'etat (o1 désabonné) -----");
        // Seul o2 (restant) est notifié et affiche 23.
        observable.setEtat(23); 
    }
}