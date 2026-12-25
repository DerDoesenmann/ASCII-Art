package core;
import java.io.File;

public class Image_Type {

    private static String imageFullPath;
    private static final String IMAGE_EXT_JPG = "jpg";
    private static final String IMAGE_EXT_JPEG = "jpeg";
    private static final String IMAGE_EXT_PNG = "png";
    private static final String IMAGE_EXT_GIF = "gif";

    public static final String IMAGE_ALLOW_TYPES = "Image types allowed - " + IMAGE_EXT_JPG + IMAGE_EXT_JPEG + IMAGE_EXT_PNG + IMAGE_EXT_GIF;

    public Image_Type(String pImageFullPath){
        imageFullPath = pImageFullPath;
    }

    public boolean isFileValid(){
        if(imageFullPath == null){
            throw new NullPointerException("Image full path cannot be null or empty!");
        }

        File imageFile = new File(imageFullPath);
        String ext = getFileExtension(imageFile);

        if(IMAGE_EXT_JPG.equalsIgnoreCase(ext) || IMAGE_EXT_JPEG.equalsIgnoreCase(ext) || IMAGE_EXT_PNG.equalsIgnoreCase(ext) || IMAGE_EXT_GIF.equalsIgnoreCase(ext)){
            return true;
        }
        return false;
    }

    private static String getFileExtension(File imageFile){
        if(imageFile == null)
            throw new NullPointerException("Image file cannot be null");

        //get whole file name
        String name = imageFile.getName();
        //find last dot in name -> find extension
        int lastDotIndex = name.lastIndexOf(".");
        if(lastDotIndex > 0 && lastDotIndex < (name.length() - 1)){
            //return file extension in lowcase letters 
            return name.substring(lastDotIndex + 1).toLowerCase();
        }
        //No extension found
        return "";
    }
}


