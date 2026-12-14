import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Show {

    public String title;
    public  int duration;
    public Director director;
    public List<Actor> listOfActors = new ArrayList<>();

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>();
    }

    public void printActors() {
        if (listOfActors == null || listOfActors.isEmpty()) {
            System.out.println("В спектакле «" + title + "» пока нет актёров.");
            return;
        }
        System.out.println("Актёры спектакля «" + title + "»:");
        for (Actor actor : listOfActors) {
            System.out.println("- " + actor);
        }
    }
    public void addActor(Actor newActor) {
        if (newActor == null) {
            return;
        }
        if (listOfActors.contains(newActor)) {
            System.out.println("Актёр " + newActor + " уже участвует в спектакле «" + title + "».");
        } else {
            listOfActors.add(newActor);
            System.out.println("Актёр " + newActor + " добавлен в спектакль «" + title + "».");
        }
    }

    public void replaceActor(Actor newActor, String surnameToReplace) {
        if (newActor == null || surnameToReplace == null) {
            System.out.println("Ошибка: новый актёр или фамилия для замены не могут быть null.");
            return;
        }

        if (listOfActors.contains(newActor)) {
            System.out.println("Актёр " + newActor + " уже участвует в спектакле «" + title + "».");
            return;
        }

        for (int i = 0; i < listOfActors.size(); i++) {
            if (Objects.equals(listOfActors.get(i).surname, surnameToReplace)) {
                Actor oldActor = listOfActors.set(i, newActor);
                System.out.println("В спектакле «" + title + "» актёр " + oldActor + " заменён на " + newActor + ".");
                return;
            }
        }

        System.out.println("Актёр с фамилией «" + surnameToReplace + "» не найден в спектакле «" + title + "».");
    }
}
