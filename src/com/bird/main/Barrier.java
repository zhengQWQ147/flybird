package com.bird.main;

import com.bird.util.Constant;
import com.bird.util.GameUtil;

import java.awt.*;
import java.awt.image.BufferedImage;

import static com.bird.util.Constant.FRAME_HEIGHT;

public class Barrier {

    //障碍物矩形
    private Rectangle rect;

    //障碍物速度
    private int speed = 3;
    //障碍物图片
    private static BufferedImage[] imgs;

    //障碍物存活状态
    private boolean visible;

    static {
        final int COUNT = 2;
        //类加载的时候将2个图片初始化
        imgs = new BufferedImage[COUNT];
        for (int i = 0; i < COUNT; i++) {
            imgs[i] = GameUtil.loadBufferedImage(Constant.BARRIER_IMG_PATH[i]);
        }
    }

    //位置
    private int x, y;
    //宽度和高度
    private int width, height;
    //障碍物类型
    private int type;
    public static final int TYPE_TOP = 0;
    public static final int TYPE_BOTTOM = 2;

    //获取障碍物的宽和高
    public static final int BARRIER_WIDTH = imgs[0].getWidth();
    public static final int BARRIER_HEIGHT = imgs[0].getHeight();

    public Barrier() {
        rect = new Rectangle();
    }

    public Barrier(int x, int y, int height, int type) {
        this.x = x;
        this.y = y;
        this.height = height;
        this.type = type;
        this.width = BARRIER_WIDTH;
    }

    //绘制障碍物
    public void draw(Graphics g) {
        switch (type) {
            case TYPE_TOP:
                drawTop(g);
                break;
            case TYPE_BOTTOM:
                drawButton(g);
                break;
        }
    }

    //从上到下的障碍物
    private void drawTop(Graphics g) {
        g.drawImage(imgs[1], x, y + height - BARRIER_HEIGHT,null);
        x -= speed;
        if (x < -50) {
            visible = false;
        }
        rect(g);
    }
    //从下往上的障碍物
    private void drawButton(Graphics g) {
        g.drawImage(imgs[0], x, FRAME_HEIGHT - height,null);
        x -= speed;
        if (x < -50) {
            visible = false;
        }
        rect(g);
    }

    //绘制障碍物矩形
    public void rect(Graphics g) {
        int x1 = this.x;
        int y1 = this.y;
        int w1 = imgs[0].getWidth();
        g.setColor(Color.blue);
//        g.drawRect(x1, y1, w1, height);
        setRect(x1, y1, w1, height);
    }

    //障碍物矩形的碰撞参数
    public void setRect(int x, int y, int width, int height) {
        rect.x = x;
        rect.y = y;
        rect.width = width;
        rect.height = height;
    }



    //判断什么时候绘制下一组障碍物
    public boolean isInFrame() {
        return 600 - x > 150;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public Rectangle getRect() {
        return rect;
    }
}
