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

    @Test
    @DisplayName("로또 번호가 보너스 번호와 매칭 됐을 때 여부 반환")
    void 로또번호와_보너스번호_여부_반환(){
        Lotto lotto = new Lotto(List.of(1,2,3,4,5));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(6,7,8,9,10),1);

        boolean matchBonus = winningNumbers.matchBonus(lotto);

        assertThat(matchBonus).isEqualTo(true);
    }
}