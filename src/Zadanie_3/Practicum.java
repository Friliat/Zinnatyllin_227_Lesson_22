package Zadanie_3;

import java.util.Optional;

public class Practicum {
    public static void main(String[] args) {
        SearchService searchService = new SearchService();

        Optional<Candy> candyOptional = searchService.search("Африка");

        if (candyOptional.isPresent()) {
            Candy candy = candyOptional.get();
            System.out.println("Товар \"" + candy.name + "\" доступен в количестве " + candy.amount + " кг по цене " + candy.price + " руб за кг");
        } else {
            System.out.println("Данный товар не найден.");
        }
    }
}
