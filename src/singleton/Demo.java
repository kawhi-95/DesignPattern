package singleton;

/**
 * 单例模式（Singleton Pattern）是 Java 中最简单的设计模式之一。
 * 这种类型的设计模式属于创建型模式，它提供了一种创建对象的最佳方式。
 *
 * 这种模式涉及到一个单一的类，该类负责创建自己的对象，同时确保只有单个对象被创建。
 * 这个类提供了一种访问其唯一的对象的方式，可以直接访问，不需要实例化该类的对象。
 *
 * 单例模式是一种创建型设计模式，它确保一个类只有一个实例，并提供了一个全局访问点来访问该实例。
 *
 *
 * 单例模式包含以下几个主要角色：
 *
 * 单例类：包含单例实例的类，通常将构造函数声明为私有。
 * 静态成员变量：用于存储单例实例的静态成员变量。
 * 获取实例方法：静态方法，用于获取单例实例。
 * 私有构造函数：防止外部直接实例化单例类。
 * 线程安全处理：确保在多线程环境下单例实例的创建是安全的。
 */
public class Demo {
    public static void main(String[] args) {

        //不合法的构造函数
        //编译时错误：构造函数 SingleObject() 是不可见的
        //SingleObject object = new SingleObject();

        //获取唯一可用的对象
        Singleton object = Singleton.getInstance();

        //显示消息
        object.showMessage();
    }
}
