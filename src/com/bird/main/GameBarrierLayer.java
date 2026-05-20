package com.bird.main;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBarrierLayer {

    GameTime gameTime;

    private int txt;

    private Random random = new Random();

    private List<Barrier> barriers;

    public GameBarrierLayer() {
        barriers = new ArrayList<Barrier>();
        gameTime = new GameTime();
    }

    //绘制障碍物
    public void draw(Graphics g, Bird bird) {
        for (int i = 0; i< barriers.size(); i++){
            Barrier barrier = barriers.get(i);
            if (barrier.isVisible()) {
                barrier.draw(g);
            } else {
              Barrier removedBarrier = barriers.remove(i);
              Barrierpool.setPool(removedBarrier);
              i--;
            }
        }
        collideBird(bird);
        logic(g);
    }

    public void logic(Graphics g) {
        if (barriers.isEmpty()) {
            gameTime.begin();
            ran();
            insert(600, 0, numberTop, 0);
            insert(600, 500 - numberBottom, numberBottom, 2);
        }else {
            long differ = gameTime.differ();
            g.setFont(new Font("微软雅黑", Font.BOLD, 20));
            g.setColor(Color.RED);
            g.drawString("坚持了：" + differ + "秒", 30, 50);
            txt = getTxt();
            if (differ < txt) {
                g.drawString("最高成绩："+txt, 200, 50);
            }else {
                setTxt(String.valueOf(differ));
                g.drawString("新的最高成绩："+getTxt(), 200, 50);
            }
            //判断最后一个障碍物是否完全进入屏幕
            if (barriers.getLast().isInFrame()) {
                ran();
                insert(600, 0, numberTop, 0);
                insert(600, 500 - numberBottom, numberBottom, 2);
            }
        }
    }

    //从池中获取对象 存入数组
    public void insert(int x, int y, int num, int type) {
        Barrier top = Barrierpool.getPool();
        top.setX(x);
        top.setY(y);
        top.setHeight(num);
        top.setType(type);
        top.setVisible(true);
        barriers.add(top);
    }



    static File file = new File("./小鸟游戏拉的屎，可以删，里面是最高记录.txt");
    static {
        if(!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    //读数据
    public int getTxt() {
        try {
            BufferedReader in = new BufferedReader(new FileReader(file));
            String str = in.readLine();
            if(str == null) {
               return -1;
            }
            int read = Integer.parseInt(str);
            in.close();
            return read;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //存数据
    public void setTxt(String str) {
        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(str);
            fileWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    //上方随机高度
    private int numberTop;
    //下方随机高度
    private int numberBottom;
    //产生两个100-500之间的随机高度
    public void ran() {
        numberTop = random.nextInt(400) +100;
        numberBottom = random.nextInt(400) +100;
        //如果管道重合，重新随机
        if (numberTop + numberBottom > 400) {
            ran();
        }
    }


    //判断小鸟碰撞障碍物
    public boolean collideBird(Bird bird) {
        for (Barrier barrier : barriers) {
            //判断矩形是否相交
            if (barrier.getRect().intersects(bird.getRect())) {
                System.out.println("小鸟装上障碍物");
                bird.life = false;
            }
        }
        return false;
    }

    //清空障碍物池
    public void restant() {
        barriers.clear();
    }
}
