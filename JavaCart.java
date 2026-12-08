import java.util.ArrayList;
import java.util.List;

public class JavaCart {
    private final List<String> items = new ArrayList<>();

    public void javaAddItem(String item) {
        items.add(item);
    }

    public boolean javaRemoveItem(String item) {
        return items.remove(item);
    }
}
