package com.transsion.videodetail.music.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import ao.e;
import com.tn.lib.widget.R$color;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.videodetail.R$drawable;
import com.transsion.videodetail.music.bean.MusicLoopEnum;
import com.transsion.videodetail.music.bean.MusicStateEnum;
import com.transsion.videodetail.music.ui.MusicDetailLikedFragment;
import jx.k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kx.c;
import mo.d;
import mx.b;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ)\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u0019\u0010#\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b#\u0010!Jm\u0010*\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192:\u0010)\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\u001b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\f0%¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104RL\u00108\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\u001b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\f\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/transsion/videodetail/music/widget/MusicDetailListOperateView;", "Landroid/widget/FrameLayout;", "Lcom/transsion/player/orplayer/f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getClassTag", "()Ljava/lang/String;", "", "i", "()V", "d", "", "isPlaying", "m", "(Z)V", "l", "j", "k", "Landroidx/fragment/app/FragmentManager;", "childFragmentManager", "", "flMusicContainer", "subjectId", "g", "(Landroidx/fragment/app/FragmentManager;ILjava/lang/String;)V", "Lao/e;", "mediaSource", "onVideoPause", "(Lao/e;)V", "onVideoStart", "onCompletion", "musicContainer", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "path", "onItemCLick", "setContainer", "(Ljava/lang/String;Landroid/widget/FrameLayout;Landroidx/fragment/app/FragmentManager;ILkotlin/jvm/functions/Function2;)V", "Lcom/transsion/videodetail/music/bean/MusicStateEnum;", "state", "setState", "(Lcom/transsion/videodetail/music/bean/MusicStateEnum;)V", "Lcom/transsion/videodetail/music/ui/MusicDetailLikedFragment;", "getMusicDetailLikedFragment", "()Lcom/transsion/videodetail/music/ui/MusicDetailLikedFragment;", "a", "Lcom/transsion/videodetail/music/ui/MusicDetailLikedFragment;", "mMusicDetailLikedFragment", "b", "Lkotlin/jvm/functions/Function2;", "mOnItemCLick", "Ljx/k;", "c", "Ljx/k;", "bind", "Landroid/widget/FrameLayout;", "mMusicContainer", "e", "Lcom/transsion/videodetail/music/bean/MusicStateEnum;", "currentMicState", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicDetailListOperateView extends FrameLayout implements f {

    /* renamed from: a  reason: collision with root package name */
    private MusicDetailLikedFragment f69948a;

    /* renamed from: b  reason: collision with root package name */
    private Function2 f69949b;

    /* renamed from: c  reason: collision with root package name */
    private k f69950c;

    /* renamed from: d  reason: collision with root package name */
    private FrameLayout f69951d;

    /* renamed from: e  reason: collision with root package name */
    private MusicStateEnum f69952e;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f69953a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.videodetail.music.bean.MusicStateEnum[] r0 = com.transsion.videodetail.music.bean.MusicStateEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.videodetail.music.bean.MusicStateEnum r1 = com.transsion.videodetail.music.bean.MusicStateEnum.CLOSE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.videodetail.music.bean.MusicStateEnum r1 = com.transsion.videodetail.music.bean.MusicStateEnum.OPEN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.videodetail.music.bean.MusicStateEnum r1 = com.transsion.videodetail.music.bean.MusicStateEnum.NORMAL     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f69953a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.widget.MusicDetailListOperateView.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MusicDetailListOperateView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void d() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        k kVar = this.f69950c;
        if (!(kVar == null || (appCompatImageView2 = kVar.f74366b) == null)) {
            appCompatImageView2.setOnClickListener(new mx.a(this));
        }
        k kVar2 = this.f69950c;
        if (kVar2 != null && (appCompatImageView = kVar2.f74368d) != null) {
            appCompatImageView.setOnClickListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void e(MusicDetailListOperateView musicDetailListOperateView, View view) {
        int i11;
        MusicStateEnum musicStateEnum = musicDetailListOperateView.f69952e;
        if (musicStateEnum == null) {
            i11 = -1;
        } else {
            i11 = a.f69953a[musicStateEnum.ordinal()];
        }
        if (i11 == 1) {
            musicDetailListOperateView.k();
            musicDetailListOperateView.f69952e = MusicStateEnum.OPEN;
        } else if (i11 == 2) {
            musicDetailListOperateView.f69952e = MusicStateEnum.CLOSE;
            musicDetailListOperateView.j();
        }
    }

    /* access modifiers changed from: private */
    public static final void f(MusicDetailListOperateView musicDetailListOperateView, View view) {
        c.f75622a.c();
        musicDetailListOperateView.l();
    }

    private final void g(FragmentManager fragmentManager, int i11, String str) {
        MusicDetailLikedFragment musicDetailLikedFragment = new MusicDetailLikedFragment();
        musicDetailLikedFragment.P0(this);
        musicDetailLikedFragment.N0(this.f69949b);
        musicDetailLikedFragment.O0(str, new mx.c(this));
        this.f69948a = musicDetailLikedFragment;
        fragmentManager.p().b(i11, musicDetailLikedFragment).i();
    }

    private final String getClassTag() {
        String simpleName = MusicDetailListOperateView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public static final Unit h(MusicDetailListOperateView musicDetailListOperateView, int i11, int i12) {
        String str;
        AppCompatTextView appCompatTextView;
        if (i12 == 0) {
            str = "Now playing";
        } else {
            str = "Now playing " + i11 + "/" + i12;
        }
        k kVar = musicDetailListOperateView.f69950c;
        if (!(kVar == null || (appCompatTextView = kVar.f74370f) == null)) {
            appCompatTextView.setText(str);
        }
        musicDetailListOperateView.m(true);
        return Unit.f74408a;
    }

    private final void i() {
        AppCompatImageView appCompatImageView;
        k kVar = this.f69950c;
        if (!(kVar == null || (appCompatImageView = kVar.f74367c) == null)) {
            try {
                Result.Companion companion = Result.Companion;
                appCompatImageView.setImageResource(R$drawable.video_detail_ic_playing);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
        m(true);
        l();
    }

    private final void j() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        AppCompatImageView appCompatImageView4;
        k kVar = this.f69950c;
        if (!(kVar == null || (appCompatImageView4 = kVar.f74366b) == null)) {
            appCompatImageView4.setImageResource(R$drawable.music_iv_right);
        }
        k kVar2 = this.f69950c;
        if (!(kVar2 == null || (appCompatImageView3 = kVar2.f74369e) == null)) {
            appCompatImageView3.setVisibility(8);
        }
        k kVar3 = this.f69950c;
        if (!(kVar3 == null || (appCompatImageView2 = kVar3.f74368d) == null)) {
            appCompatImageView2.setVisibility(8);
        }
        k kVar4 = this.f69950c;
        if (!(kVar4 == null || (appCompatImageView = kVar4.f74367c) == null)) {
            appCompatImageView.setVisibility(0);
        }
        FrameLayout frameLayout = this.f69951d;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    private final void k() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        k kVar = this.f69950c;
        if (!(kVar == null || (appCompatImageView3 = kVar.f74366b) == null)) {
            appCompatImageView3.setImageResource(R$drawable.music_iv_close);
        }
        k kVar2 = this.f69950c;
        if (!(kVar2 == null || (appCompatImageView2 = kVar2.f74367c) == null)) {
            appCompatImageView2.setVisibility(8);
        }
        FrameLayout frameLayout = this.f69951d;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        k kVar3 = this.f69950c;
        if (kVar3 != null && (appCompatImageView = kVar3.f74368d) != null) {
            appCompatImageView.setVisibility(0);
        }
    }

    private final void l() {
        AppCompatImageView appCompatImageView;
        k kVar = this.f69950c;
        if (!(kVar == null || (appCompatImageView = kVar.f74368d) == null)) {
            c cVar = c.f75622a;
            appCompatImageView.setImageDrawable(cVar.a(cVar.b()));
        }
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        MusicLoopEnum b11 = c.f75622a.b();
        aVar.a(classTag + " --> showLoopIcon() --> 当前播放模式是 = " + b11);
    }

    private final void m(boolean z10) {
        AppCompatImageView appCompatImageView;
        PorterDuffColorFilter porterDuffColorFilter;
        k kVar = this.f69950c;
        if (kVar != null && (appCompatImageView = kVar.f74367c) != null) {
            if (z10) {
                porterDuffColorFilter = new PorterDuffColorFilter(androidx.core.content.b.getColor(appCompatImageView.getContext(), R$color.brand), PorterDuff.Mode.SRC_ATOP);
            } else {
                porterDuffColorFilter = new PorterDuffColorFilter(androidx.core.content.b.getColor(appCompatImageView.getContext(), R$color.line_02), PorterDuff.Mode.SRC_ATOP);
            }
            appCompatImageView.setColorFilter(porterDuffColorFilter);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final MusicDetailLikedFragment getMusicDetailLikedFragment() {
        return this.f69948a;
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        f.a.e(this, eVar);
        m(false);
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, e eVar) {
        f.a.q(this, playError, eVar);
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, e eVar) {
        f.a.s(this, tnPlayerType, eVar);
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        f.a.w(this, eVar);
    }

    public void onProgress(long j11, e eVar) {
        f.a.y(this, j11, eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(e eVar) {
        f.a.F(this, eVar);
        m(false);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(e eVar) {
        f.a.I(this, eVar);
        m(true);
    }

    public final void setContainer(String str, FrameLayout frameLayout, FragmentManager fragmentManager, int i11, Function2<? super String, ? super String, Unit> function2) {
        Intrinsics.h(fragmentManager, "childFragmentManager");
        Intrinsics.h(function2, "onItemCLick");
        this.f69951d = frameLayout;
        this.f69949b = function2;
        g(fragmentManager, i11, str);
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public final void setState(MusicStateEnum musicStateEnum) {
        Intrinsics.h(musicStateEnum, "state");
        this.f69952e = musicStateEnum;
        int i11 = a.f69953a[musicStateEnum.ordinal()];
        if (i11 == 1) {
            j();
        } else if (i11 == 2) {
            k();
        } else if (i11 == 3) {
            setVisibility(8);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MusicDetailListOperateView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MusicDetailListOperateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        MusicStateEnum musicStateEnum = MusicStateEnum.CLOSE;
        this.f69952e = musicStateEnum;
        k c11 = k.c(LayoutInflater.from(context), this, false);
        this.f69950c = c11;
        addView(c11 != null ? c11.getRoot() : null);
        setState(musicStateEnum);
        i();
        d();
    }
}
