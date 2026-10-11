/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.member.view.InviteUserView;
import com.transsion.member.view.InviteUserView$e;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class InviteUserView$a
extends RecyclerView$r {
    final /* synthetic */ InviteUserView a;

    InviteUserView$a(InviteUserView inviteUserView) {
        this.a = inviteUserView;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        InviteUserView inviteUserView;
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onScrolled((RecyclerView)object, n8, n9);
        n8 = 1;
        n9 = ((View)object).canScrollHorizontally(n8) ? 1 : 0;
        if (n9 == 0 && (n9 = (int)(InviteUserView.access$getLoadMoreEnable$p(inviteUserView = this.a) ? 1 : 0)) != 0 && (n9 = (int)(InviteUserView.access$isLoadMoreLoading$p(inviteUserView = this.a) ? 1 : 0)) == 0) {
            inviteUserView = this.a;
            InviteUserView.access$setLoadMoreLoading$p(inviteUserView, n8 != 0);
            Object object2 = InviteUserView.access$getViewBinder$p(this.a);
            if (object2 != null) {
                object2.a();
            }
            if ((object = ((RecyclerView)object).findViewHolderForAdapterPosition(n8 = (object2 = InviteUserView.access$getList$p(this.a)).size())) != null && (n8 = object instanceof InviteUserView$e) != 0) {
                object2 = object;
                object2 = (InviteUserView$e)object;
                n8 = ((InviteUserView$e)object2).f();
                if (n8 == (n9 = 4)) {
                    object = ((RecyclerView$b0)object).itemView;
                    object2 = "itemView";
                    Intrinsics.g(object, (String)object2);
                    c.k((View)object);
                }
            }
        }
    }
}

