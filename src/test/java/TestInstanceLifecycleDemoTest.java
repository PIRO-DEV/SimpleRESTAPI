import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.EnabledOnJre;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.condition.OS;

import java.util.concurrent.TimeUnit;

@TestInstance(TestInstance.Lifecycle.PER_CLASS) //good enough for a unit test
@Tag("unit")
public class TestInstanceLifecycleDemoTest {


    @Test
    @DisplayName("Test_1")
    @Tag("functional")
    @EnabledOnOs(OS.MAC)
    void test1() {
        System.out.println("----------- Test 1 "+this.hashCode()+" -------------");
    }

    @Test
    @DisplayName("Test_2")
    @Tag("integration")
    @Disabled
    void test2() {
        System.out.println("----------- Test 2 "+this.hashCode()+" -------------");
    }

    @Test
    @DisplayName("Test_1")
    @Tag("unit")
    @EnabledOnJre(JRE.JAVA_21)
    @Timeout(value = 1, unit = TimeUnit.NANOSECONDS)
    void test3() {
        System.out.println("----------- Test 3 "+this.hashCode()+" -------------");
    }

}
