/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values.adapter;

import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.R$mipmap;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.StaffType;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.bean.SearchValuesRelatedCollectionEntity;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.search.fragment.values.SearchValuesFragment$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseItemProvider {
    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.item_search_values_staff_layout;
    }

    public void y(BaseViewHolder baseViewHolder, SearchValuesRelatedCollectionEntity serializable) {
        int n8;
        Object object;
        StringBuilder stringBuilder;
        int n9;
        Object object2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(serializable, "item");
        Object object3 = f.a;
        Object object4 = this.k();
        object3 = ((f$a)object3).m((Context)object4);
        object4 = ((SearchValuesRelatedCollectionEntity)serializable).getStaff();
        if (object4 == null || (object4 = ((Staff)object4).getAvatarUrl()) == null) {
            object4 = "";
        }
        object3 = ((f$b)object3).g((String)object4);
        int n10 = R$mipmap.movie_staff_default_avatar;
        object3 = ((f$b)object3).i(n10);
        n10 = R$id.ivCover;
        object4 = (ImageView)baseViewHolder.getView(n10);
        ((f$b)object3).d((ImageView)object4);
        int n11 = R$id.tvTitle;
        object4 = ((SearchValuesRelatedCollectionEntity)serializable).getStaff();
        String string2 = null;
        if (object4 != null) {
            object4 = ((Staff)object4).getName();
        } else {
            n10 = 0;
            object4 = null;
        }
        baseViewHolder.setText(n11, (CharSequence)object4);
        n11 = R$id.tvDes;
        object3 = (AppCompatTextView)baseViewHolder.getViewOrNull(n11);
        if (object3 != null) {
            Object object5;
            int n12;
            object4 = new SpannableStringBuilder();
            object2 = ((SearchValuesRelatedCollectionEntity)serializable).getStaff();
            n9 = 0;
            stringBuilder = null;
            int n13 = 1;
            if (object2 != null && (object2 = ((Staff)object2).getStaffTypes()) != null) {
                object = object2;
                object = ((Iterable)object2).iterator();
                n12 = 0;
                object5 = null;
                while ((n8 = object.hasNext()) != 0) {
                    Object object6 = object.next();
                    int n14 = n12 + 1;
                    if (n12 < 0) {
                        CollectionsKt.u();
                    }
                    object6 = String.valueOf(((StaffType)object6).getName());
                    ((SpannableStringBuilder)object4).append((CharSequence)object6);
                    n8 = object2.size() - n13;
                    if (n12 < n8) {
                        object5 = " \u00b7 ";
                        ((SpannableStringBuilder)object4).append((CharSequence)object5);
                    }
                    n12 = n14;
                }
            }
            object2 = new SpannableStringBuilder();
            object = "  ";
            ((SpannableStringBuilder)object2).append((CharSequence)object);
            object4 = ((SpannableStringBuilder)object4).toString();
            ((SpannableStringBuilder)object2).append((CharSequence)object4);
            n10 = R$drawable.search_suggest_staff;
            int n15 = Build.VERSION.SDK_INT;
            n12 = 29;
            if (n15 >= n12) {
                object5 = ((View)object3).getContext();
                n8 = 2;
                object = new ImageSpan((Context)object5, n10, n8);
            } else {
                object5 = ((View)object3).getContext();
                object = new ImageSpan((Context)object5, n10, n13);
            }
            n10 = 34;
            ((SpannableStringBuilder)object2).setSpan(object, 0, n13, n10);
            ((TextView)object3).setText((CharSequence)object2);
        }
        n11 = R$id.tvWorks;
        object4 = ((SearchValuesRelatedCollectionEntity)serializable).getStaff();
        if (object4 != null) {
            object4 = ((Staff)object4).getSubjectNum();
        } else {
            n10 = 0;
            object4 = null;
        }
        object2 = this.k();
        n9 = R$string.search_works;
        object2 = ((Context)object2).getString(n9);
        stringBuilder = new StringBuilder();
        stringBuilder.append(object4);
        stringBuilder.append(" ");
        stringBuilder.append((String)object2);
        object4 = stringBuilder.toString();
        baseViewHolder.setText(n11, (CharSequence)object4);
        object2 = SearchValuesFragment.j;
        serializable = ((SearchValuesRelatedCollectionEntity)serializable).getStaff();
        if (serializable != null) {
            string2 = ((Staff)serializable).getStaffId();
        }
        object = string2;
        n8 = baseViewHolder.getBindingAdapterPosition();
        ((SearchValuesFragment$a)object2).d("", "", string2, "", n8, 2);
    }
}

