package CreationalDesignPatterns;

class SimpleSingletonPattern {
    private static SimpleSingletonPattern simpleSingletonPattern;
    private SimpleSingletonPattern() {}
    public static SimpleSingletonPattern getInstance() {
        if (simpleSingletonPattern == null) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            simpleSingletonPattern = new SimpleSingletonPattern();
        }
        return simpleSingletonPattern;
    }

    public void log(String msg) {
        System.out.println("Log :" + msg);
    }
}

class ThreadSafetySimpleSingletonPattern {
    private static ThreadSafetySimpleSingletonPattern simpleSingletonPattern;
    private ThreadSafetySimpleSingletonPattern() {}
    // we use synchronized keyword to prevent race condition
    public static synchronized  ThreadSafetySimpleSingletonPattern getInstance() {
        if (simpleSingletonPattern == null) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            simpleSingletonPattern = new ThreadSafetySimpleSingletonPattern();
        }
        return simpleSingletonPattern;
    }

    public void log(String msg) {
        System.out.println("Log :" + msg);
    }
}

class FullThreadSafetySingletonPattern {
    // Volatile gives visibility across Threads
    private static volatile FullThreadSafetySingletonPattern simpleSingletonPattern;
    private FullThreadSafetySingletonPattern() {}
    // we removed synchronized keyword for its makes more overhead
    public static FullThreadSafetySingletonPattern getInstance() {
        if (simpleSingletonPattern == null) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (FullThreadSafetySingletonPattern.class) {
                if (simpleSingletonPattern == null) {
                    simpleSingletonPattern = new FullThreadSafetySingletonPattern();
                }
            }
        }
        return simpleSingletonPattern;
    }

    public void log(String msg) {
        System.out.println("Log :" + msg);
    }
}

public class SingletonPattern {
    public static void main(String[] args) throws InterruptedException {
        //Simple
//        SimpleSingletonPattern log1 = SimpleSingletonPattern.getInstance();
//        SimpleSingletonPattern log2 = SimpleSingletonPattern.getInstance();
//        log1.log("Sample");
//        log2.log("Sample");
//        if (log1 == log2) System.out.println("Both instances same");

        // Race condition
//        SimpleSingletonPattern[] instances = new SimpleSingletonPattern[2];
//
//        Thread t1 = new Thread(() -> {
//            instances[0] = SimpleSingletonPattern.getInstance();
//        });
//
//        Thread t2 = new Thread(() -> {
//            instances[1] = SimpleSingletonPattern.getInstance();
//        });
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println(
//                (instances[0] == instances[1]) ? "Both instances same" :
//                                                    "Both are not same"
//        );

        //SimpleThreadSafePattern
//        ThreadSafetySimpleSingletonPattern[] instances = new ThreadSafetySimpleSingletonPattern[2];
//
//        Thread t1 = new Thread(() -> {
//            instances[0] = ThreadSafetySimpleSingletonPattern.getInstance();
//        });
//
//        Thread t2 = new Thread(() -> {
//            instances[1] = ThreadSafetySimpleSingletonPattern.getInstance();
//        });
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println(
//                (instances[0] == instances[1]) ? "Both instances same" :
//                        "Both are not same"
//        );

        //Full Thread safety
        FullThreadSafetySingletonPattern[] instances = new FullThreadSafetySingletonPattern[2];

        Thread t1 = new Thread(() -> {
            instances[0] = FullThreadSafetySingletonPattern.getInstance();
        });

        Thread t2 = new Thread(() -> {
            instances[1] = FullThreadSafetySingletonPattern.getInstance();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(
                (instances[0] == instances[1]) ? "Both instances same" :
                        "Both are not same"
        );

    }
}
