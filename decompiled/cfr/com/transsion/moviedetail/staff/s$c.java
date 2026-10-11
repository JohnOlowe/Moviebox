/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.helper.a;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.b;
import com.transsion.moviedetail.staff.bean.MovieStaffList;
import com.transsion.moviedetail.staff.s$c$a;
import com.transsion.moviedetail.staff.t;
import com.transsion.moviedetailapi.bean.Staff;
import ig.f;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

final class s$c
extends BaseItemProvider {
    private final String e;
    private final Function2 f;

    public s$c(String string2, Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.e = string2;
        this.f = function2;
    }

    public static /* synthetic */ void y(s$c s$c, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        s$c.z(s$c, baseQuickAdapter, view, n8);
    }

    private static final void z(s$c object, BaseQuickAdapter object2, View hashMap, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(hashMap, "v");
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Staff");
        object2 = (Staff)object2;
        Object object3 = TheRouter.c("/movie/staff");
        String string2 = "staff";
        object3 = ((Navigator)object3).J(string2, (Serializable)object2);
        hashMap = ((View)((Object)hashMap)).getContext();
        int n9 = 2;
        Navigator.x((Navigator)object3, (Context)((Object)hashMap), null, n9, null);
        hashMap = new HashMap<String, String>();
        hashMap.put("module_name", string2);
        object = ((s$c)object).e;
        object3 = "";
        if (object == null) {
            object = object3;
        }
        string2 = "staff_id";
        hashMap.put(string2, (String)object);
        object = ((Staff)object2).getStaffId();
        if (object != null) {
            object3 = object;
        }
        hashMap.put("related_staff_id", (String)object3);
        com.transsion.baselib.helper.a.a.i("staff_info", hashMap);
    }

    public final Function2 A() {
        return this.f;
    }

    public void b(BaseViewHolder object, Object object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        int n8 = R$id.rv;
        object = (RecyclerView)((BaseViewHolder)object).getView(n8);
        n8 = object2 instanceof MovieStaffList;
        if (n8 != 0) {
            float f9;
            Object object4;
            object3 = ((RecyclerView)object).getLayoutManager();
            if (object3 == null) {
                object4 = this.k();
                f9 = 0.0f;
                object3 = new LinearLayoutManager((Context)object4, 0, false);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            }
            if ((n8 = ((RecyclerView)object).getItemDecorationCount()) <= 0) {
                int n9 = 2;
                f9 = 8.0f;
                float f10 = 12.0f;
                object4 = object3;
                object3 = new f(f9, 0.0f, f10, n9, null);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            }
            if ((object3 = ((RecyclerView)object).getAdapter()) == null) {
                if ((object2 = ((MovieStaffList)object2).getItems()) == null) {
                    object2 = Collections.emptyList();
                    object4 = "emptyList(...)";
                    Intrinsics.g(object2, (String)object4);
                }
                object3 = new b((List)object2);
                object2 = new t(this);
                ((BaseQuickAdapter)object3).w1((d)object2);
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
                object2 = new s$c$a(this);
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            }
        }
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.movie_staff_item_related;
    }
}

