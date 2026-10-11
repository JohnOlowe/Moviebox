package com.transsion.postdetail.layer;

import android.os.Handler;
import com.transsion.postdetail.layer.SystemTimeManager;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/postdetail/layer/SystemTimeManager$mTrackingRunnable$1", "Ljava/lang/Runnable;", "run", "", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SystemTimeManager$mTrackingRunnable$1 implements Runnable {
    final /* synthetic */ SystemTimeManager this$0;

    SystemTimeManager$mTrackingRunnable$1(SystemTimeManager systemTimeManager) {
        this.this$0 = systemTimeManager;
    }

    public void run() {
        Long l11;
        if (this.this$0.f57778b == null) {
            this.this$0.e();
            return;
        }
        SystemTimeManager.a b11 = this.this$0.f57778b;
        if (b11 != null) {
            l11 = Long.valueOf(b11.a());
        } else {
            l11 = null;
        }
        if (l11 == null) {
            return;
        }
        if (l11.longValue() > 0) {
            Handler a11 = this.this$0.f57777a;
            if (a11 != null) {
                a11.postDelayed(this, l11.longValue());
                return;
            }
            return;
        }
        this.this$0.e();
    }
}
