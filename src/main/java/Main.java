import io.reactivex.Observable;
import io.reactivex.observables.ConnectableObservable;

import static java.lang.Thread.sleep;

public class Main {

    public static void main(String[] args) {

//        createColdObservable();
        createHotAndConnectableObservable();
    }

    private static void createHotAndConnectableObservable() {

        ConnectableObservable<Integer> observable = Observable.just(1,2,3,4,5).publish();

        observable.subscribe(item -> System.out.println("Observer 1: "+item));
        observable.connect();
        observable.subscribe(item -> System.out.println("Observer 2: "+item));


    }

    private static void createColdObservable() {

        Observable<Integer> observable = Observable.just(1,2,3,4,5);
        observable.subscribe(item -> System.out.println("Observer 1: " + item));
        pause(3000);
        observable.subscribe(item -> System.out.println("Observer 2: " + item));
    }

    private static void pause(int duration) {
        try {
            sleep(duration);
        } catch (InterruptedException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

}
