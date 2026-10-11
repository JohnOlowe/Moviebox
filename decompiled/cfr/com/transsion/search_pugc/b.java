/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import com.transsion.search_pugc.SearchManager;
import com.transsion.search_pugc.a;

public final class b
implements Runnable {
    public final /* synthetic */ SearchManager a;
    public final /* synthetic */ a b;

    public /* synthetic */ b(SearchManager searchManager, a a9) {
        this.a = searchManager;
        this.b = a9;
    }

    public final void run() {
        SearchManager searchManager = this.a;
        a a9 = this.b;
        SearchManager.a(searchManager, a9);
    }
}

