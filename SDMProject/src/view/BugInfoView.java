package view;

import boundary.Main;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class BugInfoView {
    GridPane gp;
    private Label titleLbl;
    private Label title;

    public GridPane BugInfo()
    {
        gp = Main.mainGrid();
        titleLbl = new Label();
        title = new Label();

        gp.add(titleLbl,0,0);
        gp.add(title,1,0);

	//used when searching for bug reports
        return gp;
    }
}
