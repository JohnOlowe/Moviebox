/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsnet.downloader.adapter.DownTitleHolder;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ d(boolean bl, boolean bl2) {
        this.a = bl;
        this.b = bl2;
    }

    public final void onClick(View view) {
        boolean bl = this.a;
        boolean bl2 = this.b;
        DownTitleHolder.g(bl, bl2, view);
    }
}

