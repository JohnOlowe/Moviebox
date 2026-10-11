/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.CheckInView;
import com.transsion.member.view.CheckInView$a;
import com.transsion.member.view.CheckInView$b;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ CheckInView a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CheckInView$b c;

    public /* synthetic */ b(CheckInView checkInView, int n8, CheckInView$b checkInView$b) {
        this.a = checkInView;
        this.b = n8;
        this.c = checkInView$b;
    }

    public final void onClick(View view) {
        CheckInView checkInView = this.a;
        int n8 = this.b;
        CheckInView$b checkInView$b = this.c;
        CheckInView$a.g(checkInView, n8, checkInView$b, view);
    }
}

