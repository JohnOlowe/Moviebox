/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import android.app.Activity;
import android.view.MotionEvent;
import com.therouter.TheRouter;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.player.mediasession.h;
import com.transsion.room.api.IFloatingApi;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

public final class g
implements st.g {
    public void a(WeakReference weakReference) {
        Intrinsics.h(weakReference, "refer");
        Object object = new Object[]{};
        Class<IFloatingApi> clazz = IFloatingApi.class;
        object = (IFloatingApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.g(weakReference);
        }
    }

    public void b() {
        Object object = new Object[]{};
        Class<IFloatingApi> clazz = IFloatingApi.class;
        if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.b();
        }
    }

    public void c(Activity activity, MotionEvent motionEvent) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(motionEvent, "event");
        MusicFloatManager.h.b().i(activity, motionEvent);
    }

    public void d() {
        MusicFloatManager.h.b().B(null);
        h.a.p();
    }

    public void e(WeakReference weakReference) {
        Intrinsics.h(weakReference, "refer");
        Object object = new Object[]{};
        Class<IFloatingApi> clazz = IFloatingApi.class;
        object = (IFloatingApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.i(weakReference);
        }
    }
}

