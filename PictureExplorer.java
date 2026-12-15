import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.image.*;
import javax.swing.border.*;
import javax.swing.filechooser.*;//rg added
import java.io.File;             //rg added
import java.util.*;
import java.util.Stack;          //rg added
/*
Taken from Fauxtoshoppe
*/

public class PictureExplorer implements MouseMotionListener, ActionListener, MouseListener
{
   // current indicies
/** row index */
   private int rowIndex = 0; 
/** column index */
   private int colIndex = 0;

// main GUI
/** window to hold GUI */
   private JFrame pictureFrame;
/** window that allows the user to scroll to see a large picture */
   private JScrollPane scrollPane;
	
   private JPanel sub_panel;
   private JPanel panel;
   
    // menu components
/** menu bar */
   private JMenuBar menuBar;
/** zoom menu */
   private JMenu zoomMenu;
/** 25% zoom level */
   private JMenuItem twentyFive;
/** 50% zoom level */
   private JMenuItem fifty;
/** 75% zoom level */
   private JMenuItem seventyFive;
/** 100% zoom level */
   private JMenuItem hundred;
/** 150% zoom level */
   private JMenuItem hundredFifty;
/** 200% zoom level */
   private JMenuItem twoHundred;
/** 500% zoom level */
   private JMenuItem fiveHundred;
   
   // picture coordinates for select tool - rg added
   private int x_Upper_Left;
   private int y_Upper_Left;
   private int x_Lower_Right;
   private int y_Lower_Right; 	
 
/** The picture being explored */
   private DigitalPicture picture;
   
/** The stack that holds picture changes - rg added */
   private Stack <DigitalPicture> pictureStack;   
	
/** The unaltered picture when the picture is first loaded - rg added */
   private DigitalPicture orig;	

/** The image icon used to display the picture */
   private ImageIcon scrollImageIcon;

/** The image display */
   private ImageDisplay imageDisplay;

/** the zoom factor (amount to zoom) */
   private double zoomFactor;

/** the number system to use, 0 means starting at 0, 1 means starting at 1 */
   private int numberBase=0;
   
   
/**
* Public constructor 
* @param picture the picture to explore
*/
   public PictureExplorer(DigitalPicture picture)
   {
   // set the fields
      this.picture=picture;
      orig=picture;
      zoomFactor=1;
   
   // create the window and set things up
      createWindow();
   
   //adds orig picture to stack - rg added   
      pictureStack = new Stack<DigitalPicture>();
      pictureStack.push(orig);
      
      File origFile = new File(picture.getFileName());
      changePicture(origFile);
       
   }
   
   public PictureExplorer()
   {
      this.picture = null;
      orig = null;
      zoomFactor=1;
   
   // create the window and set things up
      createWindow();
   
   //adds orig picture to stack - rg added   
      pictureStack = new Stack<DigitalPicture>();
      pictureStack.push(orig);
      
      File origFile = new File(picture.getFileName());
      changePicture(origFile);
       
   }
   
   /**
* Set the title of the frame
*@param title the title to use in the JFrame
*/
   public void setTitle(String title)
   {
      pictureFrame.setTitle(title);
   }
	
/**
* Method to create and initialize the picture frame
*/
   private void createAndInitPictureFrame()
   {
      pictureFrame = new JFrame();        // create the JFrame
      pictureFrame.setResizable(true);    // allow the user to resize it
      pictureFrame.getContentPane().setLayout(new BorderLayout());   // use border layout
      pictureFrame.setVisible(true);      //rg added
      pictureFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // when close stop
      pictureFrame.setTitle(picture.getTitle());
   }
   
