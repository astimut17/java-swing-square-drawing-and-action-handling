import javax.swing.*;

import java.awt.event.*;
import java.awt.*;
import java.io.*;

class Exceptie extends Exception{
	public Exceptie(String mesaj)
	{
		super(mesaj);
	}
	
}
public class MyFrame extends JFrame {

	 private int xPatrat=-1;
     private int yPatrat=-1;
     private Color culoare=Color.black;
     
    public MyFrame() {
        setTitle("Problema 1");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

     
        JPanel desen = new JPanel(){
        	protected void paintComponent(Graphics g)
        	{
        		super.paintComponent(g);
        		if(xPatrat>=0 && yPatrat>=0)
        		{
        			g.setColor(culoare);
        			g.fillRect(xPatrat, yPatrat, 100, 100);
        		}
        	}
        	
        	
        };
     
        desen.setPreferredSize(new Dimension(200, 200));
        desen.setBackground(Color.LIGHT_GRAY);
        add(desen, BorderLayout.CENTER);

       
        JPanel panouSus = new JPanel();
        JLabel label = new JLabel("Alege culoarea:");
        String[] culori = {"Rosu", "Verde", "Albastru"};
        JList<String> lista = new JList<>(culori);
        lista.setVisibleRowCount(1);
        lista.setFixedCellWidth(100);
        panouSus.add(label);
        panouSus.add(lista);
        add(panouSus, BorderLayout.NORTH);

        
        JPanel panouJos = new JPanel();
        panouJos.setLayout(new FlowLayout());

        JLabel labelIstoric = new JLabel("Istoric:");
        JTextField istoric = new JTextField(20);
        JButton butonSalveaza = new JButton("Salvează");
        JLabel eticheta = new JLabel(""); 
        
        panouJos.add(labelIstoric);
        panouJos.add(istoric);
        panouJos.add(butonSalveaza);
        panouJos.add(eticheta);
        
        add(panouJos, BorderLayout.SOUTH);
        
        desen.addMouseListener(new MouseAdapter() {
      	   public void mouseClicked(MouseEvent e)
      	   {   try {
      		   String selectie=lista.getSelectedValue();
      		   if(selectie==null) return;
      		   
      		   int x=e.getX();
      		   int y=e.getY();
      		   
      		   if(x+100>desen.getWidth() || y+100>desen.getHeight())
      		   {
      			   
      			   throw new Exceptie("eroare:");
      		   }
      		    xPatrat=x;
      		    yPatrat=y;
      		   
      		   if(selectie.equals("Rosu")) {
      			   culoare=Color.red;
      			   
      		   }else if(selectie.equals("Verde")) {
      			   culoare=Color.green;
      		   }else if(selectie.equals("Albastru")) {
      			   culoare=Color.blue;
      		   }
      		   desen.repaint();
      		   
      		   istoric.setText("coordonate patrat: " +x +" " +y);
      		   eticheta.setText("");
      		   
      	   }catch(Exceptie ex)
      	   {
      		   eticheta.setText(ex.getMessage());
        
      	   }
      	   }
      	   
         });
        butonSalveaza.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {	
        	   try {
        		   FileWriter cout=new FileWriter(new File("culori.txt"));
        		   cout.write(istoric.getText());
        		   eticheta.setText("mesaj salvat");
        		   cout.close();
        	   }catch(IOException ex)
        	   {
        		   eticheta.setText("eroare");
        	   }
        	   
           }
        

        });   
    }

    public static void main(String[] args) {
        MyFrame f = new MyFrame();
        f.setVisible(true);
    }
}