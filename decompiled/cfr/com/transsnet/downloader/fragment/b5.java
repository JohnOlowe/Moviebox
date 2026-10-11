/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$a;

public final class b5
implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ DownloadTabBaseFragment b;
    public final /* synthetic */ DownloadTabBaseFragment$a c;

    public /* synthetic */ b5(int n8, DownloadTabBaseFragment downloadTabBaseFragment, DownloadTabBaseFragment$a downloadTabBaseFragment$a) {
        this.a = n8;
        this.b = downloadTabBaseFragment;
        this.c = downloadTabBaseFragment$a;
    }

    public final void onClick(View view) {
        int n8 = this.a;
        DownloadTabBaseFragment downloadTabBaseFragment = this.b;
        DownloadTabBaseFragment$a downloadTabBaseFragment$a = this.c;
        DownloadTabBaseFragment$a.i(n8, downloadTabBaseFragment, downloadTabBaseFragment$a, view);
    }
}

