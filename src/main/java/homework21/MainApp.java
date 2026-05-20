package homework21;

public class MainApp {
    public static void main(String[] args) {
        Autobot bumblebee = new Autobot("Бамблби");
        Decepticon wheelie = new Decepticon("Уили", "Десептиконы-малыши", false);

        System.out.println(bumblebee.getName() + "\nКоманда: " + bumblebee.getTeamName() + "\nСторона: " + bumblebee.isKindness() + "\nЦвет глаз: " + bumblebee.getEyeColor());
        bumblebee.run();
        bumblebee.fire();
        bumblebee.charge();
        bumblebee.transform();

        System.out.println();
        System.out.println(wheelie.getName() + "\nКоманда: " + wheelie.getTeamName() + "\nСторона: " + wheelie.isKindness() + "\nЦвет глаз: " + wheelie.getEyeColor());
        wheelie.run();
        wheelie.fire();
        wheelie.charge();
        wheelie.transform();

        wheelie.setKindness(true);
        System.out.println("Смена стороны Уили, теперь сторона: " + wheelie.isKindness());
    }
}
