/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.g;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.toast.core.h;
import com.transsion.share.R$string;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.me.adapter.a;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseItemProvider {
    private static final Unit A(MineNoticeConfig object, View view) {
        Intrinsics.h(view, "it");
        g.a(((MineNoticeConfig)object).getLink());
        object = h.a;
        int n8 = R$string.player_copy_link_success;
        ((h)object).k(n8);
        u.a.b("copy_link");
        return Unit.a;
    }

    public static /* synthetic */ Unit y(MineNoticeConfig mineNoticeConfig, View view) {
        return b.A(mineNoticeConfig, view);
    }

    public int l() {
        return 9;
    }

    public int m() {
        return R$layout.mine_item_bottom_layout;
    }

    public void z(BaseViewHolder object, MeItemInfo object2) {
        int n8;
        int n9;
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        object2 = ((MeItemInfo)object2).getData();
        int n10 = object2 instanceof MineNoticeConfig;
        object2 = n10 != 0 ? (MineNoticeConfig)object2 : null;
        if (object2 == null) {
            return;
        }
        object3 = ((RecyclerView$b0)object).itemView;
        Intrinsics.g(object3, "itemView");
        String string2 = ((MineNoticeConfig)object2).getBottomContent();
        int n11 = 1;
        int n12 = 0;
        if (string2 != null && (n9 = string2.length()) != 0) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = n11;
        }
        int n13 = 8;
        if (n9 == 0) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = n13;
        }
        ((View)object3).setVisibility(n9);
        n10 = R$id.titleTv;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        string2 = ((MineNoticeConfig)object2).getBottomContent();
        ((TextView)object3).setText(string2);
        n10 = R$id.copyTv;
        Object object4 = object = ((BaseViewHolder)object).getView(n10);
        object4 = (TextView)object;
        object = ((MineNoticeConfig)object2).getLink();
        if (object != null && (n8 = object.length()) != 0) {
            n11 = 0;
        }
        if (n11 != 0) {
            n12 = n13;
        }
        ((View)object4).setVisibility(n12);
        a a9 = new a((MineNoticeConfig)object2);
        c.c((View)object4, 0L, a9, 1, null);
    }
}

