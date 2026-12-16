package pl.wisnia.reflection.initializer;

import pl.wisnia.reflection.initializer.cli.CliObjectReader;
import pl.wisnia.reflection.initializer.user.Administrator;
import pl.wisnia.reflection.initializer.user.User;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        CliObjectReader cliObjectReader = new CliObjectReader();
        List<User> users = new ArrayList<>();

        System.out.print("\nAdding Users:");
        try {
            users.addAll(cliObjectReader.readObjects(User.class));
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException |
                 InstantiationException e) {
            System.out.println(e.getMessage());
        }

        System.out.print("\nAdding Administrators:");
        try {
            users.addAll(cliObjectReader.readObjects(Administrator.class));
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException |
                 InstantiationException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nUser list:");
        users.forEach(System.out::println);
    }
}
