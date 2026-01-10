package planetlotto.controller;

import java.util.List;
import java.util.function.Supplier;
import planetlotto.view.InputView;
import planetlotto.view.OutputView;

public class LottoGame {
    public void start() {
        //1. 돈입력받음.
        int money = readMoney();

        //2. 당첨번호 받음
        List<Integer> winNumbers = readNumbers();

        //3. 보너스 번호 받음.
        //4. 통계 출력

    }



    private int readMoney() {
        return InputView.askAmount();
    }


    private <T> T retry(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
