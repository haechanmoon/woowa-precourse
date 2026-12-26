package planetlotto.domain;

import java.util.List;
import planetlotto.utils.Validator;

public class WinningNumbers {

    private final List<Integer> winNums;
    private final int bonus;

    public WinningNumbers(List<Integer> winNums, int bonus) {
        Validator.validateNumbersSize(winNums);
        Validator.validateNumberRange(winNums);
        Validator.validateNumberDuplicated(winNums);
        Validator.validateBonusDuplicated(winNums,bonus);
        this.winNums = winNums;
        this.bonus = bonus;
    }


    public int matchNumbers(Lotto lotto){
        return lotto.matchNumbers(winNums);
    }

    public boolean matchBonus(Lotto lotto) {
        return lotto.matchBonus(bonus);
    }
}
