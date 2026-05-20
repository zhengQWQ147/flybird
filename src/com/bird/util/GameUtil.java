package com.bird.util;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class GameUtil {
    //装载图片
    public static BufferedImage loadBufferedImage(String imgPath) {
        // 注意：imgPath 已经以 "/" 开头，例如 "/com.bird.img/gameover.png"
        try (InputStream is = GameUtil.class.getResourceAsStream(imgPath)) {
            if (is == null) {
                throw new RuntimeException("图片资源不存在: " + imgPath);
            }
            return ImageIO.read(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
