package vendingmachine.config;

import vendingmachine.controller.Controller;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class AppConfig {

    private InputView inputView;
    private OutputView outputView;
    private Controller controller;

    public AppConfig() {
    }

    public InputView inputView() {
        if (inputView == null) {
            inputView = new InputView(outputView());
        }
        return inputView;
    }

    public OutputView outputView() {
        if (outputView == null) {
            outputView = new OutputView();
        }
        return outputView;
    }

    public Controller controller() {
        if (controller == null) {
            controller = new Controller(inputView(), outputView());
        }
        return controller;
    }


}
