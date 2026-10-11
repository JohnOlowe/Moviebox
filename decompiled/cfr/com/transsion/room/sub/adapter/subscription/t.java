/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.s$b;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ s$b a;
    public final /* synthetic */ UserInfoFollowings b;

    public /* synthetic */ t(s$b s$b, UserInfoFollowings userInfoFollowings) {
        this.a = s$b;
        this.b = userInfoFollowings;
    }

    public final void onClick(View view) {
        s$b s$b = this.a;
        UserInfoFollowings userInfoFollowings = this.b;
        s$b.y(s$b, userInfoFollowings, view);
    }
}

