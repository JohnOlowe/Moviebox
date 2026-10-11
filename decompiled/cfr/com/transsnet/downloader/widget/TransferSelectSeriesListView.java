/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.x0;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.widget.TransferSelectSeriesListView$a;
import com.transsnet.downloader.widget.q0;
import com.transsnet.downloader.widget.r0;
import com.transsnet.downloader.widget.s0;
import com.transsnet.downloader.widget.t0;
import com.transsnet.downloader.widget.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import lg.a$a;
import p6.d;
import py.l1;

public final class TransferSelectSeriesListView
extends FrameLayout {
    private final String a;
    private final l1 b;
    private final DownloadViewModel c;
    private x0 d;
    private int e;
    private DownloadBean f;

    public TransferSelectSeriesListView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public TransferSelectSeriesListView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public TransferSelectSeriesListView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "TransferSelect-series";
        object = this.getContext();
        int n9 = R$layout.view_transfer_series_list;
        View.inflate((Context)object, n9, this);
        object = l1.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
        object2 = this.getContext();
        Intrinsics.f(object2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object2 = (FragmentActivity)object2;
        object = new v0((y0)object2);
        this.c = object = (DownloadViewModel)((v0)object).a(DownloadViewModel.class);
        int n10 = R$color.black_50;
        this.setBackgroundResource(n10);
        this.i();
        this.f();
        this.k();
    }

    public static /* synthetic */ void a(TransferSelectSeriesListView transferSelectSeriesListView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TransferSelectSeriesListView.j(transferSelectSeriesListView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void b(TransferSelectSeriesListView transferSelectSeriesListView, View view) {
        TransferSelectSeriesListView.g(transferSelectSeriesListView, view);
    }

    public static /* synthetic */ Unit c(TransferSelectSeriesListView transferSelectSeriesListView, DownloadBean downloadBean) {
        return TransferSelectSeriesListView.l(transferSelectSeriesListView, downloadBean);
    }

    public static /* synthetic */ Unit d(TransferSelectSeriesListView transferSelectSeriesListView, Integer n8) {
        return TransferSelectSeriesListView.m(transferSelectSeriesListView, n8);
    }

    public static /* synthetic */ void e(TransferSelectSeriesListView transferSelectSeriesListView, View view) {
        TransferSelectSeriesListView.h(transferSelectSeriesListView, view);
    }

    private final void f() {
        View view = this.b.c;
        View.OnClickListener onClickListener = new q0(this);
        view.setOnClickListener(onClickListener);
        view = this.b.f;
        onClickListener = new r0(this);
        view.setOnClickListener(onClickListener);
    }

    private static final void g(TransferSelectSeriesListView transferSelectSeriesListView, View view) {
        jg.c.g(transferSelectSeriesListView);
    }

    private static final void h(TransferSelectSeriesListView transferSelectSeriesListView, View view) {
        jg.c.g(transferSelectSeriesListView);
    }

    private final void i() {
        RecyclerView recyclerView = this.b.d;
        Object object = recyclerView.getContext();
        Object object2 = new NpaLinearLayoutManager((Context)object);
        recyclerView.setLayoutManager((RecyclerView$m)object2);
        object = new ArrayList();
        this.d = object2 = new x0((List)object);
        object = new s0(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        recyclerView.setAdapter((RecyclerView$Adapter)object2);
    }

    private static final void j(TransferSelectSeriesListView transferSelectSeriesListView, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof DownloadBean;
        object = bl ? (DownloadBean)object : null;
        transferSelectSeriesListView.o((DownloadBean)object, view, n8);
    }

    private final void k() {
        b0 b02 = this.c.b0();
        Context context = this.getContext();
        Object object = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(context, (String)object);
        context = (FragmentActivity)context;
        Object object2 = new t0(this);
        TransferSelectSeriesListView$a transferSelectSeriesListView$a = new TransferSelectSeriesListView$a((Function1)object2);
        b02.j((u)((Object)context), transferSelectSeriesListView$a);
        b02 = this.c.k0();
        context = this.getContext();
        Intrinsics.f(context, (String)object);
        context = (FragmentActivity)context;
        object = new u0(this);
        object2 = new TransferSelectSeriesListView$a((Function1)object);
        b02.j((u)((Object)context), (c0)object2);
    }

    private static final Unit l(TransferSelectSeriesListView transferSelectSeriesListView, DownloadBean downloadBean) {
        transferSelectSeriesListView.f = downloadBean;
        Intrinsics.e(downloadBean);
        transferSelectSeriesListView.setDataList(downloadBean);
        return Unit.a;
    }

    private static final Unit m(TransferSelectSeriesListView transferSelectSeriesListView, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        transferSelectSeriesListView.e = n9 = n8.intValue();
        return Unit.a;
    }

    private final boolean n(DownloadBean iterator) {
        boolean bl = true;
        if (iterator != null && (iterator = ((DownloadBean)((Object)iterator)).getSeriesList()) != null) {
            boolean bl2;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl2 = iterator.hasNext()) {
                DownloadBean downloadBean = (DownloadBean)iterator.next();
                bl2 = downloadBean.isCheck();
                if (bl2) continue;
                bl = false;
            }
        }
        return bl;
    }

    private final void o(DownloadBean downloadBean, View object, int n8) {
        Object object2;
        int n9;
        Object object3;
        boolean bl;
        Object object4;
        Object object5;
        int n10;
        Object object6 = com.transsion.baseui.util.c.a;
        int n11 = ((View)object).getId();
        long l8 = 500L;
        if ((n11 = (int)(((com.transsion.baseui.util.c)object6).a(n11, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = this.c.a0();
        object6 = "status_send";
        ((b0)object).q(object6);
        object = this.c;
        int n12 = this.e;
        object = ((DownloadViewModel)object).f0(n12);
        if (object == null || (object = (List)((LiveData)object).f()) == null) {
            object = new ArrayList();
        }
        n12 = 0;
        object6 = null;
        int n13 = 1;
        if (downloadBean != null && (n10 = downloadBean.isCheck()) == n13) {
            Object object7;
            n10 = 0;
            object5 = null;
            downloadBean.setCheck(false);
            object4 = this.f;
            if (object4 != null && (object4 = ((DownloadBean)object4).getSeriesList()) != null) {
                object4 = ((Iterable)object4).iterator();
                while (bl = object4.hasNext()) {
                    object7 = object3 = object4.next();
                    object7 = (DownloadBean)object3;
                    n9 = ((DownloadBean)object7).isCheck() ? 1 : 0;
                    if (n9 == 0) continue;
                    object6 = object3;
                    break;
                }
                if ((object6 = (DownloadBean)object6) != null) {
                    n13 = 0;
                    object2 = null;
                }
            }
            if ((object6 = this.f) != null) {
                ((DownloadBean)object6).setSeriesAllCheck(false);
            }
            if (n13 != 0) {
                object6 = this.f;
                if (object6 != null) {
                    ((DownloadBean)object6).setCheck(false);
                }
                object4 = lg.a.a;
                object3 = this.a;
                int n14 = 4;
                object7 = "onItemCheckClick \u6240\u6709\u90fd\u88ab\u53d6\u6d88\uff0c\u79fb\u9664\u6574\u4e2a\u6570\u636e";
                a$a.f((a$a)object4, (String)object3, (String)object7, false, n14, null);
                object6 = object;
                object6 = (Collection)object;
                object2 = this.f;
                TypeIntrinsics.a(object6).remove(object2);
                object6 = this.c;
                n13 = this.e;
                object6 = ((DownloadViewModel)object6).f0(n13);
                if (object6 != null) {
                    ((b0)object6).q(object);
                }
            }
        } else {
            object5 = this.f;
            if (object5 != null) {
                ((DownloadBean)object5).setCheck(n13 != 0);
            }
            if (downloadBean != null) {
                downloadBean.setCheck(n13 != 0);
            }
            if (downloadBean != null) {
                object2 = object;
                object2 = ((Iterable)object).iterator();
                while (n10 = object2.hasNext()) {
                    boolean bl2;
                    object4 = object5 = object2.next();
                    object4 = ((DownloadBean)object5).getSubjectId();
                    object3 = this.f;
                    if (object3 != null) {
                        object3 = ((DownloadBean)object3).getSubjectId();
                    } else {
                        bl = false;
                        object3 = null;
                    }
                    if (!(bl2 = Intrinsics.c(object4, object3))) continue;
                    object6 = object5;
                    break;
                }
                if (object6 == null) {
                    object2 = lg.a.a;
                    object5 = this.a;
                    n9 = 4;
                    object4 = "onItemCheckClick \u5f53\u524d\u4e0d\u5728livedata\u4e2d";
                    bl = false;
                    object3 = null;
                    a$a.f((a$a)object2, (String)object5, (String)object4, false, n9, null);
                    object6 = this.f;
                    if (object6 != null) {
                        object.add(object6);
                    }
                }
                object6 = this.f;
                if (object6 != null) {
                    n13 = this.n((DownloadBean)object6);
                    ((DownloadBean)object6).setSeriesAllCheck(n13 != 0);
                }
                object6 = this.c;
                n13 = this.e;
                if ((object6 = ((DownloadViewModel)object6).f0(n13)) != null) {
                    ((b0)object6).q(object);
                }
            }
        }
        object2 = lg.a.a;
        object5 = this.a;
        n12 = object.size();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("onItemCheckClick selectedList size:");
        ((StringBuilder)object4).append(n12);
        object4 = ((StringBuilder)object4).toString();
        n9 = 4;
        bl = false;
        object3 = null;
        a$a.f((a$a)object2, (String)object5, (String)object4, false, n9, null);
        object6 = this.c.i0();
        object2 = this.f;
        ((b0)object6).q(object2);
        object6 = this.c.h0();
        object2 = DownloadUtil.a;
        n11 = ((DownloadUtil)object2).w((List)object);
        object = n11;
        ((b0)object6).q(object);
        object = this.d;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n8, downloadBean);
        }
    }

    private final void setDataList(DownloadBean object) {
        Object object2 = lg.a.a;
        String string2 = this.a;
        int n8 = ((DownloadBean)object).getSeriesList().size();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "setDataList size:";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        String string4 = stringBuilder.toString();
        int n9 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string2, string4, false, n9, null);
        object2 = this.b.e;
        string2 = ((DownloadBean)object).getTitleName();
        ((TextView)object2).setText(string2);
        object2 = this.d;
        if (object2 != null) {
            object = ((DownloadBean)object).getSeriesList();
            ((BaseQuickAdapter)object2).n1((Collection)object);
        }
    }

    public final void setVisibilityWitchAnima(boolean bl) {
    }
}

