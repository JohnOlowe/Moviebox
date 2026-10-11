/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.TnTextView;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseQuickAdapter {
    private final int F;

    public d(List list2) {
        Intrinsics.h(list2, "datas");
        int n8 = R$layout.adapter_people_playing;
        super(n8, list2);
        int n9 = y.e();
        n8 = y.c();
        n9 = Math.min(n9, n8);
        n8 = a0.a(56.0f);
        this.F = n9 = (n9 - n8) / 4;
    }

    protected void B1(BaseViewHolder object, AhaGameAllGames object2) {
        Object object3;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.item_root;
        Object object4 = (LinearLayoutCompat)((BaseViewHolder)object).getViewOrNull(n8);
        if (object4 != null) {
            int n9;
            object3 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).width = n9 = this.F;
            ((ViewGroup.LayoutParams)object3).height = n9 = -2;
            ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
        if ((object4 = (TnTextView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.tv_name)) != null) {
            object3 = ((AhaGameAllGames)object2).getName();
            ((TnTextView)object4).setTextWithString((CharSequence)object3);
        }
        if ((object = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.iv_cover)) != null) {
            int n10;
            object4 = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object4).width = n10 = this.F;
            ((ViewGroup.LayoutParams)object4).height = n10;
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object4);
            object4 = f.a;
            object3 = ((View)object).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object3, string2);
            object4 = ((f$a)object4).m((Context)object3);
            object2 = ((AhaGameAllGames)object2).getIconPictureLink();
            if (object2 == null) {
                object2 = "";
            }
            object2 = ((f$b)object4).g((String)object2);
            n8 = this.F;
            object2 = ((f$b)object2).m(n8);
            n8 = this.F;
            object2 = ((f$b)object2).c(n8);
            ((f$b)object2).d((ImageView)object);
        }
    }
}

