package planetlotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningNumbersTest {

    @Test
    @DisplayName("로또 번호와 당첨번호 비교후 개수 반환")
    void 로또번호와_당첨번호_개수_반화(){
        Lotto lotto = new Lotto(List.of(1,2,3,4,5));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1,2,3,4,6),7);

        int matchNum = winningNumbers.matchNumbers(lotto);

        assertThat(matchNum).isEqualTo(4);
    }
}