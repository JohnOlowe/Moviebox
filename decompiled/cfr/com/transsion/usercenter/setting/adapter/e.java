/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.widget.text.GradientTextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

public final class e
extends BaseItemProvider {
    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.user_item_setting;
    }

    /*
     * WARNING - void declaration
     */
    public void y(BaseViewHolder object, b object2) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        int n9 = R$id.tv_title;
        Object object3 = (TnTextView)((BaseViewHolder)object).getView(n9);
        int n10 = ((b)object2).i();
        ((TnTextView)object3).setTextById(n10);
        n9 = R$id.tv_content;
        String string2 = ((b)object2).b();
        object3 = ((BaseViewHolder)object).setText(n9, string2);
        n10 = R$id.progress_bar;
        boolean n11 = ((b)object2).c();
        boolean bl = true;
        boolean bl2 = n11 ^ bl;
        object3 = ((BaseViewHolder)object3).setGone(n10, bl2);
        n10 = R$id.tv_content;
        boolean bl3 = ((b)object2).c();
        ((BaseViewHolder)object3).setGone(n10, bl3);
        n9 = R$id.divider;
        object3 = ((BaseViewHolder)object).getViewOrNull(n9);
        if (object3 != null) {
            n10 = ((b)object2).d() ? 1 : 0;
            c.j((View)object3, n10 != 0);
        }
        n9 = R$id.bgView;
        object3 = ((BaseViewHolder)object).getViewOrNull(n9);
        n10 = 0;
        string2 = null;
        if (object3 != null) {
            void var7_12;
            Integer n12 = ((b)object2).a();
            if (n12 != null) {
                int n13 = n12;
            } else {
                boolean bl4 = false;
                n12 = null;
            }
            ((View)object3).setBackgroundResource((int)var7_12);
        }
        n9 = R$id.tv_tips;
        object = (GradientTextView)((BaseViewHolder)object).getView(n9);
        n9 = ((b)object2).h() ? 1 : 0;
        ((GradientTextView)object).setEnableGradientColor(n9 != 0);
        object3 = this.k().getResources();
        int n14 = R$color.white_60;
        n9 = ((Resources)object3).getColor(n14);
        ((TextView)object).setTextColor(n9);
        object3 = ((b)object2).g();
        if (object3 == null) {
            object3 = "";
        }
        ((TextView)object).setText((CharSequence)object3);
        object2 = ((b)object2).g();
        if (object2 == null || (n8 = object2.length()) <= 0) {
            bl = false;
        }
        if (!bl) {
            n10 = 8;
        }
        ((View)object).setVisibility(n10);
    }
}

