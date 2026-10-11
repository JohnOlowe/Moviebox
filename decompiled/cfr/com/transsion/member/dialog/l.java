/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.memberapi.MemberRights;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class l
extends BaseQuickAdapter {
    public static final int G = 8;
    private final int F;

    public l(List list2) {
        int n8;
        int n9 = R$layout.item_dialog_fragment_member_guide_adapter_layout;
        super(n9, list2);
        this.F = n8 = a0.a(36.0f);
    }

    protected void B1(BaseViewHolder baseViewHolder, MemberRights object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        int n8 = R$id.ivMemberRightIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView)baseViewHolder.getView(n8);
        Object object2 = f.a;
        Object object3 = this.getContext();
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((MemberRights)object).getIcon();
        object2 = ((f$b)object2).g((String)object3);
        int n9 = R$color.black;
        object2 = ((f$b)object2).i(n9);
        n9 = this.F;
        object2 = ((f$b)object2).m(n9);
        n9 = this.F;
        ((f$b)object2).c(n9).d(appCompatImageView);
        n8 = R$id.tvMemberRightTitle;
        object = ((MemberRights)object).getDescription();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

