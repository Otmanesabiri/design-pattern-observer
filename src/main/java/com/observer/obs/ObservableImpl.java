package com.observer.obs;

import java.util.ArrayList;
import java.util.List;

public class ObservableImpl implements Observable {

    private int etat; // L'état à surveiller [10]
    private List<Observer> observers; // Le tableau d’observateurs [10]

    public ObservableImpl() {
        observers = new ArrayList<>(); // Initialisation de la liste des observateurs [14]
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o); // Ajoute un observateur à la liste [13]
    }

    @Override
    public void removeObsever(Observer o) {
        observers.remove(o); // Retire un observateur de la liste [15]
    }

    @Override
    public void notifyObservers() {
        // Parcours la liste et appelle 'update' sur chaque observateur [15]
        for(Observer o: observers){ 
            o.update(this); // 'this' envoie la référence de l'Observable lui-même [15]
        }
    }
    
    // Accesseur pour permettre aux observateurs de récupérer l'état (méthode de 'Pull') [15]
    public int getEtat() { 
        return etat; 
    }

    // Méthode pour changer l'état. Chaque changement notifie les observateurs. [16]
    public void setEtat(int etat) {
        this.etat = etat;
        notifyObservers(); // Déclenche la notification [15]
    }
}