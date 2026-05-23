package homework21;

import java.util.Random;

public class Decepticon extends Transformer implements Action {
    private String teamName = "Десептиконы";
    private final String eyeColor = "Красные";
    private boolean kindness = false;

    Decepticon(String name) {
        super(name);
    }

    Decepticon(String name, String teamName, boolean kindness) {
        super(name);
        this.teamName = teamName;
        this.kindness = kindness;
    }

    @Override
    public void transform() {
        String[] transformations = {"наземный транспорт", "воздушный транспорт", "оружие", "технику"};
        int index = new Random().nextInt(transformations.length);
        System.out.println(getName() + " из команды " + teamName + " трансформируется в " + transformations[index]);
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
        return "Десептикон " + getName() + ", команда:" + teamName + ", глаза:" + eyeColor + ", сторона:" + isKindness();
    }
}