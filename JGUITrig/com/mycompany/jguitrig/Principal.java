
package com.mycompany.jguitrig;
import javax.swing.*;
import java.awt.*;

public class Principal extends JFrame {
    private Trigonometria trigonometria;
    public Principal() {
        setTitle("Trigonometria GUI");
        setSize(500, 470);
        trigonometria = new Trigonometria();
        trigonometria.setBackground(new Color(93, 139, 73));
        add(trigonometria);
    }
    public static void main(String[] args) {
        Principal p = new Principal();
        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setVisible(true);
    }
}