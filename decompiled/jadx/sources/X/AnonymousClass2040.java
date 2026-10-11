package X;

import android.media.MediaPlayer;
import android.widget.VideoView;
import com.GETMODPC;

/* renamed from: X.2040  reason: invalid class name */
final class AnonymousClass2040 implements MediaPlayer.OnPreparedListener {
    private final VideoView video;

    static {
        GETMODPC.classesInit0(31);
    }

    AnonymousClass2040(VideoView videoView) {
        this.video = videoView;
    }

    public static native VideoView ssns(Object obj);

    public native void onPrepared(MediaPlayer mediaPlayer);
}
