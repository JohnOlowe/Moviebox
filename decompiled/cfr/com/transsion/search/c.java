/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search;

import com.transsion.search.SearchManager;
import com.transsion.search.a;

public final class c
implements Runnable {
    public final /* synthetic */ SearchManager a;
    public final /* synthetic */ a b;

    public /* synthetic */ c(SearchManager searchManager, a a9) {
        this.a = searchManager;
        this.b = a9;
    }

    public final void run() {
        SearchManager searchManager = this.a;
        a a9 = this.b;
        SearchManager.b(searchManager, a9);
    }
}

