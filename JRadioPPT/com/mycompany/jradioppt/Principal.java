package com.mycompany.jradioppt;
import javax.swing.*;
import java.awt.*;

public class Principal extends JFrame{
    private Jogo jogo;

    public Principal (){
        setTitle("Pedra, Papel ou Tesoura");
        setSize(600, 600);
        jogo = new Jogo();
        jogo.setBackground(new Color(115, 164, 114));
        add(jogo);
    }
    
    public static void main (String[]args){
        Principal p = new Principal();
        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setVisible(true);

    }
}
