package com.daletou.calcu;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import com.daletou.calcu.thread.MyFuture;

public class RedBall {
    private int[] redBallCount = new int[35];
    
    public String getRedBall(int calcuCount) {
        StringBuilder doubleColourMSG = new StringBuilder();
        
        // 启多线程随机红球
        getRandomRedBallData(calcuCount);
        
        // 找出几率最低的
        int[] realRedBall = Sort.findLittle(redBallCount);
        
        // 排序，并拼接结果
        Sort.sort(realRedBall);
        for (Integer e : realRedBall) {
            doubleColourMSG.append(e).append(" , ");
        }
        
        return doubleColourMSG.toString();
    }
    
    private void getRandomRedBallData(int totalTimes) {
        ExecutorService executorService = Executors.newCachedThreadPool();
        List<Future<int[]>> futures = new ArrayList<Future<int[]>>();
        
        // 初始化数量
        int currentMaxThread = Runtime.getRuntime().availableProcessors() * 2;
        int eachTimes = totalTimes / currentMaxThread;
        int lastOverTimes = totalTimes % currentMaxThread;
        int[] timesArray = new int[currentMaxThread];
        for (int index = 0; index < timesArray.length; index++) {
            if (index + 1 == timesArray.length) {
                timesArray[index] = eachTimes + lastOverTimes;
            }
            else {
                timesArray[index] = eachTimes;
            }
        }
        
        try {
            for (int i : timesArray) {
                // 使用future接受处理结果
                MyFuture myFuture = new MyFuture(i);
                Future<int[]> future = executorService.submit(myFuture);
                futures.add(future);
            }
            for (Future<int[]> future : futures) {
                
                int[] result = future.get(300, TimeUnit.SECONDS);
                if (result != null) {
                    for (int index = 0; index < result.length; index++) {
                        redBallCount[index] = redBallCount[index] + result[index];
                    }
                }
            }
        }
        catch (InterruptedException | ExecutionException | TimeoutException e) {
            e.printStackTrace();
        }
        finally {
            // 闭线程池
            executorService.shutdown();
        }
    }
}
