package vendingmachine.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Machine {

    private static final List<Integer> NUMBERS = new ArrayList<>();

    private final Map<Coin, Integer> coins;

    private Machine(Map<Coin, Integer> coins) {
        this.coins = coins;
    }

    public static Machine from(Integer money) {
        return new Machine(Coin.generate(money));
    }

}
