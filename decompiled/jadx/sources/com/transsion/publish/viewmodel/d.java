package com.transsion.publish.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59662b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private b0 f59663c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f59664d = new b0(Boolean.FALSE);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final kp.b d() {
        return new kp.b();
    }
}
