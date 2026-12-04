package SpecialtyPizzas;

import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import Pizza.Toppings.Topping;
import Pizza.Toppings.ToppingSelection;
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

    @Test
    void shouldAllowCustomerToRemoveDefaultTopping() {
        Margherita pizza = new Margherita(
                PizzaSize.MEDIUM,
                CrustType.REGULAR,
                false,
                List.of(),
                List.of(),
                List.of()
        );

        pizza.removeTopping(Topping.BASIL);

        assertEquals(2, pizza.getToppings().size());
    }

    @Test
    void shouldAllowCustomerToAddTopping() {
        Margherita pizza = new Margherita(
                PizzaSize.MEDIUM,
                CrustType.REGULAR,
                false,
                List.of(),
                List.of(),
                List.of()
        );

        pizza.addTopping(new ToppingSelection(Topping.PEPPERONI, 1));

        assertEquals(4, pizza.getToppings().size());
    }
}