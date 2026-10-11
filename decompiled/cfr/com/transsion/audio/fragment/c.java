/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ AudioBottomSheetFragment a;

    public /* synthetic */ c(AudioBottomSheetFragment audioBottomSheetFragment) {
        this.a = audioBottomSheetFragment;
    }

    public final Object invoke(Object object) {
        AudioBottomSheetFragment audioBottomSheetFragment = this.a;
        object = (DownloadListBean)object;
        return AudioBottomSheetFragment.o0(audioBottomSheetFragment, (DownloadListBean)object);
    }
}

