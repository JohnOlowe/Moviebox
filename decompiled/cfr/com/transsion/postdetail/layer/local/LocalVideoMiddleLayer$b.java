/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.postdetail.layer.local.LocalBackAdHelper;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer;
import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView;
import kotlin.jvm.internal.Intrinsics;
import so.b0;

public final class LocalVideoMiddleLayer$b
implements f {
    final /* synthetic */ LocalVideoMiddleLayer a;

    LocalVideoMiddleLayer$b(LocalVideoMiddleLayer localVideoMiddleLayer) {
        this.a = localVideoMiddleLayer;
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public void onDestroy(u object) {
        String string2 = "owner";
        Intrinsics.h(object, string2);
        e.b(this, (u)object);
        object = LocalVideoMiddleLayer.w3(this.a);
        if (object != null) {
            ((LocalBackAdHelper)object).o();
        }
        if ((object = LocalVideoMiddleLayer.x3(this.a)) != null && (object = ((b0)object).v) != null) {
            ((LocalVideoMiddleHeaderView)object).destroy();
        }
    }

    public /* synthetic */ void onPause(u u8) {
        e.c(this, u8);
    }

    public /* synthetic */ void onResume(u u8) {
        e.d(this, u8);
    }

    public /* synthetic */ void onStart(u u8) {
        e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        e.f(this, u8);
    }
}

