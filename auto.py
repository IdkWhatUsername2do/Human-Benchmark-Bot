import pyautogui
import time
counter = 0
time.sleep(1)
pyautogui.click(816,486)

time.sleep(4)
while True:
    time.sleep(1)
    pyautogui.moveTo(747,683)
    time.sleep(0.5)
    if counter == 7:
        pyautogui.dragTo(747, 550,button='left')
    else:
        pyautogui.dragTo(747, 560,button='left')
    time.sleep(3)

    counter+= 1
    
    if counter == 8:
        time.sleep(8)
        pyautogui.click(816,486)
        counter = 0
        time.sleep(4)

   