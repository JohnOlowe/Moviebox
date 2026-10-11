/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.SearchValuesRelatedCollectionEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.suggest.d;
import com.transsion.search.fragment.suggest.d$a;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.search.fragment.values.SearchValuesFragment$a;
import com.transsion.search.fragment.values.adapter.b;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.Intrinsics;

public final class e
extends BaseItemProvider {
    private final int e;
    private final int f;

    public e() {
        int n8;
        this.e = n8 = a0.a(72.0f);
        this.f = n8 = a0.a(96.0f);
    }

    private final String z() {
        Object object = this.g();
        boolean bl = object instanceof b;
        object = bl ? (b)object : null;
        if (object == null || (object = ((b)object).Q1()) == null) {
            object = "";
        }
        return object;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_search_values_vertical_rank_layout;
    }

    public void y(BaseViewHolder baseViewHolder, SearchValuesRelatedCollectionEntity serializable) {
        Intrinsics.h(baseViewHolder, "helper");
        Object object = "item";
        Intrinsics.h(serializable, (String)object);
        int n8 = R$id.tvTitle;
        Object object2 = d.H;
        Object object3 = this.z();
        Object object4 = ((SearchValuesRelatedCollectionEntity)serializable).getVerticalRank();
        String string2 = null;
        object4 = object4 != null ? ((VerticalRank)object4).getTitle() : null;
        object2 = ((d$a)object2).a((String)object3, (String)object4);
        baseViewHolder.setText(n8, (CharSequence)object2);
        n8 = R$id.tvSubTitle;
        object2 = ((SearchValuesRelatedCollectionEntity)serializable).getVerticalRank();
        object2 = object2 != null ? ((VerticalRank)object2).getDescription() : null;
        baseViewHolder.setText(n8, (CharSequence)object2);
        n8 = R$id.ivCover;
        object = (ShapeableImageView)baseViewHolder.getView(n8);
        object2 = ej.f.a;
        object3 = ((SearchValuesRelatedCollectionEntity)serializable).getVerticalRank();
        if (object3 == null || (object3 = ((VerticalRank)object3).getCover()) == null || (object3 = ((Cover)object3).getUrl()) == null) {
            object3 = "";
        }
        int n9 = this.e;
        int n10 = 12;
        Object object5 = object2;
        object3 = f$a.e((f$a)object2, (String)object3, n9, false, false, n10, null);
        object4 = this.k();
        object2 = ((f$a)object2).m((Context)object4).g((String)object3);
        ((f$b)object2).d((ImageView)object);
        object5 = SearchValuesFragment.j;
        serializable = ((SearchValuesRelatedCollectionEntity)serializable).getStaff();
        if (serializable != null) {
            string2 = ((Staff)serializable).getStaffId();
        }
        n10 = baseViewHolder.getBindingAdapterPosition();
        ((SearchValuesFragment$a)object5).d("", "", string2, "", n10, 1);
    }
}

