/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadMultiListFragment;
import com.transsnet.downloader.fragment.DownloadMultiListFragment$a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ny.c;

public final class l
extends FragmentStateAdapter {
    private final c a;
    private List b;
    private Subject c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private int i;
    private Integer j;
    private boolean k;
    private final Map l;

    public l(FragmentActivity linkedHashMap, c c9) {
        Intrinsics.h(linkedHashMap, "activity");
        Intrinsics.h(c9, "tabControl");
        super((FragmentActivity)((Object)linkedHashMap));
        this.a = c9;
        this.l = linkedHashMap = new LinkedHashMap();
    }

    public Fragment createFragment(int n8) {
        int n9;
        l l8 = this;
        Object object = this.h(n8);
        Object object2 = DownloadMultiListFragment.N;
        Object object3 = this.e;
        WeakReference<Object> weakReference = this.f;
        Subject subject = this.c;
        String string2 = this.d;
        String string3 = this.g;
        String string4 = this.h;
        Integer n10 = 0;
        boolean bl = this.k;
        int n11 = object != null ? (n9 = ((ResourcesSeason)object).getSe()) : 0;
        int n12 = l8.i;
        object = ((DownloadMultiListFragment$a)object2).a((String)object3, (String)((Object)weakReference), subject, string2, string3, string4, n10, n8, bl, false, n11, n12, n8);
        object2 = l8.b;
        ((DownloadMultiListFragment)object).p1((List)object2);
        object2 = l8.a;
        ((DownloadMultiListFragment)object).q1((c)object2);
        object2 = n8;
        object3 = l8.l;
        weakReference = new WeakReference<Object>(object);
        object3.put(object2, weakReference);
        return object;
    }

    public final DownloadMultiListFragment g(int n8) {
        Map map2 = this.l;
        Object object = n8;
        if ((object = (WeakReference)map2.get(object)) != null) {
            object = (DownloadMultiListFragment)((Reference)object).get();
        } else {
            n8 = 0;
            object = null;
        }
        return object;
    }

    public int getItemCount() {
        int n8;
        List list2 = this.b;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        return n8;
    }

    public final ResourcesSeason h(int n8) {
        ResourcesSeason resourcesSeason;
        List list2 = this.b;
        if (list2 != null) {
            resourcesSeason = (ResourcesSeason)CollectionsKt.l0(list2, n8);
        } else {
            n8 = 0;
            resourcesSeason = null;
        }
        return resourcesSeason;
    }

    public final void i(String string2) {
        this.d = string2;
    }

    public final void j(String string2) {
        this.f = string2;
    }

    public final void k(String string2) {
        this.g = string2;
    }

    public final void l(String string2) {
        this.e = string2;
    }

    public final void m(Integer n8) {
        this.j = n8;
    }

    public final void n(boolean bl) {
        this.k = bl;
    }

    public final void o(Subject subject) {
        this.c = subject;
    }

    public final void p(String string2) {
        this.h = string2;
    }

    public final void q(int n8) {
        this.i = n8;
    }

    public final void setData(List list2) {
        this.b = list2;
    }
}

