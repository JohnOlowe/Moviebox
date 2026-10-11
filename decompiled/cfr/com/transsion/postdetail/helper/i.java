/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import androidx.fragment.app.FragmentActivity;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;

public final class i
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ ShortTvImmVideoHelper b;

    public /* synthetic */ i(FragmentActivity fragmentActivity, ShortTvImmVideoHelper shortTvImmVideoHelper) {
        this.a = fragmentActivity;
        this.b = shortTvImmVideoHelper;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        ShortTvImmVideoHelper shortTvImmVideoHelper = this.b;
        ShortTvImmVideoHelper.e(fragmentActivity, shortTvImmVideoHelper);
    }
}

