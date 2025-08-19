

import java.awt.Color;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.AWTException;
import java.util.concurrent.TimeUnit;
public class humanbenchmarkaim{
    public static void main(String[] args) throws InterruptedException {
        try {

            Robot robot = new Robot();
            int mask = InputEvent.BUTTON1_DOWN_MASK;
            int k = 0;
            
            Color winColor;
            while (true){
                boolean clicked = false;
               
                //TimeUnit.MILLISECONDS.sleep(2001);
            
            for (int i = k; i < 1530; i+=90){
                for (int j = 290; j < 740; j+=90){
                    
                
                Color color = robot.getPixelColor(i, j);
                
                if ((color.getRed() == 155) && color.getGreen() == 195 && color.getBlue() == 232 || (color.getRed() == 255 && color.getGreen() == 255 && color.getBlue() == 255)){
                    winColor = robot.getPixelColor(743, 635);
                    if((winColor.getRed()==255 && winColor.getGreen()==209 && winColor.getBlue() == 84)){
                       System.exit(0);
                    }
                    robot.mouseMove(i,j);
                    robot.mousePress(mask);
                    robot.mouseRelease(mask);
                    clicked = true;
                   
                 
                }else{

                    
                };  
                
            }
           
         

            }
            if(!clicked){
                k+=20;
                k %= 80;
            }
            
            
        } 
    
        }catch (AWTException e) {
            e.printStackTrace();
    }
    }
}