package planetlotto.utils;

public class Messages {
    public static final String REQUEST_MONEY = "구입금액을 입력해 주세요.";
    public static final String PRINT_LOTTO_HEADER = "%n%d개를 구매했습니다.%n";
    public static final String REQUEST_WIN_NUMBERS = "\n지난 주 당첨 번호를 입력해 주세요.";
    public static final String REQUEST_BONUS_NUMBER = "\n보너스 번호를 입력해 주세요.";
    public static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    public static final String PRINT_RATE = "총 수익률 %.1f%%";


    private static final String ERROR_PREFIX = "[ERROR] ";
    public static final String ERROR_NUMBERS_SIZE = ERROR_PREFIX+"로또 개수를 확인 바랍니다.";
    public static final String ERROR_NUMBERS_RANGE = ERROR_PREFIX+"숫자의 범위가 잘못되었습니다.";
    public static final String ERROR_NUMBERS_DUPLICATED = ERROR_PREFIX+"숫자가 중복되었습니다.";
    public static final String ERROR_BONUS_DUPLICATED = ERROR_PREFIX+"보너스 번호가 중복되었습니다.";
    public static final String ERROR_MONEY_UNIT = ERROR_PREFIX+"500원단위의 돈을 입력해 주시기 바랍니다.";
    public static final String ERROR_BONUS_RANGE = ERROR_PREFIX+"값의 범위를 확인해 주시기 바랍니다.";
    public static final String ERROR_IS_NOT_DIGIT = ERROR_PREFIX+"구매금액은 숫자여야 합니다.";
    public static final String ERROR_IS_BLANK = ERROR_PREFIX+"값을 입력해주시기 바랍니다.";
}

