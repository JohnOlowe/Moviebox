/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.n;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class u
extends BaseQuickAdapter
implements i {
    private Integer F;

    public u() {
        Integer n8;
        int n9 = R$layout.item_item_season_tab;
        super(n9, null, 2, null);
        this.F = n8 = Integer.valueOf(SubjectType.MOVIE.getValue());
    }

    protected void B1(BaseViewHolder object, ResourcesSeason resourcesSeason) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(resourcesSeason, "item");
        object = ((RecyclerView$b0)object).itemView;
        Intrinsics.f(object, "null cannot be cast to non-null type android.widget.TextView");
        object = (TextView)object;
        Object object2 = this.F;
        Object object3 = SubjectType.EDUCATION;
        int n9 = ((SubjectType)((Object)object3)).getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n9) {
            n8 = resourcesSeason.getSe();
            object3 = new StringBuilder();
            String string2 = "Unit ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(n8);
            object2 = ((StringBuilder)object3).toString();
        } else {
            n8 = resourcesSeason.getSe();
            object2 = n.a(n8);
        }
        ((TextView)object).setText((CharSequence)object2);
        boolean bl = resourcesSeason.isSelected();
        ((TextView)object).setSelected(bl);
    }

    protected void C1(BaseViewHolder object, ResourcesSeason object2, List object3) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        String string2 = "payloads";
        Intrinsics.h(object3, string2);
        super.G((BaseViewHolder)object, object2, (List)object3);
        boolean bl = object3.isEmpty();
        if (bl) {
            return;
        }
        int n8 = object3.size() + -1;
        object2 = object3.get(n8);
        boolean bl2 = object2 instanceof Boolean;
        if (bl2) {
            object = ((RecyclerView$b0)object).itemView;
            object3 = "null cannot be cast to non-null type android.widget.TextView";
            Intrinsics.f(object, (String)object3);
            object = (TextView)object;
            object2 = (Boolean)object2;
            boolean bl3 = (Boolean)object2;
            ((TextView)object).setSelected(bl3);
        }
    }

    public final Integer D1() {
        return this.F;
    }

    public final void E1(Integer n8) {
        this.F = n8;
    }
}

