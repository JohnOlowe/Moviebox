/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$mipmap;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.me.adapter.g0;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.ButtonInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.ZeroInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class h0
extends BaseItemProvider {
    private final o e;

    public h0() {
        this(null, 1, null);
    }

    public h0(o o8) {
        this.e = o8;
    }

    public /* synthetic */ h0(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    private static final Unit A(ButtonInfo object, h0 h02, MeItemInfo meItemInfo, View object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        if (object != null && (object = ((ButtonInfo)object).getLink()) != null) {
            int n8 = 1;
            string2 = null;
            k.h((String)object, null, n8, null);
        }
        object = u.a;
        object2 = "free_buy";
        ((u)object).b((String)object2);
        object = h02.e;
        if (object != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit y(ButtonInfo buttonInfo, h0 h02, MeItemInfo meItemInfo, View view) {
        return h0.A(buttonInfo, h02, meItemInfo, view);
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.mine_item_vip_layout;
    }

    public void z(BaseViewHolder object, MeItemInfo object2) {
        int n8;
        boolean bl;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = ((MeItemInfo)object2).getData();
        boolean bl2 = object3 instanceof ZeroInfo;
        String string2 = null;
        if (bl2) {
            object3 = (ZeroInfo)object3;
        } else {
            bl = false;
            object3 = null;
        }
        if (object3 == null) {
            return;
        }
        ButtonInfo buttonInfo = ((ZeroInfo)object3).getButton();
        Object object4 = ((RecyclerView$b0)object).itemView;
        Intrinsics.g(object4, "itemView");
        g0 g02 = new g0(buttonInfo, this, (MeItemInfo)object2);
        int n9 = 1;
        long l8 = 0L;
        c.c((View)object4, l8, g02, n9, null);
        int n10 = R$id.titleTv;
        object2 = (TextView)((BaseViewHolder)object).getView(n10);
        object4 = ((ZeroInfo)object3).getTitle();
        ((TextView)object2).setText((CharSequence)object4);
        n10 = R$id.desTv;
        object2 = (TextView)((BaseViewHolder)object).getView(n10);
        object4 = ((ZeroInfo)object3).getSubtitle();
        ((TextView)object2).setText((CharSequence)object4);
        object4 = ((ZeroInfo)object3).getSubtitle();
        if (object4 != null && (n8 = object4.length()) != 0) {
            n8 = 0;
            object4 = null;
        } else {
            n8 = 1;
        }
        int n11 = 8;
        if (n8 == 0) {
            n8 = 0;
            object4 = null;
        } else {
            n8 = n11;
        }
        ((View)object2).setVisibility(n8);
        object2 = f.a;
        object4 = this.k();
        object2 = ((f$a)object2).m((Context)object4);
        object4 = ((ZeroInfo)object3).getIconUrl();
        object2 = ((f$b)object2).g((String)object4);
        n8 = R$mipmap.ic_point_purchase;
        object2 = ((f$b)object2).i(n8);
        n8 = R$id.icIV;
        object4 = (ImageView)((BaseViewHolder)object).getView(n8);
        ((f$b)object2).d((ImageView)object4);
        n10 = R$id.btnTv;
        object2 = (TextView)((BaseViewHolder)object).getView(n10);
        n8 = R$id.arrowIV;
        object = ((BaseViewHolder)object).getView(n8);
        ((View)object2).setVisibility(n11);
        ((View)object).setVisibility(n11);
        bl = ((ZeroInfo)object3).getShowButton();
        if (bl) {
            if (buttonInfo != null) {
                string2 = buttonInfo.getType();
            }
            if (bl = Intrinsics.c(string2, object3 = "TEXT")) {
                object = buttonInfo.getText();
                ((TextView)object2).setText((CharSequence)object);
                ((View)object2).setVisibility(0);
            } else {
                object2 = "ARROW";
                n10 = Intrinsics.c(string2, object2) ? 1 : 0;
                if (n10 != 0) {
                    ((View)object).setVisibility(0);
                }
            }
        }
    }
}

