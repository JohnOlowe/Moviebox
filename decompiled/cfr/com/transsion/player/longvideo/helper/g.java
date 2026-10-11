/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.transsion.player.longvideo.helper.d;
import com.transsion.player.longvideo.helper.e;
import com.transsion.player.longvideo.helper.f;
import com.transsion.player.longvideo.ui.LongVodUiType;
import ho.j;
import ho.k;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import ok.a;

public final class g
extends d {
    private boolean d;

    public static /* synthetic */ void e(g g9, j j8, View view) {
        g.g(g9, j8, view);
    }

    public static /* synthetic */ void f(g g9) {
        g.i(g9);
    }

    private static final void g(g object, j j8, View view) {
        ((g)object).d = true;
        object = j8.h.g;
        Intrinsics.g(object, "gameContainer");
        c.g((View)object);
        object = j8.h.j;
        Intrinsics.g(object, "ivGameClose");
        c.g((View)object);
    }

    private static final void i(g object) {
        if ((object = ((d)object).b()) != null && (object = ((j)object).h) != null && (object = ((k)object).j) != null) {
            c.k((View)object);
        }
    }

    public void c(String object, j j8) {
        Intrinsics.h(j8, "viewBinding");
        super.c((String)object, j8);
        object = j8.h.j;
        f f9 = new f(this, j8);
        ((View)object).setOnClickListener(f9);
    }

    public final void h(LongVodUiType object) {
        boolean bl;
        Intrinsics.h(object, "uiType");
        Object object2 = this.a();
        if (object2 != null) {
            object2.d((LongVodUiType)((Object)object));
        }
        if (object != (object2 = LongVodUiType.MIDDLE) && !(bl = this.d) && (object = this.a()) != null && (object = object.e()) != null) {
            Object object3;
            boolean bl2;
            object2 = ((View)object).getParent();
            int n8 = object2 instanceof ViewGroup;
            Object object4 = null;
            if (n8 != 0) {
                object2 = (ViewGroup)object2;
            } else {
                bl2 = false;
                object2 = null;
            }
            if (object2 != null) {
                ((ViewGroup)object2).removeView((View)object);
            }
            if (bl2 = object instanceof a) {
                object4 = object;
                object4 = (a)object;
            }
            if (object4 != null) {
                object2 = "fullscreen";
                object4.setPageStyle((String)object2);
            }
            if ((object2 = this.b()) != null && (object2 = ((j)object2).h) != null && (object2 = ((k)object2).g) != null) {
                c.k((View)object2);
            }
            if ((object2 = this.b()) != null && (object2 = ((j)object2).h) != null && (object2 = ((k)object2).j) != null) {
                c.g((View)object2);
            }
            if ((object2 = this.b()) != null && (object2 = ((j)object2).h) != null && (object2 = ((k)object2).g) != null) {
                object3 = new e(this);
                long l8 = 3000L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
            if ((object2 = this.b()) != null && (object2 = ((j)object2).h) != null && (object2 = ((k)object2).g) != null) {
                ((ViewGroup)object2).removeAllViews();
            }
            n8 = -1;
            object2 = new FrameLayout.LayoutParams(n8, n8);
            object3 = this.b();
            if (object3 != null && (object3 = ((j)object3).h) != null && (object3 = ((k)object3).g) != null) {
                ((ViewGroup)object3).addView((View)object, (ViewGroup.LayoutParams)object2);
            }
        }
    }
}

