/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.transsion.baseui.widget.b;
import com.transsion.baseui.widget.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class c$a
implements Drawable.Callback {
    final /* synthetic */ c a;
    final /* synthetic */ TextView b;

    c$a(c c9, TextView textView) {
        this.a = c9;
        this.b = textView;
    }

    public static /* synthetic */ void a(c c9, TextView textView) {
        c$a.b(c9, textView);
    }

    private static final void b(c c9, TextView object) {
        block8: {
            block7: {
                boolean bl = c.e(c9);
                if (bl) {
                    c.f(c9, null);
                    return;
                }
                Object object2 = c.b(c9);
                if (object2 == null) break block7;
                if (object != null) {
                    ((View)object).invalidate((Rect)object2);
                    object2 = Unit.a;
                } else {
                    bl = false;
                    object2 = null;
                }
                if (object2 != null) break block8;
            }
            if (object != null) {
                ((View)object).invalidate();
                object = Unit.a;
            }
        }
        c.f(c9, null);
    }

    public void invalidateDrawable(Drawable object) {
        Object object2 = "who";
        Intrinsics.h(object, (String)object2);
        object = this.a;
        boolean bl = c.e((c)object);
        if (bl) {
            return;
        }
        object = c.d(this.a);
        if (object != null) {
            object2 = c.c(this.a);
            ((Handler)object2).removeCallbacks((Runnable)object);
        }
        object = this.a;
        object2 = this.b;
        b b9 = new b((c)object, (TextView)object2);
        c.f((c)object, b9);
        object = c.c(this.a);
        object2 = c.d(this.a);
        Intrinsics.e(object2);
        ((Handler)object).postDelayed((Runnable)object2, 16);
    }

    public void scheduleDrawable(Drawable drawable2, Runnable runnable2, long l8) {
        Intrinsics.h(drawable2, "who");
        Intrinsics.h(runnable2, "what");
    }

    public void unscheduleDrawable(Drawable drawable2, Runnable runnable2) {
        Intrinsics.h(drawable2, "who");
        Intrinsics.h(runnable2, "what");
    }
}

