import org.junit.jupiter.api.*;

class LifecycleCallbackMethodsDemoTest {

        @BeforeAll
        static void beforeAll() {
            System.out.println("----------- Before all Callback -------------");
        }

        @AfterAll
        static void afterAll() {
            System.out.println("----------- After all Callback -------------");
        }

        @BeforeEach
        void beforeEach() {
            System.out.println("----------- Before Each Callback -------------");
        }

        @AfterEach
        void afterEach() {
            System.out.println("----------- After Each Callback -------------");
        }

        @Test
        void test1() {
            System.out.println("----------- Test 1 -------------");
        }

        @Test
        void test2() {
            System.out.println("----------- Test 2 -------------");
        }

    }