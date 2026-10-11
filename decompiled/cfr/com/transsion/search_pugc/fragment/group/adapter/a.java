/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.group.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.h;
import com.transsion.baseui.util.h$a;
import com.transsion.publish.api.GroupBean;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseQuickAdapter
implements i {
    private final int F;
    private final int G;

    public a() {
        this(0, 1, null);
    }

    public a(int n8) {
        super(n8, null, 2, null);
        int n9;
        float f9 = 48.0f;
        this.F = n9 = a0.a(f9);
        this.G = n8 = a0.a(f9);
    }

    public /* synthetic */ a(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_search_group;
        }
        this(n8);
    }

    private final void E1(GroupBean object, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = ((GroupBean)object).getGroupId();
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        String string3 = "group_id";
        hashMap.put(string3, string2);
        string2 = "sequence";
        String string4 = String.valueOf(n8);
        hashMap.put(string2, string4);
        object = ((GroupBean)object).getOps();
        if (object != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        com.transsion.baselib.helper.a.a.a("searchresult", hashMap);
    }

    protected void B1(BaseViewHolder object, GroupBean groupBean) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(groupBean, "item");
        int n8 = R$id.tv_name;
        Object object2 = groupBean.getName();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
        n8 = R$id.tv_des;
        object2 = h.a;
        Object object3 = groupBean.getUserCount();
        object2 = ((h$a)object2).a((String)object3);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" checkin");
        object2 = ((StringBuilder)object3).toString();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
        n8 = R$id.iv_select;
        int n9 = groupBean.getSelect();
        ((BaseViewHolder)object).setVisible(n8, n9 != 0);
        Object object4 = ((RecyclerView$b0)object).itemView.getContext();
        object = ((RecyclerView$b0)object).itemView;
        n9 = R$id.iv_avatar;
        object = (ImageView)((View)object).findViewById(n9);
        object2 = groupBean.getAvatar();
        if (object2 != null) {
            object3 = f.a;
            Intrinsics.e(object4);
            object4 = ((f$a)object3).m((Context)object4).g((String)object2);
            n9 = R$color.cl34_ff;
            object4 = ((f$b)object4).i(n9);
            n9 = this.F;
            object4 = ((f$b)object4).m(n9);
            n9 = this.G;
            object4 = ((f$b)object4).c(n9);
            Intrinsics.e(object);
            ((f$b)object4).d((ImageView)object);
        }
        int n10 = this.g0(groupBean);
        this.E1(groupBean, n10);
    }

    public final int C1() {
        return this.G;
    }

    public final int D1() {
        return this.F;
    }
}

