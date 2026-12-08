import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame{
	public BlockMovingByKeyFrame() {
		super("10장_스윙_22010613_이정우");
		setSize(300,300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.add(new JLabel("10장_스윙_22010613_이정우"), BorderLayout.NORTH);
		MyPanel gridPanel = new MyPanel();
		c.add(gridPanel, BorderLayout.CENTER);
		setVisible(true);
		
		gridPanel.setFocusable(true);
		gridPanel.requestFocus();
	}
	
	static class MyPanel extends JPanel{
		private final static int ROWS = 5, COLS = 5;
		private JLabel labels [][] = new JLabel[ROWS][COLS];
		
		private int curCol = 0, curRow = 0;
		private final static Color BLOCKCOLOR = Color.BLUE;
		private final static Color LINECOLOR = Color.PINK;
		private final static Color BASECOLOR = Color.WHITE;
		
		//추가기능: 5칸 이동할 때마다 블록 색 바꾸기
		private final static Color[] COLORS = {BLOCKCOLOR, Color.RED, Color.ORANGE, Color.GREEN, Color.MAGENTA};
		private int colorIndex = 0;   
		private int moveCount = 0;   
		
		public MyPanel() {
			setLayout(new GridLayout(ROWS,COLS, 1,1));
			setBackground(LINECOLOR);
			for(int i = 0; i<labels.length; i++) {
				for(int j = 0; j<labels.length; j++) {
					labels[i][j] = new JLabel();
					labels[i][j].setOpaque(true);
					labels[i][j].setBackground(BASECOLOR);
					add(labels[i][j]);
				}
			}
			labels[curRow][curCol].setBackground(COLORS[colorIndex]);
			
			this.addKeyListener(new KeyAdapter(){
				@Override
				public void keyPressed(KeyEvent e) {
					int key = e.getKeyCode();
					int oldRow = curRow, oldCol = curCol;
					switch(key) {
					case KeyEvent.VK_LEFT:
						if(curCol == 0) break;
						labels[curRow][curCol].setBackground(BASECOLOR);
						curCol--;
						break;
					case KeyEvent.VK_RIGHT:
						if(curCol == COLS -1) break;
						labels[curRow][curCol].setBackground(BASECOLOR);
						curCol++;
						break;
					case KeyEvent.VK_UP:
						if(curRow == 0)
						break;
						labels[curRow][curCol].setBackground(BASECOLOR);
						curRow--;
						break;
					case KeyEvent.VK_DOWN:
						if(curRow == ROWS - 1)
						break;
						labels[curRow][curCol].setBackground(BASECOLOR);
						curRow++;
						break;
					default:
						return;
					}
					
					//추가기능
					if(oldRow != curRow || oldCol != curCol) {
						moveCount++;
						if(moveCount % 5 == 0) {
							colorIndex = (colorIndex +1)%COLORS.length;
						}
					}
				labels[curRow][curCol].setBackground(COLORS[colorIndex]);
				((Component)e.getSource()).repaint();
				}
			});
		}
		private int getArratIndex(int x, int y) {
			return COLS*y + x;
		}
	}
	public static void main(String[] args) {
		new BlockMovingByKeyFrame();
		}
}