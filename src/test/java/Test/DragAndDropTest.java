package Test;

import org.testng.annotations.Test;

import Base.base;
import pages.DragAndDropPage;

public class DragAndDropTest extends base {

    @Test
    public void dragAndDrop() {

        DragAndDropPage page = new DragAndDropPage(driver);

        page.openDragAndDrop();
        page.dragAndDrop();
    }
}