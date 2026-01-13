package Zadanie_1;

import java.util.Optional;

public class OptionalNameDemo {

    static Optional<String> requestUserName() {
    String username = "Пользователь";

        if (username.isBlank()) {
            return Optional.empty();
        } else {
            return Optional.of(username);
        }
    }

    public static void main(String[] args) {
        Optional<String> name_user = requestUserName();
        if (name_user.isPresent()) {
            String name = name_user.get();
            System.out.println("Привет, " + name + "!");
        } else {
            System.out.println("Ваше право не называть имя!");
        }
    }
}
