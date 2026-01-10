package planetlotto.controller;

import java.util.List;
import java.util.function.Supplier;
import planetlotto.domain.LottoStore;
import planetlotto.domain.Lottos;
import planetlotto.domain.NumberGenerator;
import planetlotto.utils.Parser;
import planetlotto.view.InputView;
import planetlotto.view.OutputView;

public class LottoGame {

    private final NumberGenerator numberGenerator;

    public LottoGame(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public void start() {
        //1. 돈입력받음.
        int money = readMoney();

        //2. 당첨번호 받음
        List<Integer> winNumbers = readNumbers();

        //3. 보너스 번호 받음.
        int bonusNumber = readBonusNumber();

        //4. 통계 출력



    }

    private int readBonusNumber() {

    }

    private List<Integer> readNumbers() {

    }


    private int readMoney() {
        OutputView.requestMoney();
        int money = retry(()-> Parser.parseMoney(InputView.readInput()));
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
