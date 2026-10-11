package com.transsion.baseui.music;

import ak.k;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import androidx.lifecycle.u;
import bk.f;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.transsion.baseui.R$anim;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.util.d;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.h;
import com.transsion.player.mediasession.i;
import com.transsion.player.orplayer.g;
import ej.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\u0011R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/transsion/baseui/music/MusicFloatView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getClassTag", "()Ljava/lang/String;", "", "l", "()V", "k", "Lcom/transsion/player/mediasession/MediaItem;", "mediaItem", "t", "(Lcom/transsion/player/mediasession/MediaItem;)V", "w", "Landroid/view/View;", "view", "z", "(Landroid/view/View;)V", "y", "", "isExpand", "setExpand", "(Z)V", "refresh", "Lbk/f;", "a", "Lbk/f;", "binding", "b", "Ljava/lang/String;", "lastCoverUrl", "Ljava/lang/Runnable;", "c", "Ljava/lang/Runnable;", "refreshTimedTask", "Landroid/os/Handler;", "d", "Lkotlin/Lazy;", "getMHandler", "()Landroid/os/Handler;", "mHandler", "", "e", "J", "progress", "f", "I", "count", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicFloatView extends FrameLayout {
    public static final int $stable = 8;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final f f52659a;

    /* renamed from: b  reason: collision with root package name */
    private String f52660b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f52661c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f52662d;

    /* renamed from: e  reason: collision with root package name */
    private long f52663e;

    /* renamed from: f  reason: collision with root package name */
    private int f52664f;

    /* compiled from: source */
    public static final class a implements androidx.lifecycle.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MusicFloatView f52665a;

        a(MusicFloatView musicFloatView) {
            this.f52665a = musicFloatView;
        }

        public /* synthetic */ void onCreate(u uVar) {
            e.a(this, uVar);
        }

        public void onDestroy(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.b(this, uVar);
            uVar.getLifecycle().d(this);
            this.f52665a.getMHandler().removeCallbacksAndMessages((Object) null);
        }

        public void onPause(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.c(this, uVar);
            this.f52665a.getMHandler().removeCallbacks(this.f52665a.f52661c);
        }

        public void onResume(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.d(this, uVar);
            this.f52665a.refresh();
        }

        public /* synthetic */ void onStart(u uVar) {
            e.e(this, uVar);
        }

        public /* synthetic */ void onStop(u uVar) {
            e.f(this, uVar);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MusicFloatView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final String getClassTag() {
        String simpleName = MusicFloatView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final Handler getMHandler() {
        return (Handler) this.f52662d.getValue();
    }

    private final void k() {
        AppCompatActivity appCompatActivity;
        Lifecycle lifecycle;
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
            lifecycle.a(new a(this));
        }
    }

    private final void l() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        RoundedCornerLayout roundedCornerLayout;
        this.f52659a.f50342h.setOnClickListener(new f(this));
        f fVar = this.f52659a;
        if (!(fVar == null || (roundedCornerLayout = fVar.f50341g) == null)) {
            roundedCornerLayout.setOnClickListener(new g());
        }
        f fVar2 = this.f52659a;
        if (!(fVar2 == null || (appCompatImageView2 = fVar2.f50336b) == null)) {
            appCompatImageView2.setOnClickListener(new h(this));
        }
        f fVar3 = this.f52659a;
        if (fVar3 != null && (appCompatImageView = fVar3.f50339e) != null) {
            appCompatImageView.setOnClickListener(new i(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void m(MusicFloatView musicFloatView, View view) {
        musicFloatView.setExpand(true);
        musicFloatView.w();
    }

    /* access modifiers changed from: private */
    public static final void n(View view) {
        Intent clickIntent;
        MediaItem q11 = MusicFloatManager.f52649h.b().q();
        if (q11 != null && (clickIntent = q11.getClickIntent()) != null) {
            clickIntent.addFlags(ASTNode.DEOP);
            String stringExtra = clickIntent.getStringExtra("path");
            String stringExtra2 = clickIntent.getStringExtra("id");
            String stringExtra3 = clickIntent.getStringExtra("resource_id");
            String stringExtra4 = clickIntent.getStringExtra("collection_id");
            String stringExtra5 = clickIntent.getStringExtra("extra_local_path");
            boolean booleanExtra = clickIntent.getBooleanExtra("isMusicLikedFragment", false);
            Log.e("m_d_log", "initListener -->  path = " + stringExtra + " -- id = " + stringExtra2 + " -- isMusicLikedFragment = " + booleanExtra);
            k.p(TheRouter.c(stringExtra).K("id", stringExtra2).z("is_music_liked_fragment", booleanExtra).K("resource_id", stringExtra3).K("extra_local_path", stringExtra5).K("collection_id", stringExtra4).z("isMusicFloatViewClick", true));
        }
    }

    /* access modifiers changed from: private */
    public static final void o(MusicFloatView musicFloatView, View view) {
        MusicFloatManager.a aVar = MusicFloatManager.f52649h;
        g s11 = aVar.b().s();
        if (s11 != null) {
            s11.pause();
        }
        aVar.b().B((MediaItem) null);
        musicFloatView.setVisibility(8);
        musicFloatView.f52660b = "";
        musicFloatView.post(new l(musicFloatView));
        h.f57288a.p();
    }

    /* access modifiers changed from: private */
    public static final void p(MusicFloatView musicFloatView) {
        BaseMusicFloatActivity baseMusicFloatActivity;
        Context context = musicFloatView.getContext();
        if (context instanceof BaseMusicFloatActivity) {
            baseMusicFloatActivity = (BaseMusicFloatActivity) context;
        } else {
            baseMusicFloatActivity = null;
        }
        if (baseMusicFloatActivity != null) {
            baseMusicFloatActivity.onCloseMusicFloating();
        }
    }

    /* access modifiers changed from: private */
    public static final void q(MusicFloatView musicFloatView, View view) {
        d.b(0, new k(musicFloatView), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit r(MusicFloatView musicFloatView) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        musicFloatView.w();
        g s11 = MusicFloatManager.f52649h.b().s();
        if (s11 == null || !s11.isPlaying()) {
            f fVar = musicFloatView.f52659a;
            if (!(fVar == null || (appCompatImageView = fVar.f50339e) == null)) {
                appCompatImageView.setImageResource(R$drawable.music_float_play);
            }
            if (s11 != null && s11.isComplete()) {
                s11.seekTo(0);
            }
            if (s11 != null) {
                s11.play();
            }
        } else {
            f fVar2 = musicFloatView.f52659a;
            if (!(fVar2 == null || (appCompatImageView2 = fVar2.f50339e) == null)) {
                appCompatImageView2.setImageResource(R$drawable.music_float_pause);
            }
            s11.pause();
        }
        musicFloatView.postDelayed(new m(musicFloatView), 200);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void s(MusicFloatView musicFloatView) {
        musicFloatView.refresh();
    }

    private final void t(MediaItem mediaItem) {
        long j11;
        long j12;
        long j13;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        f fVar;
        AppCompatTextView appCompatTextView;
        Long position = mediaItem.getPosition();
        if (position != null) {
            j11 = position.longValue();
        } else {
            j11 = 0;
        }
        if (j11 != this.f52663e) {
            this.f52663e = j11;
            this.f52664f = 0;
        } else {
            this.f52664f++;
        }
        if (!(TextUtils.isEmpty(mediaItem.getTitle()) || (fVar = this.f52659a) == null || (appCompatTextView = fVar.f50344j) == null)) {
            appCompatTextView.setText(mediaItem.getTitle());
        }
        Long duration = mediaItem.getDuration();
        if (duration != null) {
            j12 = duration.longValue();
        } else {
            j12 = 0;
        }
        Long position2 = mediaItem.getPosition();
        if (position2 != null) {
            j13 = position2.longValue();
        } else {
            j13 = 0;
        }
        if (j12 > 0) {
            this.f52659a.f50340f.setProgress((int) ((((float) j13) * 10000.0f) / ((float) j12)));
        }
        if (!TextUtils.equals(this.f52660b, mediaItem.getCoverUrl())) {
            this.f52660b = mediaItem.getCoverUrl();
            AppCompatImageView appCompatImageView3 = this.f52659a.f50337c;
            f.a aVar = ej.f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            String coverUrl = mediaItem.getCoverUrl();
            if (coverUrl == null) {
                coverUrl = "";
            }
            f.b m12 = m11.g(coverUrl).m(a0.a(44.0f));
            Intrinsics.e(appCompatImageView3);
            m12.d(appCompatImageView3);
        }
        g s11 = MusicFloatManager.f52649h.b().s();
        if (s11 == null || !s11.isPlaying()) {
            bk.f fVar2 = this.f52659a;
            if (!(fVar2 == null || (appCompatImageView = fVar2.f50339e) == null)) {
                appCompatImageView.setImageResource(R$drawable.music_float_pause);
            }
        } else {
            bk.f fVar3 = this.f52659a;
            if (!(fVar3 == null || (appCompatImageView2 = fVar3.f50339e) == null)) {
                appCompatImageView2.setImageResource(R$drawable.music_float_play);
            }
        }
        getMHandler().removeCallbacks(this.f52661c);
        getMHandler().postDelayed(this.f52661c, 1000);
    }

    /* access modifiers changed from: private */
    public static final Handler u() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public static final void v(MusicFloatView musicFloatView) {
        musicFloatView.refresh();
    }

    private final void w() {
        getMHandler().removeCallbacksAndMessages((Object) null);
        getMHandler().postDelayed(new j(this), 10000);
    }

    /* access modifiers changed from: private */
    public static final void x(MusicFloatView musicFloatView) {
        musicFloatView.setExpand(false);
    }

    private final void y(View view) {
        Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R$anim.music_slide_left);
        loadAnimation.setAnimationListener(new b(view, this));
        view.startAnimation(loadAnimation);
    }

    private final void z(View view) {
        view.setVisibility(0);
        RoundedCornerLayout roundedCornerLayout = this.f52659a.f50342h;
        Intrinsics.g(roundedCornerLayout, "roundFold");
        jg.c.g(roundedCornerLayout);
        Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R$anim.music_slide_right);
        loadAnimation.setAnimationListener(new c());
        view.startAnimation(loadAnimation);
    }

    public final void refresh() {
        MediaItem q11 = MusicFloatManager.f52649h.b().q();
        if (q11 == null) {
            i iVar = i.f57297a;
            String classTag = getClassTag();
            iVar.a(classTag + " --> refresh() --> musicFloatBean == null --> 没有数据不展示UI");
            setVisibility(8);
        } else if (Intrinsics.c(q11.isMusic(), Boolean.FALSE)) {
            i iVar2 = i.f57297a;
            String classTag2 = getClassTag();
            iVar2.a(classTag2 + " --> refresh() --> musicFloatBean.isMusic == false --> 当前不是Music类型，不展示悬浮窗");
            setVisibility(8);
        } else {
            q11.setPageName("music_float");
            setVisibility(0);
            t(q11);
        }
    }

    public final void setExpand(boolean z10) {
        MusicFloatManager.f52649h.b().A(z10);
        if (z10) {
            RoundedCornerLayout roundedCornerLayout = this.f52659a.f50341g;
            Intrinsics.g(roundedCornerLayout, "roundExpand");
            z(roundedCornerLayout);
            return;
        }
        RoundedCornerLayout roundedCornerLayout2 = this.f52659a.f50341g;
        Intrinsics.g(roundedCornerLayout2, "roundExpand");
        y(roundedCornerLayout2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MusicFloatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MusicFloatView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f52660b = "";
        this.f52661c = new d(this);
        this.f52662d = LazyKt.b(new e());
        bk.f a11 = bk.f.a(LayoutInflater.from(getContext()).inflate(R$layout.music_float_layout, this, true));
        Intrinsics.g(a11, "bind(...)");
        this.f52659a = a11;
        setExpand(MusicFloatManager.f52649h.b().v());
        l();
        k();
        w();
    }

    /* compiled from: source */
    public static final class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f52666a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MusicFloatView f52667b;

        b(View view, MusicFloatView musicFloatView) {
            this.f52666a = view;
            this.f52667b = musicFloatView;
        }

        public void onAnimationEnd(Animation animation) {
            this.f52666a.setVisibility(8);
            RoundedCornerLayout roundedCornerLayout = this.f52667b.f52659a.f50342h;
            Intrinsics.g(roundedCornerLayout, "roundFold");
            jg.c.k(roundedCornerLayout);
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: source */
    public static final class c implements Animation.AnimationListener {
        c() {
        }

        public void onAnimationEnd(Animation animation) {
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }
}
