package core;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PixelValues{ 
    public static void main(String[] args) {

        try{
            //read the original image
            BufferedImage image = ImageIO.read(new File("image.jpg"));

            //get height and width of original image
            int width = image.getWidth();
            int height = image.getHeight();

            //loop through all pixels of the original image
            for(int x=0; x < width; x++){
                for(int y=0; y < height; y++){
                    int px = image.getRGB(x, y);
                    //System.out.println(px); --> prints a combined int value of all 3 params R,G & B = 0-255, 0-255, 0-255 => ARGB Format
                    //apply mask to select appropiate section of 32 bit pixel
                    int alpha = (px >> 24) & 0xff; // transparency of the pixel (0[transparent] - 255[not transparent])
                    int red = (px >> 16) & 0xff; // -> select section for red ( >> => shift bits by 16 to red section)
                    int green = (px >> 8) & 0xff;
                    int blue = 0xff;

                    //System.out.println("Pixel values at (" + x + "," + y + "): R:" + red + ", G:" + green + ",B:" + blue);
                
                    //manipulate pixels
                    red = -50 - red;
                    green = 250 - green;
                    blue = 300 - blue;

                /// Brightness
                    //adjust brightness by adding constant value
                    int constBrightness = 100;

                    red += constBrightness;
                    green += constBrightness;
                    blue += constBrightness;

                /// Contrast
                    //adjust contrast by multiplying with a constant value
                    double constContrast = 1.45;

                    red *= constContrast;
                    green *= constContrast;
                    blue *= constContrast;

                    //ensure the values do not exceed the max value 255
                    red = Math.min(255, red);
                    green = Math.min(255, green);
                    blue = Math.min(255, blue);

                    //set new pixel
                    int newPx = (alpha << 24) | (red << 16) | (green << 8) | blue;
                    image.setRGB(x,y, newPx);
                }
            }

            /// different options to manipulate an image
            //converToGrayscale(image);
            //rotateImage(image);
            //flipImage(image);
            //sepiaFilter(image);
            //image = thresholdImage(image, 200);
            adjustSaturation(image);

            //Show resulting image
            JFrame frame = new JFrame();
            frame.setTitle("Manipulated Image");
            frame.setSize(width, height);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JLabel label = new JLabel();
            label.setIcon(new ImageIcon(image));

            frame.add(label);

            frame.setVisible(true);
            frame.setResizable(false);
            
            //save manipulated image
            saveImage(image);
            
        } catch(Exception e){
            System.out.println("Error:" + e.getMessage());
        }
    }

    public static void converToGrayscale(BufferedImage image){

        //loop through all pixels of the original image
        for(int x=0; x<image.getWidth(); x++){
            for(int y=0; y<image.getHeight(); y++){
                int px = image.getRGB(x, y);

                int red = (px >> 16) & 0xff;
                int green = (px >> 8) & 0xff;
                int blue = px & 0xff;

                //Calculate the gray value based on weighted averaging technique
                //Using the formula 0.3 * red + 0.59 * green + 0.11 * blue
                //  int gray = (int)(0.3 * red + 0.59 * green + 0.11 * blue);
                //Calculate the gray value by simple averaging the red, green, and blue values
                int gray = (red + green + blue) / 3;

                int newPX = (gray << 16) | (gray << 8) | gray;
                image.setRGB(x, y, newPX);
            }
        }
    }

    /// Save manipulated image to file
    public static void saveImage(BufferedImage image){
        System.out.println("Saving manipulated image...");
        try{
            ImageIO.write(image, "png", new File("ManipulatedImage.png"));
            System.out.println("Successfully saved manipulated image!");
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void rotateImage(BufferedImage image){
        //get height and width of original image
        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage rotatedImage = new BufferedImage(height, width, image.getType());

        //loop through all pixels of the original image
        for(int x=0; x<width; x++){
            for(int y=0; y<height; y++){
                int px = image.getRGB(x, y);

                rotatedImage.setRGB(height-1-y, x, px);
            }
        }

        //save rotated image to new file
        try{
            ImageIO.write(rotatedImage, "png", new File("rotated_image.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void flipImage(BufferedImage image){
        //get height and width of original
        int width = image.getWidth();
        int height = image.getHeight();

        //new image with same height and width as original
        BufferedImage flippedImage = new BufferedImage(width, height, image.getType());
    
        //loop through all pixels of the original image
        for(int x=0; x<width; x++){
            for(int y=0; y<height; y++){
                int px = image.getRGB(x, y);

                //set RGB value of px to flipped coords inside the copy
                //                  x,   y,     RGB value
                flippedImage.setRGB(width-x-1, y, px);
            }
        }

        //save flipped image to new file
        try{
            ImageIO.write(flippedImage, "png", new File("flipped_image.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void sepiaFilter(BufferedImage image){
        int width = image.getWidth();
        int height = image.getHeight();

        for(int x=0; x<width; x++){
            for(int y=0; y<height; y++){
                int px = image.getRGB(x, y);

                int alpha = (px >> 24) & 0xff;
                int red = (px >> 16) & 0xff;
                int green = (px >> 8) & 0xff;
                int blue = px & 0xff;

                //Sepia filter calculation
                int tr = (int)(0.393 * red + 0.769 * green + 0.189 * blue);
                int tg = (int)(0.349 * red + 0.686 * green + 0.168 * blue);
                int tb = (int)(0.272 * red + 0.534 * green + 0.131 * blue);

                //ensure the calculated values are within range
                // Result = (Condition) ? value_if_true : value_if_false;    => "Ternary Operator" instead of if/else conditions
                red = tr > 255 ? 255 : tr;
                green = tg > 255 ? 255 : tg;
                blue = tb > 255 ? 255 : tb;
                
                px  = (alpha << 24) | (red << 16) | (green << 8) |blue;
                image.setRGB(x, y, px);
            }
        }
    }

    public static BufferedImage thresholdImage(BufferedImage image, int threshold){
        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage thresholdedImage = new BufferedImage(width, height, image.getType());

        for(int x=0; x<width; x++){
            for(int y=0; y<height; y++){
                int px = image.getRGB(x, y);

                //int alpha = (px >> 24) & 0xff;
                int red = (px >> 16) & 0xff;
                int green = (px >> 8) & 0xff;
                int blue = px & 0xff;

                int avg = (red + green + blue) / 3;

                if(avg > threshold) {
                    //set px to white
                    thresholdedImage.setRGB(x, y, 0xffffff);
                } else {
                    //set px to black
                    thresholdedImage.setRGB(x, y, 0x000000);
                }
            }
        }

        return thresholdedImage;
    }
    
    public static void adjustSaturation(BufferedImage image){
        int width = image.getWidth();
        int height = image.getHeight();

        for(int x=0; x<width; x++){
            for(int y=0; y<height; y++){
                int px = image.getRGB(x, y);

                int red = (px >> 16) & 0xff;
                int green = (px >> 8) & 0xff;
                int blue = px & 0xff;

                float[] hsl = toHSL(red, green, blue);

                //manipulate hsl values
                //e.g. increase the saturation
                //hsl[0] = Math.min(1.0f, hsl[1] * 1.1f);
                hsl[1] = Math.min(1.0f, hsl[1] * 1.5f);
                hsl[2] = Math.min(1.0f, hsl[2] * 1.4f);

                //convert the manipulated hsl values of pixel back to rgb
                int[] rgb = toRGB(hsl);

                //place manipulated rgb value pixel
                int newPx = (rgb[0] << 16) | (rgb[1] << 8) | rgb[2];
                image.setRGB(x, y, newPx);
            }
        }
    }

    ///
    // converts given value of RGB color space into the HSL color space
    // rgb(r,g,b) -> hsl(h,s,l)
    /*
        @param red red value
        @param green green value
        @param blue blue value
        @return hslValues an array containing the hue, saturation and lightness of the color
    */
    // normalize channels r,g,b to [0,1] first: r' = r/255; g'= g/255; b' = b/255; 
    public static float[] toHSL(int red, int green, int blue){
        float hue, saturation, lightness;
        float[] hsl = new float[3];// res[ultion] arr[ay]
        float cMax = Math.max(red, Math.max(green, blue));
        float cMin = Math.min(red, Math.min(green, blue));
        float delta = cMax - cMin;

        /// H
        //calc hue
        if(delta == 0){
            hue = 0;
        } else if(cMax == red){
            hue = (float) (((green - blue) / delta) % 6);
        } else if(cMax == green){
            hue = (float) (((blue - red) / delta) + 2);
        } else /*if(cMax == blue)*/{
            hue = (((red - green) / delta) + 4);
        }

        //convert hue values to degrees
        hue = (float) (hue * 60);
        if(hue < 0){
            hue += 360;
        }

        /// L
        //calc lightness
        lightness = (cMax + cMin) / 2; // ... to get lightness as % multiply by 100

        /// S
        //calc saturation
        if(delta == 0){
            saturation = 0;
        } else {
            saturation = (delta / (1-Math.abs(2 * lightness - 1))); // ... to get saturation as % multiply by 100
        }

        //fill res arr with values
        hsl[0] = hue;
        hsl[1] = saturation;
        hsl[2] = lightness;
        
        // return res arr
        return hsl;
    }

    ///
    // converts a color of hsl color space to a rgb value
    // hsl(h,s,l) -> rgb(r,g,b)
    /*
        @param hsl array containing the hue, saturation and lightness of a pixel
        @result rgb an array containing the rgb values of the corresponding hsl pixel
    
    */
   // normalize saturation and lightness to [0,1] first: s' = s/100; l' = l/100
        /* 
        • 0° / 360°: Rot (255, 0, 0)
        • 60°: Gelb (255, 255, 0)
        • 120°: Grün (0, 255, 0)
        • 180°: Cyan / Türkis (0, 255, 255)
        • 240°: Blau (0, 0, 255)
        • 300°: Magenta (255, 0, 255)
        */
    public static int[] toRGB(float[] hsl){
        int[] rgb = new int[3]; // res[ulting] arr[ay] containing the rgb values
        float hue = hsl[0];
        float saturation = hsl[1];
        float lightness = hsl[2];
        float chroma = (1 - Math.abs(2 * lightness - 1) * saturation);
        float x = chroma * (1 - Math.abs((hue / 60) % 2 - 1)); // intermediate value (temp)
        float m = lightness - chroma / 2; // lightment adjustment factor
        float r1, g1, b1; // temp rgb values

        //set temp rgb values in relation to the hue of the original pixel
        if(0 <= hue && hue < 60){
            r1 = chroma;
            g1 = x;
            b1 = 0;
        } else if(60 <= hue && hue <= 120){
            r1 = x;
            g1 = chroma;
            b1 = 0;
        } else if(120 <= hue && hue <= 180){
            r1 = 0;
            g1 = chroma;
            b1 = x;
        } else if(180 <= hue && hue <= 240){
            r1 = 0;
            g1 = x;
            b1 = chroma;
        } else if(240 <= hue && hue <= 300){
            r1 = x;
            g1 = 0;
            b1 = chroma;
        } else /*if(300 <= hue && hue <= 360*/{
            r1 = chroma;
            g1 = 0;
            b1 = x;
        }

        //adjust lightness with factor m
        r1= r1 + m;
        g1 = g1 + m;
        b1 = b1 + m;

        //scaling to the RGB value range
        int red = (int) (r1 * 255);
        int green = (int) (g1 * 255);
        int blue = (int) (b1 * 255);

        //fill res arr with rgb values
        rgb[0] = red;
        rgb[1] = green;
        rgb[2] = blue;

        //return res arr
        return rgb;
    }
}