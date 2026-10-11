/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import com.transsion.search_pugc.SearchManager;

public final class c
implements Runnable {
    public final /* synthetic */ SearchManager a;

    public /* synthetic */ c(SearchManager searchManager) {
        this.a = searchManager;
    }

    public final void run() {
        SearchManager.d(this.a);
    }
}

