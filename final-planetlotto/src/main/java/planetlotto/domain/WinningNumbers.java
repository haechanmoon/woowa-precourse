package planetlotto.domain;

import planetlotto.utils.Validator;

public class WinningNumbers {

    private final Lotto winLotto;
    private final int bonus;

    public WinningNumbers(Lotto winLotto, int bonus) {
        this.winLotto = winLotto;
        Validator.validateBonusDuplicated(winLotto,bonus);
        this.bonus = bonus;
    }
}
