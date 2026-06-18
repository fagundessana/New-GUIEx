package com.mycompany.jtablelua;
import javax.swing.*;
import java.awt.*;

public class Principal extends JFrame{
    private Calcular calculo;

    public Principal (){
        setTitle("Você em outro planeta");
        setSize(600, 600);
        calculo = new Calcular();
        calculo.setBackground(new Color(115, 164, 114));
        add(calculo);
    }
    
    public static void main (String[]args){
        Principal p = new Principal();
        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setVisible(true);

    }
}
