/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.activity;

import ak.x;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment;
import kotlin.jvm.internal.Intrinsics;
import py.a;

public final class AllHistoricalPlayRecordActivity
extends BaseNewActivity {
    public a F0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String i0() {
        return "My Files";
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }

    public void t0() {
        super.t0();
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment = new AllHistoricalPlayRecordFragment();
        int n8 = R$id.historicalRoot;
        ((w)object).s(n8, allHistoricalPlayRecordFragment);
        ((w)object).j();
    }
}

