package org.hhnet.engine.core;

public interface Renderer {
    int getWidth();
    int getHeight();
    void clear(int argb);
    void fillRect(int x,int y,int w,int h,int argb);
    void drawImage(ImageHandler img,int x,int y);
    void drawText(String text,int x,int y,int argb);
    void present();
}
