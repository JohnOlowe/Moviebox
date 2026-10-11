/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.member.view.InviteUserView;
import kotlin.jvm.internal.Intrinsics;

public final class InviteUserView$e
extends RecyclerView$b0 {
    private final int a;
    final /* synthetic */ InviteUserView b;

    public InviteUserView$e(InviteUserView inviteUserView, View view, int n8) {
        Intrinsics.h(view, "itemView");
        this.b = inviteUserView;
        super(view);
        this.a = n8;
    }

    public final int f() {
        return this.a;
    }
}

