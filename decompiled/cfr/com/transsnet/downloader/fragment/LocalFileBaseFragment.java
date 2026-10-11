/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.b;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.e;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment;
import com.transsnet.downloader.fragment.u6;
import com.transsnet.downloader.fragment.v6;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.viewmodel.a0;
import f.a;
import f.h;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public class LocalFileBaseFragment
extends AllHistoricalPlayRecordFragment {
    private boolean i;
    private final b j;

    public LocalFileBaseFragment() {
        Object object = new h();
        u6 u62 = new u6(this);
        object = this.registerForActivityResult((a)object, u62);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.j = object;
    }

    public static /* synthetic */ void i1(LocalFileBaseFragment localFileBaseFragment, Map map2) {
        LocalFileBaseFragment.k1(localFileBaseFragment, map2);
    }

    public static /* synthetic */ void j1(LocalFileBaseFragment localFileBaseFragment, View view) {
        LocalFileBaseFragment.m1(localFileBaseFragment, view);
    }

    private static final void k1(LocalFileBaseFragment object, Map object2) {
        Intrinsics.h(object2, "result");
        object2 = e.a;
        Context context = ((Fragment)object).requireContext();
        boolean bl = ((e)object2).c(context);
        if (bl) {
            ((PageStatusFragment)object).showLoadingView();
            object = ((AllHistoricalPlayRecordFragment)object).G0();
            ((HistoricalPlayRecordViewModel)object).N();
        } else {
            ((LocalFileBaseFragment)object).l1();
        }
    }

    private final void l1() {
        Object object = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.fragment_no_permission_layout;
        object = ((LayoutInflater)object).inflate(n8, null);
        n8 = R$id.btn;
        Object object2 = (TextView)((View)object).findViewById(n8);
        v6 v62 = new v6(this);
        ((View)object2).setOnClickListener(v62);
        object2 = this.F0();
        if (object2 != null) {
            Intrinsics.e(object);
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    private static final void m1(LocalFileBaseFragment object, View callback) {
        boolean bl;
        callback = ((Fragment)object).getActivity();
        if (callback != null && !(bl = ((Activity)callback).isFinishing()) && !(bl = ((Activity)callback).isDestroyed())) {
            a0 a02 = a0.a;
            boolean bl2 = a02.p((Activity)callback);
            if (bl2) {
                ((LocalFileBaseFragment)object).i = bl2 = true;
                a02.x();
            } else {
                object = ((LocalFileBaseFragment)object).j;
                callback = e.a.a();
                ((b)object).a(callback);
            }
        }
    }

    public View getLoadingView() {
        LayoutInflater layoutInflater = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.adapter_empty_local_file_layout;
        return layoutInflater.inflate(n8, null);
    }

    public void initViewData() {
        super.initViewData();
        a0 a02 = a0.a;
        boolean bl = a02.a();
        if (!bl) {
            this.l1();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.i;
        if (bl) {
            bl = false;
            this.i = false;
            HistoricalPlayRecordViewModel historicalPlayRecordViewModel = this.G0();
            historicalPlayRecordViewModel.N();
        }
    }
}

