package planetlotto.utils;

import java.util.List;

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
}
