/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.me.adapter.l;
import com.transsion.usercenter.me.adapter.m;
import com.transsion.usercenter.me.adapter.n$a;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.message.UserMessageActivity;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.f;
import dk.a;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class n
extends BaseItemProvider {
    private final o e;
    private f f;

    public n() {
        this(null, 1, null);
    }

    public n(o o8) {
        this.e = o8;
    }

    public /* synthetic */ n(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    private static final Unit B(TextView textView, Integer object) {
        int n8 = (Integer)object;
        int n9 = 0;
        if ((n8 = n8 > 0 ? 1 : 0) == 0) {
            n9 = 8;
        }
        textView.setVisibility(n9);
        object = ((Integer)object).toString();
        textView.setText((CharSequence)object);
        return Unit.a;
    }

    private static final Unit C(n object, MeItemInfo meItemInfo, View object2) {
        Intrinsics.h(object2, "it");
        u.a.b("notice");
        object2 = ((BaseItemProvider)object).k();
        Context context = ((BaseItemProvider)object).k();
        Class<UserMessageActivity> clazz = UserMessageActivity.class;
        Intent intent = new Intent(context, clazz);
        ((Context)object2).startActivity(intent);
        object2 = ((n)object).f;
        if (object2 != null) {
            ((f)object2).e();
        }
        if ((object = ((n)object).e) != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit y(TextView textView, Integer n8) {
        return n.B(textView, n8);
    }

    public static /* synthetic */ Unit z(n n8, MeItemInfo meItemInfo, View view) {
        return n.C(n8, meItemInfo, view);
    }

    public void A(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        Object object;
        Object object2;
        int n8;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, "item");
        Object object3 = this.k();
        int n9 = object3 instanceof BaseActivity;
        if (n9 != 0) {
            object3 = (BaseActivity)object3;
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 != null) {
            n9 = R$id.desTv;
            object2 = (TextView)baseViewHolder.getView(n9);
            object = this.f;
            if (object != null && (object = ((f)object).h()) != null) {
                l l8 = new l((TextView)object2);
                object2 = new n$a(l8);
                ((LiveData)object).j((androidx.lifecycle.u)object3, (c0)object2);
            }
        }
        n8 = R$id.titleTv;
        object3 = (TextView)baseViewHolder.getView(n8);
        object2 = this.k();
        int n10 = R$string.messages_title_name;
        object2 = ((Context)object2).getString(n10);
        ((TextView)object3).setText((CharSequence)object2);
        object = baseViewHolder.itemView;
        Intrinsics.g(object, "itemView");
        m m8 = new m(this, meItemInfo);
        c.c((View)object, 0L, m8, 1, null);
        int n11 = R$id.divider;
        baseViewHolder.getView(n11).setVisibility(0);
    }

    public int l() {
        return 6;
    }

    public int m() {
        return R$layout.message_item_icon_layout;
    }

    public void v(BaseViewHolder object, int n8) {
        Intrinsics.h(object, "viewHolder");
        super.v((BaseViewHolder)object, n8);
        n8 = R$id.desTv;
        Object object2 = (TextView)((BaseViewHolder)object).getView(n8);
        ((TextView)object2).setTextSize(11.0f);
        int n9 = 4;
        int n10 = dk.a.b(n9);
        int n11 = 1;
        int n12 = dk.a.b(n11);
        n9 = dk.a.b(n9);
        n11 = dk.a.b(n11);
        ((TextView)object2).setPadding(n10, n12, n9, n11);
        Resources resources = this.k().getResources();
        n10 = R$color.white;
        n9 = resources.getColor(n10);
        ((TextView)object2).setTextColor(n9);
        n9 = R$drawable.bg_red_r7;
        ((View)object2).setBackgroundResource(n9);
        n8 = R$id.bgView;
        object2 = ((BaseViewHolder)object).getView(n8);
        n9 = R$color.white_6;
        ((View)object2).setBackgroundResource(n9);
        n8 = R$id.icIV;
        object = (ImageView)((BaseViewHolder)object).getView(n8);
        n8 = com.tn.lib.widget.R$drawable.ic_me_message;
        ((ImageView)object).setImageResource(n8);
        object = this.k();
        n8 = object instanceof BaseActivity;
        object = n8 != 0 ? (BaseActivity)object : null;
        if (object != null) {
            object2 = new v0((y0)object);
            this.f = object = (f)((v0)object2).a(f.class);
        }
    }
}

