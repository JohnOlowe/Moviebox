/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.app.AlarmManager;
import com.transsion.sunflower.FSNManager;

public final class b
implements AlarmManager.OnAlarmListener {
    public final /* synthetic */ FSNManager a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(FSNManager fSNManager, String string2) {
        this.a = fSNManager;
        this.b = string2;
    }

    public final void onAlarm() {
        FSNManager fSNManager = this.a;
        String string2 = this.b;
        FSNManager.a(fSNManager, string2);
    }
}

