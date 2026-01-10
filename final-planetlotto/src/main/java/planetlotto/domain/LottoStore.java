package planetlotto.domain;

import java.util.ArrayList;
import java.util.List;
import planetlotto.utils.Validator;

public class LottoStore {

    private static final int LOTTO_PRICE = 500;
    private final int money;

    public LottoStore(int money) {
        Validator.validateMoneyUnit(money);
        this.money = money;
    }

    public Lottos generateLottos(NumberGenerator numberGenerator){
        int lottoCount = money/LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();
        for(int i =0 ; i<lottoCount;i++){
            Lotto lotto = new Lotto(numberGenerator.generate());
            lottos.add(lotto);
        }
        return new Lottos(lottos);

    }
}
