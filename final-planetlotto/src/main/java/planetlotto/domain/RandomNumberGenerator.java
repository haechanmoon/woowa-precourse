package planetlotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumberGenerator implements NumberGenerator{


    private static final int START = 1;
    private static final int END = 30;
    private static final int COUNT = 5;

    @Override
    public List<Integer> generate(){
        return Randoms.pickUniqueNumbersInRange(START, END, COUNT);
    }
}
