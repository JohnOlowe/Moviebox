package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.s;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;

/* compiled from: source */
public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s.b f60560a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UserInfoFollowings f60561b;

    public /* synthetic */ u(s.b bVar, UserInfoFollowings userInfoFollowings) {
        this.f60560a = bVar;
        this.f60561b = userInfoFollowings;
    }

    public final void onClick(View view) {
        s.b.C(this.f60560a, this.f60561b, view);
    }
}
