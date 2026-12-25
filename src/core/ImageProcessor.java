package core;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.awt.image.ImagingOpException;
import java.io.File;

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
}