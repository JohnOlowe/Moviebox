/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import com.transsion.home.adapter.trending.adapter.SportLiveAdapter;
import com.transsion.home.adapter.trending.provider.h0;
import java.util.List;

public final class e0
implements Runnable {
    public final /* synthetic */ SportLiveAdapter a;
    public final /* synthetic */ List b;

    public /* synthetic */ e0(SportLiveAdapter sportLiveAdapter, List list2) {
        this.a = sportLiveAdapter;
        this.b = list2;
    }

    public final void run() {
        SportLiveAdapter sportLiveAdapter = this.a;
        List list2 = this.b;
        h0.y(sportLiveAdapter, list2);
    }
}

