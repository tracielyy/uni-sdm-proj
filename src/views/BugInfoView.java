package views;

import main.Main;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class BugInfoView {
    GridPane gp;
    private Label titleLbl;
    private Label title;

    public GridPane BugInfo()
    {
        gp = Main.mainGrid(); // default properties
        titleLbl = new Label();
        title = new Label();

        gp.add(titleLbl,0,0);
        gp.add(title,1,0);


        return gp;
    }
}