package X;

import android.media.MediaPlayer;
import android.widget.VideoView;
import com.GETMODPC;

/* renamed from: X.2084  reason: invalid class name */
final class AnonymousClass2084 implements MediaPlayer.OnPreparedListener {
    private final VideoView video;

    static {
        GETMODPC.classesInit0(75);
    }

    AnonymousClass2084(VideoView videoView) {
        this.video = videoView;
    }

    public static native VideoView coso(Object obj);

    public native void onPrepared(MediaPlayer mediaPlayer);
}
