package planetlotto.utils;

import java.util.HashSet;
import java.util.List;
import planetlotto.domain.Lotto;

public class Validator {
    private static final int LOTTO_SIZE = 5;

    public static void validateNumbersSize(List<Integer> numbers) {
        if(numbers.size()!=LOTTO_SIZE) {
            throw new IllegalArgumentException(Messages.ERROR_NUMBERS_SIZE);
        }
    }

    public static void validateNumberRange(List<Integer> numbers) {
        for(int number : numbers){
            if(number<1||number>30){
                throw new IllegalArgumentException(Messages.ERROR_NUMBERS_RANGE);
            }
        }
    }

    public static void validateNumberDuplicated(List<Integer> numbers) {
        HashSet<Integer> validator = new HashSet<>(numbers);
        if(validator.size()!=numbers.size()){
            throw new IllegalArgumentException(Messages.ERROR_NUMBERS_DUPLICATED);
        }
    }

    public static void validateBonusDuplicated(List<Integer> winNums, int bonus) {
        if(winNums.contains(bonus)){
            throw new IllegalArgumentException(Messages.ERROR_BONUS_DUPLICATED);
        }
    }

    public static void validateMoneyUnit(int money) {
        if(!(money%500==0)||money==0){
            throw new IllegalArgumentException(Messages.ERROR_MONEY_UNIT);
        }
    }

    public static void validateIsDigit(String input) {
        if(!input.matches("\\d+")){
            throw new IllegalArgumentException(Messages.ERROR_IS_NOT_DIGIT);
        }
    }

    public static void validateIsBlank(String input) {
        if(input.isBlank()){
            throw new IllegalArgumentException(Messages.ERROR_IS_BLANK);
        }
    }

    public static void validateBonusSize(int bonus) {
        if(bonus<1||bonus>30){
            throw new IllegalArgumentException(Messages.ERROR_BONUS_RANGE);
        }
    }
}
