package planetlotto.utils;

public class Parser {
    public static Integer parseMoney(String input) {
        Validator.validateIsDigit(input);
        return Integer.parseInt(input);
    }
}
