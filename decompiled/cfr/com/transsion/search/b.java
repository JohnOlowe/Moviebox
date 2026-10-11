/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search;

import com.transsion.search.SearchManager;

public final class b
implements Runnable {
    public final /* synthetic */ SearchManager a;

    public /* synthetic */ b(SearchManager searchManager) {
        this.a = searchManager;
    }

    public final void run() {
        SearchManager.d(this.a);
    }
}

