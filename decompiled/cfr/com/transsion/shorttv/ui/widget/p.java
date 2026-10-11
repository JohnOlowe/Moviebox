/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.ui.widget.ShortTvDownloadInfoExtendView;

public final class p
implements View.OnClickListener {
    public final /* synthetic */ ShortTvDownloadInfoExtendView a;

    public /* synthetic */ p(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView) {
        this.a = shortTvDownloadInfoExtendView;
    }

    public final void onClick(View view) {
        ShortTvDownloadInfoExtendView.i(this.a, view);
    }
}

