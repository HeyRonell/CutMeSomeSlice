package SpecialtyPizzas;

import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import SpecialtyPizzas.Margherita;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MargheritaTest {

    @Test
    void shouldStartWithDefaultToppings() {
        Margherita pizza = new Margherita(
                PizzaSize.MEDIUM,
                CrustType.REGULAR,
                false,
                List.of(),
                List.of(),
                List.of()
        );

        assertEquals(3, pizza.getToppings().size());
    }
}