   /**
* Method to create the menu bar, menus, and menu items
*/
   private void setUpMenuBar()
   {
     //create menu
      menuBar = new JMenuBar();
      zoomMenu = new JMenu("Zoom");
      twentyFive = new JMenuItem("25%");
      fifty = new JMenuItem("50%");
      seventyFive = new JMenuItem("75%");
      hundred = new JMenuItem("100%");
      hundred.setEnabled(false);
      hundredFifty = new JMenuItem("150%");
      twoHundred = new JMenuItem("200%");
      fiveHundred = new JMenuItem("500%");
   
   // add the action listeners
      twentyFive.addActionListener(this);
      fifty.addActionListener(this);
      seventyFive.addActionListener(this);
      hundred.addActionListener(this);
      hundredFifty.addActionListener(this);
      twoHundred.addActionListener(this);
      fiveHundred.addActionListener(this);
   
   // add the menu items to the menus
      zoomMenu.add(twentyFive);
      zoomMenu.add(fifty);
      zoomMenu.add(seventyFive);
      zoomMenu.add(hundred);
      zoomMenu.add(hundredFifty);
      zoomMenu.add(twoHundred);
      zoomMenu.add(fiveHundred);
      menuBar.add(zoomMenu);
   	
            
   // set the menu bar to this menu
      pictureFrame.setJMenuBar(menuBar);
   }

//Ria added from Barb's shape stuff
/** An inner class for handling the mouse listener interface */
   private class MyMouseAdapter extends MouseAdapter
   {
   /** Method to handle when the user presses down the button */
      public void mousePressed(MouseEvent e)
      {
         x_Upper_Left = e.getX();
         y_Upper_Left = e.getY();
      }
   /** Method to handle when the user releases the mouse */
      public void mouseReleased(MouseEvent e)
      {
         x_Lower_Right = e.getX();
         y_Lower_Right = e.getY();
        
      }
   }
   
   //rg added
   private void updatePicture ()
   {
      BufferedImage bimg = picture.getBufferedImage();
      imageDisplay.setImage(bimg);
      imageDisplay.revalidate();
      checkScroll();        
      repaint();
   }  
//rg added	 
   private void changePicture (File file)
   {
      DigitalPicture newPic = new Picture(file.getAbsolutePath());
      this.picture=newPic;
      this.orig=newPic;
      pictureFrame.setTitle(file.getName());
      repaint();
      BufferedImage bimg = picture.getBufferedImage();
      imageDisplay.setImage(bimg);
      imageDisplay.revalidate();
      checkScroll(); 
      pictureStack.push(newPic);       
   }	
   
   /**
* Create and initialize the scrolling image
*/
   private void createAndInitScrollingImage()
   {
      scrollPane = new JScrollPane();
   
      BufferedImage bimg = picture.getBufferedImage();
      imageDisplay = new ImageDisplay(bimg);
      imageDisplay.addMouseMotionListener(this);
      imageDisplay.addMouseListener(this);
      scrollPane.setViewportView(imageDisplay);
      pictureFrame.getContentPane().add(scrollPane, BorderLayout.CENTER);
   }
   
   /**
* Creates the JFrame and sets everything up
*/
   private void createWindow()
   {
   // create the picture frame and initialize it
      createAndInitPictureFrame();
   
   // set up the menu bar
      setUpMenuBar();
   
   //creates the scrollpane for the picture
      createAndInitScrollingImage();
   
   // show the picture in the frame at the size it needs to be
      pictureFrame.pack();
      pictureFrame.setVisible(true);
   }
   
