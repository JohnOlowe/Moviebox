/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.media.MediaPlayer;
import android.widget.VideoView;
import com.GETMODPC;

final class 2040
implements MediaPlayer.OnPreparedListener {
    private final VideoView video;

    static {
        GETMODPC.classesInit0(31);
    }

    2040(VideoView videoView) {
        this.video = videoView;
    }

    public static native VideoView ssns(Object var0);

    public native void onPrepared(MediaPlayer var1);
}

