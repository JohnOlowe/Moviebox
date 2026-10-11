package com.transsion.player.orplayer;

import ao.e;
import com.transsion.player.orplayer.global.TnPlayerType;
import kotlin.jvm.internal.Intrinsics;
import mo.c;
import mo.d;

/* compiled from: source */
public interface f {
    void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar);

    void initPlayer();

    void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar);

    void onBufferedPosition(long j11, e eVar);

    void onCompletion(e eVar);

    void onFocusChange(boolean z10);

    void onIsPlayingChanged(boolean z10);

    void onLoadingBegin(e eVar);

    void onLoadingEnd(e eVar);

    void onLoadingProgress(int i11, float f11, e eVar);

    void onLoopingStart();

    void onMediaItemTransition(String str);

    void onPlayError(PlayError playError, e eVar);

    void onPlayerRelease(e eVar);

    void onPlayerReset();

    void onPrepare(e eVar);

    void onProgress(long j11, e eVar);

    void onRenderFirstFrame();

    void onSetDataSource();

    void onTracksAudioBitrateChange(int i11);

    void onTracksChange(c cVar);

    void onTracksVideoBitrateChange(int i11);

    void onVideoPause(e eVar);

    void onVideoSizeChanged(int i11, int i12);

    void onVideoStart(e eVar);

    void setOnSeekCompleteListener();

    /* compiled from: source */
    public static final class a {
        public static void D(f fVar, c cVar) {
            Intrinsics.h(cVar, "tracks");
        }

        public static /* synthetic */ void G(f fVar, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    eVar = null;
                }
                fVar.onVideoPause(eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoPause");
        }

        public static /* synthetic */ void J(f fVar, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    eVar = null;
                }
                fVar.onVideoStart(eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoStart");
        }

        public static void a(f fVar, boolean z10, int i11, int i12, d dVar) {
            Intrinsics.h(dVar, "dashVideoTracksGroup");
        }

        public static /* synthetic */ void f(f fVar, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    eVar = null;
                }
                fVar.onCompletion(eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCompletion");
        }

        public static /* synthetic */ void j(f fVar, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    eVar = null;
                }
                fVar.onLoadingBegin(eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadingBegin");
        }

        public static /* synthetic */ void l(f fVar, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    eVar = null;
                }
                fVar.onLoadingEnd(eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadingEnd");
        }

        public static /* synthetic */ void n(f fVar, int i11, float f11, e eVar, int i12, Object obj) {
            if (obj == null) {
                if ((i12 & 4) != 0) {
                    eVar = null;
                }
                fVar.onLoadingProgress(i11, f11, eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadingProgress");
        }

        public static void q(f fVar, PlayError playError, e eVar) {
            Intrinsics.h(playError, "errorInfo");
        }

        public static /* synthetic */ void r(f fVar, PlayError playError, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 2) != 0) {
                    eVar = null;
                }
                fVar.onPlayError(playError, eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayError");
        }

        public static void s(f fVar, TnPlayerType tnPlayerType, e eVar) {
            Intrinsics.h(tnPlayerType, "errorType");
        }

        public static /* synthetic */ void u(f fVar, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    eVar = null;
                }
                fVar.onPlayerRelease(eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayerRelease");
        }

        public static /* synthetic */ void x(f fVar, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    eVar = null;
                }
                fVar.onPrepare(eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPrepare");
        }

        public static /* synthetic */ void z(f fVar, long j11, e eVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 2) != 0) {
                    eVar = null;
                }
                fVar.onProgress(j11, eVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onProgress");
        }

        public static void A(f fVar) {
        }

        public static void B(f fVar) {
        }

        public static void K(f fVar) {
        }

        public static void b(f fVar) {
        }

        public static void o(f fVar) {
        }

        public static void v(f fVar) {
        }

        public static void C(f fVar, int i11) {
        }

        public static void E(f fVar, int i11) {
        }

        public static void F(f fVar, e eVar) {
        }

        public static void I(f fVar, e eVar) {
        }

        public static void c(f fVar, e eVar) {
        }

        public static void e(f fVar, e eVar) {
        }

        public static void g(f fVar, boolean z10) {
        }

        public static void h(f fVar, boolean z10) {
        }

        public static void i(f fVar, e eVar) {
        }

        public static void k(f fVar, e eVar) {
        }

        public static void p(f fVar, String str) {
        }

        public static void t(f fVar, e eVar) {
        }

        public static void w(f fVar, e eVar) {
        }

        public static void H(f fVar, int i11, int i12) {
        }

        public static void d(f fVar, long j11, e eVar) {
        }

        public static void y(f fVar, long j11, e eVar) {
        }

        public static void m(f fVar, int i11, float f11, e eVar) {
        }
    }
}
