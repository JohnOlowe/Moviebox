/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.transsion.player.orplayer.w;
import com.transsion.player.orplayer.x;
import com.transsion.player.orplayer.y;
import com.transsion.player.orplayer.z;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class w$g
implements SurfaceHolder.Callback {
    final /* synthetic */ w a;

    w$g(w w8) {
        this.a = w8;
    }

    public static /* synthetic */ Unit a(SurfaceHolder surfaceHolder, w w8) {
        return w$g.e(surfaceHolder, w8);
    }

    public static /* synthetic */ Unit b(SurfaceHolder surfaceHolder, w w8) {
        return w$g.f(surfaceHolder, w8);
    }

    public static /* synthetic */ Unit c(SurfaceHolder surfaceHolder, w w8) {
        return w$g.d(surfaceHolder, w8);
    }

    private static final Unit d(SurfaceHolder object, w w8) {
        boolean bl;
        Object object2 = w.w(w8);
        object2 = object2 != null ? ((SurfaceView)object2).getHolder() : null;
        if (object == object2 && !(bl = ((AtomicBoolean)(object = w.A(w8))).get())) {
            object = w.s(w8);
            if (object != null) {
                object.surfaceChanged();
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit e(SurfaceHolder object, w w8) {
        boolean bl;
        Object object2 = w.w(w8);
        Object object3 = null;
        if (object2 != null) {
            object2 = ((SurfaceView)object2).getHolder();
        } else {
            bl = false;
            object2 = null;
        }
        if (object == object2 && !(bl = ((AtomicBoolean)(object2 = w.A(w8))).get())) {
            bl = ((Surface)(object = object.getSurface())).isValid();
            if (bl) {
                object3 = object;
            }
            if (object3 != null && (object = w.s(w8)) != null) {
                object.setSurface((Surface)object3);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit f(SurfaceHolder object, w w8) {
        boolean bl;
        Object object2 = w.w(w8);
        object2 = object2 != null ? ((SurfaceView)object2).getHolder() : null;
        if (object == object2 && !(bl = ((AtomicBoolean)(object = w.A(w8))).get())) {
            object = w.s(w8);
            if (object != null) {
                object.setSurface(null);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int n8, int n9, int n10) {
        Intrinsics.h(surfaceHolder, "holder");
        w w8 = this.a;
        z z8 = new z(surfaceHolder, w8);
        w.B(w8, z8);
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.h(surfaceHolder, "holder");
        w w8 = this.a;
        x x8 = new x(surfaceHolder, w8);
        w.B(w8, x8);
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.h(surfaceHolder, "holder");
        w w8 = this.a;
        y y8 = new y(surfaceHolder, w8);
        w.C(w8, y8);
    }
}

