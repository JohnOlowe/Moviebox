package com.transsion.shorttv.ui.fragment;

import androidx.lifecycle.v;
import com.transsion.shorttv.ui.adapter.g;
import java.util.Iterator;
import java.util.List;
import js.e;
import js.k;
import js.l;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import qs.d;
import qs.m;

/* compiled from: source */
public final class ShortTvDetailListFragment$downloadListener$1 implements m {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ShortTvDetailListFragment f65525a;

    ShortTvDetailListFragment$downloadListener$1(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.f65525a = shortTvDetailListFragment;
    }

    public void a(String str, int i11) {
        k kVar;
        List<Object> data;
        Object obj;
        if (Intrinsics.c(str, this.f65525a.f65507n)) {
            d s02 = this.f65525a.K0().s0();
            if (s02 != null) {
                s02.l(this.f65525a.getActivity(), str, i11);
            }
            g w02 = this.f65525a.f65515v;
            if (w02 == null || (data = w02.getData()) == null) {
                kVar = null;
            } else {
                Iterator it = data.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    k kVar2 = (k) obj;
                    if ((kVar2 instanceof e) && ((e) kVar2).c() == i11) {
                        break;
                    }
                }
                kVar = (k) obj;
            }
            e eVar = (e) kVar;
            if (eVar != null) {
                ShortTvDetailListFragment shortTvDetailListFragment = this.f65525a;
                if (l.a(eVar)) {
                    Integer num = (Integer) shortTvDetailListFragment.K0().j0().f();
                    int c11 = eVar.c();
                    if (num == null || num.intValue() != c11) {
                        t1 unused = k.d(v.a(shortTvDetailListFragment), (CoroutineContext) null, (CoroutineStart) null, new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1(eVar, shortTvDetailListFragment, (Continuation<? super ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1>) null), 3, (Object) null);
                    }
                }
            }
        }
    }
}
