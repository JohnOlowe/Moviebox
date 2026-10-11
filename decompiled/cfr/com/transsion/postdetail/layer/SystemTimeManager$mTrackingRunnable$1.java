/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import android.os.Handler;
import com.transsion.postdetail.layer.SystemTimeManager;

public final class SystemTimeManager$mTrackingRunnable$1
implements Runnable {
    final /* synthetic */ SystemTimeManager this$0;

    SystemTimeManager$mTrackingRunnable$1(SystemTimeManager systemTimeManager) {
        this.this$0 = systemTimeManager;
    }

    public void run() {
        Object object = SystemTimeManager.b(this.this$0);
        if (object == null) {
            this.this$0.e();
            return;
        }
        object = SystemTimeManager.b(this.this$0);
        if (object != null) {
            long l8 = object.a();
            object = l8;
        } else {
            object = null;
        }
        if (object != null) {
            long l9;
            long l10 = (Long)object;
            long l11 = l10 - (l9 = 0L);
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 > 0) {
                Handler handler = SystemTimeManager.a(this.this$0);
                if (handler != null) {
                    long l13 = (Long)object;
                    handler.postDelayed(this, l13);
                }
            } else {
                object = this.this$0;
                ((SystemTimeManager)object).e();
            }
        }
    }
}

