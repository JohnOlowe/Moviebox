/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.StaffType;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.profile.see.adapter.c;
import com.transsion.usercenter.profile.see.bean.ProfileSeeStaffItem;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class a$c
extends BaseItemProvider {
    private final int e;
    private final int f;

    public a$c() {
        int n8;
        this.e = n8 = a0.a(72.0f);
        this.f = n8 = a0.a(98.0f);
    }

    private final void A(BaseViewHolder baseViewHolder, ProfileSeeStaffItem profileSeeStaffItem) {
        int n8 = R$id.jumpTv;
        View view = (ImageView)baseViewHolder.getView(n8);
        int n9 = com.tn.lib.widget.R$mipmap.ic_btn_arrow_transparent;
        ((ImageView)view).setImageResource(n9);
        view = baseViewHolder.itemView;
        c c9 = new c(profileSeeStaffItem, baseViewHolder);
        view.setOnClickListener(c9);
    }

    private static final void B(ProfileSeeStaffItem object, BaseViewHolder object2, View object3) {
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object3).getId();
        long l8 = 1000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) == 0) {
            object3 = TheRouter.c("/movie/staff");
            object = ((Navigator)object3).J("staff", (Serializable)object);
            object2 = ((RecyclerView$b0)object2).itemView.getContext();
            n8 = 2;
            c9 = null;
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
    }

    private final void C(BaseViewHolder object, ProfileSeeStaffItem object2) {
        int n8;
        int n9;
        int n10 = R$id.coverIv;
        Object object3 = (ImageView)((BaseViewHolder)object).getView(n10);
        Object object4 = ej.f.a;
        Object object5 = ((View)object3).getContext();
        Intrinsics.g(object5, "getContext(...)");
        object4 = ((f$a)object4).m((Context)object5);
        object5 = ((Staff)object2).getAvatarUrl();
        String string2 = "";
        if (object5 == null) {
            object5 = string2;
        }
        object4 = ((f$b)object4).g((String)object5);
        int n11 = R$mipmap.profile_staff_default_avatar;
        object4 = ((f$b)object4).i(n11);
        n11 = this.e;
        object4 = ((f$b)object4).m(n11);
        n11 = this.f;
        ((f$b)object4).c(n11).d((ImageView)object3);
        n10 = R$id.nameTv;
        object4 = ((Staff)object2).getName();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        n10 = R$id.maskTv;
        object3 = ((BaseViewHolder)object).getView(n10);
        int n12 = 8;
        ((View)object3).setVisibility(n12);
        n10 = R$id.tagTv;
        object3 = (AppCompatTextView)((BaseViewHolder)object).getView(n10);
        object5 = ((Staff)object2).getStaffTypes();
        if (object5 != null) {
            object5 = ((Iterable)object5).iterator();
            while ((n9 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
                StringBuilder stringBuilder;
                Object object6 = (StaffType)object5.next();
                int n13 = string2.length();
                if (n13 > 0) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append((Object)string2);
                    stringBuilder.append(" I ");
                    string2 = stringBuilder.toString();
                }
                object6 = ((StaffType)object6).getName();
                stringBuilder = new StringBuilder();
                stringBuilder.append((Object)string2);
                stringBuilder.append((String)object6);
                string2 = stringBuilder.toString();
            }
        }
        object5 = this.k().getResources();
        n9 = R$color.white_60;
        n11 = ((Resources)object5).getColor(n9);
        ((TextView)object3).setTextColor(n11);
        ((TextView)object3).setText(string2);
        n11 = R$mipmap.profile_ic_staff;
        string2 = null;
        ((AppCompatTextView)object3).setCompoundDrawablesRelativeWithIntrinsicBounds(n11, 0, 0, 0);
        n10 = R$id.desTv;
        object = (AppCompatTextView)((BaseViewHolder)object).getView(n10);
        object3 = ((Staff)object2).getDescription();
        ((TextView)object).setText((CharSequence)object3);
        object2 = ((Staff)object2).getDescription();
        if (object2 != null && (n8 = object2.length()) != 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = 1;
        }
        if (n8 == 0) {
            n12 = 0;
            object4 = null;
        }
        ((View)object).setVisibility(n12);
    }

    public static /* synthetic */ void y(ProfileSeeStaffItem profileSeeStaffItem, BaseViewHolder baseViewHolder, View view) {
        a$c.B(profileSeeStaffItem, baseViewHolder, view);
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.profile_item_see_content;
    }

    public void z(BaseViewHolder baseViewHolder, a a9) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(a9, "item");
        a9 = (ProfileSeeStaffItem)a9;
        this.C(baseViewHolder, (ProfileSeeStaffItem)a9);
        this.A(baseViewHolder, (ProfileSeeStaffItem)a9);
    }
}

