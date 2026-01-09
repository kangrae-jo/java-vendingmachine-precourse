package vendingmachine.controller;

import camp.nextstep.edu.missionutils.Console;
import vendingmachine.domain.Machine;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class Controller {

    private final InputView inputView;
    private final OutputView outputView;

    public Controller(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        int input = Integer.parseInt(Console.readLine());
        if (input % 10 != 0) {
            return;
        }

        Machine machine = Machine.from(input);
        outputView.printCoins(machine.getCoins());

        System.out.println("투입 금액입력하시오");
        int money = Integer.parseInt(Console.readLine());
        machine.postMoney(money);

        while (true) {
            try {
                System.out.println("투입금액: " + machine.getMoney());
                System.out.println("구매할 상품");
                String a = Console.readLine();
                machine.buy(a);
            } catch (IllegalArgumentException e) {
                System.out.println("잔돈");
                outputView.printCoins(machine.getCoins());
                return;
            }
        }
    }

}
