/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$a;
import kotlin.jvm.internal.Intrinsics;
import py.d;

public final class UGCMyDownloadsActivity
extends BaseNewActivity {
    public int i;
    public String j;

    public d F0() {
        d d9 = d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
        Object object = this.getSupportFragmentManager();
        int n8 = R$id.container;
        if ((object = ((FragmentManager)object).j0(n8)) == null) {
            object = this.getSupportFragmentManager();
            Intrinsics.g(object, "getSupportFragmentManager(...)");
            object = ((FragmentManager)object).p();
            String string2 = "beginTransaction()";
            Intrinsics.g(object, string2);
            n8 = R$id.container;
            Object object2 = UGCMyDownloadsFragment.k;
            int n9 = this.i;
            String string3 = this.j;
            object2 = ((UGCMyDownloadsFragment$a)object2).a(n9, string3);
            ((w)object).s(n8, (Fragment)object2);
            ((w)object).i();
        }
    }

    public void t0() {
    }
}

