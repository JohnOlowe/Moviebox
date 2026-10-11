/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.InviteUserView;
import com.transsion.member.view.InviteUserView$d;
import com.transsion.member.view.InviteUserView$e;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ InviteUserView a;
    public final /* synthetic */ int b;
    public final /* synthetic */ InviteUserView$e c;

    public /* synthetic */ f(InviteUserView inviteUserView, int n8, InviteUserView$e inviteUserView$e) {
        this.a = inviteUserView;
        this.b = n8;
        this.c = inviteUserView$e;
    }

    public final void onClick(View view) {
        InviteUserView inviteUserView = this.a;
        int n8 = this.b;
        InviteUserView$e inviteUserView$e = this.c;
        InviteUserView$d.g(inviteUserView, n8, inviteUserView$e, view);
    }
}

