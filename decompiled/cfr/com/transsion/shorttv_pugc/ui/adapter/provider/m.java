/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$s;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.CustomData;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpCustomAdapter;
import com.transsion.shorttv_pugc.ui.adapter.provider.k;
import com.transsion.shorttv_pugc.ui.adapter.provider.l;
import com.transsion.shorttv_pugc.ui.adapter.provider.m$a;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import ds.c;
import dt.a;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class m
extends BaseItemProvider {
    private final String e;
    private final boolean f;
    private final Lazy g;

    public m(String object, boolean bl) {
        Intrinsics.h(object, "pageName");
        this.e = object;
        this.f = bl;
        object = new l();
        this.g = object = LazyKt.b((Function0)object);
    }

    private static final void B(OperateItem operateItem, m m8, BaseQuickAdapter object, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, string2);
        object = operateItem.getCustomData();
        if (object != null && (object = ((CustomData)object).getItems()) != null && (object = (BannerData)object.get(n8)) != null) {
            m8.G((BannerData)object);
            m8.F((BannerData)object, n8, operateItem);
        }
    }

    private static final m$a C() {
        m$a m$a = new m$a();
        return m$a;
    }

    private final m$a D() {
        return (m$a)this.g.getValue();
    }

    private final void E(OperateItem object) {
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
        string3 = this.e;
        ((i)object).D(string3, hashMap);
    }

    private final void F(BannerData object, int n8, OperateItem operateItem) {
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
        object2 = this.e;
        ((i)object).p((String)object2, hashMap);
    }

    private final void G(BannerData object) {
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
                c.j((Uri)object);
            }
        }
    }

    public static /* synthetic */ m$a y() {
        return m.C();
    }

    public static /* synthetic */ void z(OperateItem operateItem, m m8, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        m.B(operateItem, m8, baseQuickAdapter, view, n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void A(BaseViewHolder object, OperateItem operateItem) {
        ShortTvOpCustomAdapter shortTvOpCustomAdapter;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        int n8 = R$id.sub_operation_variable_title;
        Object object2 = (TextView)((BaseViewHolder)object).getView(n8);
        Object object3 = operateItem.getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        n8 = R$id.sub_operation_variable_recycle;
        object = (RecyclerView)((BaseViewHolder)object).getView(n8);
        String string2 = this.e;
        CustomData customData = operateItem.getCustomData();
        object2 = operateItem.getCustomData();
        if (object2 != null && (object2 = ((CustomData)object2).getItems()) != null) {
            object2 = (BannerData)object2.get(0);
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object4 = object2;
        int n9 = this.f;
        int n10 = 1;
        object2 = shortTvOpCustomAdapter;
        shortTvOpCustomAdapter = new ShortTvOpCustomAdapter(0, string2, customData, (BannerData)object4, n9 != 0, n10, null);
        ((RecyclerView)object).setAdapter(shortTvOpCustomAdapter);
        object3 = this.k();
        object2 = new LinearLayoutManager((Context)object3, 0, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        n8 = ((RecyclerView)object).getItemDecorationCount();
        if (n8 == 0) {
            n9 = 2;
            n10 = 0;
            float f9 = 8.0f;
            customData = null;
            float f10 = 12.0f;
            object3 = object2;
            object2 = new com.transsion.shorttv_pugc.base.widget.k(f9, 0.0f, f10, n9, null);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
        if ((n8 = (int)(Intrinsics.c(object2 = ((RecyclerView)object).getRecycledViewPool(), object3 = this.D()) ? 1 : 0)) == 0) {
            object2 = this.D();
            ((RecyclerView)object).setRecycledViewPool((RecyclerView$s)object2);
        }
        object = (object = operateItem.getCustomData()) != null && (object = ((CustomData)object).getItems()) != null ? (Collection)object : new ArrayList();
        shortTvOpCustomAdapter.n1((Collection)object);
        object = new k(operateItem, this);
        shortTvOpCustomAdapter.w1((d)object);
        this.E(operateItem);
    }

    public int l() {
        return ShortTvItemType.CUSTOM_DATA.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_op_custom;
    }
}

