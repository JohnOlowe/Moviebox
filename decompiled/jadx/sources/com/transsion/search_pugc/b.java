package com.transsion.search_pugc;

/* compiled from: source */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchManager f61106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f61107b;

    public /* synthetic */ b(SearchManager searchManager, a aVar) {
        this.f61106a = searchManager;
        this.f61107b = aVar;
    }

    public final void run() {
        SearchManager.q(this.f61106a, this.f61107b);
    }
}