   /**
* Method to check that the current position is in the viewing area and if
* not scroll to center the current position if possible
*/
   public void checkScroll()
   {
   // get the x and y position in pixels
      int xPos = (int) (colIndex * zoomFactor); 
      int yPos = (int) (rowIndex * zoomFactor); 
   
   // only do this if the image is larger than normal
      if (zoomFactor > 1) {
      
      // get the rectangle that defines the current view
         JViewport viewport = scrollPane.getViewport();
         Rectangle rect = viewport.getViewRect();
         int rectMinX = (int) rect.getX();
         int rectWidth = (int) rect.getWidth();
         int rectMaxX = rectMinX + rectWidth - 1;
         int rectMinY = (int) rect.getY();
         int rectHeight = (int) rect.getHeight();
         int rectMaxY = rectMinY + rectHeight - 1;
      
      // get the maximum possible x and y index
         int macolIndexX = (int) (picture.getWidth() * zoomFactor) - rectWidth - 1;
         int macolIndexY = (int) (picture.getHeight() * zoomFactor) - rectHeight - 1;
      
      // calculate how to position the current position in the middle of the viewing
      // area
         int viewX = xPos - (int) (rectWidth / 2);
         int viewY = yPos - (int) (rectHeight / 2);
      
      // reposition the viewX and viewY if outside allowed values
         if (viewX < 0)
            viewX = 0;
         else if (viewX > macolIndexX)
            viewX = macolIndexX;
         if (viewY < 0)
            viewY = 0;
         else if (viewY > macolIndexY)
            viewY = macolIndexY;
      
      // move the viewport upper left point
         viewport.scrollRectToVisible(new Rectangle(viewX,viewY,rectWidth,rectHeight));
      }
   }
   
   /**
* Zooms in the on picture by scaling the image.  
* It is extremely memory intensive.
* @param factor the amount to zoom by
*/
   public void zoom(double factor)
   {
   // save the current zoom factor
      zoomFactor = factor;
   
   // calculate the new width and height and get an image that size
      int width = (int) (picture.getWidth()*zoomFactor);
      int height = (int) (picture.getHeight()*zoomFactor);
      BufferedImage bimg = picture.getBufferedImage();
   
   // set the scroll image icon to the new image
      imageDisplay.setImage(bimg.getScaledInstance(width, height, Image.SCALE_DEFAULT));
      imageDisplay.setCurrentX((int) (colIndex * zoomFactor));
      imageDisplay.setCurrentY((int) (rowIndex * zoomFactor));
      imageDisplay.revalidate();
      checkScroll();  // check if need to reposition scroll
   }
   
   /**
* Repaints the image on the scrollpane.  
*/
   public void repaint()
   {
      pictureFrame.repaint();
   }
   
/**
* Called when the mouse is dragged (button held down and moved)
* @param e the mouse event
*/
   public void mouseDragged(MouseEvent e){}
   
