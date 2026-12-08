import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class BlockCreationAndDraggingFrame extends JFrame {
	public BlockCreationAndDraggingFrame() {
		super("블록 생성 및 드래깅 배치(22010613 이정우)");
		setSize(400,400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		MyPanel contentPane = new MyPanel();
		setContentPane(contentPane);
		setVisible(true);
		
		contentPane.setFocusable(true);
		contentPane.requestFocus();
		
	}
	
	class MyPanel extends JPanel{
		private MyMouse ml = new MyMouse();
		
		private final int SIZE = 80; //블록 1개 크기
		private final int TOL = 20; //오차 범위
		
		
		public MyPanel() {
			setLayout(null);
			this.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent e) {
					if(e.getKeyChar() != 'm') return;
					
					JLabel la = new JLabel();
					la.setSize(80, 80);
					la.setLocation(100,100);
					la.setOpaque(true);
					int r = (int)(Math.random()*256);
					int g = (int)(Math.random()*256);
					int b = (int)(Math.random()*256);
					la.setBackground(new Color(r,g,b));
					la.addMouseListener(ml);
					la.addMouseMotionListener(ml);
					
					MyPanel.this.add(la);
					MyPanel.this.repaint();
				}
			});
		}
		//-------- 추가 기능---------------------------//
		//오차범위 안에 블록이 있는 지 확인하는 메소드
		private JLabel findBlockNear(int x, int y) {
			Component[] comps = getComponents(); //pane에 붙은 모든 컴포넌트 가져오기
			
			for(int i = 0; i<comps.length; i++) {
				JLabel la = (JLabel)comps[i];
				if(la.getWidth() != SIZE) {//합쳐진 블록은 다시 합치기 불가능
					continue;
				}
				if(Math.abs(la.getX() - x) <= TOL && Math.abs(la.getY()-y) <= TOL) return la; //오차범위 안에 있는 지 확인
			}
			return null; //오차범위를 벗어나면 존재하지 않으니 null
		}
		
		//놓은 블록이 다른 블록과 2X2를 이루면 큰 블록 하나로 합쳐지는 기능
		private void Merge(JLabel dropped) {
			if(dropped.getWidth()!=SIZE) return; //큰 블록을 놓으면 기능 수행 안함
			
			//놓은 블록 위치에서 2x2의 왼쪽 위까지 이동거리(기준을 왼쪽 위로 잡음)
			int[] dx = {0, -SIZE, 0, -SIZE}; //왼쪽 위, 오른쪽 위, 왼쪽 아래, 오른쪽 아래
			int[] dy = {0, 0, -SIZE, -SIZE}; //왼쪽 위, 오른쪽 위, 왼쪽 아래, 오른쪽 아래
			
			for(int k = 0; k<4; k++) {
				int bx = dropped.getX() + dx[k];
				int by = dropped.getY() + dy[k];
				
				JLabel b1 = findBlockNear(bx, by);			//왼쪽 위
				JLabel b2 = findBlockNear(bx+SIZE, by);		//오른쪽 위
				JLabel b3 = findBlockNear(bx, by+SIZE);		//왼쪽 아래
				JLabel b4 = findBlockNear(bx+SIZE, by+SIZE);//오른쪽 아래
				
				//검사
				if(b1 != null && b2 != null && b3!=null && b4 != null) {
					JLabel[] small = {b1, b2, b3, b4};
					
					//색은 작은 4개의 RGB 평균
					int r = 0, g = 0, b = 0;
					for(int i =0; i<4; i++) {
						Color c = small[i].getBackground();
						r += c.getRed();
						g += c.getGreen();
						b += c.getBlue();
						remove(small[i]); //작은 사각형 4개 삭제
					}
					
					JLabel big = new JLabel();
					big.setSize(SIZE*2, SIZE*2);
					big.setLocation(b1.getX(), b1.getY());
					big.setOpaque(true);
					big.setBackground(new Color(r/4, g/4, b/4));
					big.addMouseListener(ml);
					big.addMouseMotionListener(ml);
					
					add(big);
					repaint();
					return; //한번 합치면 종료
				}
			}
		}
		//--------------------------------------------------------
		class MyMouse extends MouseAdapter{
			private Point pressedP = null;
			
			@Override
			public void mousePressed(MouseEvent e) {
				pressedP = e.getPoint();
			}
			
			@Override
			public void mouseDragged(MouseEvent e) {
				Point draggedP = e.getPoint();
				int distX = draggedP.x - pressedP.x;
				int distY = draggedP.y - pressedP.y;
				JLabel la = (JLabel)e.getSource();
				la.setLocation(la.getX() + distX, la.getY() + distY);
				
			}
			//--------추가기능--------------------------//
			@Override
			public void mouseReleased(MouseEvent e) {
				//놓은 블록에 대해 Merge로 넘겨주기
				Merge((JLabel)e.getSource());
			}
			//------------------------------------------//
		}
		
	}
	
	public static void main(String[] args) {
		new BlockCreationAndDraggingFrame();
	}
}