package com.transsion.shorttv_pugc.ui.fragment;

import androidx.lifecycle.v;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import st.j;

/* compiled from: source */
public final class ShortTvDetailListFragment$downloadListener$1 implements j {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ShortTvDetailListFragment f66388a;

    ShortTvDetailListFragment$downloadListener$1(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.f66388a = shortTvDetailListFragment;
    }

    public void a(String str, int i11) {
        if (Intrinsics.c(str, this.f66388a.f66369l)) {
            t1 unused = k.d(v.a(this.f66388a), (CoroutineContext) null, (CoroutineStart) null, new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1(this.f66388a, str, (Continuation<? super ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1>) null), 3, (Object) null);
        }
    }
}
