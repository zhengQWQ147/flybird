package com.bird.main;

import com.bird.util.GameUtil;

import static com.bird.util.Constant.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;

public class GameFrame extends Frame {
    //游戏结束图片
    private static final BufferedImage gameOverImg = GameUtil.loadBufferedImage(OVER_IMG_PATH);

    //实例化GameBackGround类
    private GameBackGround gameBackGround;

    //实例化Bird类
    private Bird bird;

    //实例化GameBarrierLayer类
    private GameBarrierLayer  gameBarrierLayer;

    //存放图片的图片
    private BufferedImage buffimg = new BufferedImage(FRAME_WIDTH, FRAME_HEIGHT, BufferedImage.TYPE_4BYTE_ABGR);

    public GameFrame() {
        // 窗口可见
        setVisible(true);
        // 窗口大小
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        // 窗口标题
        setTitle(FRAME_TITLE);
        // 窗口的位置
        setLocation(FRAME_X, FRAME_Y);
        // 窗口大小不可变
        setResizable(false);
        //关闭窗口事件
        addWindowListener(new  WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);//结束程序
            }
        });
        //初始化游戏对象
        initGame();

        new run().start();

        //添加按键监听
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                add(e);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                minu(e);
            }
        });



    }

    public void initGame() {
        gameBackGround = new GameBackGround();
        bird = new Bird();
        gameBarrierLayer = new GameBarrierLayer();
    }

    class run extends Thread {
        @Override
        public void run() {
            while (true) {
                repaint();
                try {
                    Thread.sleep(33);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public void update(Graphics g) {
        if (bird.life) {
            //得到图片的画笔
            Graphics graphics = buffimg.getGraphics();

            gameBackGround.draw(graphics);
            bird.draw(graphics);
            gameBarrierLayer.draw(graphics, bird);

            //一次性绘制到窗口
            g.drawImage(buffimg, 0, 0, null);
        }else {
            //绘制游戏结束图片
            g.drawImage(gameOverImg, 200, 230, null);

            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            g.setColor(Color.RED);
            String reset = "按空格重新开始";
            g.drawString(reset, 240, 300);
        }
    }


    //按键
    public void add(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                bird.fly(1);
                break;
            case KeyEvent.VK_SPACE:
                if (!bird.life) {
                    restart();
                }
                break;
        }
    }

    //抬键
    public void minu(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                bird.fly(5);
                break;
        }
    }

    //重置游戏
    public void restart() {
        gameBarrierLayer.restant();
        bird.restartDraw();
    }
}
