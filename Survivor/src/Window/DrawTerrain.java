

package Window;

import javax.swing.*;
import java.awt.*;

public class DrawTerrain {

    private JPanel PANEL;
    int width;
    int height;
    int x, y;
    int jump = 50;
    int time = 5;

    public DrawTerrain(JPanel PANEL, int x, int y) {
        this.PANEL = PANEL;
        width = PANEL.getWidth();
        height = PANEL.getHeight();
        this.x = x;
        this.y = y;
    }

    public void Gravity() {
        Graphics2D gr = (Graphics2D) PANEL.getGraphics();
        gr.setColor(new Color(0, 0, 0));
        for (int i = 0; i <= jump; i++) {
            gr.clearRect(0, 0, width, height);
            y -= 1;

            gr.fillOval(x, y, 10, 10);
            try {
                Thread.sleep(time);
            } catch (Exception E) {
            }
        }

        for (int i = 0; i <= jump; i++) {
            gr.clearRect(0, 0, width, height);
            y += 1;

            gr.fillOval(x, y, 10, 10);
            try {
                Thread.sleep(time);
            } catch (Exception E) {
            }
        }
    }

    public void Obstacules() {

        Graphics2D gr = (Graphics2D) PANEL.getGraphics();
        gr.setColor(new Color(255, 0, 0));
        for (int i = 500; i >= 0; i--) {
            gr.clearRect(0, 0, width, height);
            gr.fillRect(i, 250, 10, 10);
            try {
                Thread.sleep(time);
            } catch (Exception E) {
            }
            if (y == i) {
                System.out.println("Your loser");
            }
        }
    }

}