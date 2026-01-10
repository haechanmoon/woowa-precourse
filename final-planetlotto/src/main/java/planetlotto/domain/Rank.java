package planetlotto.domain;

import planetlotto.utils.Messages;

public enum Rank {


    FIRST(5,false, 100_000_000, "5개 일치"),
    SECOND(4,true, 10_000_000, "4개 일치, 보너스 번호 일치"),
    THIRD(4,false, 1_500_000, "4개 일치"),
    FOURTH(3,true,500_000, "3개 일치, 보너스 번호 일치"),
    FIFTH(2,true, 5_000,"2개 일치, 보너스 번호 일치"),
    MISS(0,false, 0,"0개 일치")
    ;


    private final int matchNumber;
    private final boolean matchBonus;
    private final int prize;
    private final String names;

    Rank(int matchNumber, boolean matchBonus, int prize, String names) {
        this.matchNumber = matchNumber;
        this.matchBonus = matchBonus;
        this.prize = prize;
        this.names = names;
    }

    public static Rank of(int matchNumber, boolean matchBonus){
        if(matchNumber<2){
            return MISS;
        }
        for(Rank rank : Rank.values()){
            if(matchNumber==5){
                return FIRST;
            }
            if(matchNumber==4&&matchBonus){
                return SECOND;
            }
            if(matchNumber == 4){
                return THIRD;
            }
            if(matchNumber ==3&&matchBonus){
                return FOURTH;
            }
            if(matchNumber==2&&matchBonus){
                return FIFTH;
            }
        }
        return MISS;
    }

    public int getMatchNumber() {
        return matchNumber;
    }

    public int getPrize() {
        return prize;
    }

    public String getNames() {
        return names;
    }
}
