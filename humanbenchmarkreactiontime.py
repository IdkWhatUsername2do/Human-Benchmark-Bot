import pyautogui
import time

color = (255,255,255,255)
while (True):
    m = pyautogui.position()
    s = pyautogui.screenshot(region=(m[0],m[1],m[0]+1,m[1]+1))
   
    if abs(sum(s.getpixel((m[0], m[1])))-sum(color)) < 35:
        print('b')
        with pyautogui.hold('f'):
            pyautogui.sleep(1)
    else:
        print((sum(s.getpixel((m[0], m[1]))),sum(color)))
                
             
            
w
    
