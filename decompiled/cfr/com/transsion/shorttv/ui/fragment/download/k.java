/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import android.view.View;
import com.transsion.shorttv.base.widget.DefaultView;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ ShortTVDownloadReFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ k(ShortTVDownloadReFragment shortTVDownloadReFragment, DefaultView defaultView) {
        this.a = shortTVDownloadReFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.a;
        DefaultView defaultView = this.b;
        ShortTVDownloadReFragment.m0(shortTVDownloadReFragment, defaultView, view);
    }
}

