/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.view.KeyEvent;
import au.a;
import com.transsion.subroom.activity.MainActivity;
import ny.e;

public final class MainActivity$d
implements e {
    final /* synthetic */ MainActivity a;

    MainActivity$d(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public void a(int n8, int n9) {
        int n10;
        KeyEvent.Callback callback = ((a)this.a.getMViewBinding()).m;
        int n11 = callback.getTabCount();
        if (n11 > (n10 = 3)) {
            callback = this.a;
            MainActivity.E0((MainActivity)callback, n8, n9);
        }
    }
}

