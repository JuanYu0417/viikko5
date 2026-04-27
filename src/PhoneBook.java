import java.util.HashMap;

public class PhoneBook {

    private HashMap<String, String> phoneBook;

    public PhoneBook() {
        this.phoneBook = new HashMap<>();
    }

    public void add(String name, String number) {
        phoneBook.put(name, number);
    }

    public String find(String name) {
        return phoneBook.get(name);
    }

    public int size() {
        return phoneBook.size();
    }
}
