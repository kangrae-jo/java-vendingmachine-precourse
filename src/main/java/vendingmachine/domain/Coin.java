package vendingmachine.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public enum Coin {

    COIN_500(500),
    COIN_100(100),
    COIN_50(50),
    COIN_10(10);

    private final int amount;

    Coin(final int amount) {
        this.amount = amount;
    }

    public static Map<Coin, Integer> generate(int money) {
        List<Integer> coins = new ArrayList<>();
        coins.add(500);
        coins.add(100);
        coins.add(50);
        coins.add(10);

        Map<Coin, Integer> result = new HashMap<>();
        for (Coin coin : Coin.values()) {
            result.put(coin, 0);
        }

        while (money > 0) {
            int amount = Randoms.pickNumberInList(coins);
            Coin from = from(amount);
            if (money - from.amount >= 0) {
                result.put(from, result.get(from) + 1);
                money -= from.amount;
            }
        }

        return result;
    }

    private static Coin from(int amount) {
        for (Coin coin : Coin.values()) {
            if (coin.amount == amount) {
                return coin;
            }
        }
        throw new IllegalArgumentException("없는 동전입니다.");
    }

    public int getAmount() {
        return amount;
    }

}
