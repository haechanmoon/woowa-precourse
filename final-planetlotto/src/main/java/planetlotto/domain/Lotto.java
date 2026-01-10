package planetlotto.domain;

import java.util.List;
import planetlotto.utils.Validator;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        Validator.validateNumbersSize(numbers);
        Validator.validateNumberRange(numbers);
        Validator.validateNumberDuplicated(numbers);
        this.numbers = numbers;
    }

}
