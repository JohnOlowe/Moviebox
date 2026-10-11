/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadPanelFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class u0
implements Function1 {
    public final /* synthetic */ DownloadPanelFragment a;

    public /* synthetic */ u0(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public final Object invoke(Object object) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        object = (List)object;
        return DownloadPanelFragment.n0(downloadPanelFragment, (List)object);
    }
}

