package com.observer.obs;



public interface Observable {
    void addObserver(Observer o); // S'abonner (subscribe) 
    void removeObsever(Observer o); // Se désabonner (unsubscribe) 
    void notifyObservers(); // Notifier les observateurs 
}