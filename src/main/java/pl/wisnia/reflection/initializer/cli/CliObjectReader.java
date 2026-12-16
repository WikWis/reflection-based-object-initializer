package pl.wisnia.reflection.initializer.cli;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

// A class that initializes a list of objects from CLI input.
// It populates each field using a setter that accepts a String argument.
// The target class must have a public no-argument constructor.
public final class CliObjectReader {

    private final Scanner scanner;

    public CliObjectReader() {
        this.scanner = new Scanner(System.in);
    }

    public <T> List<T> readObjects(Class<T> clazz) throws InvocationTargetException, NoSuchMethodException, IllegalAccessException, InstantiationException {
        List<T> objects = new ArrayList<>();

        while (true) {
            System.out.print("\nDo you wanna add other object (Yes / No): ");
            String CliInput = scanner.nextLine();

            if (CliInput.equalsIgnoreCase("NO")) break;

            T object = this.readSingleObject(clazz);
            objects.add(object);

            System.out.println("Object added.");
        }

        return objects;
    }

    private <T> T readSingleObject(Class<T> clazz) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, InstantiationException {
        T object = clazz.getDeclaredConstructor().newInstance();
        System.out.println("\n" + clazz.getName() + ": ");

        List<Field> allFields = this.getAllFields(clazz);
        for (Field field : allFields) {
            System.out.print("\t" + field.getName() + ": ");
            this.findSetterMethod(field, clazz).invoke(object, scanner.nextLine());
        }

        return object;
    }

    private <T> Method findSetterMethod(Field field, Class<T> clazz) throws NoSuchMethodException {
        String fieldName = CliObjectReader.capitalize(field.getName());
        return clazz.getMethod("set" + fieldName, String.class);
    }

    //    Inspired by https://www.baeldung.com/java-reflection-class-fields
    //    I'm not smart enough :<
    private <T> List<Field> getAllFields(Class<T> clazz) {
        if (clazz == null) {
            return Collections.emptyList();
        }
        List<Field> result = new ArrayList<>(getAllFields(clazz.getSuperclass()));
        List<Field> filteredFields = Arrays.stream(clazz.getDeclaredFields())
                .toList();
        result.addAll(filteredFields);
        return result;
    }

    private static String capitalize(String fieldName) {
        return fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
    }
}
