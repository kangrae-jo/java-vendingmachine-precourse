package vendingmachine.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Machine {

    private static final List<Integer> NUMBERS = new ArrayList<>();

    private final Map<Coin, Integer> coins;
    private final Map<String, Map<Integer, Integer>> menus;
    private int money;

    private Machine(Map<Coin, Integer> coins, Map<String, Map<Integer, Integer>> menus) {
        this.coins = coins;
        this.menus = menus;
    }

    // TODO: 입력받기 귀찮아서 일단 이렇게 함
    public static Machine from(Integer money) {
        Map<String, Map<Integer, Integer>> menus = new HashMap<>();
        Map<Integer, Integer> temp1 = new HashMap<>();
        temp1.put(1500, 20);
        menus.put("콜라", temp1);

        Map<Integer, Integer> temp2 = new HashMap<>();
        temp2.put(1000, 10);
        menus.put("사이다", temp2);

        return new Machine(Coin.generate(money), menus);
    }

    public void postMoney(int money) {
        this.money = money;
    }

    public void buy(String menu) {
        Map<Integer, Integer> priceAndAmount = menus.get(menu);
        for (Integer price : priceAndAmount.keySet()) {
            if (money < price) {
                throw new IllegalArgumentException();
            }
            money -= price;
        }
    }

    public Map<Coin, Integer> getCoins() {
        return coins;
    }

    public int getMoney() {
        return money;
    }

}
