package com.transsion.sunflower;

import android.app.AlarmManager;

/* compiled from: source */
public final /* synthetic */ class b implements AlarmManager.OnAlarmListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FSNManager f67194a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f67195b;

    public /* synthetic */ b(FSNManager fSNManager, String str) {
        this.f67194a = fSNManager;
        this.f67195b = str;
    }

    public final void onAlarm() {
        FSNManager.q(this.f67194a, this.f67195b);
    }
}
