package IG;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Menu;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.SwingConstants;

public class View {
	private static final int window_HEIGHT=(int)Toolkit.getDefaultToolkit().getScreenSize().getHeight()-50;
	private static final int  window_WIDTH=(int)Toolkit.getDefaultToolkit().getScreenSize().getWidth();
	private static final int gameboard_SIZE=72*200;
	
	private JPanel Gamepane;
	private JMenuBar menuBar;
	private JMenu Option;
	private JPanel gameboard;
	private JPanel info;
	private JFrame window;
	private JPanel TileDispPane;
	private Tuile CurrentTile;
	private ArrayList<JButton>placementspossible=new ArrayList<>(); 
	private Point ViewPos=new Point(gameboard_SIZE/2,gameboard_SIZE/2);
	private JPanel actionpanel;
	private JButton rotationLeft;
	private JButton rotationRight;
	private JButton JeterTuile;
	public View() throws IOException {
		window=new JFrame("Carcasonne");
		window.setTitle("Carcasonne");
		window.setVisible(true);
		window.setSize(window_WIDTH,window_HEIGHT);
		window.setLayout(new BorderLayout());
		//MenuOption
		menuBar = new JMenuBar();
		window.setJMenuBar(menuBar);
		
		Option = new JMenu("Option");
		menuBar.add(Option);
		
		JMenuItem start = new JMenuItem("start");
		Option.add(start);
		
		JMenuItem quitter = new JMenuItem("quitter");
		Option.add(quitter);
		
		JMenu Player = new JMenu("Player");
		menuBar.add(Player);
		
		JMenuItem playernumber = new JMenuItem("PlayerNumber");
		Player.add(playernumber);
		
		

		gameboard=new JPanel();
		gameboard.setBackground(Color.BLACK);
		gameboard.setPreferredSize(new Dimension(gameboard_SIZE,gameboard_SIZE));
		
		JScrollPane scrollgame=new JScrollPane(gameboard); 
		//setViewPort au centre;
		scrollgame.getViewport().setViewPosition(this.ViewPos);
		scrollgame.setSize(new Dimension(this.window_WIDTH-300,this.window_HEIGHT));
		scrollgame.setLocation(200, 0);
		scrollgame.getHorizontalScrollBar().setUnitIncrement(200);
        scrollgame.getVerticalScrollBar().setUnitIncrement(200);
		
		
		info=new JPanel();
		info.setPreferredSize(new Dimension(300,this.window_HEIGHT));
		JScrollPane scrollinfo=new JScrollPane(info); 
		 
		
		
	
		
		
		
		window.add(BorderLayout.WEST,scrollinfo);
		window.add(scrollgame);
		initInfoPane();
		
		
		
	}
	public void initInfoPane() throws IOException {
		//Pane pour afficher la tuile piocher
		TileDispPane=new JPanel();
		Sac sac=new Sac();
		CurrentTile=sac.getTuile();
		CurrentTile.setText("Votre Tuile");
		CurrentTile.setVerticalTextPosition(JLabel.TOP);
		CurrentTile.setHorizontalTextPosition(JLabel.CENTER);
		TileDispPane.add(CurrentTile);
		TileDispPane.setSize(200, 200);
		
		//Pane d'action : rotation droite et gauche
		this.actionpanel=new JPanel();
		rotationLeft=new JButton();
		rotationLeft.setIcon(new ImageIcon("./icons/left.png"));
		rotationLeft.addActionListener(event->{
			EventQueue.invokeLater(new Runnable() {
				public void run() {
					rotationLeft();
					
				}
			});
			
		}); 
		
		rotationRight=new JButton();
		rotationRight.setIcon(new ImageIcon("./icons/right.png"));
		rotationRight.addActionListener(event->{
			EventQueue.invokeLater(new Runnable() {
				public void run() {
					rotationRight();
					
				}
			});
			
		}); 
		
		JeterTuile=new JButton();
		JeterTuile.setIcon(new ImageIcon("./icons/skip.png"));
		
		actionpanel.add(rotationLeft);
		actionpanel.add(rotationRight);
		actionpanel.add(JeterTuile);
		
	
		
		info.add(TileDispPane);
		info.add(actionpanel);
		
		
		
	}
	public void rotationLeft() {
		this.CurrentTile.rotationLeft();
		this.TileDispPane.repaint();
	}
	public void rotationRight() {
		this.CurrentTile.rotationRight();
		this.TileDispPane.repaint();
	}
	
	public static void main(String[]args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				View view=null;
				try {
					File file=new File(".");
					System.out.println(file.getAbsolutePath());
					 view=new View();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		});	
		
	}
	
}
