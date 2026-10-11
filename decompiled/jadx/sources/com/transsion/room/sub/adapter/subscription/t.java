package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.s;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;

/* compiled from: source */
public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s.b f60558a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UserInfoFollowings f60559b;

    public /* synthetic */ t(s.b bVar, UserInfoFollowings userInfoFollowings) {
        this.f60558a = bVar;
        this.f60559b = userInfoFollowings;
    }

    public final void onClick(View view) {
        s.b.B(this.f60558a, this.f60559b, view);
    }
}
