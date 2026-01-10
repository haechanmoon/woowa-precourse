package planetlotto.domain;

public enum Sounds {

    NORMAL(50, "꽝은 아니네요!", "resources/normal.mp3"),
    MISS(0,"꽝입니다!", "resources/miss.mp3"),
    WIN(100, "축하드립니다~!", "resources/congradulation.mp3")
    ;


    private final double ratio;
    private final String name;
    private final String directory;

    Sounds(int ratio, String name, String directory) {
        this.ratio = ratio;
        this.name = name;
        this.directory = directory;
    }

    public static Sounds of(double ratio){
        for(Sounds sounds : Sounds.values()){
            if(ratio>0&&ratio<100){
                return NORMAL;
            }
            if(ratio==0){
                return MISS;
            }
            if(ratio>=100){
                return WIN;
            }
        }
        return NORMAL;
    }

    public String getDirectory() {
        return directory;
    }

    public String getName() {
        return name;
    }
}
