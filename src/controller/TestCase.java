
package controller;
import model.*;

public class TestCase {
    
    public void run(){
        
        Validation va = new Validation();
        System.out.println("===== Shape Program =====");
        
        double width = va.checkPositionDouble("Input Width: ");
        double length = va.checkPositionDouble("Input Length: ");
        Shape rec = new Rectangle(width, length);
        
        double radius = va.checkPositionDouble("Input Radius: ");
        Shape cir = new Circle(radius);
        
        double[] side = va.inputSideOfTriangle();
        Shape tri = new Triangle(side[0], side[1], side[2]);
        
        
        rec.printResult();
        cir.printResult();
        tri.printResult();
        
    }
    
}
