package homework21;

import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        Autobot bumblebee = new Autobot("Бамблби");
        Decepticon wheelie = new Decepticon("Уили", "Десептиконы-малыши", false);

        System.out.println(bumblebee.getName() + "\nКоманда: " + bumblebee.getTeamName() + "\nСторона: " + bumblebee.isKindness() + "\nЦвет глаз: " + bumblebee.getEyeColor());
        System.out.print(wheelie.getName() + " активирован. ");
        bumblebee.run();
        bumblebee.fire();
        bumblebee.charge();
        bumblebee.transform();

        System.out.println();
        System.out.println(wheelie.getName() + "\nКоманда: " + wheelie.getTeamName() + "\nСторона: " + wheelie.isKindness() + "\nЦвет глаз: " + wheelie.getEyeColor());
        System.out.print(wheelie.getName() + " активирован. ");
        wheelie.run();
        wheelie.fire();
        wheelie.charge();
        wheelie.transform();

        wheelie.setKindness(true);
        System.out.println("Смена стороны Уили, теперь сторона: " + wheelie.isKindness());

        List<Transformer> transformers = new ArrayList<>();
        transformers.add(bumblebee);
        transformers.add(wheelie);
        Decepticon skebob = new Decepticon("Скебоб", "Десептиконы", true);
        Autobot dinobot = new Autobot("Динобот", "Диноботы", true);
        transformers.add(skebob);
        transformers.add(dinobot);
        System.out.println("\nВывод списка");
        for (Transformer t : transformers) {
            System.out.println(t);
        }
    }
}
