package IG;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.*;

public class View {
	private static final int window_HEIGHT=(int)Toolkit.getDefaultToolkit().getScreenSize().getHeight()-50;
	private static final int  window_WIDTH=(int)Toolkit.getDefaultToolkit().getScreenSize().getWidth();
	private static final int gameboard_SIZE=72*200;
	private static final Dimension TileSize=new Dimension(200,200);
	
	private JMenuBar menuBar;
	private JMenu Option;
	private JPanel gameboard;
	private JPanel info;
	private JFrame window;
	private JPanel TileDispPane;
	private Tuile CurrentTile;
	private HashMap<JButton,Point>placementspossible=new HashMap<>(); 
	private ArrayList<JLabel>tileplaced;
	private  java.awt.Point ViewPos=new java.awt.Point(33*200,34*200);
	private JPanel actionpanel;
	private JButton rotationLeft;
	private JButton rotationRight;
	private JButton JeterTuile;
	private Model model;
	private JScrollPane scrollgame;
	JScrollPane scrollinfo;
	Point courant=new Point(0,0);
	public View() throws IOException {
		this.model=new Model();
		window=new JFrame("Carcasonne");
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
		
		
		//game board
		gameboard=new JPanel();
		gameboard.setLayout(null);
		gameboard.setBackground(Color.BLACK);
		gameboard.setPreferredSize(new Dimension(gameboard_SIZE,gameboard_SIZE));
		scrollgame=new JScrollPane(gameboard); 
		//setViewPort au centre;
		scrollgame.getViewport().setViewPosition(this.ViewPos);
		scrollgame.setSize(new Dimension(this.window_WIDTH-100,this.window_HEIGHT));
		scrollgame.setLocation(200, 0);
		scrollgame.getHorizontalScrollBar().setUnitIncrement(200);
        scrollgame.getVerticalScrollBar().setUnitIncrement(200);
		

        
		info=new JPanel();
		info.setPreferredSize(new Dimension(300,this.window_HEIGHT));
		scrollinfo=new JScrollPane(info); 
		 
		
		
	
		
		
		
		window.add(BorderLayout.WEST,scrollinfo);
		window.add(scrollgame);
		initInfoPane();
		initGameboard(model.getPlateau());

		
	}
	public void initGameboard(Case[][]plateau) {
		
		tileplaced=new ArrayList<JLabel>();
		for(int i=0;i<72;i++) {
			for(int j=0;j<72;j++) {
			if(plateau[i][j].estOccupee()) {
				JLabel tuile=plateau[i][j].getTuile();
				this.tileplaced.add(tuile);
				tuile.setLocation((j)*200,(i)*200);
				tuile.setSize(this.TileSize);
				this.gameboard.add(tuile);
			}
		  }
	   }
		ArrayList<Point>positions=model.getLocationpossible();
		System.out.println(positions);
		for(Point tmp:positions) {
			JButton libre=new JButton();
			libre.addActionListener(event ->{
				if(model.estPoserTuile(tmp.getX(), tmp.getY())) {
					this.gameboard.removeAll();
					initGameboard(model.getPlateau());
					RefreshCurrentTile();
				}
			});
			libre.setLocation(tmp.getX()*200, tmp.getY()*200);
			libre.setSize(TileSize);
			this.gameboard.add(libre);
		}
		this.gameboard.repaint();
		this.scrollgame.repaint();
		
	}
	public void RefreshCurrentTile() {
		this.TileDispPane.remove(this.CurrentTile);
		this.CurrentTile=model.getCurrentTuile();
		this.TileDispPane.add(CurrentTile);
	}
	public void initInfoPane() throws IOException {
		//Pane pour afficher la tuile piocher
		TileDispPane=new JPanel();
		CurrentTile=model.getCurrentTuile();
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
		JeterTuile.addActionListener(event-> this.SkipTuile());
		
		actionpanel.add(rotationLeft);
		actionpanel.add(rotationRight);
		actionpanel.add(JeterTuile);
		
	
		
		info.add(TileDispPane);
		info.add(actionpanel);	
	}
	public void SkipTuile() {
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				model.SkipTuile();
				TileDispPane.remove(CurrentTile);
				CurrentTile=model.getCurrentTuile();
				TileDispPane.add(CurrentTile);
				TileDispPane.repaint();
				
				
			}
		});	
		
		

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
				Model model=null;
				try {
					 view=new View();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		});	
		
	}

	
}
