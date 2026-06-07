import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PersonServiceUnitTest {

    static class Person {
        int id;
        String name;
        String email;

        private Person(int id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }

        static Person get(int id, String name, String email) {
            return new Person(id, name, email);
        }

    }

    @Test
    void test() {
        String name = "siva";
        int age = 29;
        assertThat(name).isNotBlank();
        assertThat(age).isLessThanOrEqualTo(30);
    }

    @Test
    void testException() {
        assertThatThrownBy(() -> {
            throw new RuntimeException("This is Test Exception");
        }).isInstanceOf(RuntimeException.class)
                .hasMessage("This is Test Exception");
    }

    @Test
    void testRecursiveComparision() {
        Person p1 = Person.get(1, "siva", "siva.k@local");
        Person p2 = Person.get(2, "siva", "siva.k@local");

        System.out.println(p1);
        System.out.println(p2);

        assertThat(p1)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(p2);

        assertThat(p1)
                .usingRecursiveComparison()
                .comparingOnlyFields("name", "email")
                .isEqualTo(p2);

        //marking for gc
        p1 = null;
        p2 = null;

    }

}
