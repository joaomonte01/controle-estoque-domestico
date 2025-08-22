package observer;

public interface EstoqueSubject {
    void addObserver(AlertaObserver observer);
    void removeObserver(AlertaObserver observer);
    void notifyObservers();
}