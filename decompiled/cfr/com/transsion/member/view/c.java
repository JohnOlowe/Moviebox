/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.InviteUserView;

public final class c
implements Runnable {
    public final /* synthetic */ InviteUserView a;

    public /* synthetic */ c(InviteUserView inviteUserView) {
        this.a = inviteUserView;
    }

    public final void run() {
        InviteUserView.a(this.a);
    }
}

