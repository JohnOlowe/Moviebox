/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.member.view.InviteUserView;
import com.transsion.member.view.InviteUserView$e;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class InviteUserView$d$a
extends AnimatorListenerAdapter {
    final /* synthetic */ InviteUserView$e a;
    final /* synthetic */ InviteUserView b;

    InviteUserView$d$a(InviteUserView$e inviteUserView$e, InviteUserView inviteUserView) {
        this.a = inviteUserView$e;
        this.b = inviteUserView;
    }

    public void onAnimationEnd(Animator object) {
        Intrinsics.h(object, "animation");
        object = this.a.itemView;
        Intrinsics.g(object, "itemView");
        c.h((View)object);
        InviteUserView.access$setNeedShowLoadMoreDismissAnimation$p(this.b, false);
        object = this.a.itemView;
        float f9 = 1.0f;
        ((View)object).setAlpha(f9);
        this.a.itemView.setScaleX(f9);
        this.a.itemView.setScaleY(f9);
        object = this.b;
        int n8 = this.a.itemView.getWidth();
        InviteUserView inviteUserView = this.b;
        float f10 = InviteUserView.access$getSpaceH$p(inviteUserView);
        int n9 = InviteUserView.access$dpToPx(inviteUserView, f10);
        n8 = -(n8 + n9);
        ((RecyclerView)object).smoothScrollBy(n8, 0);
    }
}

