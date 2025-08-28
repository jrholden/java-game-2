package org.hhnet.engine.assets;

import org.hhnet.engine.core.ImageHandler;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;

public final class Assets {
    public static BufferedImage loadImage(String path){
        try(InputStream in = Assets.class.getResourceAsStream(path)){ return ImageIO.read(in); }
        catch(Exception e){ throw new RuntimeException("Image load failed: "+path, e); }
    }
    public static ImageHandler wrap(BufferedImage img){
        return new ImageHandler(){
            public int width(){
                return img.getWidth();
            }
            public int height(){
                return img.getHeight();
            }
        };
    }
}
