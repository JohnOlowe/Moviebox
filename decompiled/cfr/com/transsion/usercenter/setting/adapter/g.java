/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.widget.TnTextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.setting.adapter.f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

public final class g
extends BaseItemProvider {
    private static final void B(BaseViewHolder baseViewHolder, View view) {
        int n8 = R$id.llRoot;
        baseViewHolder.getView(n8).performClick();
    }

    public static /* synthetic */ void y(BaseViewHolder baseViewHolder, View view) {
        g.B(baseViewHolder, view);
    }

    public void A(BaseViewHolder object, b b9, List list2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(b9, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.f((BaseViewHolder)object, b9, list2);
        int n8 = R$id.switchBtn;
        object = (SwitchButton)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            boolean bl = b9.f();
            ((SwitchButton)object).setChecked(bl);
        }
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.user_item_switch_setting;
    }

    /*
     * WARNING - void declaration
     */
    public void z(BaseViewHolder object, b object2) {
        int n8;
        void var5_17;
        void var5_12;
        void var5_9;
        int n9;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        int n82 = R$id.tvTitle;
        View view = (TnTextView)((BaseViewHolder)object).getView(n82);
        int bl = ((b)object2).i();
        ((TnTextView)view).setTextById(bl);
        n82 = R$id.tvDes;
        view = (TnTextView)((BaseViewHolder)object).getView(n82);
        Object object3 = ((b)object2).b();
        int n10 = 0;
        if (object3 != null && (n9 = object3.length()) != 0) {
            boolean bl2 = false;
            object3 = null;
        } else {
            boolean bl3 = true;
        }
        int n11 = 8;
        if (var5_9 == false) {
            boolean bl4 = false;
            object3 = null;
        } else {
            int n12 = n11;
        }
        view.setVisibility((int)var5_12);
        int n13 = view.getVisibility();
        if (n13 == 0) {
            object3 = ((b)object2).b();
            ((TextView)view).setText((CharSequence)object3);
        }
        n82 = R$id.divider;
        view = ((BaseViewHolder)object).getView(n82);
        boolean bl5 = ((b)object2).d();
        if (bl5) {
            boolean bl6 = false;
            object3 = null;
        } else {
            int n14 = n11;
        }
        view.setVisibility((int)var5_17);
        n82 = R$id.tvNew;
        view = ((BaseViewHolder)object).getView(n82);
        boolean bl7 = ((b)object2).e();
        if (bl7) {
            n8 = 0;
        }
        view.setVisibility(n8);
        n82 = R$id.switchBtn;
        view = (SwitchButton)((BaseViewHolder)object).getView(n82);
        object3 = new f((BaseViewHolder)object);
        view.setOnClickListener((View.OnClickListener)object3);
        boolean bl8 = ((b)object2).f();
        ((SwitchButton)view).setChecked(bl8);
        n82 = R$id.bgView;
        object = ((BaseViewHolder)object).getViewOrNull(n82);
        if (object != null) {
            if ((object2 = ((b)object2).a()) != null) {
                n10 = (Integer)object2;
            }
            ((View)object).setBackgroundResource(n10);
        }
    }
}

