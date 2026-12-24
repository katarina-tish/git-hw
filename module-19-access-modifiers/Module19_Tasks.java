import access.PublicTest;

public class Module19_Tasks {

    public static void main(String[] args) {
        PublicTest test = new PublicTest();
        test.showPublic();
        test.showDefault();

        ChildTest child = new ChildTest();
        child.showProtected();

        test.showPrivate();
    }
}

class ChildTest extends PublicTest {

    public void showProtected() {
        ProtectedTest.show();
    }
}
