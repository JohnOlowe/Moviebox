package com.transsnet.flow.event;

import android.app.Application;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f72202a = new b();

    /* renamed from: b  reason: collision with root package name */
    public static Application f72203b;

    /* renamed from: c  reason: collision with root package name */
    private static c f72204c;

    private b() {
    }

    public final Application a() {
        Application application = f72203b;
        if (application != null) {
            return application;
        }
        Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
        return null;
    }

    public final c b() {
        return f72204c;
    }

    public final void c(Application application) {
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        f72202a.d(application);
        f72204c = new d();
    }

    public final void d(Application application) {
        Intrinsics.h(application, "<set-?>");
        f72203b = application;
    }
}
