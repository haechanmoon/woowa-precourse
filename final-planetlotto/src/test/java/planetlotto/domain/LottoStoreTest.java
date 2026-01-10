package planetlotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoStoreTest {

    @Test
    @DisplayName("(예외) 받은 액수만 큼 로또를 잘 만드는지")
    void 액수만큼_로또_생성하는지(){
        NumberGenerator numberGenerator = new RandomNumberGenerator();
        int money = 1000;
        LottoStore lottoStore = new LottoStore(money);
        Lottos lottos = lottoStore.generateLottos(numberGenerator);
        int size = lottos.getLottos().size();

        assertThat(size).isEqualTo(2);
    }

}