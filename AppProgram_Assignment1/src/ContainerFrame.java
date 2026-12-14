import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JFrame;
import java.awt.BorderLayout;


// ContainerFrame class for CE203 Assignment to use and modify if needed
// Date: 28/10/2026
// Author: F. Doctor

// A skeleton JFrame class has been provided which you would need to modifiy to include the other GUI components
// data structre and functionality specified in the assignment specification
public class ContainerFrame extends JFrame{

    JButton drawPolygon1;    // Example Button to select Polygon 1 to draw

    int drawSelection = 0;   // Selection variable to determine which Polygon is selected to be drawn

    // Here I have provided an example of one PolygonContainer objects where the number of sides
    // and side length of the polygon are hardcoded.
    // These should be input from the application text fields where the user would type them in.
    // This would create new PolygonContainer objects that would be stored in and accessed from
    // an ArrayList data structure rather than be explicitly defined as below

    RegPolygon polyContain1 = new RegPolygon(5, 10, 100);

    public void createComponents() {

        ContainerButtonHandler cbHandler = new ContainerButtonHandler(this);
        drawPolygon1 = new JButton("DrawPoly");
        drawPolygon1.addActionListener(cbHandler);
        JPanel drawPanel = new ContainerPanel(this);
        JPanel buttPanel = new JPanel();
        buttPanel.add(drawPolygon1);

        add(drawPanel, BorderLayout.CENTER);
        add(buttPanel, BorderLayout.SOUTH);

        setSize(500, 500);
        setVisible(true);
        setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );	// Close action.
    }

    public static void main(String[] args) {

        ContainerFrame cFrame = new ContainerFrame();
        cFrame.createComponents();
    }

}
