/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import java.util.List;
import kotlin.collections.CollectionsKt;
import sj.a;

public final class DownloadPanelFragment$d
implements a {
    final /* synthetic */ DownloadPanelFragment a;

    DownloadPanelFragment$d(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(int n8, long l8, View object) {
        object = DownloadPanelFragment.y0(this.a);
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).getData()) == null) return;
        object = (Subject)CollectionsKt.l0((List)object, n8);
        Object object2 = object;
        if (object == null) return;
        ry.a a9 = DownloadPanelFragment.w0(this.a);
        object = this.a;
        String string2 = DownloadPanelFragment.A0((DownloadPanelFragment)object);
        a9.a(string2, (Subject)object2, n8, l8);
    }
}

