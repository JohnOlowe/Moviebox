/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.preferences;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.m;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.adapter.preferences.a;
import com.transsion.home.bean.HomePreferencesContentItem;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseQuickAdapter {
    public static final int J = 8;
    private final Set F;
    private final boolean G;
    private final int H;
    private final Function0 I;

    public b(Set set, boolean bl, int n8, Function0 function0) {
        Intrinsics.h(set, "selectedIds");
        Intrinsics.h(function0, "onSelectionChanged");
        int n9 = R$layout.item_home_preferences_enter_pop_tag;
        super(n9, null, 2, null);
        this.F = set;
        this.G = bl;
        this.H = n8;
        this.I = function0;
    }

    public /* synthetic */ b(Set set, boolean bl, int n8, Function0 function0, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(set, bl, n8, function0);
    }

    public static /* synthetic */ void B1(b b9, HomePreferencesContentItem homePreferencesContentItem, BaseViewHolder baseViewHolder, View view) {
        b.E1(b9, homePreferencesContentItem, baseViewHolder, view);
    }

    private final void C1(GradientTextView gradientTextView, Context context, boolean bl) {
        int n8 = R$color.white_80;
        n8 = androidx.core.content.b.getColor(context, n8);
        int n9 = R$color.brand_new_gradient_start;
        n9 = androidx.core.content.b.getColor(context, n9);
        int n10 = R$color.brand_new_gradient_center;
        n10 = androidx.core.content.b.getColor(context, n10);
        int n11 = R$color.brand_new_gradient_end;
        int n12 = androidx.core.content.b.getColor(context, n11);
        if (!bl) {
            n9 = n8;
        }
        if (!bl) {
            n10 = n8;
        }
        if (bl) {
            n8 = n12;
        }
        gradientTextView.setGradientColors(n9, n10, n8);
    }

    private static final void E1(b object, HomePreferencesContentItem object2, BaseViewHolder object3, View object4) {
        int n8 = ((b)object).G;
        if (n8 != 0) {
            object3 = ((b)object).F;
            object4 = ((HomePreferencesContentItem)object2).getValue();
            boolean bl = object3.contains(object4);
            if (bl) {
                object3 = ((b)object).F;
                object2 = ((HomePreferencesContentItem)object2).getValue();
                object3.remove(object2);
            } else {
                ((b)object).F.clear();
                object3 = ((b)object).F;
                object2 = ((HomePreferencesContentItem)object2).getValue();
                object3.add(object2);
            }
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        } else {
            object4 = ((b)object).F;
            String string2 = ((HomePreferencesContentItem)object2).getValue();
            n8 = object4.contains(string2);
            if (n8 == 0) {
                int n9;
                n8 = ((b)object).H;
                if (n8 > 0 && (n8 = (object4 = ((b)object).F).size()) >= (n9 = ((b)object).H)) {
                    object2 = ((RecyclerView$b0)object3).itemView.getContext();
                    int n10 = R$string.home_preferences_max_select_tips;
                    object = ((b)object).H;
                    object4 = new Object[]{object};
                    object = ((Context)object2).getString(n10, object4);
                    Intrinsics.g(object, "getString(...)");
                    m.f((String)object);
                    return;
                }
                object4 = ((b)object).F;
                object2 = ((HomePreferencesContentItem)object2).getValue();
                object4.add(object2);
            } else {
                object4 = ((b)object).F;
                object2 = ((HomePreferencesContentItem)object2).getValue();
                object4.remove(object2);
            }
            int n11 = ((RecyclerView$b0)object3).getAdapterPosition();
            ((RecyclerView$Adapter)object).notifyItemChanged(n11);
        }
        ((b)object).I.invoke();
    }

    protected void D1(BaseViewHolder baseViewHolder, HomePreferencesContentItem homePreferencesContentItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(homePreferencesContentItem, "item");
        Object object = this.F;
        Object object2 = homePreferencesContentItem.getValue();
        boolean bl = object.contains(object2);
        baseViewHolder.itemView.setSelected(bl);
        int n8 = R$id.tvTagName;
        object2 = (GradientTextView)baseViewHolder.getView(n8);
        Context context = baseViewHolder.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        this.C1((GradientTextView)object2, context, bl);
        object = homePreferencesContentItem.getName();
        ((TextView)object2).setText((CharSequence)object);
        object = baseViewHolder.itemView;
        object2 = new a(this, homePreferencesContentItem, baseViewHolder);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

