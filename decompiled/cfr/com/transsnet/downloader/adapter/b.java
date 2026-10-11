/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsnet.downloader.adapter.DownHideMoreHolder;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ DownHideMoreHolder a;

    public /* synthetic */ b(DownHideMoreHolder downHideMoreHolder) {
        this.a = downHideMoreHolder;
    }

    public final void onClick(View view) {
        DownHideMoreHolder.f(this.a, view);
    }
}

