public class PersonTest {
    Person p = new Person("12345", "John", "Doe", "Mr.", 1990);

    @org.junit.jupiter.api.Test
    public void testGetIDNum() {
        assert p.getIDNum().equals("12345");
    }

    @org.junit.jupiter.api.Test
    public void testGetFirstName() {
        assert p.getFirstName().equals("John");
    }

    @org.junit.jupiter.api.Test
    public void testGetLastName() {
        assert p.getLastName().equals("Doe");
    }
    @org.junit.jupiter.api.Test
    public void testGetTitle() {
        assert p.getTitle().equals("Mr.");
    }
    @org.junit.jupiter.api.Test
    public void testGetYOB() {
        assert p.getYOB() == 1990;
    }


}
