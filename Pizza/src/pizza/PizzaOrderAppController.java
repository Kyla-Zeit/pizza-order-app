package pizza;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;

public class PizzaOrderAppController implements Initializable
{
	    @FXML
	    private Label lblSize;	    
	    @FXML
	    private ChoiceBox<String> cbSize;
	    private final String[] sizeItems = {"Small", "Medium", "Large"};
	    private final ObservableList<String> sizeList = FXCollections.observableArrayList(sizeItems);

	    @FXML
	    private Label lblQuantity;
	    @FXML
	    private TextField tfQuantity;

	    @FXML
	    private Label lblType;
	    @FXML
	    private RadioButton rdbtMeat;
	    @FXML
	    private RadioButton rdbtHawaiian;
	    @FXML
	    private RadioButton rdbtVegetarian;
	    
	    @FXML
	    private Button btnOrder;
	    @FXML
	    private Button btnReset;

	    @FXML
	    private TextArea taSalesSummary;
	    @FXML
	    private TextArea taSummary;
	    
	 	@FXML
	    private Button btnCalculateSales;
	    
	    @Override
	    public void initialize(URL url, ResourceBundle rb) 
	    {
	        // TODO
	        cbSize.setItems(sizeList);
	    }    

	    @FXML
	    private void btnOrder_Clicked(ActionEvent event)
	    {
	        String type;
	        double price;

	        if (rdbtMeat.isSelected())
	        {
	            type = rdbtMeat.getText().trim();
	            price = 13.99;
	        }
	        else if (rdbtHawaiian.isSelected())
	        {
	            type = rdbtHawaiian.getText().trim();
	            price = 21.50;
	        }
	        else if (rdbtVegetarian.isSelected())
	        {
	            type = rdbtVegetarian.getText().trim();
	            price = 16.95;
	        }
	        else
	        {
	            taSummary.appendText("---Please select a Pizza!---\n");
	            return;
	        }

	        String size = cbSize.getValue();
	        if (size == null)
	        {
	            taSummary.appendText("---Please select a size!---\n");
	            return;
	        }

	        int quantity;
	        try
	        {
	            quantity = Integer.parseInt(tfQuantity.getText().trim());
	        }
	        catch (NumberFormatException | NullPointerException ex)
	        {
	            taSummary.appendText("---Please enter a whole-number quantity!---\n");
	            return;
	        }

	        if (quantity <= 0)
	        {
	            taSummary.appendText("---Quantity must be at least 1!---\n");
	            return;
	        }

	        Pizza pizza = new Pizza();
	        pizza.setPrice(price);
	        pizza.setQuantity(quantity);

	        taSummary.appendText(String.format(
	                "Type: %s%nPrice: $%.2f%nQuantity: %d%nSize: %s%n------------%nTotal: $%.2f%n%n",
	                type, pizza.getPrice(), pizza.getQuantity(), size, pizza.getTotal()));
	    }

	    @FXML
	    private void btnReset_Clicked(ActionEvent event) 
	    {
	    	rdbtMeat.setSelected(false);
	        rdbtHawaiian.setSelected(false);
	        rdbtVegetarian.setSelected(false);
	        tfQuantity.setText(null);
	        cbSize.setValue(null);
	        taSummary.setText(null);
	    }
}