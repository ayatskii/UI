package factories;

import buttons.Button;
import checkboxes.Checkbox;
import dropDown.DropDown;


public interface GUIFactory {
    Button createButton();
    DropDown createDropDown();
    Checkbox createCheckbox();
}
