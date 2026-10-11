/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import java.util.List;
import kotlin.jvm.functions.Function2;

public final class i2
implements Function2 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    public /* synthetic */ i2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
    }

    public final Object invoke(Object object, Object object2) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        object = (List)object;
        boolean bl = (Boolean)object2;
        return DownloadReDetectorGroupMainFragment.Y0(downloadReDetectorGroupMainFragment, (List)object, bl);
    }
}

