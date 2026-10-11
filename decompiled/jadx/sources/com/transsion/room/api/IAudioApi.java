package com.transsion.room.api;

import com.therouter.inject.Singleton;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.orplayer.f;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0013H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/transsion/room/api/IAudioApi;", "", "Lcom/transsion/baselib/db/audio/AudioBean;", "audio", "", "needRequest", "", "d", "(Lcom/transsion/baselib/db/audio/AudioBean;Z)V", "start", "()V", "pause", "stop", "prepare", "Lcom/transsion/player/orplayer/f;", "listener", "addPlayerListener", "(Lcom/transsion/player/orplayer/f;)V", "removePlayerListener", "", "e", "()J", "f", "()Z", "position", "seekTo", "(J)V", "c", "b", "(Lcom/transsion/baselib/db/audio/AudioBean;)Z", "", "audioUrl", "a", "(Ljava/lang/String;)Z", "AudioApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Singleton
/* compiled from: source */
public interface IAudioApi {

    /* compiled from: source */
    public static final class a {
        public static /* synthetic */ void a(IAudioApi iAudioApi, AudioBean audioBean, boolean z10, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 2) != 0) {
                    z10 = true;
                }
                iAudioApi.d(audioBean, z10);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
    }

    boolean a(String str);

    void addPlayerListener(f fVar);

    boolean b(AudioBean audioBean);

    boolean c();

    void d(AudioBean audioBean, boolean z10);

    long e();

    boolean f();

    void pause();

    void prepare();

    void removePlayerListener(f fVar);

    void seekTo(long j11);

    void start();

    void stop();
}
