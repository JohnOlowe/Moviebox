/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.view.View;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetailapi.bean.Staff;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ HeaderExtensionFragment a;
    public final /* synthetic */ Staff b;

    public /* synthetic */ c(HeaderExtensionFragment headerExtensionFragment, Staff staff) {
        this.a = headerExtensionFragment;
        this.b = staff;
    }

    public final void onClick(View view) {
        HeaderExtensionFragment headerExtensionFragment = this.a;
        Staff staff = this.b;
        HeaderExtensionFragment.p0(headerExtensionFragment, staff, view);
    }
}

