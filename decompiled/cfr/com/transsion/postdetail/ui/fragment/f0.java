/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import java.util.Map;

public final class f0
implements Runnable {
    public final /* synthetic */ LocalVideoDetailFragment a;
    public final /* synthetic */ Map b;

    public /* synthetic */ f0(LocalVideoDetailFragment localVideoDetailFragment, Map map2) {
        this.a = localVideoDetailFragment;
        this.b = map2;
    }

    public final void run() {
        LocalVideoDetailFragment localVideoDetailFragment = this.a;
        Map map2 = this.b;
        LocalVideoDetailFragment.v0(localVideoDetailFragment, map2);
    }
}

