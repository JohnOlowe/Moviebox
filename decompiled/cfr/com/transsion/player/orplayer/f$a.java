/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import ao.e;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.global.TnPlayerType;
import kotlin.jvm.internal.Intrinsics;
import mo.c;
import mo.d;

public abstract class f$a {
    public static void A(f f9) {
    }

    public static void B(f f9) {
    }

    public static void C(f f9, int n8) {
    }

    public static void D(f f9, c c9) {
        Intrinsics.h(c9, "tracks");
    }

    public static void E(f f9, int n8) {
    }

    public static void F(f f9, e e9) {
    }

    public static /* synthetic */ void G(f object, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                e9 = null;
            }
            object.onVideoPause(e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoPause");
        throw object;
    }

    public static void H(f f9, int n8, int n9) {
    }

    public static void I(f f9, e e9) {
    }

    public static /* synthetic */ void J(f object, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                e9 = null;
            }
            object.onVideoStart(e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoStart");
        throw object;
    }

    public static void K(f f9) {
    }

    public static void a(f f9, boolean bl, int n8, int n9, d d9) {
        Intrinsics.h(d9, "dashVideoTracksGroup");
    }

    public static void b(f f9) {
    }

    public static void c(f f9, e e9) {
    }

    public static void d(f f9, long l8, e e9) {
    }

    public static void e(f f9, e e9) {
    }

    public static /* synthetic */ void f(f object, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                e9 = null;
            }
            object.onCompletion(e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCompletion");
        throw object;
    }

    public static void g(f f9, boolean bl) {
    }

    public static void h(f f9, boolean bl) {
    }

    public static void i(f f9, e e9) {
    }

    public static /* synthetic */ void j(f object, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                e9 = null;
            }
            object.onLoadingBegin(e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadingBegin");
        throw object;
    }

    public static void k(f f9, e e9) {
    }

    public static /* synthetic */ void l(f object, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                e9 = null;
            }
            object.onLoadingEnd(e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadingEnd");
        throw object;
    }

    public static void m(f f9, int n8, float f10, e e9) {
    }

    public static /* synthetic */ void n(f object, int n8, float f9, e e9, int n9, Object object2) {
        if (object2 == null) {
            if ((n9 &= 4) != 0) {
                e9 = null;
            }
            object.onLoadingProgress(n8, f9, e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadingProgress");
        throw object;
    }

    public static void o(f f9) {
    }

    public static void p(f f9, String string2) {
    }

    public static void q(f f9, PlayError playError, e e9) {
        Intrinsics.h(playError, "errorInfo");
    }

    public static /* synthetic */ void r(f object, PlayError playError, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                e9 = null;
            }
            object.onPlayError(playError, e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayError");
        throw object;
    }

    public static void s(f f9, TnPlayerType tnPlayerType, e e9) {
        Intrinsics.h((Object)tnPlayerType, "errorType");
    }

    public static void t(f f9, e e9) {
    }

    public static /* synthetic */ void u(f object, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                e9 = null;
            }
            object.onPlayerRelease(e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayerRelease");
        throw object;
    }

    public static void v(f f9) {
    }

    public static void w(f f9, e e9) {
    }

    public static /* synthetic */ void x(f object, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                e9 = null;
            }
            object.onPrepare(e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPrepare");
        throw object;
    }

    public static void y(f f9, long l8, e e9) {
    }

    public static /* synthetic */ void z(f object, long l8, e e9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                e9 = null;
            }
            object.onProgress(l8, e9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onProgress");
        throw object;
    }
}

