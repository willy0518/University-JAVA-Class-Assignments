
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
	public MoneyChangerFrame() {
		setTitle("Money Changer_이정우_22010613");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setContentPane(new MyPanel());
		
		setSize(300,300); setVisible(true);
	}
	class MyPanel extends JPanel{
		private int [] unit = { 50000, 10000, 1000, 500, 100, 50, 10, 1};
		private String [] text = {"오만원", "만원", "천원","500원", "100원", "50원", "10원", "1원"};
		private JTextField source;
		private JTextField [] tf = new JTextField [8];
		
		//추가기능
		private JCheckBox[] cb = new JCheckBox[8];
		
		public MyPanel() {
			setBackground(Color.YELLOW);
			setLayout(null);
			
			JLabel la = new JLabel("금액");
			la.setHorizontalAlignment(JLabel.RIGHT);
			la.setSize(50,20);
			la.setLocation(20,20);
			add(la);
			
			source = new JTextField(30);
			source.setSize(100,20);
			source.setLocation(100,20);
			add(source);
			
			JButton calcBtn = new JButton("계산");
			calcBtn.setSize(70,20);
			calcBtn.setLocation(210, 20);
			add(calcBtn);
			
			//체크박스 상태가 바뀌면 다시 계산
			class MyItemListener implements ItemListener{
				public void itemStateChanged(ItemEvent e) {
					calculate();
				}
			}
			
			//추가기능
			MyItemListener listener = new MyItemListener();
			
			for(int i = 0; i<text.length; i++) {
				la = new JLabel(text[i]);
				la.setHorizontalAlignment(JLabel.RIGHT);
				la.setSize(50,20);
				la.setLocation(50, 50+i*20);
				add(la);
				tf[i] = new JTextField(30);
				tf[i].setHorizontalAlignment(JTextField.CENTER);
				tf[i].setSize(70,20);
				tf[i].setLocation(120, 50+i*20);
				add(tf[i]);
				
				//체크박스 추가
				cb[i] = new JCheckBox("", true);
				cb[i].setOpaque(false);
				cb[i].setSize(25,20);;
				cb[i].setLocation(200, 50+i*20);
				cb[i].addItemListener(listener);
				add(cb[i]);
			}
			//1원은 무조건 고정
			cb[unit.length-1].setEnabled(false);
			
			

			
			calcBtn.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					calculate();
				}
			});	
		}
		
		private void calculate() {
			String str = source.getText();
			if(str.length() == 0) return;
			
			int money = Integer.parseInt(str);
			int res;
			
			for(int i = 0; i<unit.length; i++) {
				if(!cb[i].isSelected()) { //비활성화
					tf[i].setText("-");
					continue;
				}
				res = money/unit[i];
				tf[i].setText(Integer.toString(res));
				
				if(res > 0 ) money = money%unit[i];
			}
		}
		
	}
	public static void main(String[] args) {
		new MoneyChangerFrame();
	}
}
