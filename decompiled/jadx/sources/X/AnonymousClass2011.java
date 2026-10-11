package X;

import android.media.MediaPlayer;
import android.widget.VideoView;
import com.GETMODPC;

/* renamed from: X.2011  reason: invalid class name */
final class AnonymousClass2011 implements MediaPlayer.OnPreparedListener {
    private final VideoView video;

    static {
        GETMODPC.classesInit0(99);
    }

    AnonymousClass2011(VideoView videoView) {
        this.video = videoView;
    }

    public static native VideoView occo(Object obj);

    public native void onPrepared(MediaPlayer mediaPlayer);
}
