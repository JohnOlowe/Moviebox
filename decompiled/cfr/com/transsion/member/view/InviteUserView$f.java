/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.transsion.member.view.InviteUserView;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

public final class InviteUserView$f
extends RecyclerView$l {
    private final int a;
    final /* synthetic */ InviteUserView b;

    public InviteUserView$f(InviteUserView inviteUserView, int n8) {
        this.b = inviteUserView;
        this.a = n8;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y object2) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        Intrinsics.h(object2, "state");
        super.getItemOffsets(rect, view, (RecyclerView)object, (RecyclerView$y)object2);
        int n8 = ((RecyclerView)object).getChildAdapterPosition(view);
        object2 = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale((Locale)object2);
        int n10 = 1;
        if (n9 == n10) {
            int n11;
            if ((object = ((RecyclerView)object).getAdapter()) != null) {
                n11 = ((RecyclerView$Adapter)object).getItemCount();
            } else {
                n11 = 0;
                object = null;
            }
            rect.left = n8 == (n11 -= n10) ? 0 : (n8 = this.a);
        } else {
            rect.left = n8 == 0 ? 0 : (n8 = this.a);
        }
    }
}

