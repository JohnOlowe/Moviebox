/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.music.MusicReport;
import com.transsion.player.mediasession.MediaItem;
import kotlin.jvm.internal.Intrinsics;

public final class a
implements f {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        e.b(this, u8);
    }

    public /* synthetic */ void onPause(u u8) {
        e.c(this, u8);
    }

    public /* synthetic */ void onResume(u u8) {
        e.d(this, u8);
    }

    public void onStart(u object) {
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        e.e(this, (u)object);
        object = MusicFloatManager.h.b().q();
        if (object != null) {
            object2 = Boolean.FALSE;
            ((MediaItem)object).setInBackground((Boolean)object2);
        }
    }

    public void onStop(u object) {
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        e.f(this, (u)object);
        object = MusicFloatManager.h.b().q();
        if (object != null) {
            object2 = Boolean.TRUE;
            ((MediaItem)object).setInBackground((Boolean)object2);
        }
        MusicReport.a.c();
    }
}

