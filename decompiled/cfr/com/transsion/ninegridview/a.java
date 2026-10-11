/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import bo.d;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ninegridview.a$a;
import com.transsion.ninegridview.a$b;
import com.transsion.player.config.RenderType;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$a;
import com.transsion.player.ui.ORPlayerView;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import nh.n;
import pn.c;

public final class a
implements pn.d {
    public static final a$a h;
    private static final d i;
    private g a;
    private qn.a b;
    private c c;
    private n d;
    private boolean e;
    private pn.a f;
    private Context g;

    static {
        Object object = new a$a(null);
        h = object;
        RenderType renderType = RenderType.TEXTURE_VIEW;
        i = object = new d(renderType, false, 0, 1000, 1000, 200, 10, 0, 0L, 0, 0, false, false, false, false, false, null, 130950, null);
    }

    public static final /* synthetic */ pn.a b(a a9) {
        return a9.f;
    }

    public static final /* synthetic */ boolean c(a a9) {
        return a9.e;
    }

    public static final /* synthetic */ d d() {
        return i;
    }

    public static final /* synthetic */ void e(a a9, boolean bl) {
        a9.e = bl;
    }

    public void a() {
        Context context = this.g;
        if (context != null) {
            this.j(context);
        }
    }

    public final void f() {
        g g9 = this.a;
        if (g9 != null) {
            g9.release();
        }
        g9 = null;
        this.a = null;
        Object object = this.b;
        if (object != null) {
            ((qn.a)object).a();
        }
        this.b = null;
        object = this.c;
        if (object != null) {
            ((c)object).e();
        }
        this.c = null;
        object = m.a;
        n n8 = this.d;
        ((m)object).m(n8);
        this.d = null;
    }

    public final qn.a g() {
        return this.b;
    }

    public final void h() {
        c c9 = this.c;
        if (c9 == null) {
            this.c = c9 = new c();
        }
        if ((c9 = this.c) != null) {
            c9.e();
        }
    }

    public final void i() {
        n n8 = this.d;
        if (n8 == null) {
            this.d = n8 = new a$b(this);
            m m8 = m.a;
            m8.l(n8);
        }
    }

    public final void j(Context object) {
        Intrinsics.h(object, "context");
        Object object2 = this.a;
        if (object2 == null) {
            Object object3 = ((Context)object).getApplicationContext();
            String string2 = "getApplicationContext(...)";
            Intrinsics.g(object3, string2);
            Object object4 = RenderType.TEXTURE_VIEW;
            object2 = new ORPlayerView((Context)object3, (RenderType)((Object)object4));
            object = ((Context)object).getApplicationContext();
            Intrinsics.g(object, string2);
            object3 = new g$a((Context)object);
            object = ((g$a)object3).a();
            object3 = i;
            object.setPlayerConfig((d)object3);
            object3 = ((ORPlayerView)object2).getTextureView();
            object.setTextureView((TextureView)object3);
            object3 = ScaleMode.SCALE_ASPECT_FILL;
            object.setScaleMode((ScaleMode)((Object)object3));
            boolean bl = true;
            object.setMute(bl);
            object3 = new qn.a((g)object, (ORPlayerView)object2);
            this.b = object3;
            object2 = new pn.a();
            object3 = this.b;
            ((pn.a)object2).b((qn.a)object3);
            object.setPlayerListener((f)object2);
            this.f = object2;
            this.a = object;
            object = this.c;
            if (object != null) {
                object2 = this.b;
                ((c)object).k((qn.a)object2);
            }
            this.i();
            object3 = lg.a.a;
            int n8 = 4;
            string2 = "GifPlayerManager";
            object4 = "initPlayer";
            lg.a$a.f((lg.a$a)object3, string2, (String)object4, false, n8, null);
        }
    }

    public final void k() {
        g g9 = this.a;
        if (g9 != null) {
            g9.pause();
        }
    }

    public final void l() {
        g g9 = this.a;
        if (g9 != null) {
            g9.play();
        }
    }

    public final void m() {
        qn.a a9 = this.b;
        if (a9 != null) {
            int n8 = -1;
            a9.x(n8);
        }
    }

    public final void n(RecyclerView object, BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(object, "recyclerView");
        Object object2 = ((View)object).getContext();
        this.g = object2;
        this.h();
        object2 = this.c;
        if (object2 != null) {
            ((c)object2).j(baseQuickAdapter);
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
        }
        if ((object = this.c) != null) {
            ((c)object).l(this);
        }
    }
}

