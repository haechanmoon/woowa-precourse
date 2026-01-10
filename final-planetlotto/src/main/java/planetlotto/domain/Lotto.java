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

    public int matchNumbers(List<Integer> numbers){
        int count=0;
        for(int num : this.numbers){
            if(numbers.contains(num)){
                count++;
            }
        }
        return count;
    }

    public boolean matchBonus(int bonus){
        return this.numbers.contains(bonus);
    }

}
