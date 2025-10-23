package adapter;

/**
 * 适配器模式（Adapter Pattern）充当两个不兼容接口之间的桥梁，属于结构型设计模式。
 * 它通过一个中间件（适配器）将一个类的接口转换成客户期望的另一个接口，使原本不能一起工作的类能够协同工作。
 * 适配器模式包含以下几个主要角色：
 *
 * 目标接口（Target）：定义客户需要的接口。
 * 适配者类（Adaptee）：定义一个已经存在的接口，这个接口需要适配。
 * 适配器类（Adapter）：实现目标接口，并通过组合或继承的方式调用适配者类中的方法，从而实现目标接口。
 */
public class Demo {
    public static void main(String[] args) {
        AudioPlayer audioPlayer = new AudioPlayer();

        audioPlayer.play("mp3", "beyond the horizon.mp3");
        audioPlayer.play("mp4", "alone.mp4");
        audioPlayer.play("vlc", "far far away.vlc");
        audioPlayer.play("avi", "mind me.avi");
    }
}