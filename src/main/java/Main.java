import io.reactivex.Observable;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        createObservableWithJust();
        createObservableFromIterable();
        createObservableUsingCreate();

    }

    private static void createObservableWithJust() {

        Observable<Integer> observable = Observable.just(1,2,3,4,5);
        observable.subscribe(System.out::println);

    }

    private static void createObservableFromIterable() {

        List<Integer> list = Arrays.asList(6,7,8,9,10);
        Observable<Integer> observable = Observable.fromIterable(list);
        observable.subscribe(System.out::println);

    }

    private static void createObservableUsingCreate() {

        Observable<Integer> observable = Observable.create(emitter -> {
            emitter.onNext(11);
            emitter.onNext(12);
            emitter.onNext(13);
            emitter.onNext(null);
            emitter.onNext(14);
            emitter.onNext(15);
            emitter.onComplete();
        });
        observable.subscribe(System.out::println,
                error-> System.out.println("There was error: " + error.getLocalizedMessage()),
                ()-> System.out.println("Completed"));
    }

}
