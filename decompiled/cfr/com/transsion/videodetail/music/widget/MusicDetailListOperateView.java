/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentManager;
import ao.e;
import com.tn.lib.widget.R$color;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.videodetail.R$drawable;
import com.transsion.videodetail.music.bean.MusicLoopEnum;
import com.transsion.videodetail.music.bean.MusicStateEnum;
import com.transsion.videodetail.music.ui.MusicDetailLikedFragment;
import com.transsion.videodetail.music.widget.MusicDetailListOperateView$a;
import jx.k;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kx.a;
import mo.c;
import mo.d;
import mx.b;

public final class MusicDetailListOperateView
extends FrameLayout
implements f {
    private MusicDetailLikedFragment a;
    private Function2 b;
    private k c;
    private FrameLayout d;
    private MusicStateEnum e;

    public MusicDetailListOperateView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public MusicDetailListOperateView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = MusicStateEnum.CLOSE;
        this.e = object2;
        this.c = object = k.c(LayoutInflater.from((Context)object), this, false);
        object = object != null ? ((k)object).b() : null;
        this.addView((View)object);
        this.setState((MusicStateEnum)((Object)object2));
        this.i();
        this.d();
    }

    public /* synthetic */ MusicDetailListOperateView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(MusicDetailListOperateView musicDetailListOperateView, View view) {
        MusicDetailListOperateView.e(musicDetailListOperateView, view);
    }

    public static /* synthetic */ Unit b(MusicDetailListOperateView musicDetailListOperateView, int n8, int n9) {
        return MusicDetailListOperateView.h(musicDetailListOperateView, n8, n9);
    }

    public static /* synthetic */ void c(MusicDetailListOperateView musicDetailListOperateView, View view) {
        MusicDetailListOperateView.f(musicDetailListOperateView, view);
    }

    private final void d() {
        View.OnClickListener onClickListener;
        Object object = this.c;
        if (object != null && (object = ((k)object).b) != null) {
            onClickListener = new mx.a(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.c) != null && (object = ((k)object).d) != null) {
            onClickListener = new b(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void e(MusicDetailListOperateView musicDetailListOperateView, View object) {
        int n8;
        object = musicDetailListOperateView.e;
        if (object == null) {
            n8 = -1;
        } else {
            int[] nArray = MusicDetailListOperateView$a.a;
            n8 = ((Enum)object).ordinal();
            n8 = nArray[n8];
        }
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 == n9) {
                object = MusicStateEnum.CLOSE;
                musicDetailListOperateView.e = object;
                musicDetailListOperateView.j();
            }
        } else {
            musicDetailListOperateView.k();
            object = MusicStateEnum.OPEN;
            musicDetailListOperateView.e = object;
        }
    }

    private static final void f(MusicDetailListOperateView musicDetailListOperateView, View view) {
        kx.c.a.c();
        musicDetailListOperateView.l();
    }

    private final void g(FragmentManager fragmentManager, int n8, String string2) {
        MusicDetailLikedFragment musicDetailLikedFragment = new MusicDetailLikedFragment();
        musicDetailLikedFragment.P0(this);
        Function2 function2 = this.b;
        musicDetailLikedFragment.N0(function2);
        function2 = new mx.c(this);
        musicDetailLikedFragment.O0(string2, function2);
        this.a = musicDetailLikedFragment;
        fragmentManager.p().b(n8, musicDetailLikedFragment).i();
    }

    private final String getClassTag() {
        String string2 = MusicDetailListOperateView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private static final Unit h(MusicDetailListOperateView musicDetailListOperateView, int n8, int n9) {
        String string2;
        if (n9 == 0) {
            string2 = "Now playing";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "Now playing ";
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            stringBuilder.append("/");
            stringBuilder.append(n9);
            string2 = stringBuilder.toString();
        }
        Object object = musicDetailListOperateView.c;
        if (object != null && (object = ((k)object).f) != null) {
            ((TextView)object).setText(string2);
        }
        musicDetailListOperateView.m(true);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final void i() {
        var1_1 = this.c;
        if (var1_1 != null && (var1_1 = var1_1.c) != null) {
            ** try [egrp 0[TRYBLOCK] [0 : 18->21)] { 
lbl4:
            // 1 sources

            var2_4 = R$drawable.video_detail_ic_playing;
            var1_1.setImageResource(var2_4);
            var1_1 = Unit.a;
            try {
                Result.constructor-impl(var1_1);
            }
lbl14:
            // 4 sources

            catch (Throwable var1_2) {
                var1_3 = ResultKt.a(var1_2);
                Result.constructor-impl(var1_3);
            }
        }
        this.m(true);
        this.l();
    }

    private final void j() {
        int n8;
        Object object = this.c;
        if (object != null && (object = ((k)object).b) != null) {
            n8 = R$drawable.music_iv_right;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        object = this.c;
        n8 = 8;
        if (object != null && (object = ((k)object).e) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = this.c) != null && (object = ((k)object).d) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = this.c) != null && (object = ((k)object).c) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = this.d) != null) {
            ((View)object).setVisibility(n8);
        }
    }

    private final void k() {
        int n8;
        Object object = this.c;
        if (object != null && (object = ((k)object).b) != null) {
            n8 = R$drawable.music_iv_close;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        if ((object = this.c) != null && (object = ((k)object).c) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
        object = this.d;
        n8 = 0;
        if (object != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = this.c) != null && (object = ((k)object).d) != null) {
            ((View)object).setVisibility(0);
        }
    }

    private final void l() {
        MusicLoopEnum musicLoopEnum;
        Object object;
        Object object2 = this.c;
        if (object2 != null && (object2 = ((k)object2).d) != null) {
            object = kx.c.a;
            musicLoopEnum = ((kx.c)object).b();
            object = ((kx.c)object).a(musicLoopEnum);
            ((AppCompatImageView)object2).setImageDrawable((Drawable)object);
        }
        object2 = kx.a.a;
        object = this.getClassTag();
        musicLoopEnum = kx.c.a.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> showLoopIcon() --> \u5f53\u524d\u64ad\u653e\u6a21\u5f0f\u662f = ");
        stringBuilder.append((Object)musicLoopEnum);
        object = stringBuilder.toString();
        ((a)object2).a((String)object);
    }

    private final void m(boolean bl) {
        Object object = this.c;
        if (object != null && (object = ((k)object).c) != null) {
            PorterDuffColorFilter porterDuffColorFilter;
            if (bl) {
                Context context = ((View)object).getContext();
                int n8 = R$color.brand;
                int n9 = androidx.core.content.b.getColor(context, n8);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                porterDuffColorFilter = new PorterDuffColorFilter(n9, mode);
            } else {
                Context context = ((View)object).getContext();
                int n10 = R$color.line_02;
                int n11 = androidx.core.content.b.getColor(context, n10);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                porterDuffColorFilter = new PorterDuffColorFilter(n11, mode);
            }
            ((ImageView)object).setColorFilter(porterDuffColorFilter);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final MusicDetailLikedFragment getMusicDetailLikedFragment() {
        return this.a;
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e e9) {
        f$a.e(this, e9);
        this.m(false);
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError playError, e e9) {
        f$a.q(this, playError, e9);
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, e e9) {
        f$a.s(this, tnPlayerType, e9);
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(e e9) {
        f$a.F(this, e9);
        this.m(false);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(e e9) {
        f$a.I(this, e9);
        this.m(true);
    }

    public final void setContainer(String string2, FrameLayout frameLayout, FragmentManager fragmentManager, int n8, Function2 function2) {
        Intrinsics.h(fragmentManager, "childFragmentManager");
        Intrinsics.h(function2, "onItemCLick");
        this.d = frameLayout;
        this.b = function2;
        this.g(fragmentManager, n8, string2);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void setState(MusicStateEnum object) {
        Intrinsics.h(object, "state");
        this.e = object;
        int[] nArray = MusicDetailListOperateView$a.a;
        int n8 = ((Enum)object).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 == n9) {
            this.j();
            return;
        }
        n9 = 2;
        if (n8 == n9) {
            this.k();
            return;
        }
        n9 = 3;
        if (n8 == n9) {
            n8 = 8;
            this.setVisibility(n8);
            return;
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        throw noWhenBranchMatchedException;
    }
}

