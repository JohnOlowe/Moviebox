/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.view.View;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.subroom.activity.MainActivity;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ BottomTabItem c;

    public /* synthetic */ n(MainActivity mainActivity, int n8, BottomTabItem bottomTabItem) {
        this.a = mainActivity;
        this.b = n8;
        this.c = bottomTabItem;
    }

    public final void onClick(View view) {
        MainActivity mainActivity = this.a;
        int n8 = this.b;
        BottomTabItem bottomTabItem = this.c;
        MainActivity.j0(mainActivity, n8, bottomTabItem, view);
    }
}

