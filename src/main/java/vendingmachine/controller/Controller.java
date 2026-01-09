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

    }

}
