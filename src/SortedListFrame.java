import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SortedListFrame extends JFrame {
    JPanel MainPnl, TitlePnl, BtnPnl, DisplayPnl;
    JLabel TitleLbl;
    JTextArea display;
    JScrollPane scroller;
    JButton AddBtn, SearchBtn, QuitBtn, ShowBtn;

    SortedList list = SortedList.getInstance();

    SortedListFrame(){
        super("SortedList");
        MainPnl = new JPanel();
        MainPnl.setLayout(new BorderLayout(50,50));
        add(MainPnl);

        createTitlePnl();
        createDisplayPnl();
        createBtnPnl();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 750);
        setVisible(true);

        boolean done = false;
        do{
            addToList();
            if(JOptionPane.showConfirmDialog(this, "Are you done adding items to the list?", "Are you Done?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION){
                done = true;
            }
        }while(!done);
    }

    private void createBtnPnl() {
        BtnPnl = new JPanel();
        BtnPnl.setLayout(new GridLayout(1,4));
        AddBtn = new JButton("Add");
        SearchBtn = new JButton("Search");
        ShowBtn = new JButton("Show");
        QuitBtn = new JButton("Quit");
        BtnPnl.add(AddBtn);
        BtnPnl.add(SearchBtn);
        BtnPnl.add(ShowBtn);
        BtnPnl.add(QuitBtn);
        QuitBtn.addActionListener(_ -> System.exit(0));
        AddBtn.addActionListener(_ -> addToList());
        SearchBtn.addActionListener(_ -> searchList());
        ShowBtn.addActionListener(_ -> showList());
        MainPnl.add(BtnPnl, BorderLayout.SOUTH);
    }

    private void showList(){
        display.setText("");
        for(int j = 0; j < list.getList().size(); j++){
            display.append((j + 1) + ". " + list.getList().get(j) + "\n");
        }
    }

    private void searchList(){
        String searchText = JOptionPane.showInputDialog("Enter Search Text");
        int index;
        if(list.getList().contains(searchText)){
            index = list.search(list.getList().toArray(new String[0]), searchText, 0, list.getList().size() - 1);
            display.setText(index + ". " + list.getList().get(index));
        }else{
            index = list.addBinarySearch(list.getList().toArray(new String[0]), searchText, 0, list.getList().size() - 1);
            display.setText("This string is not in the list.\nIf it was in the list it would be in the " + (index + 1) + " position.");
        }
    }

    private void addToList() {
        list.add(JOptionPane.showInputDialog(MainPnl, "Add an item to the list", "Add an Item", JOptionPane.QUESTION_MESSAGE));
        showList();
    }

    private void createDisplayPnl() {
        DisplayPnl = new JPanel();
        display = new JTextArea(20, 75);
        display.setEditable(false);
        display.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        scroller = new JScrollPane(display);
        DisplayPnl.add(scroller);
        MainPnl.add(DisplayPnl, BorderLayout.CENTER);
    }

    private void createTitlePnl() {
        TitlePnl = new JPanel();
        TitleLbl = new JLabel("Sorted List");
        TitleLbl.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        TitlePnl.add(TitleLbl);
        MainPnl.add(TitlePnl, BorderLayout.NORTH);
    }

    public static void main(String[] args) {
        new SortedListFrame();
    }
}
