package homework21;

public class Autobot extends Transformer implements Action{
    private String teamName = "Автоботы";
    private final String eyeColor = "Синие";
    private boolean kindness = true;

    Autobot(String name) {
        super(name);
    }

    Autobot(String name, String teamName, boolean kindness) {
        super(name);
        this.teamName = teamName;
        this.kindness = kindness;
    }

    @Override
    public void transform() {
        System.out.println(getName() + " трансформируется в транспортное средство");
    }

    public String getTeamName() {
        return teamName;
    }

    public String getEyeColor() {
        return eyeColor;
    }

    public boolean getKindness() {
        return kindness;
    }

    public String isKindness() {
        return kindness ? "Добрые" : "Злые";
    }

    public void setKindness(boolean kindness) {
        this.kindness = kindness;
    }

    @Override
    public void fire() {
        System.out.println(getName() + " is firing");
    }

    @Override
    public void charge() {
        System.out.println(getName() + " is charging");
    }

    @Override
    public String toString() {
        return "Автобот " + getName() + ", команда:" + teamName + ", глаза:" + eyeColor + ", сторона:" + isKindness();
    }

}
