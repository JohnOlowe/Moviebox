package com.transsion.wrapperad.view.cardpage;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/wrapperad/view/cardpage/NativeCardPageAdHelper$prepareSwipeGuide$1", "Ljava/lang/Runnable;", "run", "", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NativeCardPageAdHelper$prepareSwipeGuide$1 implements Runnable {
    final /* synthetic */ f $pageData;
    final /* synthetic */ NativeCardPageAdHelper this$0;

    NativeCardPageAdHelper$prepareSwipeGuide$1(NativeCardPageAdHelper nativeCardPageAdHelper, f fVar) {
        this.this$0 = nativeCardPageAdHelper;
        this.$pageData = fVar;
    }

    public void run() {
        this.this$0.I(this.$pageData);
        NativeCardPageView i11 = this.this$0.f70403j;
        if (i11 != null) {
            i11.postDelayed(this, 7000);
        }
    }
}
