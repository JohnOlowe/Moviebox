/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import com.transsnet.downloader.widget.e;
import java.util.List;
import kotlin.jvm.functions.Function2;

public final class n2
implements Function2 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;
    public final /* synthetic */ List b;

    public /* synthetic */ n2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, List list2) {
        this.a = downloadReDetectorGroupMainFragment;
        this.b = list2;
    }

    public final Object invoke(Object object, Object object2) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        List list2 = this.b;
        int n8 = (Integer)object;
        object2 = (e)object2;
        return DownloadReDetectorGroupMainFragment.V0(downloadReDetectorGroupMainFragment, list2, n8, (e)object2);
    }
}

