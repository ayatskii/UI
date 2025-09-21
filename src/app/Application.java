package app;

import buttons.Button;
import checkboxes.Checkbox;
import dropDown.DropDown;
import factories.GUIFactory;

public class Application {
    private Button button;
    private Checkbox checkbox;
    private DropDown dropDown;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
        dropDown = factory.createDropDown();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
        dropDown.paint();
    }
}
