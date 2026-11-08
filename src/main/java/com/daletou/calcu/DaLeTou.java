package com.daletou.calcu;

public class DaLeTou {
    private BlueBall blue = new BlueBall();
    
    private RedBall red = new RedBall();
    
    public String getDaLeTouBall(int calcuCount) {
        // 随机红球
        String redBall = red.getRedBall(calcuCount);
        
        // 随机篮球
        String blueBall = String.valueOf(blue.getBlueBall(calcuCount));
        
        return redBall + blueBall;
    }
}
