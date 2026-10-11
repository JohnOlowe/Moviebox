/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import com.transsion.audio.fragment.SubjectListFragment;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ l(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (DownloadListBean)object;
        return SubjectListFragment.d0(subjectListFragment, (DownloadListBean)object);
    }
}

