package 자바실습;


import java.util.*;
import javax.swing.*;
import java.awt.*;

public class Main extends JFrame{
	private Color[] color = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
            Color.CYAN, Color.BLUE, Color.MAGENTA, Color.GRAY,
            Color.PINK, Color.LIGHT_GRAY, Color.WHITE, Color.DARK_GRAY,
            Color.BLACK, Color.ORANGE, Color.BLUE, Color.MAGENTA};
	public Main() {
		super("4x4 Color 프레임(22010613 이정우)");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new GridLayout(4,4));
		
		JLabel [] label = new JLabel [16];
		
		for(int i = 0; i<label.length; i++) {
			
			label[i] = new JLabel(Integer.toString(i));
			label[i].setOpaque(true);
			label[i].setBackground(color[i]);
			
			//추가한 기능
			if(Math.random() < 0.4) {
				boolean black = Math.random() < 0.5;
				if(color[i] == Color.BLACK) black = false;
				if(color[i] == Color.WHITE) black = true;
					
				JLabel stone = new JLabel("●", SwingConstants.CENTER);
				stone.setForeground(black ? Color.BLACK : Color.WHITE);
				
				label[i].setLayout(new BorderLayout());
				label[i].add(stone, BorderLayout.CENTER);
			}
			//---------------------------------------------------------
			
			c.add(label[i]);
			
			
		}
		
		
		
		setSize(600, 250);
		setVisible(true);
	}
	
	public static void main(String[] args) {
	
		new Main();
	
	}
}