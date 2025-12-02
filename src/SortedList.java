import javax.swing.*;
import java.util.ArrayList;
import java.util.Objects;

public class SortedList {
    ArrayList<String> strings = new ArrayList<>();

    private static final SortedList INSTANCE = new SortedList();
    public SortedList() {
    }

    public static SortedList getInstance() {
        return INSTANCE;
    }

    public ArrayList<String> getList() {
        return strings;
    }

    public void add(String item) {
        if (!item.isEmpty()) {
            if(strings.isEmpty()) {
                strings.add(item);
            }else{
                if(!strings.contains(item)) {
                    strings.add(addBinarySearch(strings.toArray(new String[0]), item, 0, strings.size() - 1), item);
                }else{
                    JOptionPane.showMessageDialog(null, "Duplicate item");
                }
            }
        }else{
            JOptionPane.showMessageDialog(null, "You entered an invalid string");
        }
    }

    public int addBinarySearch(String[] strings, String item, int low, int high) {
        int mid = 0;
        if(low <= high) {
            mid = ((low + high) / 2);
            // If there is only 2 strings to compare left
            if((high - low) < 2){
                // if item is before the lowest string
                if(item.compareTo(strings[low]) < 0){
                    return low;
                // if item is after the highest string
                }else if(item.compareTo(strings[high]) > 0){
                    return high + 1;
                }else{
                    return high;
                }
            }

            if(item.compareTo(strings[mid]) < 0){
                return addBinarySearch(strings, item, low, mid - 1);
            }else{
                return addBinarySearch(strings, item, mid + 1, high);
            }

        }else{
            return -1;
        }
    }

    public int search(String[] strings, String item, int low, int high){
        if (low <= high)
        {
            int mid = (low + high) / 2;

            if (Objects.equals(strings[mid], item))
            {
                return mid;
            }
            else if (strings[mid].compareToIgnoreCase(item) > 0 )
            {
                return search(strings, item, low, mid + 1);
            }
            else
            {
                return search(strings, item, low, mid - 1);
            }
        }
        else
        {
            return -1;
        }
    }
}
