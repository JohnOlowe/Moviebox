/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.u0$a;
import com.transsnet.downloader.adapter.u0$b;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class DownloadAllEpBtnHolder
extends BaseViewHolder
implements u0 {
    public DownloadAllEpBtnHolder(View view) {
        Intrinsics.h(view, "view");
        super(view);
    }

    public void a(u0$b u0$b) {
        u0$a.b(this, u0$b);
    }

    public void b(int n8, a a9) {
        u0$a.a(this, n8, a9);
    }

    public void c(int n8, a object) {
        n8 = object instanceof DownloadBean;
        if (n8 != 0) {
            n8 = R$id.tv_all_episodes;
            TextView textView = (TextView)this.getView(n8);
            object = ((DownloadBean)object).getName();
            textView.setText((CharSequence)object);
        }
    }
}

