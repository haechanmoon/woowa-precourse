package planetlotto.domain;

import java.util.Map;

public class Calculator {

    private final Map<Rank, Integer> result;

    public Calculator(Map<Rank, Integer> result) {
        this.result = result;
    }

    public double calculateRate(int money){
        double total = 0;
        for(Rank rank : Rank.values()){
            total += rank.getPrize()*result.getOrDefault(rank,0);
        }
        return total/money * 100;
    }
}
