/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.home.R$id;
import com.transsion.home.tv.TvLiveDetailActivity$a;
import com.transsion.home.tv.fragment.TvLiveDetailFragment;
import gl.f;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class TvLiveDetailActivity
extends BaseNewActivity {
    public static final TvLiveDetailActivity$a l;
    public static final int m;
    public String i;
    public String j;
    private Fragment k;

    static {
        TvLiveDetailActivity$a tvLiveDetailActivity$a;
        l = tvLiveDetailActivity$a = new TvLiveDetailActivity$a(null);
        m = 8;
    }

    public f F0() {
        f f9 = f.c(this.getLayoutInflater());
        Intrinsics.g(f9, "inflate(...)");
        return f9;
    }

    public String getPageName() {
        return "tv_channel_detail";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public boolean isMusicFloatingAttach() {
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
        this.v0();
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void onPause() {
        super.onPause();
        this.isFinishing();
    }

    public void p0() {
    }

    public boolean q0() {
        return true;
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        this.z0();
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            this.x0();
            this.s0();
        } else {
            this.B0();
        }
    }

    public void s0() {
        Object object = this.k;
        if (object == null) {
            object = this.getSupportFragmentManager();
            Intrinsics.g(object, "getSupportFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            TvLiveDetailFragment tvLiveDetailFragment = TvLiveDetailFragment.w.a();
            Bundle bundle = new Bundle();
            String string2 = this.i;
            bundle.putString("channelId", string2);
            String string3 = "countryCode";
            string2 = this.j;
            bundle.putString(string3, string2);
            tvLiveDetailFragment.setArguments(bundle);
            int n8 = R$id.container;
            ((w)object).s(n8, tvLiveDetailFragment);
            this.k = tvLiveDetailFragment;
            ((w)object).j();
        }
    }

    public int statusColor() {
        return R$color.black;
    }
}

