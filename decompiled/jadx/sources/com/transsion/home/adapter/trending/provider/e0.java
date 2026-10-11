package com.transsion.home.adapter.trending.provider;

import com.transsion.home.adapter.trending.adapter.SportLiveAdapter;
import java.util.List;

/* compiled from: source */
public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SportLiveAdapter f53872a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f53873b;

    public /* synthetic */ e0(SportLiveAdapter sportLiveAdapter, List list) {
        this.f53872a = sportLiveAdapter;
        this.f53873b = list;
    }

    public final void run() {
        h0.G(this.f53872a, this.f53873b);
    }
}
