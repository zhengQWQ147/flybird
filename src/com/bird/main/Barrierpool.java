package com.bird.main;

import java.util.ArrayList;
import java.util.List;
//对象池
public class Barrierpool {
    //用于管理池中所有对象的容器
    private static List<Barrier> pool =  new ArrayList<>();
    //初始对象数量
    public static final int initCount = 16;
    //最大对象数量
    public static final int maxCount = 20;


    static {
        //初始化对象
        for (int i = 1; i <= initCount; i++) {
            pool.add(new Barrier());
        }
    }
    //从池中获取对象
    public static Barrier getPool(){
        int size = pool.size();
        //如果池中有对象才能拿
        if (size > 0) {
            //移除并返回数据
            System.out.println("从池中拿走一个对象");
            return pool.remove(size - 1);
        }else {
            //没有对象只能new
            System.out.println("池为空，建立新的对象");
            return new Barrier();
        }
    }

    //将对象归还池
    public static void setPool(Barrier barrier){
        if (pool.size() < maxCount) {
            pool.add(barrier);
            System.out.println("归还一个对象");
        }
    }
}
