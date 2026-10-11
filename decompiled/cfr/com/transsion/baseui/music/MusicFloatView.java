/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$anim;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.music.MusicFloatManager$a;
import com.transsion.baseui.music.MusicFloatView$a;
import com.transsion.baseui.music.MusicFloatView$b;
import com.transsion.baseui.music.MusicFloatView$c;
import com.transsion.baseui.music.RoundedCornerLayout;
import com.transsion.baseui.music.d;
import com.transsion.baseui.music.e;
import com.transsion.baseui.music.f;
import com.transsion.baseui.music.g;
import com.transsion.baseui.music.h;
import com.transsion.baseui.music.i;
import com.transsion.baseui.music.j;
import com.transsion.baseui.music.k;
import com.transsion.baseui.music.l;
import com.transsion.baseui.music.m;
import com.transsion.player.mediasession.MediaItem;
import ej.f$a;
import ej.f$b;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class MusicFloatView
extends FrameLayout {
    public static final int $stable = 8;
    private final bk.f a;
    private String b;
    private final Runnable c;
    private final Lazy d;
    private long e;
    private int f;

    public MusicFloatView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public MusicFloatView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public MusicFloatView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = "";
        this.c = object = new d(this);
        object = new e();
        this.d = object = LazyKt.b((Function0)object);
        object = LayoutInflater.from(this.getContext());
        int n9 = R$layout.music_float_layout;
        object = bk.f.a(((LayoutInflater)object).inflate(n9, (ViewGroup)this, true));
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        boolean bl = MusicFloatManager.h.b().v();
        this.setExpand(bl);
        this.l();
        this.k();
        this.w();
    }

    public static /* synthetic */ void a(MusicFloatView musicFloatView) {
        MusicFloatView.p(musicFloatView);
    }

    public static final /* synthetic */ bk.f access$getBinding$p(MusicFloatView musicFloatView) {
        return musicFloatView.a;
    }

    public static final /* synthetic */ Handler access$getMHandler(MusicFloatView musicFloatView) {
        return musicFloatView.getMHandler();
    }

    public static final /* synthetic */ Runnable access$getRefreshTimedTask$p(MusicFloatView musicFloatView) {
        return musicFloatView.c;
    }

    public static /* synthetic */ void b(MusicFloatView musicFloatView, View view) {
        MusicFloatView.o(musicFloatView, view);
    }

    public static /* synthetic */ void c(View view) {
        MusicFloatView.n(view);
    }

    public static /* synthetic */ Handler d() {
        return MusicFloatView.u();
    }

    public static /* synthetic */ Unit e(MusicFloatView musicFloatView) {
        return MusicFloatView.r(musicFloatView);
    }

    public static /* synthetic */ void f(MusicFloatView musicFloatView, View view) {
        MusicFloatView.q(musicFloatView, view);
    }

    public static /* synthetic */ void g(MusicFloatView musicFloatView, View view) {
        MusicFloatView.m(musicFloatView, view);
    }

    private final String getClassTag() {
        String string2 = MusicFloatView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final Handler getMHandler() {
        return (Handler)this.d.getValue();
    }

    public static /* synthetic */ void h(MusicFloatView musicFloatView) {
        MusicFloatView.v(musicFloatView);
    }

    public static /* synthetic */ void i(MusicFloatView musicFloatView) {
        MusicFloatView.s(musicFloatView);
    }

    public static /* synthetic */ void j(MusicFloatView musicFloatView) {
        MusicFloatView.x(musicFloatView);
    }

    private final void k() {
        Object object = this.getContext();
        boolean bl = object instanceof AppCompatActivity;
        object = bl ? (AppCompatActivity)object : null;
        if (object != null && (object = ((ComponentActivity)object).getLifecycle()) != null) {
            MusicFloatView$a musicFloatView$a = new MusicFloatView$a(this);
            ((Lifecycle)object).a(musicFloatView$a);
        }
    }

    private final void l() {
        Object object = this.a.h;
        View.OnClickListener onClickListener = new f(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.a;
        if (object != null && (object = ((bk.f)object).g) != null) {
            onClickListener = new g();
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.a) != null && (object = ((bk.f)object).b) != null) {
            onClickListener = new h(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.a) != null && (object = ((bk.f)object).e) != null) {
            onClickListener = new i(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void m(MusicFloatView musicFloatView, View view) {
        musicFloatView.setExpand(true);
        musicFloatView.w();
    }

    private static final void n(View object) {
        object = MusicFloatManager.h.b().q();
        if (object == null) {
            return;
        }
        if ((object = ((MediaItem)object).getClickIntent()) != null) {
            int n8 = 0x10000000;
            ((Intent)object).addFlags(n8);
            Object object2 = ((Intent)object).getStringExtra("path");
            String string2 = "id";
            String string3 = ((Intent)object).getStringExtra(string2);
            String string4 = "resource_id";
            String string5 = ((Intent)object).getStringExtra(string4);
            String string6 = "collection_id";
            String string7 = ((Intent)object).getStringExtra(string6);
            String string8 = "extra_local_path";
            String string9 = ((Intent)object).getStringExtra(string8);
            boolean bl = ((Intent)object).getBooleanExtra("isMusicLikedFragment", false);
            CharSequence charSequence = new StringBuilder();
            charSequence.append("initListener -->  path = ");
            charSequence.append((String)object2);
            charSequence.append(" -- id = ");
            charSequence.append(string3);
            charSequence.append(" -- isMusicLikedFragment = ");
            charSequence.append(bl);
            charSequence = charSequence.toString();
            String string10 = "m_d_log";
            Log.e(string10, (String)charSequence);
            object2 = TheRouter.c((String)object2).K(string2, string3);
            string2 = "is_music_liked_fragment";
            object = ((Navigator)object2).z(string2, bl).K(string4, string5).K(string8, string9).K(string6, string7);
            object2 = "isMusicFloatViewClick";
            boolean bl2 = true;
            object = ((Navigator)object).z((String)object2, bl2);
            ak.k.p((Navigator)object);
        }
    }

    private static final void o(MusicFloatView musicFloatView, View object) {
        object = MusicFloatManager.h;
        com.transsion.player.orplayer.g g9 = ((MusicFloatManager$a)object).b().s();
        if (g9 != null) {
            g9.pause();
        }
        ((MusicFloatManager$a)object).b().B(null);
        musicFloatView.setVisibility(8);
        musicFloatView.b = "";
        object = new l(musicFloatView);
        musicFloatView.post((Runnable)object);
        com.transsion.player.mediasession.h.a.p();
    }

    private static final void p(MusicFloatView object) {
        boolean bl = (object = ((View)object).getContext()) instanceof BaseMusicFloatActivity;
        if ((object = bl ? (BaseMusicFloatActivity)object : null) != null) {
            ((BaseMusicFloatActivity)object).onCloseMusicFloating();
        }
    }

    private static final void q(MusicFloatView musicFloatView, View object) {
        object = new k(musicFloatView);
        com.transsion.baseui.util.d.b(0L, (Function0)object, 1, null);
    }

    private static final Unit r(MusicFloatView musicFloatView) {
        int n8;
        musicFloatView.w();
        Object object = MusicFloatManager.h.b().s();
        int n9 = 1;
        if (object != null && (n8 = object.isPlaying()) == n9) {
            Object object2 = musicFloatView.a;
            if (object2 != null && (object2 = ((bk.f)object2).e) != null) {
                n8 = R$drawable.music_float_pause;
                ((AppCompatImageView)object2).setImageResource(n8);
            }
            object.pause();
        } else {
            Object object3 = musicFloatView.a;
            if (object3 != null && (object3 = ((bk.f)object3).e) != null) {
                int n10 = R$drawable.music_float_play;
                ((AppCompatImageView)object3).setImageResource(n10);
            }
            if (object != null && (n8 = object.isComplete()) == n9) {
                long l8 = 0L;
                object.seekTo(l8);
            }
            if (object != null) {
                object.play();
            }
        }
        object = new m(musicFloatView);
        musicFloatView.postDelayed((Runnable)object, 200L);
        return Unit.a;
    }

    private static final void s(MusicFloatView musicFloatView) {
        musicFloatView.refresh();
    }

    private final void t(MediaItem object) {
        int n8;
        Object object2;
        float f9;
        int n9;
        String string2;
        float f10;
        Object object3 = ((MediaItem)object).getPosition();
        long l8 = 0L;
        long l9 = object3 != null ? (Long)object3 : l8;
        long l10 = this.e;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        int n10 = 1;
        if (l11 != false) {
            this.e = l9;
            l11 = 0;
            f10 = 0.0f;
            object3 = null;
            this.f = 0;
        } else {
            l11 = this.f + n10;
            this.f = (int)l11;
        }
        object3 = ((MediaItem)object).getTitle();
        l11 = (long)TextUtils.isEmpty((CharSequence)object3);
        if (l11 == false && (object3 = this.a) != null && (object3 = ((bk.f)object3).j) != null) {
            string2 = ((MediaItem)object).getTitle();
            ((TextView)object3).setText(string2);
        }
        l9 = (object3 = ((MediaItem)object).getDuration()) != null ? (Long)object3 : l8;
        object3 = ((MediaItem)object).getPosition();
        long l12 = object3 != null ? (Long)object3 : l8;
        l11 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l11 > 0) {
            f10 = l12;
            n9 = 1176256512;
            f10 *= 10000.0f;
            f9 = l9;
            object2 = this.a.f;
            l11 = (int)(f10 /= f9);
            ((ProgressBar)object2).setProgress((int)l11);
        }
        if ((l11 = (long)TextUtils.equals((CharSequence)(object3 = this.b), (CharSequence)(object2 = ((MediaItem)object).getCoverUrl()))) == false) {
            this.b = object3 = ((MediaItem)object).getCoverUrl();
            object3 = this.a.c;
            object2 = ej.f.a;
            Context context = this.getContext();
            string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            object2 = ((f$a)object2).m(context);
            object = ((MediaItem)object).getCoverUrl();
            if (object == null) {
                object = "";
            }
            object = ((f$b)object2).g((String)object);
            f9 = 44.0f;
            n9 = a0.a(f9);
            object = ((f$b)object).m(n9);
            Intrinsics.e(object3);
            ((f$b)object).d((ImageView)object3);
        }
        if ((object = MusicFloatManager.h.b().s()) != null && (n8 = object.isPlaying()) == n10) {
            object = this.a;
            if (object != null && (object = ((bk.f)object).e) != null) {
                l11 = R$drawable.music_float_play;
                ((AppCompatImageView)object).setImageResource((int)l11);
            }
        } else {
            object = this.a;
            if (object != null && (object = ((bk.f)object).e) != null) {
                l11 = R$drawable.music_float_pause;
                ((AppCompatImageView)object).setImageResource((int)l11);
            }
        }
        object = this.getMHandler();
        object3 = this.c;
        ((Handler)object).removeCallbacks((Runnable)object3);
        object = this.getMHandler();
        object3 = this.c;
        ((Handler)object).postDelayed((Runnable)object3, 1000L);
    }

    private static final Handler u() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private static final void v(MusicFloatView musicFloatView) {
        musicFloatView.refresh();
    }

    private final void w() {
        this.getMHandler().removeCallbacksAndMessages(null);
        Handler handler = this.getMHandler();
        j j8 = new j(this);
        handler.postDelayed(j8, 10000L);
    }

    private static final void x(MusicFloatView musicFloatView) {
        musicFloatView.setExpand(false);
    }

    private final void y(View view) {
        Object object = this.getContext();
        int n8 = R$anim.music_slide_left;
        object = AnimationUtils.loadAnimation((Context)object, n8);
        MusicFloatView$b musicFloatView$b = new MusicFloatView$b(view, this);
        ((Animation)object).setAnimationListener(musicFloatView$b);
        view.startAnimation((Animation)object);
    }

    private final void z(View view) {
        view.setVisibility(0);
        Object object = this.a.h;
        Intrinsics.g(object, "roundFold");
        jg.c.g((View)object);
        object = this.getContext();
        int n8 = R$anim.music_slide_right;
        object = AnimationUtils.loadAnimation((Context)object, n8);
        MusicFloatView$c musicFloatView$c = new MusicFloatView$c();
        ((Animation)object).setAnimationListener(musicFloatView$c);
        view.startAnimation((Animation)object);
    }

    public final void refresh() {
        Comparable<Boolean> comparable;
        Object object = MusicFloatManager.h.b().q();
        int n8 = 8;
        if (object == null) {
            object = com.transsion.player.mediasession.i.a;
            String string2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> refresh() --> musicFloatBean == null --> \u6ca1\u6709\u6570\u636e\u4e0d\u5c55\u793aUI");
            string2 = stringBuilder.toString();
            ((com.transsion.player.mediasession.i)object).a(string2);
            this.setVisibility(n8);
            return;
        }
        Object object2 = ((MediaItem)object).isMusic();
        boolean bl = Intrinsics.c(object2, comparable = Boolean.FALSE);
        if (bl) {
            object = com.transsion.player.mediasession.i.a;
            object2 = this.getClassTag();
            comparable = new Comparable<Boolean>();
            ((StringBuilder)comparable).append((String)object2);
            ((StringBuilder)comparable).append(" --> refresh() --> musicFloatBean.isMusic == false --> \u5f53\u524d\u4e0d\u662fMusic\u7c7b\u578b\uff0c\u4e0d\u5c55\u793a\u60ac\u6d6e\u7a97");
            object2 = ((StringBuilder)comparable).toString();
            ((com.transsion.player.mediasession.i)object).a((String)object2);
            this.setVisibility(n8);
            return;
        }
        ((MediaItem)object).setPageName("music_float");
        this.setVisibility(0);
        this.t((MediaItem)object);
    }

    public final void setExpand(boolean bl) {
        MusicFloatManager.h.b().A(bl);
        String string2 = "roundExpand";
        if (bl) {
            RoundedCornerLayout roundedCornerLayout = this.a.g;
            Intrinsics.g(roundedCornerLayout, string2);
            this.z(roundedCornerLayout);
        } else {
            RoundedCornerLayout roundedCornerLayout = this.a.g;
            Intrinsics.g(roundedCornerLayout, string2);
            this.y(roundedCornerLayout);
        }
    }
}

