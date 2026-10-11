package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.InviteUserView;

/* compiled from: source */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InviteUserView f55771a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f55772b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InviteUserView.e f55773c;

    public /* synthetic */ f(InviteUserView inviteUserView, int i11, InviteUserView.e eVar) {
        this.f55771a = inviteUserView;
        this.f55772b = i11;
        this.f55773c = eVar;
    }

    public final void onClick(View view) {
        InviteUserView.d.j(this.f55771a, this.f55772b, this.f55773c, view);
    }
}
