

import java.awt.Color;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.AWTException;
import java.util.concurrent.TimeUnit;
public class humanbenchmark{
    public static void main(String[] args) throws InterruptedException {
        try {
            Robot robot = new Robot();
            int mask = InputEvent.BUTTON1_DOWN_MASK;
            while (true){
            Color color = robot.getPixelColor(400, 600);
            if ((color.getRed() == 76) && color.getGreen() == 219 && color.getBlue() == 106){
                //TimeUnit.MILLISECONDS.sleep(2001);
                robot.mousePress(mask);
                robot.mouseRelease(mask);

            }else{
            // Print the RGB information of the pixel color
            System.out.println("Red   = " + color.getRed());
            System.out.println("Green = " + color.getGreen());
            System.out.println("Blue  = " + color.getBlue());
         

            }
            
        } 
        }catch (AWTException e) {
            e.printStackTrace();
    }
    }
}