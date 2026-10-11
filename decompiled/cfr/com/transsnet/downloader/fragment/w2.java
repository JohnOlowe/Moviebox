/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.memberapi.PremiumV2CheckAccessDto;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$initView$4$2;
import kotlin.jvm.functions.Function1;

public final class w2
implements Function1 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    public /* synthetic */ w2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        object = (PremiumV2CheckAccessDto)object;
        return DownloadReDetectorGroupMainFragment$initView$4$2.a(downloadReDetectorGroupMainFragment, (PremiumV2CheckAccessDto)object);
    }
}

