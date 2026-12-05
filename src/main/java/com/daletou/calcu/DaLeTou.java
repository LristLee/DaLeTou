package com.daletou.calcu;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Consumer;

public class DaLeTou {
    private final BlueBall blue = new BlueBall();
    private final RedBall red = new RedBall();

    public String getDaLeTouBall(int calcuCount) {
        List<String> result = new ArrayList<>(1);
        forEachDaLeTouBall(new int[] {calcuCount}, result::add);
        return result.get(0);
    }

    public void forEachDaLeTouBall(int[] counts, Consumer<String> resultConsumer) {
        if (counts.length == 0) {
            return;
        }
        int workers = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(workers);
        try {
            Draw current = submit(counts[0], executor, workers);
            for (int i = 1; i < counts.length; i++) {
                // 提前提交下一组，红球收尾时工作线程可以继续取任务。
                Draw next = submit(counts[i], executor, workers);
                resultConsumer.accept(finish(current));
                current = next;
            }
            resultConsumer.accept(finish(current));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Draw interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Draw failed", e.getCause());
        } finally {
            executor.shutdownNow();
        }
    }

    private Draw submit(int count, ExecutorService executor, int workers) {
        Future<String> blueResult = executor.submit(() -> blue.getBlueBall(count));
        return new Draw(blueResult, RedBall.submit(count, executor, workers));
    }

    private String finish(Draw draw) throws InterruptedException, ExecutionException {
        String blueResult = draw.blue.get();
        // 选球会更新红球累计值，必须在调用线程按组完成。
        return red.addAndSelect(RedBall.collect(draw.red)) + blueResult;
    }

    private static final class Draw {
        private final Future<String> blue;
        private final List<Future<int[]>> red;

        private Draw(Future<String> blue, List<Future<int[]>> red) {
            this.blue = blue;
            this.red = red;
        }
    }
}
