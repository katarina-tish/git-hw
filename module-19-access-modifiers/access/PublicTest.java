package access;

public class PublicTest {

    public void showPublic() {
        System.out.println("public: доступ из другого пакета");
    }

    public void showDefault() {
        DefaultTest test = new DefaultTest();
        test.show();
    }

    public void showPrivate() {
        PrivateTest test = new PrivateTest();
        test.show();
    }

    protected static class ProtectedTest {
        public static void show() {
            System.out.println("protected: доступ из класса-наследника");
        }
    }

    private static class PrivateTest {
        void show() {
            System.out.println("private: доступ внутри PublicTest");
        }
    }
}

class DefaultTest {

    void show() {
        System.out.println("default: доступ внутри пакета access");
    }
}
