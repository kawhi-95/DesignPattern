package singleton;

public class Singleton {

    //创建 SingleObject 的一个对象
    private static Singleton instance = new Singleton();

    //让构造函数为 private，这样该类就不会被实例化
    private Singleton(){}

    //获取唯一可用的对象
    public static Singleton getInstance(){
        return instance;
    }

    /**
     * 线程不安全
     * @return
     */
    public static Singleton getInstance1() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    /**
     * 线程安全
     * @return
     */
    public static synchronized Singleton getInstance2() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    /**
     * 线程安全，双重校验
     * @return
     */
    public static Singleton getSingleton() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
    public void showMessage(){
        System.out.println("Hello World!");
    }
}