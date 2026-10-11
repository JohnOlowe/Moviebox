package com.transsion.audio.fragment;

import com.transsion.audio.adapter.SubjectListAdapter;
import com.transsion.moviedetailapi.DownloadItem;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class SubjectListFragment$initView$1$3 implements SubjectListAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ SubjectListFragment f52179a;

    SubjectListFragment$initView$1$3(SubjectListFragment subjectListFragment) {
        this.f52179a = subjectListFragment;
    }

    public void a(DownloadItem downloadItem) {
        Intrinsics.h(downloadItem, "download");
        Object unused = j.b((CoroutineContext) null, new SubjectListFragment$initView$1$3$onPlayItem$1(downloadItem, this.f52179a, (Continuation<? super SubjectListFragment$initView$1$3$onPlayItem$1>) null), 1, (Object) null);
    }
}
