import org.junit.jupiter.api.Test;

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

    @Test
    public void testSetIDNum() {
        p.setIDNum("54321");
        assert p.getIDNum().equals("54321");
    }
    @Test
    public void testSetFirstName() {
        p.setFirstName("Jane");
        assert p.getFirstName().equals("Jane");
    }
    @Test
    public void testSetLastName() {
        p.setLastName("Smith");
        assert p.getLastName().equals("Smith");
    }
    @Test
    public void testSetTitle() {
        p.setTitle("Ms.");
        assert p.getTitle().equals("Ms.");
    }
    @Test
    public void testSetYOB() {
        p.setYOB(1985);
        assert p.getYOB() == 1985;
    }
}
