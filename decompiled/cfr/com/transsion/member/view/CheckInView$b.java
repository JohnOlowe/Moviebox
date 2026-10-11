/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.member.view.CheckInView;
import kotlin.jvm.internal.Intrinsics;

public final class CheckInView$b
extends RecyclerView$b0 {
    private final int a;
    final /* synthetic */ CheckInView b;

    public CheckInView$b(CheckInView checkInView, View view, int n8) {
        Intrinsics.h(view, "itemView");
        this.b = checkInView;
        super(view);
        this.a = n8;
    }

    public final int f() {
        return this.a;
    }
}

