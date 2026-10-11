package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.os.Handler;
import android.os.Message;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f66169a;

    public c(Handler handler) {
        Intrinsics.h(handler, "mHandler");
        this.f66169a = handler;
    }

    public void handleMessage(Message message) {
        Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
        try {
            this.f66169a.handleMessage(message);
        } catch (WindowManager.BadTokenException e11) {
            e11.printStackTrace();
        } catch (IllegalStateException e12) {
            e12.printStackTrace();
        }
    }
}
