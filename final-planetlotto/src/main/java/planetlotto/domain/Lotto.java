package planetlotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import planetlotto.utils.Validator;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        Validator.validateNumbersSize(numbers);
        Validator.validateNumberRange(numbers);
        Validator.validateNumberDuplicated(numbers);
        List<Integer> sortNumbers = new ArrayList<>(numbers);
        Collections.sort(sortNumbers);
        this.numbers = sortNumbers;
    }

    @Override
    public String toString(){
        return numbers.toString();
    }

}
