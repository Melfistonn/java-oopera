import java.util.ArrayList;
import java.util.List;

public static void main(String[] args) {
    Actor actor1 = new Actor("Николай" , "Николаевич", gender.MALE , 190);
    Actor actor2 = new Actor("Мария", "Ивановна", gender.FEMALE , 170);
    Actor actor3 = new Actor("Андрей","Крылов",gender.MALE,184);
    Actor actor4 = new Actor("Кристина","Воронова",gender.FEMALE , 150);

    List<Actor> actorsListMusical = new ArrayList<>();
    actorsListMusical.add(actor1);
    actorsListMusical.add(actor2);

    List<Actor> actorsListOpera = new ArrayList<>();
    actorsListOpera.add(actor3);
    actorsListOpera.add(actor4);

    List<Actor> actorsListBalet = new ArrayList<>();
    actorsListBalet.add(actor2);
    actorsListBalet.add(actor3);


    Director director1 = new Director("Иван","Смирнов",gender.MALE , 10);
    Director director2 = new Director("Ирина","Снеговна",gender.FEMALE,2);

    Person musicAuthor = new Person("Кирилл", "Иванов",gender.MALE);
    Person choreographer = new Person("Дарья", "Сизова",gender.FEMALE);

    MusicalShow musicalShow = new MusicalShow("РЕЙВ", 120, director1, actorsListMusical,
            musicAuthor,"Текст либерти...");

    Opera opera = new Opera("Опера",70,director2,actorsListOpera,
            musicAuthor,"Текст либерто для оперы...",30);

    Ballet ballet = new Ballet("Балет",150,director1,actorsListBalet,
            musicAuthor,"Текст либерти для балета....",choreographer);

    musicalShow.printActors();
    opera.printActors();
    ballet.printActors();

    opera.replaceActor(actor1, "Крылов");
    opera.printActors();

    ballet.replaceActor(actor1, "Сидоров");

    System.out.println("Либретто оперы «" + opera.title + "»:");
    System.out.println(opera.getLibrettoText());

    System.out.println("Либретто балета «" + ballet.title + "»:");
    System.out.println(ballet.getLibrettoText());
}