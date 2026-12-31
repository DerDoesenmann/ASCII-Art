package core;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.awt.image.ImagingOpException;
import java.io.File;
// in progress
import java.awt.Color;
import java.lang.Math;

// `^\”,:;Il!i~+_-?][}{1)(|\\/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$

public class ImageProcessor{

    private Image_Type imgType;
    private String imgPath;

    public ImageProcessor(String imgFullPath){
        imgPath = imgFullPath;
        imgType = new Image_Type(imgPath);
    }

    public int[][] getBrightnessMatrix(){
        BufferedImage img = getImage(imgPath);
        int[][] pxs = getPixelsFromImage(img);
        return setBrightnessMatrix(pxs);
    }

    public ColorValues[][] getColorMatrix(){
        BufferedImage img = getImage(imgPath);
        int[][] pxs = getPixelsFromImage(img);
        return setColorMatrix(pxs);
    }

    public BufferedImage getImage(String imgPath){
        BufferedImage img = null;

        try{
            if(imgPath == null){
                throw new NullPointerException("Image path is null");
            }

            boolean isValidImg = imgType.isFileValid();

            if(!isValidImg){
                throw new ImagingOpException(Image_Type.IMAGE_ALLOW_TYPES);
            }

            String tempImgPath = imgPath;
            img = ImageIO.read(new File(tempImgPath));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return img;
    }

    public static int[][] getPixelsFromImage(BufferedImage img){
        if(img == null){
            throw new IllegalArgumentException();
        }

        int height = img.getHeight();
        int width = img.getWidth();
        int[][] pxs = new int[height][width];

        for(int i = 0; i < width; i++){
            for(int j = 0; j < height; j++){
                pxs[j][i] = img.getRGB(i, j);
            }
        }
        return pxs;
    }

    public static int[][] setBrightnessMatrix(int[][] pxs){
        int r,g,b;
        int pxAvg;
        int[][] avg = new int[pxs.length][pxs[0].length];

        //Loop through all px of img
        for(int i=0; i < pxs.length; i++){
            for(int j=0; j < pxs[0].length; j++){
                //get rgb values of current px
                r = (pxs[i][j] >> 16) & 0xff;
                g = (pxs[i][j] >> 8) & 0xff;
                b = pxs[i][j] & 0xff;

                //average brightness of current px
                pxAvg = (r+g+b)/3;
                //add average brightness of curr px to matrix
                avg[i][j] = pxAvg;
            }
        }

        //return brightness matrix
        return avg;
    }

    public static ColorValues[][] setColorMatrix(int[][] pxs){
        int r,g,b;
        ColorValues pxColor;
        ColorValues[][] color = new ColorValues[pxs.length][pxs[0].length];

        for(int i=0; i<pxs.length; i++){
            for(int j=0; j<pxs[0].length; j++){
                //get rgb values of current px
                r = (pxs[i][j] >> 16) & 0xff;
                g = (pxs[i][j] >> 8) & 0xff;
                b = pxs[i][j] & 0xff;

                //create color object for current px
                //pxsColor = new Color(r,g,b)
                // find most related supported ANSI Color for current px
                pxColor = findClosestColor(r,g,b);
                //add color object of current px to matrix
                // add corresponding ANSI Color of current px to matrix
                color[i][j] = pxColor;
            }
        }

        //return color matrix
        return color;
    }

    public static ColorValues findClosestColor(int r, int g, int b){
        float min_distance = Float.POSITIVE_INFINITY;
        ColorValues closestColor = null;

        for(ColorValues v : ColorValues.values()){
            //
            int rV = v.getR();
            int gV = v.getG();
            int bV = v.getB();

            // Calculate Euclidean distance between RGB colors
            // float distance = sqrt(pow((rV - r), 2) + pow((gV - g), 2) + pow((bV - b), 2)) --> Slow version:
            //     - pow() is way slower than build in multiplication
            //     - sqrt() is not needed in a pure comparison of a best fitting color
            // => faster/ more efficient version:

            // calc color deltas
            int dr = rV - r;
            int dg = gV - g;
            int db = bV - b;

            // Euclidean distance between both RGB colors
            float distance = (dr * dr + dg * dg + db * db);

            if(distance < min_distance){
                min_distance = distance;
                closestColor = v;
            }
        }
        return closestColor;
    }
}