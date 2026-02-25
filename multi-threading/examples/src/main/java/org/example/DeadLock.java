package org.example;

class Pen {
    public synchronized void writeWithPaperAndPen(Paper paper){
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + "and trying to use paper " + paper );
        paper.finishWriting();
    }

    public  synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished using pen " + this);
    }
}

class Paper {
    public synchronized void writeWithPaperAndPen(Pen pen){
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + "and trying to use pen " + pen );
        pen.finishWriting();
    }

    public  synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished using paper " + this);
    }
}
public class DeadLock {

    public static void main(String[] args) throws InterruptedException {
        Paper paper = new Paper();
        Pen pen = new Pen();

        Runnable writeWithPaperTask = new Runnable() {
            @Override
            public void run() {
                paper.writeWithPaperAndPen(pen);
            }
        };

        Runnable writeWithPenTask = new Runnable() {
            @Override
            public void run() {
//                synchronized (paper){
//                    pen.writeWithPaperAndPen(paper);
//                } // uncomment to fix deadlock situation
                pen.writeWithPaperAndPen(paper);
            }
        };

        Thread paperWrite = new Thread(writeWithPaperTask);
        Thread penWrite = new Thread(writeWithPenTask);
        paperWrite.start();
        penWrite.start();
        paperWrite.join();
        penWrite.join();

    }

}
