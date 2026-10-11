package com.transsion.player.orplayer;

import android.content.Context;
import android.view.SurfaceView;
import android.view.TextureView;
import ao.e;
import bo.d;
import com.cloud.config.utils.XLogUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.player.p008enum.ScaleMode;
import ko.e0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mo.c;

/* compiled from: source */
public interface g {

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Context f57326a;

        /* renamed from: b  reason: collision with root package name */
        private d f57327b;

        public a(Context context) {
            Intrinsics.h(context, "context");
            this.f57326a = context;
        }

        public final g a() {
            return new w(this.f57326a, this.f57327b);
        }

        public final a b(d dVar) {
            Intrinsics.h(dVar, XLogUtil.TAG);
            this.f57327b = dVar;
            return this;
        }
    }

    boolean addDataSource(e eVar);

    void addPlayerListener(f fVar);

    void changeTrackSelection(mo.d dVar, int i11);

    void clearScreen();

    void clearSurfaceOnly();

    e currentMediaSource();

    void enableHardwareDecoder(boolean z10);

    Pair getBitrate();

    long getCurrentPosition();

    c getCurrentTracks();

    mo.b getCurrentVideoFormat();

    Object getDownloadBitrate();

    long getDuration();

    int getVideoHeight();

    int getVideoWidth();

    Float getVolume();

    boolean isComplete();

    boolean isLoading();

    boolean isMute();

    boolean isPlaying();

    boolean isPrepared();

    void pause();

    void play();

    void prepare();

    void release();

    void release(String str);

    boolean removeDataSource(e eVar);

    void removePlayerListener(f fVar);

    boolean requestForce();

    void reset();

    void seekTo(long j11);

    void seekTo(String str, long j11);

    void setAutoPlay(boolean z10);

    void setDataSource(e eVar);

    void setLooping(boolean z10);

    void setMute(boolean z10);

    void setPlayerConfig(d dVar);

    void setPlayerListener(f fVar);

    void setScaleMode(ScaleMode scaleMode);

    void setSpeed(float f11);

    void setSurfaceView(SurfaceView surfaceView);

    void setTextureView(TextureView textureView);

    void setVipResolution(boolean z10, int i11);

    void setVolume(float f11);

    void stop();

    /* compiled from: source */
    public static final class b {
        public static boolean a(g gVar, e eVar) {
            Intrinsics.h(eVar, "mediaSource");
            return false;
        }

        public static void b(g gVar, f fVar) {
            Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }

        public static void c(g gVar, mo.d dVar, int i11) {
            Intrinsics.h(dVar, "mediaTrackGroup");
        }

        public static e f(g gVar) {
            return null;
        }

        public static long g(g gVar) {
            return 0;
        }

        public static c h(g gVar) {
            return null;
        }

        public static mo.b i(g gVar) {
            return null;
        }

        public static Object j(g gVar) {
            return null;
        }

        public static int k(g gVar) {
            return 0;
        }

        public static int l(g gVar) {
            return 0;
        }

        public static boolean m(g gVar) {
            return false;
        }

        public static boolean n(g gVar) {
            return false;
        }

        public static boolean p(g gVar, e eVar) {
            Intrinsics.h(eVar, "mediaSource");
            return false;
        }

        public static void q(g gVar, f fVar) {
            Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }

        public static boolean r(g gVar) {
            return false;
        }

        public static void s(g gVar, String str, long j11) {
            Intrinsics.h(str, "uuid");
        }

        public static void u(g gVar, e0 e0Var) {
            Intrinsics.h(e0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }

        public static void w(g gVar, d dVar) {
            Intrinsics.h(dVar, "vodConfig");
        }

        public static void x(g gVar, ScaleMode scaleMode) {
            Intrinsics.h(scaleMode, "scaleMode");
        }

        public static void d(g gVar) {
        }

        public static void e(g gVar) {
        }

        public static void t(g gVar) {
        }

        public static void o(g gVar, String str) {
        }

        public static void v(g gVar, boolean z10) {
        }
    }
}
