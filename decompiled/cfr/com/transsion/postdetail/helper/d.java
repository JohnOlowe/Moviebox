/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import androidx.fragment.app.FragmentActivity;
import com.transsion.postdetail.helper.ImmVideoHelper;

public final class d
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ ImmVideoHelper b;

    public /* synthetic */ d(FragmentActivity fragmentActivity, ImmVideoHelper immVideoHelper) {
        this.a = fragmentActivity;
        this.b = immVideoHelper;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        ImmVideoHelper immVideoHelper = this.b;
        ImmVideoHelper.a(fragmentActivity, immVideoHelper);
    }
}

