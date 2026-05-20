package homework21;

import java.util.Random;

public class Decepticon extends Transformer {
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
}