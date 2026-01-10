package planetlotto.utils;

import java.util.List;

public class Validator {
    public static void validateNumbersSize(List<Integer> numbers) {
        throw new IllegalArgumentException(Messages.ERROR_NUMBERS_SIZE);
    }
}
