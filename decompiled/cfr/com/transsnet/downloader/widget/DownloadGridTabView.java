/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.util.c;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.widget.d;
import com.transsnet.downloader.widget.e;
import com.transsnet.downloader.widget.f;
import ig.a;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import py.v0;

public final class DownloadGridTabView
extends FrameLayout {
    private final v0 a;
    private d b;
    private int c;
    private Function2 d;

    public DownloadGridTabView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadGridTabView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadGridTabView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object = this.getContext();
        int n9 = R$layout.layout_download_grid_tab;
        View.inflate((Context)object, n9, this);
        object = v0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object2 = new d();
        Object object3 = new f((d)object2, this);
        ((BaseQuickAdapter)object2).w1((p6.d)object3);
        this.b = object2;
        object = ((v0)object).b;
        object3 = ((View)object).getContext();
        object2 = new NpaGridLayoutManager((Context)object3, 4);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        n8 = 8;
        int n10 = dk.a.b(n8);
        n8 = dk.a.b(n8);
        object2 = new a(n10, n8, 0, 0);
        ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        object2 = this.b;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
    }

    public static /* synthetic */ void a(d d9, DownloadGridTabView downloadGridTabView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadGridTabView.c(d9, downloadGridTabView, baseQuickAdapter, view, n8);
    }

    private final void b(int n8, e e9) {
        Boolean bl;
        int n9;
        Object object = this.b.getData();
        int n10 = object.size();
        if (n10 > (n9 = this.c)) {
            object = (e)this.b.getItem(n9);
            bl = null;
            ((e)object).c(false);
            object = this.b;
            n9 = this.c;
            Boolean bl2 = Boolean.FALSE;
            ((RecyclerView$Adapter)object).notifyItemChanged(n9, bl2);
        }
        if ((n10 = (object = this.b.getData()).size()) > n8) {
            this.c = n8;
            n10 = 1;
            e9.c(n10 != 0);
            object = this.b;
            bl = Boolean.TRUE;
            ((RecyclerView$Adapter)object).notifyItemChanged(n8, bl);
        }
        if ((object = this.d) != null) {
            Integer n11 = n8;
            object.invoke(n11, e9);
        }
    }

    private static final void c(d object, DownloadGridTabView downloadGridTabView, BaseQuickAdapter object2, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        Intrinsics.h(view, "view");
        object2 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 500L;
        boolean bl = ((c)object2).a(n9, l8);
        if (bl) {
            return;
        }
        object = (e)((BaseQuickAdapter)object).getItem(n8);
        downloadGridTabView.b(n8, (e)object);
    }

    public final void setDataList(List collection) {
        int n8;
        Object object;
        block3: {
            boolean bl;
            Intrinsics.h(collection, "dataList");
            object = collection.iterator();
            n8 = 0;
            while (bl = object.hasNext()) {
                e e9 = (e)object.next();
                bl = e9.b();
                if (!bl) {
                    ++n8;
                    continue;
                }
                break block3;
            }
            n8 = -1;
        }
        this.c = n8;
        if (n8 < 0) {
            this.c = 0;
        }
        object = this.b;
        collection = collection;
        ((BaseQuickAdapter)object).n1(collection);
    }

    public final void setItemClickCallback(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.d = function2;
    }
}

