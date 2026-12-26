package planetlotto;

import planetlotto.controller.LottoGame;
import planetlotto.domain.NumberGenerator;
import planetlotto.domain.RandomNumberGenerator;

public class Application {
    public static void main(String[] args) {
        NumberGenerator numberGenerator = new RandomNumberGenerator();
        LottoGame game = new LottoGame(numberGenerator);
        game.start();
    }
}
