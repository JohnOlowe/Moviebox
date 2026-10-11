/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.view.View;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.f;

public final class NativeCardPageAdHelper$prepareSwipeGuide$1
implements Runnable {
    final /* synthetic */ f $pageData;
    final /* synthetic */ NativeCardPageAdHelper this$0;

    NativeCardPageAdHelper$prepareSwipeGuide$1(NativeCardPageAdHelper nativeCardPageAdHelper, f f9) {
        this.this$0 = nativeCardPageAdHelper;
        this.$pageData = f9;
    }

    public void run() {
        Object object = this.this$0;
        f f9 = this.$pageData;
        NativeCardPageAdHelper.q((NativeCardPageAdHelper)object, f9);
        object = NativeCardPageAdHelper.i(this.this$0);
        if (object != null) {
            long l8 = 7000L;
            ((View)object).postDelayed(this, l8);
        }
    }
}

