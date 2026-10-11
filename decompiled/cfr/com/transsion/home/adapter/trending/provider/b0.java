/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.adapter.BaseItemBindingProvider;
import com.transsion.home.adapter.trending.provider.a0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.PostItemType;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import gl.j0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import rl.c;

public final class b0
extends BaseItemBindingProvider {
    public static final int h = BaseItemBindingProvider.f;
    private final int g;

    public b0() {
        int n8 = y.e();
        int n9 = dk.a.b(24);
        this.g = n8 -= n9;
    }

    public static /* synthetic */ void A(BaseViewHolder baseViewHolder, OperateItem operateItem, View view) {
        b0.C(baseViewHolder, operateItem, view);
    }

    private static final void C(BaseViewHolder object, OperateItem operateItem, View object2) {
        object2 = c.a;
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        ((c)object2).f(n8, operateItem);
        object = operateItem.getPage();
        if (object == null || (object = ((SingleImagePage)object).getDeepLink()) == null) {
            object = operateItem.getDeepLink();
        }
        if (object != null) {
            int n9 = 1;
            object2 = null;
            k.h((String)object, null, n9, null);
        }
    }

    public void B(j0 object, BaseViewHolder object2, OperateItem object3) {
        int n8;
        Intrinsics.h(object, "binding");
        Intrinsics.h(object2, "helper");
        Intrinsics.h(object3, "item");
        Object object4 = ((j0)object).c;
        Object object5 = ((OperateItem)object3).getTitle();
        ((TextView)object4).setText((CharSequence)object5);
        object4 = ((RecyclerView$b0)object2).itemView;
        object5 = new a0((BaseViewHolder)object2, (OperateItem)object3);
        ((View)object4).setOnClickListener((View.OnClickListener)object5);
        object2 = ((OperateItem)object3).getPage();
        if (object2 != null && (object2 = ((SingleImagePage)object2).getImage()) != null && (object2 = ((Image)object2).getHeight()) != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        object4 = ((OperateItem)object3).getPage();
        int n9 = object4 != null && (object4 = ((SingleImagePage)object4).getImage()) != null && (object4 = ((Image)object4).getWidth()) != null ? (Integer)object4 : 1;
        int n10 = this.g;
        int n11 = n10 * n8;
        float f9 = (float)n11 * 1.0f;
        float f10 = n9;
        f9 /= f10;
        a$a a$a = lg.a.a;
        Object object6 = ((OperateItem)object3).getPage();
        object6 = object6 != null && (object6 = ((SingleImagePage)object6).getImage()) != null ? ((Image)object6).getUrl() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("imgH:");
        charSequence.append(n8);
        charSequence.append(",imgW:");
        charSequence.append(n9);
        charSequence.append(" imageViewHeight:");
        charSequence.append(f9);
        charSequence.append(", imageViewWidth:");
        charSequence.append(n10);
        charSequence.append("\uff0c url:");
        charSequence.append((String)object6);
        charSequence = charSequence.toString();
        int n12 = 4;
        object6 = "SingleImage";
        a$a.f(a$a, (String)object6, (String)charSequence, false, n12, null);
        object2 = ((j0)object).b.getLayoutParams();
        ((ViewGroup.LayoutParams)object2).height = n9 = (int)f9;
        object4 = ((j0)object).b;
        ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object2);
        object2 = ((OperateItem)object3).getPage();
        if (object2 != null && (object2 = ((SingleImagePage)object2).getImage()) != null && (object2 = ((Image)object2).getUrl()) != null) {
            object4 = ej.f.a;
            object5 = ((j0)object).b.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object5, string2);
            object4 = ((f$a)object4).m((Context)object5);
            object2 = ((f$b)object4).g((String)object2);
            object3 = ((OperateItem)object3).getPage();
            if (object3 == null || (object3 = ((SingleImagePage)object3).getImage()) == null || (object3 = ((Image)object3).getThumbnail()) == null) {
                object3 = "";
            }
            object2 = ((f$b)object2).l((String)object3);
            int n13 = this.g;
            object2 = ((f$b)object2).m(n13);
            object = ((j0)object).b;
            object3 = "ivCover";
            Intrinsics.g(object, (String)object3);
            ((f$b)object2).d((ImageView)object);
        }
    }

    public j0 D(LayoutInflater object, ViewGroup viewGroup) {
        Intrinsics.h(object, "inflater");
        Intrinsics.h(viewGroup, "parent");
        object = j0.c(LayoutInflater.from(this.k()), viewGroup, false);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public int l() {
        return PostItemType.SINGLE_IMAGE.ordinal();
    }
}

