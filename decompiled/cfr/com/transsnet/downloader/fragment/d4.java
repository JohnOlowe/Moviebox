/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class d4
implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ DownloadReDetectorShortTVFragment b;
    public final /* synthetic */ Ref$ObjectRef c;

    public /* synthetic */ d4(List list2, DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Ref$ObjectRef ref$ObjectRef) {
        this.a = list2;
        this.b = downloadReDetectorShortTVFragment;
        this.c = ref$ObjectRef;
    }

    public final void run() {
        List list2 = this.a;
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.b;
        Ref$ObjectRef ref$ObjectRef = this.c;
        DownloadReDetectorShortTVFragment.N0(list2, downloadReDetectorShortTVFragment, ref$ObjectRef);
    }
}

