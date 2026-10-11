/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.sub.adapter.subscription.b;
import com.transsion.room.sub.adapter.subscription.t;
import com.transsion.room.sub.adapter.subscription.u;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;
import com.transsion.room.sub.bean.subscription.UserItemFollowings;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import nh.m;
import uh.b$a;

public final class s$b
extends BaseItemProvider {
    private final sj.b e;
    private final boolean f;
    private b g;

    public s$b(sj.b b9, boolean bl) {
        this.e = b9;
        this.f = bl;
    }

    private static final void B(s$b object, UserInfoFollowings object2, View object3) {
        object3 = m.a;
        boolean bl = ((m)object3).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = ((s$b)object).g;
        if (object != null) {
            if ((object2 = ((UserInfoFollowings)object2).getUserInfo()) != null) {
                object2 = ((UserItemFollowings)object2).getUserId();
            } else {
                boolean bl2 = false;
                object2 = null;
            }
            object.b((String)object2);
        }
    }

    private static final void C(s$b object, UserInfoFollowings object2, View object3) {
        object3 = m.a;
        boolean bl = ((m)object3).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = ((s$b)object).g;
        if (object != null) {
            if ((object2 = ((UserInfoFollowings)object2).getUserInfo()) != null) {
                object2 = ((UserItemFollowings)object2).getUserId();
            } else {
                boolean bl2 = false;
                object2 = null;
            }
            object.b((String)object2);
        }
    }

    public static /* synthetic */ void y(s$b s$b, UserInfoFollowings userInfoFollowings, View view) {
        s$b.B(s$b, userInfoFollowings, view);
    }

    public static /* synthetic */ void z(s$b s$b, UserInfoFollowings userInfoFollowings, View view) {
        s$b.C(s$b, userInfoFollowings, view);
    }

    public void A(BaseViewHolder object, UserInfoFollowings userInfoFollowings) {
        String string2;
        Object object2;
        Object object3;
        Intrinsics.h(object, "holder");
        Intrinsics.h(userInfoFollowings, "userItem");
        int n8 = R$id.iv_avatar;
        Object object4 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
        String string3 = null;
        if (object4 != null) {
            object3 = ej.f.a;
            object2 = ((View)object4).getContext();
            string2 = "getContext(...)";
            Intrinsics.g(object2, string2);
            object3 = ((f$a)object3).m((Context)object2);
            object2 = userInfoFollowings.getUserInfo();
            object2 = object2 != null ? ((UserItemFollowings)object2).getAvatar() : null;
            ((f$b)object3).g((String)object2).d((ImageView)object4);
            object3 = new t(this, userInfoFollowings);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        object2 = lg.a.a;
        object4 = new StringBuilder();
        object3 = "tv_name ";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(userInfoFollowings);
        String string4 = ((StringBuilder)object4).toString();
        int n9 = 4;
        string2 = "FollowingsFeedAdapter";
        a$a.f((a$a)object2, string2, string4, false, n9, null);
        n8 = R$id.container;
        object4 = (LinearLayout)((BaseViewHolder)object).getViewOrNull(n8);
        if (object4 != null) {
            object3 = new u(this, userInfoFollowings);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        n8 = R$id.tv_name;
        object3 = userInfoFollowings.getUserInfo();
        if (object3 != null) {
            string3 = ((UserItemFollowings)object3).getNickname();
        }
        ((BaseViewHolder)object).setText(n8, string3);
        n8 = R$id.tv_name;
        object4 = (TextView)((BaseViewHolder)object).getViewOrNull(n8);
        string3 = null;
        if (object4 != null) {
            ((View)object4).setVisibility(0);
        }
        if ((object = (GradientTextView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.tv_new_video)) != null) {
            int n10 = userInfoFollowings.getHasUnread();
            if (n10 != 0) {
                ((View)object).setVisibility(0);
            } else {
                n10 = 8;
                ((View)object).setVisibility(n10);
            }
        }
    }

    public final void D(b b9) {
        this.g = b9;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_subscription_list;
    }
}

