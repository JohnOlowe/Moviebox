/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import com.transsion.audio.adapter.SubjectListAdapter$a;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.audio.fragment.SubjectListFragment$initView$1$3$onPlayItem$1;
import com.transsion.moviedetailapi.DownloadItem;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class SubjectListFragment$initView$1$3
implements SubjectListAdapter$a {
    final /* synthetic */ SubjectListFragment a;

    SubjectListFragment$initView$1$3(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public void a(DownloadItem downloadItem) {
        Intrinsics.h(downloadItem, "download");
        SubjectListFragment subjectListFragment = this.a;
        SubjectListFragment$initView$1$3$onPlayItem$1 subjectListFragment$initView$1$3$onPlayItem$1 = new SubjectListFragment$initView$1$3$onPlayItem$1(downloadItem, subjectListFragment, null);
        i.f(null, subjectListFragment$initView$1$3$onPlayItem$1, 1, null);
    }
}

