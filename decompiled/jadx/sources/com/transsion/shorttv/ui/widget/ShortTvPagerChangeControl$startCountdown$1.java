package com.transsion.shorttv.ui.widget;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/shorttv/ui/widget/ShortTvPagerChangeControl$startCountdown$1", "Ljava/lang/Runnable;", "run", "", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvPagerChangeControl$startCountdown$1 implements Runnable {
    final /* synthetic */ Ref.IntRef $remaining;
    final /* synthetic */ ShortTvPagerChangeControl this$0;

    ShortTvPagerChangeControl$startCountdown$1(Ref.IntRef intRef, ShortTvPagerChangeControl shortTvPagerChangeControl) {
        this.$remaining = intRef;
        this.this$0 = shortTvPagerChangeControl;
    }

    public void run() {
        ShortTvVideoItemView shortTvVideoItemView;
        Ref.IntRef intRef = this.$remaining;
        intRef.element--;
        View h11 = this.this$0.f65713k;
        if (h11 instanceof ShortTvVideoItemView) {
            shortTvVideoItemView = (ShortTvVideoItemView) h11;
        } else {
            shortTvVideoItemView = null;
        }
        int i11 = this.$remaining.element;
        if (i11 > 0) {
            if (shortTvVideoItemView != null) {
                shortTvVideoItemView.updateUnlockCountdownText$shortTvLib_release(Integer.valueOf(i11));
            }
            this.this$0.f65715m.postDelayed(this, 1000);
            return;
        }
        this.this$0.b();
        if (shortTvVideoItemView != null) {
            shortTvVideoItemView.watchAdToUnlock$shortTvLib_release(true);
        }
    }
}
