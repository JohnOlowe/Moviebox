package com.transsion.baselib.report;

import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"kotlin/concurrent/TimersKt$timerTask$1", "Ljava/util/TimerTask;", "run", "", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AppPeriodReport$startTimer$$inlined$timerTask$1 extends TimerTask {
    final /* synthetic */ boolean $background$inlined;

    public AppPeriodReport$startTimer$$inlined$timerTask$1(boolean z10) {
        this.$background$inlined = z10;
    }

    public void run() {
        a.C0299a aVar = a.f27369a;
        boolean z10 = this.$background$inlined;
        long a11 = AppPeriodReport.f1663e;
        a.C0299a.f(aVar, "AppPeriodReport", "period event " + z10 + " period " + a11 + " ", false, 4, (Object) null);
        AppPeriodReport.f1659a.d(Long.valueOf(AppPeriodReport.f1663e), this.$background$inlined);
    }
}
