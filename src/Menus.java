import javax.swing.*;

public class Menus {

    public static JMenuBar setMenu(){


        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        JMenuItem menuItem = new JMenuItem("Salir");
        menuBar.add(menu);
        menu.add(menuItem);



        menuItem.addActionListener(e -> System.exit(0));

        return menuBar;
    }
}