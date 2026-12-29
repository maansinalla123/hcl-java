class RunnableDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("Task1");
        Thread.sleep(2000);
        System.out.println("Task2");
        Thread.sleep(2000);
        System.out.println("Task3");
        System.out.println("Task1");

        Thread t = Thread.currentThread();
        System.out.println(t);
        System.out.println(t.getPriority());
        System.out.println(t.isAlive());

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 is running");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 is running");
        });

        t2.setPriority(8);
        t1.setPriority(1);

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());

        t1.start();
        t2.start();
    }
}