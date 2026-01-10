package planetlotto.utils;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    public static Integer parseMoney(String input) {
        Validator.validateIsDigit(input);
        int money =  Integer.parseInt(input);
        Validator.validateMoneyUnit(money);
        return money;
    }

    public static List<Integer> parseNumbers(String input) {
        List<Integer> numbers = new ArrayList<>();
        for(String number : input.split(",")){
            number = number.trim();
            Validator.validateIsBlank(number);
            Validator.validateIsDigit(number);
            numbers.add(Integer.parseInt(number));
        }
        Validator.validateNumberDuplicated(numbers);
        Validator.validateNumberRange(numbers);
        Validator.validateNumbersSize(numbers);
        return numbers;
    }

    public static Integer parseBonus(String input) {
        Validator.validateIsDigit(input);
        int bonus = Integer.parseInt(input);
        Validator.validateBonusSize(bonus);
        return bonus;
    }
}
