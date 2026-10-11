/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.fragment.AudioSelectListFragment$a;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.a;
import fu.c;
import hu.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import p6.d;

public final class AudioSelectListFragment
extends SubtitleBaseFragment {
    public static final AudioSelectListFragment$a l;
    private List g;
    private DownloadBean h;
    private com.transsion.subtitle.adapter.a i;
    private int j;
    private b k;

    static {
        AudioSelectListFragment$a audioSelectListFragment$a;
        l = audioSelectListFragment$a = new AudioSelectListFragment$a(null);
    }

    public AudioSelectListFragment() {
        ArrayList arrayList;
        this.g = arrayList = new ArrayList();
        this.j = -1;
    }

    public static /* synthetic */ void f0(AudioSelectListFragment audioSelectListFragment, com.transsion.subtitle.adapter.a a9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        AudioSelectListFragment.i0(audioSelectListFragment, a9, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ void g0(AudioSelectListFragment audioSelectListFragment, List list2, DownloadBean downloadBean) {
        audioSelectListFragment.k0(list2, downloadBean);
    }

    private static final void i0(AudioSelectListFragment audioSelectListFragment, com.transsion.subtitle.adapter.a object, BaseQuickAdapter object2, View object3, int n8) {
        String string2;
        Intrinsics.h(object2, "adapter");
        Object object4 = "<unused var>";
        Intrinsics.h(object3, (String)object4);
        int n9 = audioSelectListFragment.j;
        if (n8 == n9) {
            return;
        }
        object3 = (DubsInfo)audioSelectListFragment.g.get(n8);
        int n10 = audioSelectListFragment.j;
        if (n10 >= 0) {
            object4 = (DubsInfo)audioSelectListFragment.g.get(n10);
            string2 = null;
            ((DubsInfo)object4).setSelected(false);
            n10 = audioSelectListFragment.j;
            ((RecyclerView$Adapter)object2).notifyItemChanged(n10);
        }
        audioSelectListFragment.j = n8;
        n10 = 1;
        ((DubsInfo)object3).setSelected(n10 != 0);
        ((RecyclerView$Adapter)object2).notifyItemChanged(n8);
        object2 = lg.a.a;
        String string3 = audioSelectListFragment.getTAG();
        Intrinsics.g(string3, "<get-TAG>(...)");
        string2 = ((DubsInfo)object3).getLanName();
        String string4 = ((DubsInfo)object3).getLanCode();
        StringBuilder stringBuilder = new StringBuilder();
        String string5 = "item select, ";
        stringBuilder.append(string5);
        stringBuilder.append(string2);
        stringBuilder.append(", code = ");
        stringBuilder.append(string4);
        string2 = stringBuilder.toString();
        ((a$a)object2).c(string3, string2, n10 != 0);
        object2 = audioSelectListFragment.k;
        if (object2 != null) {
            object2.h((DubsInfo)object3);
        }
        if ((object2 = audioSelectListFragment.k) != null) {
            object = ((BaseQuickAdapter)object).getContext();
            n9 = R$string.audio_switch_toast;
            object = ((Context)object).getString(n9);
            object3 = "getString(...)";
            Intrinsics.g(object, (String)object3);
            object2.c((String)object);
        }
        audioSelectListFragment.a0();
    }

    private final void k0(List collection, DownloadBean object) {
        this.h = object;
        this.g.clear();
        object = this.g;
        collection = collection;
        object.addAll(collection);
        collection = this.g;
        int n8 = collection.size();
        object = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            DubsInfo dubsInfo = (DubsInfo)this.g.get(i8);
            boolean bl = dubsInfo.isSelected();
            if (!bl) continue;
            this.j = i8;
            break;
        }
    }

    public c h0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = c.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        object2 = this.g;
        object = new com.transsion.subtitle.adapter.a((List)object2);
        object2 = new a(this, (com.transsion.subtitle.adapter.a)object);
        ((BaseQuickAdapter)object).w1((d)object2);
        this.i = object;
        object = (c)this.getMViewBinding();
        if (object != null && (object = ((c)object).b) != null) {
            Context context = ((View)object).getContext();
            object2 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.i;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    public final void j0(b b9) {
        this.k = b9;
    }

    public void lazyLoadData() {
    }
}

