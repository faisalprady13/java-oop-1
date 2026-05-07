package oop4.interfacesExercise;

public class Main {

    static void main() {
        MediaController controller = new MediaController();
        MusicPlayer musicPlayer = new MusicPlayer();
        VideoPlayer videoPlayer = new VideoPlayer();

        controller.playMedia(musicPlayer);
        controller.playMedia(videoPlayer);
    }
}
