package planetlotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import planetlotto.utils.Messages;

class LottoTest {

    @Test
    @DisplayName("(예외) 자신의 번호가 5개가 아닐 때")
    void 번호_개수_검증(){
        List<Integer> numbers = List.of(1,2,3,4,5,6);

        assertThatThrownBy(()->new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_NUMBERS_SIZE);
    }

    @Test
    @DisplayName("(예외) 번호의 범위가 1~30을 넘어섰을 때")
    void 번호_범위_검증(){
        List<Integer> numbers = List.of(1,2,3,4,31);

        assertThatThrownBy(()-> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_NUMBERS_RANGE);
    }

    @Test
    @DisplayName("(예외) 자신의 번호가 중복되었을 때")
    void 번호_중복_검증(){
        List<Integer> numbers = List.of(1,2,3,4,4);

        assertThatThrownBy(()-> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_NUMBERS_DUPLICATED);
    }

    @Test
    @DisplayName("자신의 번호가 당첨 번호와 맞은 개수 반환하는지")
    void 당첨개수_반환_검증(){
        List<Integer> numbers = List.of(1,2,3,4,5);
        List<Integer> winNums = List.of(1,2,6,7,8);

        Lotto lotto = new Lotto(numbers);
        int count = lotto.matchNumbers(winNums);

        assertThat(count).isEqualTo(2);
    }

    @Test
    @DisplayName("자신의 번호가 보너스 번호와 맞았을 때 잘 반환하는지")
    void 보너스번호_비교_검증(){
        List<Integer> numbers = List.of(1,2,3,4,5);
        int bonus = 3;

        Lotto lotto = new Lotto(numbers);
        boolean flag = lotto.matchBonus(bonus);

        assertThat(flag).isEqualTo(true);
    }
}