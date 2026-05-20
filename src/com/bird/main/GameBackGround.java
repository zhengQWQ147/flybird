package com.bird.main;

import com.bird.util.Constant;
import com.bird.util.GameUtil;

import java.awt.*;
import java.awt.image.BufferedImage;

public class GameBackGround {
    // 背景图片
    private BufferedImage backGroundImg;
    private BufferedImage backGroundImg2;

    // 构造器，初始化资源
    public GameBackGround() {
        backGroundImg = GameUtil.loadBufferedImage(Constant.BK_IMG_PATH);
        backGroundImg2 = GameUtil.loadBufferedImage(Constant.BK2_IMG_PATH);
    }
    // 绘制图片
    public void draw(Graphics g) {
        int height = backGroundImg2.getHeight();
        int width = backGroundImg2.getWidth();
        // 所需要的图片的张数
        int count = Constant.FRAME_WIDTH/width +1;
        for (int i = 0; i < count; i++) {
            g.drawImage(backGroundImg2, width*i, Constant.FRAME_HEIGHT - height, null);
        }

        height = backGroundImg.getHeight();
        width = backGroundImg.getWidth();
        // 所需要的图片的张数
        count = Constant.FRAME_WIDTH/width +1;
        for (int i = 0; i < count; i++) {
            g.drawImage(backGroundImg, width*i, Constant.FRAME_HEIGHT - height, null);
        }
    }
}
