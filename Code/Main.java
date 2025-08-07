
import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.lang.Object;
import java.awt.geom.AffineTransform;
import java.awt.image.Raster;
import java.awt.Graphics2D;
import java.nio.file.Path;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.Transparency;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Main {
    public static void main(String[] args) {
      try {


        new File(System.getProperty("user.dir") + "/save/").mkdirs();
        String path = System.getProperty("user.dir") + "\\QSMP shimeji\\"; // base path of the images
        String path_copy = System.getProperty("user.dir") + "\\shime\\"; // OG shime files
        String path_save = System.getProperty("user.dir") + "\\save\\"; // where they save
        // load source images
  
        System.out.println(new File(path, "/base_egg.png").getCanonicalPath());
          BufferedImage base = ImageIO.read(new File(path, "/base_egg.png"));
          BufferedImage baseg = ImageIO.read(new File(path, "/base_gegg.png"));
          BufferedImage baseb = ImageIO.read(new File(path, "/base_biden.png"));
          BufferedImage crack = ImageIO.read(new File(path, "/crack.png"));

          BufferedImage bobby = ImageIO.read(new File(path, "/bobby.png"));
          BufferedImage chayanne = ImageIO.read(new File(path, "/chayanne.png"));
          BufferedImage dapper = ImageIO.read(new File(path, "/dapper.png"));
          BufferedImage juanaflippa = ImageIO.read(new File(path, "/juanaflippa.png"));
          BufferedImage leonarda = ImageIO.read(new File(path, "/leonarda.png"));
          BufferedImage ramón = ImageIO.read(new File(path, "/ramón.png"));
          BufferedImage tilin = ImageIO.read(new File(path, "/tilin.png"));
          BufferedImage trump = ImageIO.read(new File(path, "/trump.png"));
          BufferedImage empanada = ImageIO.read(new File(path, "/empanada.png"));
          BufferedImage pepito = ImageIO.read(new File(path, "/pepito.png"));
          BufferedImage pomme = ImageIO.read(new File(path, "/pomme.png"));
          BufferedImage richarlyson = ImageIO.read(new File(path, "/richarlyson.png"));
          BufferedImage sunny = ImageIO.read(new File(path, "/sunny.png"));
          BufferedImage tallulah = ImageIO.read(new File(path, "/tallulah.png"));
          BufferedImage gegg = ImageIO.read(new File(path, "/gegg.png"));

BufferedImage[][] eggs = {{base, null},{base, bobby},{base,chayanne},{base,dapper},{base,juanaflippa},{base,leonarda},{base,ramón},{base,tilin},{base,trump},{base,empanada},{base,pepito},{base,pomme},{base,richarlyson},{base,sunny},{base,tallulah},{baseg,gegg},{baseb,null},{base,juanaflippa}};
String[] eggs_name = {"shimeji","bobby", "chayanne", "dapper", "juanaflippa", "leonarda", "ramón", "tilin", "trump", "empanada", "pepito", "pomme", "richarlyson", "sunny", "tallulah", "gegg", "biden", "Ju4n4Fl1pp4"};

//eggs 
for(int k=0;k<eggs.length;k++) {
  new File(path_save+File.separator+eggs_name[k]).mkdirs();
  new File(path_save+File.separator+eggs_name[k]+"/img/").mkdirs();
  new File(path_save+File.separator+eggs_name[k]+"/img/unused/").mkdirs();
  new File(path_save+File.separator+eggs_name[k]+"/img/unused/shimeji_alt/").mkdirs();
  new File(path_save+File.separator+eggs_name[k]+"/img/shimeji/").mkdirs();

  
  Files.copy( Paths.get(path_copy+"/img/icon.ico"), Paths.get(path_save+File.separator+eggs_name[k]+"/img/icon.ico"),  REPLACE_EXISTING);
  Files.copy( Paths.get(path_copy+"/img/icon.png"), Paths.get(path_save+File.separator+eggs_name[k]+"/img/icon.png"),  REPLACE_EXISTING);
  Files.copy( Paths.get(path_copy+"/shimeji-ee.jar"), Paths.get(path_save+File.separator+eggs_name[k]+"/shimeji-ee.jar"),  REPLACE_EXISTING);
  Files.copy( Paths.get(path_copy+"/licence.txt"), Paths.get(path_save+File.separator+eggs_name[k]+"/licence.txt"),  REPLACE_EXISTING);
  Files.copy( Paths.get(path_copy+"/readme.txt"), Paths.get(path_save+File.separator+eggs_name[k]+"/readme.txt"),  REPLACE_EXISTING);
  //copying folders
  copyDirectory(path_copy+"/conf/", path_save+File.separator+eggs_name[k]+"/conf/");
  copyDirectory(path_copy+"/lib/", path_save+File.separator+eggs_name[k]+"/lib/");

  String path_imgsave1 = path_save+File.separator+eggs_name[k]+"/img/shimeji/"; // where they save
  String path_imgsave2 = path_save+File.separator+eggs_name[k]+"/img/unused/shimeji_alt/"; // where they save

  //if they're canonically cracked
    if(eggs_name[k] == "bobby" || eggs_name[k] == "chayanne" || eggs_name[k] == "dapper" || eggs_name[k] == "leonarda" || eggs_name[k] == "ramón" || eggs_name[k] == "tallulah"|| eggs_name[k] == "Ju4n4Fl1pp4") {
 path_imgsave1 = path_save+File.separator+eggs_name[k]+"/img/unused/shimeji_alt/"; // where they save
 path_imgsave2 =  path_save+File.separator+eggs_name[k]+"/img/shimeji/"; // where they save
    }

//for loop start
  for(int i=1;i<52;i++) {
      BufferedImage shime = ImageIO.read(new File(path, "/shime"+i+".png"));
      BufferedImage shimeb = ImageIO.read(new File(path, "/shime"+i+"_bobby.png"));
      BufferedImage shimer = ImageIO.read(new File(path, "/shime"+i+"_richarlyson.png"));
      BufferedImage shimeg = ImageIO.read(new File(path, "/shime"+i+"_gegg.png"));


        // create the new image, canvas size is the max. of both image sizes
        int w = 0;
        int h = 0;
        if(eggs[k][1] != null) {
           w = Math.max(shime.getWidth(),  Math.max(eggs[k][1].getWidth(), eggs[k][0].getHeight()));
           h = Math.max(shime.getHeight(),  Math.max(eggs[k][1].getHeight(), eggs[k][0].getHeight()));
        }
        else {
           w = Math.max(shime.getWidth(),  eggs[k][0].getHeight());
           h = Math.max(shime.getHeight(), eggs[k][0].getHeight());
        }
        BufferedImage combined = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        BufferedImage combined2 = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
     

        Graphics2D g = combined.createGraphics();
        Graphics2D g2 = combined2.createGraphics();
        if(eggs_name[k] == "bobby") {
          g.drawImage(eggs[k][0], 0, 0, null);
          g.drawImage(shimeb, 0, 0, null);
          g.drawImage(eggs[k][1], 0, 0, null);
  
    
  
            g2.drawImage(eggs[k][0], 0, 0, null);
            g2.drawImage(crack, 0, 0, null);
            g2.drawImage(shimeb, 0, 0, null);
            g2.drawImage(eggs[k][1], 0, 0, null);

        }
        else if(eggs_name[k] == "richarlyson") {
          g.drawImage(eggs[k][0], 0, 0, null);
          g.drawImage(shimer, 0, 0, null);
          g.drawImage(eggs[k][1], 0, 0, null);
  
    
  
            g2.drawImage(eggs[k][0], 0, 0, null);
            g2.drawImage(crack, 0, 0, null);
            g2.drawImage(shimer, 0, 0, null);
            g2.drawImage(eggs[k][1], 0, 0, null);

        }
        else if(eggs_name[k] == "gegg") {
          g.drawImage(eggs[k][0], 0, 0, null);
          g.drawImage(shimeg, 0, 0, null);
          g.drawImage(eggs[k][1], 0, 0, null);
  
    
  
            g2.drawImage(eggs[k][0], 0, 0, null);
            g2.drawImage(crack, 0, 0, null);
            g2.drawImage(shimeg, 0, 0, null);
            g2.drawImage(eggs[k][1], 0, 0, null);

        }
        else if(eggs_name[k] == "shimeji") {
          g.drawImage(eggs[k][0], 0, 0, null);
          g.drawImage(shime, 0, 0, null);
  
    
  
            g2.drawImage(eggs[k][0], 0, 0, null);
            g2.drawImage(crack, 0, 0, null);
            g2.drawImage(shime, 0, 0, null);

        }
       else {
        g.drawImage(eggs[k][0], 0, 0, null);
        g.drawImage(shime, 0, 0, null);
        g.drawImage(eggs[k][1], 0, 0, null);

  

          g2.drawImage(eggs[k][0], 0, 0, null);
          g2.drawImage(crack, 0, 0, null);
          g2.drawImage(shime, 0, 0, null);
          g2.drawImage(eggs[k][1], 0, 0, null);

       }
        
        switch(i) { 
    //rotate by 90deg
case 18:
case 20:
case 21:
BufferedImage rotated_combined7 = rotateImageByDegrees(combined, 90, "no_head");
BufferedImage rotated_combined8 = rotateImageByDegrees(combined2, 90, "no_head");
BufferedImage translate_combined8 =translateImage(rotated_combined7,0,18);
BufferedImage translate_combined9 =translateImage(rotated_combined8,0,18);

ImageIO.write(translate_combined8, "PNG", new File(path_imgsave1, "/shime"+i+".png"));
if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined9, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
 //rotate by -90deg
 case 23:
case 24:
case 25:
BufferedImage rotated_combined11 = rotateImageByDegrees(combined, -90, "no_head");
BufferedImage rotated_combined12 = rotateImageByDegrees(combined2, -90, "no_head");
BufferedImage translate_combined6 =translateImage(rotated_combined11,0,18);
BufferedImage translate_combined7 =translateImage(rotated_combined12,0,18);
ImageIO.write(translate_combined6, "PNG", new File(path_imgsave1, "/shime"+i+".png"));

if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined7, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
//rotate for spinning head
case 15:
case 26:
if(eggs_name[k] == "bobby") {
  g.drawImage(shimeb, 0, 0, null);
  g2.drawImage(shimeb, 0, 0, null);
}
else if(eggs_name[k] == "richarlyson") {
  g.drawImage(shimer, 0, 0, null);
g2.drawImage(shimer, 0, 0, null);
}
else if(eggs_name[k] == "gegg") {
  g.drawImage(shimeg, 0, 0, null);
g2.drawImage(shimeg, 0, 0, null);
}
else {
  g.drawImage(shime, 0, 0, null);
g2.drawImage(shime, 0, 0, null);
}
BufferedImage rotated_combined13 = rotateImageByDegrees(combined, 17.5, "leg");
BufferedImage rotated_combined14 = rotateImageByDegrees(combined2, 17.5, "leg");
BufferedImage translate_combined =translateImage(rotated_combined13,0,7);
BufferedImage translate_combined1 =translateImage(rotated_combined14,0,7);
ImageIO.write(translate_combined, "PNG", new File(path_imgsave1, "/shime"+i+".png"));

if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined1, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
case 17:
case 29:
if(eggs_name[k] == "bobby") {
  g.drawImage(shimeb, 0, 0, null);
  g2.drawImage(shimeb, 0, 0, null);
}
else if(eggs_name[k] == "richarlyson") {
  g.drawImage(shimer, 0, 0, null);
g2.drawImage(shimer, 0, 0, null);
}
else if(eggs_name[k] == "gegg") {
  g.drawImage(shimeg, 0, 0, null);
g2.drawImage(shimeg, 0, 0, null);
}
else {
  g.drawImage(shime, 0, 0, null);
g2.drawImage(shime, 0, 0, null);
}
BufferedImage rotated_combined15 = rotateImageByDegrees(combined, -17.5, "leg2");
BufferedImage rotated_combined16 = rotateImageByDegrees(combined2, -17.5, "leg2");
BufferedImage translate_combined10 =translateImage(rotated_combined15,0,7);
BufferedImage translate_combined11 =translateImage(rotated_combined16,0,7);
ImageIO.write(translate_combined10, "PNG", new File(path_imgsave1, "/shime"+i+".png"));

if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined11, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
// translate down for sitting 
case 11:
case 16:
case 27:
case 28:
if(eggs_name[k] == "bobby") {
  g.drawImage(shimeb, 0, 0, null);
  g2.drawImage(shimeb, 0, 0, null);
}
else if(eggs_name[k] == "richarlyson") {
  g.drawImage(shimer, 0, 0, null);
g2.drawImage(shimer, 0, 0, null);
}
else if(eggs_name[k] == "gegg") {
  g.drawImage(shimeg, 0, 0, null);
g2.drawImage(shimeg, 0, 0, null);
}
else {
  g.drawImage(shime, 0, 0, null);
g2.drawImage(shime, 0, 0, null);
}

BufferedImage translate_combined12 =translateImage(combined,0,24);
BufferedImage translate_combined13 =translateImage(combined2,0,24);
ImageIO.write(translate_combined12, "PNG", new File(path_imgsave1, "/shime"+i+".png"));

if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined13, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
//translating wall walking to the right
case 12:
case 13:
case 14:
BufferedImage translate_combined2 =translateImage(combined,23-5,0);
BufferedImage translate_combined3 =translateImage(combined2,23-5,0);
ImageIO.write(translate_combined2, "PNG", new File(path_imgsave1, "/shime"+i+".png"));

if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined3, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
//translate floor walking
case 1:
case 2:
case 3:
case 34:
case 35:
case 36:
case 39:
case 40:
case 41:
case 42:
case 43:
case 44:
case 45:
case 46:
case 47:
case 48:
case 49:
case 50:
case 51:
BufferedImage translate_combined4 =translateImage(combined,0,9);
BufferedImage translate_combined5 =translateImage(combined2,0,9);
ImageIO.write(translate_combined4, "PNG", new File(path_imgsave1, "/shime"+i+".png"));

if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined5, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
case 30:
case 31:
case 32:
case 33:
BufferedImage translate_combined15 =translateImage(combined,0,12);
BufferedImage translate_combined16 =translateImage(combined2,0,12);
ImageIO.write(translate_combined15, "PNG", new File(path_imgsave1, "/shime"+i+".png"));

if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(translate_combined16, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
break;
default:
ImageIO.write(combined, "PNG", new File(path_imgsave1, "/shime"+i+".png"));
        
if(eggs_name[k] != "gegg" && eggs_name[k] != "biden") {
  ImageIO.write(combined2, "PNG", new File(path_imgsave2, "/shime"+i+".png"));
}
        // paint both images, preserving the alpha channels
        }

        // Save as new image
        g.dispose();
        g2.dispose();
       
     
  }
  //for loop end
}

      }
      catch(IOException e) {
        e.printStackTrace();
      }
      
    }
    
//crop
public static BufferedImage crop(BufferedImage image) {
  int minY = 0, maxY = 0, minX = Integer.MAX_VALUE, maxX = 0;
  boolean isBlank, minYIsDefined = false;
  Raster raster = image.getRaster();

  for (int y = 0; y < image.getHeight(); y++) {
      isBlank = true;

      for (int x = 0; x < image.getWidth(); x++) {
          //Change condition to (raster.getSample(x, y, 3) != 0) 
          //for better performance
          if (raster.getSample(x, y, 3) != 0)  {
              isBlank = false;

              if (x < minX) minX = x;
              if (x > maxX) maxX = x;
          }
      }

      if (!isBlank) {
          if (!minYIsDefined) {
              minY = y;
              minYIsDefined = true;
          } else {
              if (y > maxY) maxY = y;
          }
      }
  }
  System.out.println("image cropped :)");
  return image.getSubimage(minX, minY, maxX - minX + 1, maxY - minY + 1);
}
//crop end
//rotate start
public static BufferedImage rotateImageByDegrees(BufferedImage img, double degrees, String head) {
  double rads = Math.toRadians(degrees);
  double sin = Math.abs(Math.sin(rads)), cos = Math.abs(Math.cos(rads));
  int w = img.getWidth();
  int h = img.getHeight();
  int newWidth = (int) Math.floor(w * cos + h * sin);
  int newHeight = (int) Math.floor(h * cos + w * sin);

  BufferedImage rotated = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
  Graphics2D g2d = rotated.createGraphics();
  AffineTransform at = new AffineTransform();
  at.translate((newWidth - w) / 2, (newHeight - h) / 2);

if(head == "head") {
  at.rotate(rads, 67, 38);
}
else if(head == "leg") {
  at.rotate(rads, 68, 7);
}
else if(head == "leg2") {
  at.rotate(rads, 68, 33);
}
else {
  at.rotate(rads, w/2, h/2);
}
  g2d.setTransform(at);
  g2d.drawImage(img, 0, 0, null);
  g2d.dispose();

  return rotated;
}
//rotate end
//translate start
public static BufferedImage translateImage(BufferedImage img,int x,int y) {
  int w = img.getWidth();
  int h = img.getHeight();

  BufferedImage rotated = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
  Graphics2D g2d = rotated.createGraphics();
  AffineTransform at = new AffineTransform();
  at.translate(x, y);

  g2d.setTransform(at);
  g2d.drawImage(img, 0, 0, null);
  g2d.dispose();

  return rotated;
}
//translate end
//copy start
public static void copyDirectory(String sourceDirectoryLocation, String destinationDirectoryLocation) 
  throws IOException {
    new File(destinationDirectoryLocation).mkdirs();
    Files.walk(Paths.get(sourceDirectoryLocation)).forEach(source -> {
      if(source.toString().length() > sourceDirectoryLocation.length()) {
    
          Path destination = Paths.get(destinationDirectoryLocation, source.toString().substring(sourceDirectoryLocation.length()-1));
          try {
              Files.copy(source, destination);
          } catch (IOException e) {
              e.printStackTrace();
          }
  }});
}
//copy end
  }
  