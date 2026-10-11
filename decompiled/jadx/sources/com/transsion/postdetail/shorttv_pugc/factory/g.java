package com.transsion.postdetail.shorttv_pugc.factory;

import android.app.Activity;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.therouter.TheRouter;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.h;
import com.transsion.room.api.IFloatingApi;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g implements st.g {
    public void a(WeakReference weakReference) {
        Intrinsics.h(weakReference, "refer");
        IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
        if (iFloatingApi != null) {
            iFloatingApi.g(weakReference);
        }
    }

    public void b() {
        IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
        if (iFloatingApi != null) {
            iFloatingApi.b();
        }
    }

    public void c(Activity activity, MotionEvent motionEvent) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        MusicFloatManager.f52649h.b().i(activity, motionEvent);
    }

    public void d() {
        MusicFloatManager.f52649h.b().B((MediaItem) null);
        h.f57288a.p();
    }

    public void e(WeakReference weakReference) {
        Intrinsics.h(weakReference, "refer");
        IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
        if (iFloatingApi != null) {
            iFloatingApi.i(weakReference);
        }
    }
}
