/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.a;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.fragment.LocalFileBaseFragment;
import com.transsnet.downloader.fragment.LocalFileSingleTabFragment$a;
import com.transsnet.downloader.fragment.LocalFileSingleTabFragment$b;
import com.transsnet.downloader.fragment.LocalFileSingleTabFragment$initViewModel$1;
import com.transsnet.downloader.fragment.d7;
import com.transsnet.downloader.fragment.e7;
import hj.b;
import java.io.Serializable;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import p6.d;
import py.s;
import r6.f;

public final class LocalFileSingleTabFragment
extends LocalFileBaseFragment {
    public static final LocalFileSingleTabFragment$a m;
    private String k = "";
    private int l;

    static {
        LocalFileSingleTabFragment$a localFileSingleTabFragment$a;
        m = localFileSingleTabFragment$a = new LocalFileSingleTabFragment$a(null);
    }

    public static /* synthetic */ void n1(LocalFileSingleTabFragment localFileSingleTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        LocalFileSingleTabFragment.p1(localFileSingleTabFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void o1(LocalFileSingleTabFragment localFileSingleTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        LocalFileSingleTabFragment.q1(localFileSingleTabFragment, baseQuickAdapter, view, n8);
    }

    private static final void p1(LocalFileSingleTabFragment localFileSingleTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        localFileSingleTabFragment.V0(baseQuickAdapter, view, n8);
    }

    private static final void q1(LocalFileSingleTabFragment localFileSingleTabFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getData().get(n8);
        int n9 = object instanceof HistoricalPlayRecordMultipleEntity;
        object = n9 != 0 ? (HistoricalPlayRecordMultipleEntity)object : null;
        n9 = localFileSingleTabFragment.l;
        localFileSingleTabFragment.Y0((HistoricalPlayRecordMultipleEntity)object, n8, n9);
    }

    public boolean T0() {
        return true;
    }

    public String getEmptyDescText() {
        int n8 = R$string.download_no_local_file_tips_2;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public String getPageName() {
        String string2 = this.k;
        Serializable serializable = Locale.ROOT;
        string2 = string2.toLowerCase((Locale)serializable);
        Intrinsics.g(string2, "toLowerCase(...)");
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("file_manager_tab_");
        ((StringBuilder)serializable).append(string2);
        return ((StringBuilder)serializable).toString();
    }

    public void initViewData() {
        Object object;
        int n8;
        Object object2 = (s)this.getMViewBinding();
        if (object2 != null && (object2 = ((s)object2).d) != null) {
            n8 = 8;
            ((View)object2).setVisibility(n8);
        }
        if ((object2 = this.F0()) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            n8 = 0;
            object = null;
            ((f)object2).z(false);
        }
        if ((object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).b) != null) {
            Object object3 = this.requireContext();
            object = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            int n9 = this.T0();
            object = new a(n9 != 0);
            object3 = new d7(this);
            ((BaseQuickAdapter)object).w1((d)object3);
            n9 = R$id.ivTopRightCornerPoint;
            object3 = new int[]{n9};
            ((BaseQuickAdapter)object).l((int[])object3);
            object3 = new e7(this);
            ((BaseQuickAdapter)object).s1((p6.b)object3);
            this.b1((a)object);
            object = this.F0();
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
            object = new LocalFileSingleTabFragment$b();
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        }
    }

    public void initViewModel() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        LocalFileSingleTabFragment$initViewModel$1 localFileSingleTabFragment$initViewModel$1 = new LocalFileSingleTabFragment$initViewModel$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, localFileSingleTabFragment$initViewModel$1, 3, null);
    }

    public b newLogViewConfig() {
        String string2 = this.getPageName();
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    public void receiveArguments() {
        int n8;
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_download_out_file_tab_name")) == null) {
            object = "";
        }
        this.k = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_position";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.l = n8;
    }
}

