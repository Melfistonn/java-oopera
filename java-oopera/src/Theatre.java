import java.util.ArrayList;
import java.util.List;
public class Theatre {

    public static void main(String[] args) {
        Actor actor1 = new Actor("Николай", "Николаевич", Gender.MALE, 190);
        Actor actor2 = new Actor("Мария", "Ивановна", Gender.FEMALE, 170);
        Actor actor3 = new Actor("Андрей", "Крылов", Gender.MALE, 184);
        Actor actor4 = new Actor("Кристина", "Воронова", Gender.FEMALE, 150);

        Director director1 = new Director("Иван", "Смирнов", Gender.MALE, 10);
        Director director2 = new Director("Ирина", "Снеговна", Gender.FEMALE, 2);

        Person musicAuthor = new Person("Кирилл", "Иванов", Gender.MALE);
        Person choreographer = new Person("Дарья", "Сизова", Gender.FEMALE);

        MusicalShow musicalShow = new MusicalShow("РЕЙВ", 120, director1,
                musicAuthor, "Текст либретто для мюзикла...");

        Opera opera = new Opera("Опера", 70, director2,
                musicAuthor, "Текст либретто для оперы...", 30);

        Ballet ballet = new Ballet("Балет", 150, director1,
                musicAuthor, "Текст либретто для балета...", choreographer);

        musicalShow.addActor(actor1);
        musicalShow.addActor(actor2);

        opera.addActor(actor3);
        opera.addActor(actor4);

        ballet.addActor(actor2);
        ballet.addActor(actor3);

        musicalShow.printActors();
        opera.printActors();
        ballet.printActors();

        opera.replaceActor(actor1, "Крылов");
        opera.printActors();

        ballet.replaceActor(actor1, "Крылов");

        System.out.println("Либретто оперы «" + opera.title + "»:");
        System.out.println(opera.getLibrettoText());

        System.out.println("Либретто балета «" + ballet.title + "»:");
        System.out.println(ballet.getLibrettoText());
    }
}