/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot.adapter;

import ak.k;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.f;
import com.transsion.search.fragment.hot.adapter.b;
import com.transsion.search.widget.d;
import com.transsion.search.widget.d$a;
import ej.f$a;
import ej.f$b;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oh.h;
import r6.i;

public final class c
extends BaseQuickAdapter
implements i {
    private final String F;
    private final int G;
    private final String H;
    private final boolean I;

    public c(String string2, int n8, String string3) {
        boolean bl;
        Intrinsics.h(string2, "parentCategory");
        Intrinsics.h(string3, "sugSource");
        int n9 = R$layout.provider_result_group;
        super(n9, null, 2, null);
        this.F = string2;
        this.G = n8;
        this.H = string3;
        this.I = bl = ak.h.a.a();
    }

    public static /* synthetic */ void B1(c c9, GroupInfo groupInfo, View view) {
        c.D1(c9, groupInfo, view);
    }

    private static final void D1(c c9, GroupInfo groupInfo, View view) {
        c9.E1(groupInfo);
    }

    private final void E1(GroupInfo object) {
        Object object2 = d.a;
        int n8 = this.g0(object);
        String string2 = this.F;
        int n9 = this.G;
        boolean bl = this.I;
        String string3 = this.H;
        Object object3 = object;
        ((d$a)object2).m((GroupInfo)object, n8, string2, n9, bl, string3);
        object2 = this.getContext();
        boolean bl2 = object2 instanceof Activity;
        if (bl2) {
            object2 = this.getContext();
            object3 = "null cannot be cast to non-null type android.app.Activity";
            Intrinsics.f(object2, (String)object3);
            object2 = (Activity)object2;
            bl2 = KeyboardUtils.g((Activity)object2);
            if (bl2) {
                object2 = this.getContext();
                Intrinsics.f(object2, (String)object3);
                object2 = (Activity)object2;
                KeyboardUtils.d((Activity)object2);
            }
        }
        object2 = TheRouter.c("/room/detail");
        object = ((GroupInfo)object).getGroupId();
        object = ((Navigator)object2).K("id", (String)object);
        object2 = this.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    protected void C1(BaseViewHolder object, GroupInfo groupInfo) {
        int n8;
        b b9 = null;
        int n9 = 1;
        Intrinsics.h(object, "holder");
        Intrinsics.h(groupInfo, "item");
        int n10 = R$id.search_result_provider_group_cover;
        Object object2 = (ShapeableImageView)((BaseViewHolder)object).getView(n10);
        Iterator iterator = ((View)object2).getLayoutParams();
        Intrinsics.f(iterator, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        iterator = (ConstraintLayout$b)((Object)iterator);
        Object object3 = h.a;
        Object object4 = ((View)object2).getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object4, string2);
        int n11 = 0x41400000;
        float f9 = 12.0f;
        int n12 = ((h)object3).a((Context)object4, f9);
        ((ViewGroup.MarginLayoutParams)((Object)iterator)).setMarginStart(n12);
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)((Object)iterator));
        iterator = ej.f.a;
        object3 = this.getContext();
        iterator = ((f$a)((Object)iterator)).m((Context)object3);
        object3 = groupInfo.getCover().getUrl();
        object4 = "";
        if (object3 == null) {
            object3 = object4;
        }
        iterator = ((f$b)((Object)iterator)).g((String)object3);
        object3 = groupInfo.getCover().getThumbnail();
        if (object3 != null) {
            object4 = object3;
        }
        iterator = ((f$b)((Object)iterator)).l((String)object4);
        float f10 = 50.0f;
        n12 = a0.a(f10);
        iterator = ((f$b)((Object)iterator)).m(n12);
        ((f$b)((Object)iterator)).d((ImageView)object2);
        n10 = this.g0(groupInfo);
        n8 = n10 != 0 ? (n10 != n9 ? (n10 != (n8 = 2) ? R$drawable.bg_hot_subject_no4 : R$drawable.bg_hot_subject_no3) : R$drawable.bg_hot_subject_no2) : R$drawable.bg_hot_subject_no1;
        n12 = R$id.search_result_provider_group_index_text;
        ((BaseViewHolder)object).setVisible(n12, n9 != 0);
        n12 = R$id.search_result_provider_group_index_text;
        ((BaseViewHolder)object).setBackgroundResource(n12, n8);
        n8 = R$id.search_result_provider_group_index_text;
        object2 = String.valueOf(n10 + n9);
        ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
        n10 = R$id.search_result_provider_group_title;
        iterator = groupInfo.getName();
        ((BaseViewHolder)object).setText(n10, (CharSequence)((Object)iterator));
        object2 = groupInfo.getUserCount();
        if (object2 != null) {
            long l8 = (Long)object2;
            object2 = k.d(l8);
        } else {
            n10 = 0;
            object2 = null;
        }
        iterator = this.getContext();
        n12 = R$string.members;
        if (object2 == null) {
            object2 = "0";
        }
        object4 = new Object[n9];
        object4[0] = object2;
        object2 = ((Context)((Object)iterator)).getString(n12, (Object[])object4);
        Intrinsics.g(object2, "getString(...)");
        n8 = R$id.search_result_provider_group_member;
        ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
        object2 = new SpannableStringBuilder();
        iterator = groupInfo.getTags();
        if (iterator != null) {
            int n13;
            iterator = ((Iterable)((Object)iterator)).iterator();
            n12 = 0;
            object3 = null;
            f10 = 0.0f;
            while ((n13 = iterator.hasNext()) != 0) {
                object4 = iterator.next();
                n11 = n12 + 1;
                if (n12 < 0) {
                    CollectionsKt.u();
                }
                object4 = (String)object4;
                ((SpannableStringBuilder)object2).append((CharSequence)object4);
                object4 = groupInfo.getTags();
                if (object4 != null) {
                    n13 = object4.size();
                } else {
                    n13 = 0;
                    object4 = null;
                }
                if (n12 < (n13 -= n9)) {
                    ((SpannableStringBuilder)object2).append("\ufffc");
                    object3 = f.b(this.getContext());
                    n13 = ((SpannableStringBuilder)object2).length() - n9;
                    int n14 = ((SpannableStringBuilder)object2).length();
                    int n15 = 33;
                    ((SpannableStringBuilder)object2).setSpan(object3, n13, n14, n15);
                }
                n12 = n11;
            }
        }
        if ((n8 = object2.length()) > 0) {
            n8 = R$id.search_result_provider_group_des;
            ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
            n10 = R$id.search_result_provider_group_des;
            ((BaseViewHolder)object).setVisible(n10, n9 != 0);
        } else {
            n10 = R$id.search_result_provider_group_des;
            ((BaseViewHolder)object).setGone(n10, n9 != 0);
        }
        n9 = R$id.search_result_provider_group_arrow;
        ((BaseViewHolder)object).setVisible(n9, false);
        object = ((RecyclerView$b0)object).itemView;
        b9 = new b(this, groupInfo);
        ((View)object).setOnClickListener(b9);
    }
}

