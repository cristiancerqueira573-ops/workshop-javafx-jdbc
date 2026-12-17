package gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;

import java.net.URL;
import java.util.ResourceBundle;

public class MainViewController implements Initializable {

@FXML
 private MenuItem menuItemSeller;
@FXML
 private MenuItem menuItemDepartment;
@FXML
 private MenuItem menuItemAbout;


@FXML
public void onMenuItemSellerAction(ActionEvent event) {
    System.out.println("Seller menu item clicked");
}

@FXML
public void onMenuItemDepartmentAction(ActionEvent event) {
    System.out.println("Department menu item clicked");
}

@FXML
public void onMenuItemAboutAction(ActionEvent event) {
    System.out.println("About menu item clicked");
}

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }
}
