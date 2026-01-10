package planetlotto.controller;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import planetlotto.domain.Calculator;
import planetlotto.domain.LottoStore;
import planetlotto.domain.Lottos;
import planetlotto.domain.NumberGenerator;
import planetlotto.domain.Rank;
import planetlotto.domain.SoundPlayer;
import planetlotto.domain.Sounds;
import planetlotto.domain.WinningNumbers;
import planetlotto.utils.Parser;
import planetlotto.view.InputView;
import planetlotto.view.OutputView;

public class LottoGame {

    private static final int PRICE = 500;
    private final NumberGenerator numberGenerator;

    public LottoGame(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public void start() {
        //0. sound 출력
        //printPlaySound();


        //1. 돈입력받음.
        int money = readMoney();

        //2.로또들을 생성한다.
        Lottos lottos = purchaseLottos(money);

        //3. 당첨번호 받음
        List<Integer> winNumbers = readNumbers();

        //4. 보너스 번호 받음.
        int bonusNumber = readBonusNumber();
        WinningNumbers winningNumbers = new WinningNumbers(winNumbers, bonusNumber);
        //5. 통계 출력
        printStatistics(lottos, winNumbers, bonusNumber);
        double ratio = printRate(money,lottos, winningNumbers);
        //printResultSound(ratio);
    }

    private void printPlaySound() {
        String fileName = Sounds.NORMAL.getDirectory();
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.Play(fileName);
    }

    private void printResultSound(double ratio) {
        Sounds sounds = Sounds.of(ratio);
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.Play(sounds.getDirectory());
        System.out.println(sounds.getName());
    }



    private double printRate(int money, Lottos lottos,WinningNumbers winningNumbers) {

        Calculator calculator = new Calculator(lottos.calculateResult(winningNumbers));
        double rate = calculator.calculateRate(money);
        OutputView.printRate(rate);
        return rate;
    }

    private void printStatistics(Lottos lottos, List<Integer> winNumbers, int bonusNumber) {
        WinningNumbers winningNumbers = new WinningNumbers(winNumbers, bonusNumber);
        Map<Rank, Integer> result = lottos.calculateResult(winningNumbers);
        OutputView.printStatistics(result);
    }

    private Lottos purchaseLottos(int money) {
        LottoStore lottoStore = new LottoStore(money);
        Lottos lottos =lottoStore.generateLottos(numberGenerator);
        OutputView.printLottoHeader(money);
        List<String> numbers = lottos.lottosNumbers();
        OutputView.printLottos(numbers);
        return lottos;
    }

    private int readBonusNumber() {
        OutputView.requestBonusNumber();
        int bonus = retry(()-> Parser.parseBonus(InputView.readInput()));
        return bonus;
    }

    private List<Integer> readNumbers() {
        OutputView.requestWinNumbers();
        List<Integer> numbers = retry(()-> Parser.parseNumbers(InputView.readInput()));
        return numbers;
    }


    private int readMoney() {
        OutputView.requestMoney();
        int money = retry(()-> Parser.parseMoney(InputView.readInput()));
        return money;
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