   /**
* Method called when the mouse is moved with no buttons down
* @param e the mouse event
*/
   public void mouseMoved(MouseEvent e){}

/**
* Method called when the mouse is clicked
* @param e the mouse event
*/
   public void mouseClicked(MouseEvent e)
   {
      int phase = Driver.getPhase();
      // find which pixel was clicked on
      int x = (int) (e.getX() / zoomFactor + numberBase);
      int y = (int) (e.getY() / zoomFactor + numberBase);
      Pixel p = new Pixel(picture,x,y);
      int r = p.getRed();
      int g = p.getGreen();
      int b = p.getBlue();
            
      Territory t = new Territory();
      
      
      // based on the color of the pixel, return the territory that was clicked on
      if(r == 52 && g == 51 && b == 1) // USA (just washington)
         t = Driver.getTerritory("Washington");
      else if(g == 178 && b == 49) // UK
      {
         if(r == 176)
            t = Driver.getTerritory("London");
         else if(r == 177)
            t = Driver.getTerritory("Yorkshire");
         else if(r == 178)
            t = Driver.getTerritory("Wales");
         else if(r == 179)
            t = Driver.getTerritory("Scotland");
         else if(r == 180)
            t = Driver.getTerritory("Ireland");
         else if(r == 181)
            t = Driver.getTerritory("Canada");
         else if(r == 182)
            t = Driver.getTerritory("India");
         else if(r == 183)
            t = Driver.getTerritory("Egypt");
         else if(r == 184)
            t = Driver.getTerritory("Anglo Egyptian Sudan");
         else if(r == 185)
            t = Driver.getTerritory("British East Africa");
         else if(r == 186)
            t = Driver.getTerritory("Rhodesia");
         else if(r == 187)
            t = Driver.getTerritory("Union of South Africa");
         else if(r == 188)
            t = Driver.getTerritory("Nigeria");
         else if(r == 189)
            t = Driver.getTerritory("Gold Coast");
      }
      else if(g == 57 && b == 119) // FRANCE
      {
         if(r == 11)
            t = Driver.getTerritory("Picardy");
         else if(r == 12)
            t = Driver.getTerritory("Lorraine");
         else if(r == 13)
            t = Driver.getTerritory("Burgundy");
         else if(r == 14)
            t = Driver.getTerritory("Paris");
         else if(r == 15)
            t = Driver.getTerritory("Brest");
         else if(r == 16)
            t = Driver.getTerritory("Bordeaux");
         else if(r == 17)
            t = Driver.getTerritory("Marseilles");
         else if(r == 18)
            t = Driver.getTerritory("Corsica");
         else if(r == 19)
            t = Driver.getTerritory("Tunisia");
         else if(r == 20)
            t = Driver.getTerritory("Algeria");
         else if(r == 21)
            t = Driver.getTerritory("Morocco");
         else if(r == 22)
            t = Driver.getTerritory("French West Africa");
         else if(r == 23)
            t = Driver.getTerritory("French Equatorial Africa");
         else if(r == 24)
            t = Driver.getTerritory("Madagascar");
      }
      else if(g == 72 && b == 0) // ITALY
      {
         if(r == 174)
            t = Driver.getTerritory("Piedmont");
         else if(r == 175)
            t = Driver.getTerritory("Venice");
         else if(r == 176)
            t = Driver.getTerritory("Tuscany");
         else if(r == 177)
            t = Driver.getTerritory("Rome");
         else if(r == 178)
            t = Driver.getTerritory("Naples");
         else if(r == 179)
            t = Driver.getTerritory("Sardinia");
         else if(r == 180)
            t = Driver.getTerritory("Sicily");
         else if(r == 181)
            t = Driver.getTerritory("Libya");
         else if(r == 182)
            t = Driver.getTerritory("Somaliland");
      }
      else if(g == 0 && b == 0) // RUSSIA
      {
         if(r == 98)
            t = Driver.getTerritory("Finland");
         else if(r == 99)
            t = Driver.getTerritory("Karelia");
         else if(r == 100)
            t = Driver.getTerritory("Livonia");
         else if(r == 101)
            t = Driver.getTerritory("Moscow");
         else if(r == 102)
            t = Driver.getTerritory("Poland");
         else if(r == 103)
            t = Driver.getTerritory("Belarus");
         else if(r == 104)
            t = Driver.getTerritory("Tatarstan");
         else if(r == 105)
            t = Driver.getTerritory("Ukraine");
         else if(r == 106)
            t = Driver.getTerritory("Sevastopol");
         else if(r == 107)
            t = Driver.getTerritory("Kazakhstan");
      }
      else if(g == 94 && b == 97) // GERMANY
      {
         if(r == 92)
            t = Driver.getTerritory("Kiel");
         else if(r == 93)
            t = Driver.getTerritory("Berlin");
         else if(r == 94)
            t = Driver.getTerritory("Prussia");
         else if(r == 95)
            t = Driver.getTerritory("Ruhr");
         else if(r == 96)
            t = Driver.getTerritory("Hanover");
         else if(r == 97)
            t = Driver.getTerritory("Silesia");
         else if(r == 98)
            t = Driver.getTerritory("Alsace");
         else if(r == 99)
            t = Driver.getTerritory("Munich");
         else if(r == 100)
            t = Driver.getTerritory("Togoland");
         else if(r == 101)
            t = Driver.getTerritory("Kamerun");
         else if(r == 102)
            t = Driver.getTerritory("German East Africa");
         else if(r == 103)
            t = Driver.getTerritory("South West Africa");
      }
      else if(g == 102 && b == 0) // AUSTRIA-HUNGARY
      {
         if(r == 0)
            t = Driver.getTerritory("Bohemia");
         else if(r == 1)
            t = Driver.getTerritory("Galicia");
         else if(r == 2)
            t = Driver.getTerritory("Budapest");
         else if(r == 3)
            t = Driver.getTerritory("Vienna");
         else if(r == 4)
            t = Driver.getTerritory("Tyrolia");
         else if(r == 5)
            t = Driver.getTerritory("Trieste");
      }
      else if(g == 102 && b == 101) // OTTOMAN EMPIRE
      {
         if(r == 0)
            t = Driver.getTerritory("Constantinople");
         else if(r == 1)
            t = Driver.getTerritory("Ankara");
         else if(r == 2)
            t = Driver.getTerritory("Smyrna");
         else if(r == 3)
            t = Driver.getTerritory("Mesopotamia");
         else if(r == 4)
            t = Driver.getTerritory("Syrian Desert");
         else if(r == 5)
            t = Driver.getTerritory("Trans-Jordan");
      }
      else if(g == 169 && b == 147) // TRUE NEUTRAL
      {
         if(r == 179)
            t = Driver.getTerritory("Norway");
         else if(r == 180)
            t = Driver.getTerritory("Sweden");
         else if(r == 181)
            t = Driver.getTerritory("Denmark");
         else if(r == 182)
            t = Driver.getTerritory("Holland");
         else if(r == 183)
            t = Driver.getTerritory("Switzerland");
         else if(r == 184)
            t = Driver.getTerritory("Spain");
         else if(r == 185)
            t = Driver.getTerritory("Spanish Morocco");
         else if(r == 186)
            t = Driver.getTerritory("Balearic Islands");
         else if(r == 187)
            t = Driver.getTerritory("Greece");
         else if(r == 188)
            t = Driver.getTerritory("Afghanistan");
         else if(r == 189)
            t = Driver.getTerritory("Persia");
         else if(r == 190)
            t = Driver.getTerritory("Empire of Ethiopia");
      }
      else if(g == 201 && b == 101) // ALLIED NEUTRAL
      {
         if(r == 224)
            t = Driver.getTerritory("Portugal");
         else if(r == 225)
            t = Driver.getTerritory("Belgium");
         else if(r == 226)
            t = Driver.getTerritory("Albania");
         else if(r == 227)
            t = Driver.getTerritory("Serbia");
         else if(r == 228)
            t = Driver.getTerritory("Romania");
         else if(r == 229)
            t = Driver.getTerritory("Arabia");
         else if(r == 230)
            t = Driver.getTerritory("Angola");
         else if(r == 231)
            t = Driver.getTerritory("Belgian Congo");
         else if(r == 232)
            t = Driver.getTerritory("Portugese East Africa");
      }
      else if(r == 150 && g == 133 & b == 66) // CENTRAL NEUTRAL (just bulgaria)
         t = Driver.getTerritory("Bulgaria");
      else if(g == 155 && b == 190) // SEA ZONE
      {
         if(r == 57)
            t = Driver.getTerritory("Sea Zone 1");
         else if(r == 58)
            t = Driver.getTerritory("Sea Zone 2");
         else if(r == 59)
            t = Driver.getTerritory("Sea Zone 3");
         else if(r == 60)
            t = Driver.getTerritory("Sea Zone 4");
         else if(r == 61)
            t = Driver.getTerritory("Sea Zone 5");
         else if(r == 62)
            t = Driver.getTerritory("Sea Zone 6");
         else if(r == 63)
            t = Driver.getTerritory("Sea Zone 7");
         else if(r == 64)
            t = Driver.getTerritory("Sea Zone 8");
         else if(r == 65)
            t = Driver.getTerritory("Sea Zone 9");
         else if(r == 66)
            t = Driver.getTerritory("Sea Zone 10");
         else if(r == 67)
            t = Driver.getTerritory("Sea Zone 11");
         else if(r == 68)
            t = Driver.getTerritory("Sea Zone 12");
         else if(r == 69)
            t = Driver.getTerritory("Sea Zone 13");
         else if(r == 70)
            t = Driver.getTerritory("Sea Zone 14");
         else if(r == 71)
            t = Driver.getTerritory("Sea Zone 15");
         else if(r == 72)
            t = Driver.getTerritory("Sea Zone 16");
         else if(r == 73)
            t = Driver.getTerritory("Sea Zone 17");
         else if(r == 74)
            t = Driver.getTerritory("Sea Zone 18");
         else if(r == 75)
            t = Driver.getTerritory("Sea Zone 19");
         else if(r == 76)
            t = Driver.getTerritory("Sea Zone 20");
         else if(r == 77)
            t = Driver.getTerritory("Sea Zone 20A");
         else if(r == 78)
            t = Driver.getTerritory("Sea Zone 21");
         else if(r == 79)
            t = Driver.getTerritory("Sea Zone 22");
         else if(r == 80)
            t = Driver.getTerritory("Sea Zone 23");
         else if(r == 81)
            t = Driver.getTerritory("Sea Zone 24");
         else if(r == 82)
            t = Driver.getTerritory("Sea Zone 25");
         else if(r == 83)
            t = Driver.getTerritory("Sea Zone 26");
         else if(r == 84)
            t = Driver.getTerritory("Sea Zone 27");
         else if(r == 85)
            t = Driver.getTerritory("Sea Zone 28");
         else if(r == 86)
            t = Driver.getTerritory("Sea Zone 29");
         else if(r == 87)
            t = Driver.getTerritory("Sea Zone 30");
      }
      
      
      if(r == 103 && g == 103 & b == 103) // next button
         Driver.canContinue();
      else // print the units in the country that was just clicked
         JOptionPane.showMessageDialog(null, t.toString(), "Territory Info", JOptionPane.INFORMATION_MESSAGE);
   }

/**
* Method called when the mouse button is pushed down
* @param e the mouse event
*/ 
   public void mousePressed(MouseEvent e){}

/**
* Method called when the mouse button is released
* @param e the mouse event
*/
   public void mouseReleased(MouseEvent e){}

/**
* Method called when the component is entered (mouse moves over it)
* @param e the mouse event
*/
   public void mouseEntered(MouseEvent e){}

/**
* Method called when the mouse moves over the component
* @param e the mouse event
*/
   public void mouseExited(MouseEvent e){}

/**
* Method to enable all menu commands
*/
   private void enableZoomItems()
   {
      twentyFive.setEnabled(true);
      fifty.setEnabled(true);
      seventyFive.setEnabled(true);
      hundred.setEnabled(true);
      hundredFifty.setEnabled(true);
      twoHundred.setEnabled(true);
      fiveHundred.setEnabled(true);
   }

/**
* Controls the zoom menu bar
*
* @param a the ActionEvent 
*/
   public void actionPerformed(ActionEvent a)
   {
      if(a.getActionCommand().equals("Update"))
      {
         this.repaint();
      }
      if(a.getActionCommand().equals("25%"))
      {
         this.zoom(.25);
         enableZoomItems();
         twentyFive.setEnabled(false);
      }
      if(a.getActionCommand().equals("50%"))
      {
         this.zoom(.50);
         enableZoomItems();
         fifty.setEnabled(false);
      }
      if(a.getActionCommand().equals("75%"))
      {
         this.zoom(.75);
         enableZoomItems();
         seventyFive.setEnabled(false);
      }
      if(a.getActionCommand().equals("100%"))
      {
         this.zoom(1.0);
         enableZoomItems();
         hundred.setEnabled(false);
      }
      if(a.getActionCommand().equals("150%"))
      {
         this.zoom(1.5);
         enableZoomItems();
         hundredFifty.setEnabled(false);
      }
      if(a.getActionCommand().equals("200%"))
      {
         this.zoom(2.0);
         enableZoomItems();
         twoHundred.setEnabled(false);
      }
      if(a.getActionCommand().equals("500%"))
      {
         this.zoom(5.0);
         enableZoomItems();
         fiveHundred.setEnabled(false);
      }
   }
}