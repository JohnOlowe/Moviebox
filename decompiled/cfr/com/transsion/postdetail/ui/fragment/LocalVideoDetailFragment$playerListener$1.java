/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.os.Handler;
import androidx.lifecycle.v;
import ao.e;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$playerListener$1$onPrepare$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$playerListener$1$onPrepare$2;
import com.transsion.postdetail.ui.fragment.s0;
import com.transsion.postdetail.ui.fragment.t0;
import com.transsion.postdetail.util.t;
import com.transsion.subtitle.VideoSubtitleControl;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import mo.c;
import mo.d;
import nh.m;

public final class LocalVideoDetailFragment$playerListener$1
implements f {
    final /* synthetic */ LocalVideoDetailFragment a;

    LocalVideoDetailFragment$playerListener$1(LocalVideoDetailFragment localVideoDetailFragment) {
        this.a = localVideoDetailFragment;
    }

    public static /* synthetic */ Unit a(LocalVideoDetailFragment localVideoDetailFragment) {
        return LocalVideoDetailFragment$playerListener$1.c(localVideoDetailFragment);
    }

    public static /* synthetic */ Unit b(LocalVideoDetailFragment localVideoDetailFragment) {
        return LocalVideoDetailFragment$playerListener$1.d(localVideoDetailFragment);
    }

    private static final Unit c(LocalVideoDetailFragment object) {
        if ((object = LocalVideoDetailFragment.Y0((LocalVideoDetailFragment)object)) != null) {
            object.play();
        }
        return Unit.a;
    }

    private static final Unit d(LocalVideoDetailFragment object) {
        a a9 = LocalVideoDetailFragment.U0((LocalVideoDetailFragment)object);
        LayerFlag layerFlag = LayerFlag.PLAYER_FOREGROUND;
        int n8 = 1;
        Object[] objectArray = new Object[n8];
        Boolean bl = Boolean.FALSE;
        objectArray[0] = bl;
        a9.h(layerFlag, objectArray);
        object = LocalVideoDetailFragment.Y0((LocalVideoDetailFragment)object);
        if (object != null) {
            object.play();
        }
        return Unit.a;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e object) {
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            boolean bl = true;
            ((c0)object).z(bl);
        }
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e object) {
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).i();
        }
        a$a a$a = lg.a.a;
        String string2 = LocalVideoDetailFragment.e1(this.a);
        a$a.f(a$a, string2, "onCompletion", false, 4, null);
        LocalVideoDetailFragment.q1(this.a);
        LocalVideoDetailFragment.V0(this.a).o2();
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        Object object = lg.a.a;
        String string2 = LocalVideoDetailFragment.e1(this.a);
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onIsPlayingChanged\uff1a");
        charSequence.append(bl);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object, string2, (String)charSequence, false, n8, null);
        object = LocalVideoDetailFragment.c1(this.a);
        if (object != null) {
            ((VideoSubtitleControl)object).d0(bl);
        }
    }

    public void onLoadingBegin(e object) {
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).j();
        }
        Object object2 = lg.a.a;
        Object[] objectArray = LocalVideoDetailFragment.e1(this.a);
        int n8 = 4;
        a$a.f(object2, (String)objectArray, "onLoadingBegin", false, n8, null);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.LOADING_BEGIN;
        int n9 = 1;
        objectArray = new Object[n9];
        Boolean bl = Boolean.FALSE;
        objectArray[0] = bl;
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
        object = this.a;
        boolean bl2 = LocalVideoDetailFragment.l1((LocalVideoDetailFragment)object);
        if (bl2) {
            object = this.a;
            LocalVideoDetailFragment.M0((LocalVideoDetailFragment)object);
        }
    }

    public void onLoadingEnd(e object) {
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).k();
        }
        Object object2 = lg.a.a;
        Object[] objectArray = LocalVideoDetailFragment.e1(this.a);
        a$a.f(object2, (String)objectArray, "onLoadingEnd", false, 4, null);
        LocalVideoDetailFragment.T0(this.a).removeCallbacksAndMessages(null);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.LOADING_END;
        objectArray = new Object[1];
        Boolean bl = Boolean.FALSE;
        objectArray[0] = bl;
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        Object object = lg.a.a;
        Object object2 = LocalVideoDetailFragment.e1(this.a);
        a$a.f((a$a)object, object2, "onLoopingStart", false, 4, null);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.LOOPING_START;
        Object[] objectArray = new Object[]{};
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError playError, e e9) {
        int n8;
        int n9;
        LocalVideoDetailFragment$playerListener$1 localVideoDetailFragment$playerListener$1 = this;
        Object object = playError;
        int n10 = 1;
        Intrinsics.h(playError, "errorInfo");
        LocalVideoDetailFragment.t1(this.a);
        LocalVideoDetailFragment.C1(this.a, playError);
        Object object2 = LocalVideoDetailFragment.W0(this.a);
        if (object2 != null) {
            ((c0)object2).m(playError);
        }
        Object object3 = lg.a.a;
        object2 = playError.getErrorCode();
        String string2 = playError.getErrorMessage();
        Object object4 = localVideoDetailFragment$playerListener$1.a;
        long l8 = LocalVideoDetailFragment.Z0(object4);
        int n11 = 0;
        String string3 = e9 != null ? e9.k() : null;
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "onPlayError()  errorCode:";
        stringBuilder.append(string4);
        stringBuilder.append(object2);
        stringBuilder.append(" errorMessage:");
        stringBuilder.append(string2);
        stringBuilder.append("  playProgress = ");
        stringBuilder.append(l8);
        stringBuilder.append(" url:");
        stringBuilder.append(string3);
        stringBuilder.append(" --> \u957f\u64ad\u653e\u5931\u8d25\u4e86");
        object2 = stringBuilder.toString();
        string2 = "long_video_play";
        object3.i(string2, (String)object2, n10 != 0);
        object2 = LocalVideoDetailFragment.U0(localVideoDetailFragment$playerListener$1.a);
        object4 = LayerFlag.PLAY_ERROR;
        Object[] objectArray = new Object[n10];
        objectArray[0] = object;
        ((a)object2).g((LayerFlag)((Object)object4), objectArray);
        object2 = localVideoDetailFragment$playerListener$1.a;
        object = playError.getErrorCode();
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 537067524)) {
            n9 = n10;
        } else {
            n9 = 0;
            object = null;
        }
        LocalVideoDetailFragment.I1((LocalVideoDetailFragment)object2, n9 != 0);
        object = localVideoDetailFragment$playerListener$1.a;
        l8 = LocalVideoDetailFragment.Z0((LocalVideoDetailFragment)object);
        long l9 = 0L;
        n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (n9 > 0) {
            LocalVideoDetailFragment localVideoDetailFragment = localVideoDetailFragment$playerListener$1.a;
            DownloadBean downloadBean = LocalVideoDetailFragment.Q0(localVideoDetailFragment);
            object = localVideoDetailFragment$playerListener$1.a;
            long l10 = LocalVideoDetailFragment.Z0((LocalVideoDetailFragment)object);
            int n12 = 4;
            LocalVideoDetailFragment.w3(localVideoDetailFragment, downloadBean, l10, false, n12, null);
        }
        if ((n9 = (int)(((m)(object = m.a)).e() ? 1 : 0)) == 0) {
            long l11;
            long l12;
            string2 = LocalVideoDetailFragment.e1(localVideoDetailFragment$playerListener$1.a);
            n11 = 4;
            string3 = null;
            object4 = "onPlayError\uff0c not net----";
            objectArray = null;
            a$a.f((a$a)object3, string2, (String)object4, false, n11, null);
            object = LocalVideoDetailFragment.Q0(localVideoDetailFragment$playerListener$1.a);
            if (object != null) {
                l9 = ((DownloadBean)object).getProgress();
            }
            if ((n9 = (int)((l12 = l9 - (l11 = 0x100000L)) == 0L ? 0 : (l12 < 0L ? -1 : 1))) > 0) {
                object = LocalVideoDetailFragment.U0(localVideoDetailFragment$playerListener$1.a);
                object2 = LayerFlag.LOADING_END;
                object3 = new Object[]{};
                ((a)object).g((LayerFlag)((Object)object2), object3);
                object = LocalVideoDetailFragment.U0(localVideoDetailFragment$playerListener$1.a);
                object2 = LayerFlag.NETWORK_CHANGE;
                Object[] objectArray2 = new Object[n10];
                objectArray2[0] = object3 = Boolean.FALSE;
                ((a)object).h((LayerFlag)((Object)object2), objectArray2);
            }
        } else {
            object = localVideoDetailFragment$playerListener$1.a;
            n9 = LocalVideoDetailFragment.n1((LocalVideoDetailFragment)object) ? 1 : 0;
            if (n9 == 0) {
                object3.x(string2, "video error\uff0creload~~ from onPlayError", n10 != 0);
                object = localVideoDetailFragment$playerListener$1.a;
                LocalVideoDetailFragment.s3((LocalVideoDetailFragment)object, false, n10, null);
            }
        }
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        Object object = lg.a.a;
        Object object2 = LocalVideoDetailFragment.e1(this.a);
        a$a.f((a$a)object, object2, "onPlayerReset", false, 4, null);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.PLAYER_RESET;
        Object[] objectArray = new Object[]{};
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
        LocalVideoDetailFragment.V0(this.a).q2();
    }

    public void onPrepare(e object) {
        LocalVideoDetailFragment.t1(this.a);
        LocalVideoDetailFragment.I1(this.a, false);
        LocalVideoDetailFragment.K1(this.a, true);
        Object object2 = lg.a.a;
        Object object3 = LocalVideoDetailFragment.e1(this.a);
        object = LocalVideoDetailFragment.Q0(this.a);
        if (object != null) {
            int n8 = ((DownloadBean)object).getEpse();
            object = n8;
        } else {
            boolean bl = false;
            object = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPrepare, epse = ");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n9 = 4;
        SuspendLambda suspendLambda = null;
        a$a.f((a$a)object2, (String)object3, (String)charSequence, false, n9, null);
        object = LocalVideoDetailFragment.Q0(this.a);
        if (object == null) {
            object2 = v.a(this.a);
            object3 = y0.b();
            object = this.a;
            suspendLambda = new LocalVideoDetailFragment$playerListener$1$onPrepare$1((LocalVideoDetailFragment)object, null);
            n9 = 2;
            charSequence = null;
            i.d((n0)object2, (CoroutineContext)object3, null, suspendLambda, n9, null);
        } else {
            object2 = v.a(this.a);
            object3 = y0.c();
            object = this.a;
            suspendLambda = new LocalVideoDetailFragment$playerListener$1$onPrepare$2((LocalVideoDetailFragment)object, null);
            n9 = 2;
            charSequence = null;
            i.d((n0)object2, (CoroutineContext)object3, null, suspendLambda, n9, null);
        }
    }

    public void onProgress(long l8, e object) {
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).n(l8);
        }
        LocalVideoDetailFragment.H1(this.a, l8);
        object = LocalVideoDetailFragment.U0(this.a);
        Object object2 = LayerFlag.PROGRESS;
        Object object3 = l8;
        Object[] objectArray = new Object[]{object3};
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
        object = LocalVideoDetailFragment.V0(this.a);
        object2 = this.a;
        object3 = new s0((LocalVideoDetailFragment)object2);
        ((BaseVideoAdHelper)object).N(l8, (Function0)object3);
    }

    public void onRenderFirstFrame() {
        Object object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).o();
        }
        Object object2 = lg.a.a;
        Object object3 = LocalVideoDetailFragment.e1(this.a);
        int n8 = 4;
        String string2 = "onRenderFirstFrame";
        a$a.f(object2, (String)object3, string2, false, n8, null);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.RENDER_FIRST_FRAME;
        object3 = new Object[]{};
        ((a)object).g((LayerFlag)((Object)object2), object3);
        object = LocalVideoDetailFragment.Y0(this.a);
        if (object != null) {
            object.pause();
        }
        object = LocalVideoDetailFragment.V0(this.a);
        object2 = this.a;
        object3 = new t0((LocalVideoDetailFragment)object2);
        ((BaseVideoAdHelper)object).S1((Function0)object3);
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
        c0 c02 = LocalVideoDetailFragment.W0(this.a);
        if (c02 != null) {
            c02.u(n8);
        }
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
        c0 c02 = LocalVideoDetailFragment.W0(this.a);
        if (c02 != null) {
            c02.v(n8);
        }
    }

    public void onVideoPause(e object) {
        object = this.a;
        boolean bl = true;
        ((LocalVideoDetailFragment)object).D3(bl);
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).w();
        }
        Object[] objectArray = lg.a.a;
        Object object2 = LocalVideoDetailFragment.e1(this.a);
        int n8 = 4;
        String string2 = "onVideoPause";
        a$a.f((a$a)objectArray, (String)object2, string2, false, n8, null);
        object = this.a.getActivity();
        bl = false;
        objectArray = null;
        if (object != null) {
            object2 = t.a;
            ((t)object2).b((Activity)object, false);
        }
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.VIDEO_PAUSE;
        objectArray = new Object[]{};
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        LocalVideoDetailFragment.U1(this.a, n8);
        LocalVideoDetailFragment.T1(this.a, n9);
        Object object = lg.a.a;
        Object[] objectArray = LocalVideoDetailFragment.e1(this.a);
        int n10 = 4;
        Object object2 = object;
        a$a.f((a$a)object, (String)objectArray, "onVideoSizeChanged", false, n10, null);
        objectArray = LocalVideoDetailFragment.e1(this.a);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onVideoSizeChanged width:");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append(",height:");
        ((StringBuilder)object2).append(n9);
        String string2 = ((StringBuilder)object2).toString();
        object2 = object;
        a$a.f((a$a)object, (String)objectArray, string2, false, n10, null);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.VIDEO_SIZE_CHANGED;
        Integer n11 = n8;
        Integer n12 = n9;
        objectArray = new Object[]{n11, n12};
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
    }

    public void onVideoStart(e object) {
        LocalVideoDetailFragment.t1(this.a);
        object = this.a;
        Object[] objectArray = null;
        ((LocalVideoDetailFragment)object).D3(false);
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).x();
        }
        Object object2 = lg.a.a;
        Object[] objectArray2 = LocalVideoDetailFragment.e1(this.a);
        int n8 = 4;
        String string2 = "onVideoStart";
        a$a.f((a$a)object2, (String)objectArray2, string2, false, n8, null);
        object = LocalVideoDetailFragment.a1(this.a);
        object2 = LocalVideoDetailFragment.X0(this.a);
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.VIDEO_START;
        objectArray2 = new Object[]{};
        ((a)object).g((LayerFlag)((Object)object2), objectArray2);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.LOADING_END;
        objectArray = new Object[]{};
        ((a)object).g((LayerFlag)((Object)object2), objectArray);
        object = LocalVideoDetailFragment.O0(this.a);
        if (object != null) {
            object.pause();
        }
        LocalVideoDetailFragment.V1(this.a);
        LocalVideoDetailFragment.V0(this.a).s2();
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

