package planetlotto.domain;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public Map<Rank, Integer> calculateResult(WinningNumbers winningNumbers){
        Map<Rank, Integer> result = initMap();
        for(Lotto lotto : lottos){
            int count = winningNumbers.matchNumbers(lotto);
            boolean hasBonus = winningNumbers.matchBonus(lotto);

            Rank rank = Rank.of(count,hasBonus);
            result.put(rank, result.getOrDefault(rank,0)+1);
        }
        return result;
    }

    private Map<Rank, Integer> initMap(){
        Map<Rank, Integer> initMap = new EnumMap<>(Rank.class);
        for(Rank rank : Rank.values()){
            initMap.put(rank, 0);
        }
        return initMap;
    }


    public List<Lotto> getLottos() {
        return lottos;
    }

    public List<String> lottosNumbers(){
        List<String> lottoNumbers = new ArrayList<>();
        for(Lotto lotto : lottos){
            lottoNumbers.add(lotto.toString());
        }
        return lottoNumbers;
    }

}
