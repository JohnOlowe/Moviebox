package com.transsion.baseui.music;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.player.mediasession.MediaItem;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a implements f {

    /* renamed from: a  reason: collision with root package name */
    public static final a f52674a = new a();

    private a() {
    }

    public /* synthetic */ void onCreate(u uVar) {
        e.a(this, uVar);
    }

    public /* synthetic */ void onDestroy(u uVar) {
        e.b(this, uVar);
    }

    public /* synthetic */ void onPause(u uVar) {
        e.c(this, uVar);
    }

    public /* synthetic */ void onResume(u uVar) {
        e.d(this, uVar);
    }

    public void onStart(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.e(this, uVar);
        MediaItem q11 = MusicFloatManager.f52649h.b().q();
        if (q11 != null) {
            q11.setInBackground(Boolean.FALSE);
        }
    }

    public void onStop(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.f(this, uVar);
        MediaItem q11 = MusicFloatManager.f52649h.b().q();
        if (q11 != null) {
            q11.setInBackground(Boolean.TRUE);
        }
        MusicReport.f52668a.c();
    }
}
