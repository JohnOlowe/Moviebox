package com.transsnet.downloader.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadMultiListFragment;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ny.c;

/* compiled from: source */
public final class l extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final c f70600a;

    /* renamed from: b  reason: collision with root package name */
    private List f70601b;

    /* renamed from: c  reason: collision with root package name */
    private Subject f70602c;

    /* renamed from: d  reason: collision with root package name */
    private String f70603d;

    /* renamed from: e  reason: collision with root package name */
    private String f70604e;

    /* renamed from: f  reason: collision with root package name */
    private String f70605f;

    /* renamed from: g  reason: collision with root package name */
    private String f70606g;

    /* renamed from: h  reason: collision with root package name */
    private String f70607h;

    /* renamed from: i  reason: collision with root package name */
    private int f70608i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f70609j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f70610k;

    /* renamed from: l  reason: collision with root package name */
    private final Map f70611l = new LinkedHashMap();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(FragmentActivity fragmentActivity, c cVar) {
        super(fragmentActivity);
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(cVar, "tabControl");
        this.f70600a = cVar;
    }

    public Fragment createFragment(int i11) {
        int i12;
        ResourcesSeason h11 = h(i11);
        DownloadMultiListFragment.a aVar = DownloadMultiListFragment.N;
        String str = this.f70604e;
        String str2 = this.f70605f;
        Subject subject = this.f70602c;
        String str3 = this.f70603d;
        String str4 = this.f70606g;
        String str5 = this.f70607h;
        boolean z10 = this.f70610k;
        if (h11 != null) {
            i12 = h11.getSe();
        } else {
            i12 = 0;
        }
        DownloadMultiListFragment a11 = aVar.a(str, str2, subject, str3, str4, str5, (Integer) null, i11, z10, false, i12, this.f70608i, i11);
        a11.p1(this.f70601b);
        a11.q1(this.f70600a);
        this.f70611l.put(Integer.valueOf(i11), new WeakReference(a11));
        return a11;
    }

    public final DownloadMultiListFragment g(int i11) {
        WeakReference weakReference = (WeakReference) this.f70611l.get(Integer.valueOf(i11));
        if (weakReference != null) {
            return (DownloadMultiListFragment) weakReference.get();
        }
        return null;
    }

    public int getItemCount() {
        List list = this.f70601b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final ResourcesSeason h(int i11) {
        List list = this.f70601b;
        if (list != null) {
            return (ResourcesSeason) CollectionsKt.l0(list, i11);
        }
        return null;
    }

    public final void i(String str) {
        this.f70603d = str;
    }

    public final void j(String str) {
        this.f70605f = str;
    }

    public final void k(String str) {
        this.f70606g = str;
    }

    public final void l(String str) {
        this.f70604e = str;
    }

    public final void m(Integer num) {
        this.f70609j = num;
    }

    public final void n(boolean z10) {
        this.f70610k = z10;
    }

    public final void o(Subject subject) {
        this.f70602c = subject;
    }

    public final void p(String str) {
        this.f70607h = str;
    }

    public final void q(int i11) {
        this.f70608i = i11;
    }

    public final void setData(List list) {
        this.f70601b = list;
    }
}
