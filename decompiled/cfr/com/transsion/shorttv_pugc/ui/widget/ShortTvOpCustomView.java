/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.k;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.CustomData;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpCustomAdapter;
import com.transsion.shorttv_pugc.ui.widget.n;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import ds.c;
import dt.a;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class ShortTvOpCustomView
extends ConstraintLayout {
    private final String a;
    private final OperateItem b;
    private final int c;
    private final boolean d;
    private final ms.i e;
    private ShortTvOpCustomAdapter f;

    public ShortTvOpCustomView(String string2, OperateItem operateItem, int n8, boolean bl, Context context) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, null);
    }

    public ShortTvOpCustomView(String string2, OperateItem operateItem, int n8, boolean bl, Context context, AttributeSet attributeSet) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, attributeSet, 0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public ShortTvOpCustomView(String string2, OperateItem operateItem, int n8, boolean n9, Context context, AttributeSet attributeSet, int n10) {
        ShortTvOpCustomAdapter shortTvOpCustomAdapter;
        ShortTvOpCustomView shortTvOpCustomView = this;
        OperateItem operateItem2 = operateItem;
        Context context2 = context;
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        Object object = attributeSet;
        super(context, attributeSet, n10);
        this.a = string2;
        this.b = operateItem;
        int n11 = n8;
        this.c = n8;
        int n12 = n9;
        this.d = n9;
        n11 = R$layout.short_tv_op_custom;
        View.inflate(context, n11, this);
        object = ms.i.a(this);
        Intrinsics.g(object, "bind(...)");
        this.e = object;
        Object object2 = ((ms.i)object).c;
        Object object3 = operateItem.getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        RecyclerView recyclerView = ((ms.i)object).b;
        Intrinsics.g(recyclerView, "subOperationVariableRecycle");
        object3 = operateItem.getCustomData();
        object = operateItem.getCustomData();
        if (object != null && (object = ((CustomData)object).getItems()) != null) {
            object = (BannerData)object.get(0);
        } else {
            n11 = 0;
            object = null;
        }
        ArrayList arrayList = object;
        int n13 = 1;
        object2 = null;
        object = shortTvOpCustomAdapter;
        n12 = n9;
        shortTvOpCustomView.f = shortTvOpCustomAdapter = new ShortTvOpCustomAdapter(0, string2, (CustomData)object3, (BannerData)((Object)arrayList), n9 != 0, n13, null);
        recyclerView.setAdapter(shortTvOpCustomAdapter);
        object = new LinearLayoutManager(context2, 0, false);
        recyclerView.setLayoutManager((RecyclerView$m)object);
        n11 = recyclerView.getItemDecorationCount();
        if (n11 == 0) {
            n12 = 2;
            n13 = 0;
            float f9 = 8.0f;
            object3 = null;
            float f10 = 12.0f;
            object2 = object;
            object = new k(f9, 0.0f, f10, n12, null);
            recyclerView.addItemDecoration((RecyclerView$l)object);
        }
        object = (object = operateItem.getCustomData()) != null && (object = ((CustomData)object).getItems()) != null ? (Collection)object : new ArrayList();
        shortTvOpCustomAdapter.n1((Collection)object);
        object = new n(this);
        shortTvOpCustomAdapter.w1((d)object);
        this.j(operateItem2);
    }

    public static /* synthetic */ void h(ShortTvOpCustomView shortTvOpCustomView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvOpCustomView.i(shortTvOpCustomView, baseQuickAdapter, view, n8);
    }

    private static final void i(ShortTvOpCustomView shortTvOpCustomView, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, string2);
        object = shortTvOpCustomView.b.getCustomData();
        if (object != null && (object = ((CustomData)object).getItems()) != null && (object = (BannerData)object.get(n8)) != null) {
            shortTvOpCustomView.l((BannerData)object);
            object2 = shortTvOpCustomView.b;
            shortTvOpCustomView.k((BannerData)object, n8, (OperateItem)object2);
        }
    }

    private final void j(OperateItem object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "browse_custom";
        hashMap.put("event_type", string2);
        String string3 = "";
        if (object == null || (string2 = ((OperateItem)object).getTitle()) == null) {
            string2 = string3;
        }
        String string4 = "title";
        hashMap.put(string4, string2);
        if (object != null && (string2 = ((OperateItem)object).getOpId()) != null) {
            string3 = string2;
        }
        string2 = "opId";
        hashMap.put(string2, string3);
        if (object != null) {
            ShortTvExtKt.a((OperateItem)object, hashMap);
        }
        object = i.a;
        string3 = this.a;
        ((i)object).D(string3, hashMap);
    }

    private final void k(BannerData object, int n8, OperateItem operateItem) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "click_custom_item";
        hashMap.put("event_type", string2);
        String string3 = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(string3, object2);
        object2 = operateItem.getCustomData();
        if (object2 != null) {
            n8 = ((CustomData)object2).getRowCount();
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string3 = "rowCount";
        hashMap.put(string3, object2);
        if (object != null) {
            ShortTvExtKt.b((BannerData)object, hashMap);
        }
        ShortTvExtKt.a(operateItem, hashMap);
        object = i.a;
        object2 = this.a;
        ((i)object).p((String)object2, hashMap);
    }

    private final void l(BannerData object) {
        String string2 = ((BannerData)object).getDeepLink();
        if (string2 != null) {
            a a9 = dt.a.a;
            object = ((BannerData)object).getOps();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            string2 = "&module_name=opt_custom&ops=";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = Uri.parse(stringBuilder.toString());
            object = a9.a((Uri)object);
            if (object != null) {
                ds.c.j((Uri)object);
            }
        }
    }

    public final void updateData(OperateItem collection) {
        Intrinsics.h(collection, "item");
        Object object = this.f;
        if (object != null) {
            ((ShortTvOpCustomAdapter)object).D1((OperateItem)((Object)collection));
        }
        object = this.e.c;
        String string2 = ((OperateItem)((Object)collection)).getTitle();
        ((TextView)object).setText(string2);
        object = this.f;
        if (object != null) {
            collection = (collection = ((OperateItem)((Object)collection)).getCustomData()) != null && (collection = ((CustomData)((Object)collection)).getItems()) != null ? (Collection)collection : new Collection();
            ((BaseQuickAdapter)object).n1(collection);
        }
    }
}

