package se.anders_raberg.gatherer_test;

import java.util.function.Supplier;
import java.util.stream.Gatherer;

public class MyGatherer implements Gatherer<Integer, int[], Integer> {

    @Override
    public Supplier<int[]> initializer() {
        return () -> new int[1];
    }

    @Override
    public Integrator<int[], Integer, Integer> integrator() {
        return (state, element, downstream) -> {
            state[0] += element;
            return downstream.push(state[0]);
        };
    }
}
