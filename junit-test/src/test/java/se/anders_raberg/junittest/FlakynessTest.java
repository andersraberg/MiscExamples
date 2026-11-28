package se.anders_raberg.junittest;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertTrue;


class FlakynessTest {

    private final Random _rnd = new Random();

    @Disabled
    @Test
    void test1() {
        assertTrue(_rnd.nextFloat() > 0.1);
    }

    @Disabled
    @Test
    void test2() {
        assertTrue(_rnd.nextFloat() > 0.2);
    }

    @Disabled
    @Test
    void test3() {
        assertTrue(_rnd.nextFloat() > 0.3);
    }

    @Disabled
    @Test
    void test4() {
        assertTrue(_rnd.nextFloat() > 0.4);
    }

    @Disabled
    @Test
    void test5() {
        assertTrue(_rnd.nextFloat() > 0.5);
    }
}
