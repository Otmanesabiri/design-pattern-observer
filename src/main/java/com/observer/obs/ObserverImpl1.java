package com.observer.obs;

public class ObserverImpl1 implements Observer{
    @Override
    public void update(Observable o) {
        // Le cast est nécessaire pour accéder à la méthode getEtat() de la classe concrète.
        int nouvelEtat = ((ObservableImpl)o).getEtat(); 
        System.out.println("Observer 1 a reçu la nouvelle valeur de état : " + nouvelEtat); 
    }
}