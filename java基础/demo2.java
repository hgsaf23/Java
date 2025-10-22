

//接口类型题




interface IPlayable {
    void Play();
    default void study(){
        System.out.println("study");
    }
}
class Audio implements IPlayable {
    private String filename;
    public Audio(String filename) {
        this.filename = filename;
    }
    public void Play() {
        System.out.println("正在播放音频： [音频文件名].mp3");
    }
}
class Video implements IPlayable {
    private String filename;
    public Video(String filename) {
        this.filename = filename;
    }
    public void Play() {
        System.out.println("正在播放视频： [视频文件名].mp4");
    }
}
public class demo2 {
    public static void main(String[] args) {
        IPlayable[] list = {
                new Audio("古典音乐"),
                new Video("教学视频"),
                new Audio("流行歌曲"),
                new Video("电影预告片")
        };
        IPlayable audio = new Audio("2323");
        audio.study();



        for (IPlayable media : list) {
            media.Play();
        }
    }
}
