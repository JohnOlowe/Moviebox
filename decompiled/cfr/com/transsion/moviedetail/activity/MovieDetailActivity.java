/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.activity;

import an.a;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.activity.MovieDetailActivity$a;
import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.videofloat.manager.c;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import ox.e;

public final class MovieDetailActivity
extends BaseNewActivity
implements c {
    public static final MovieDetailActivity$a t;
    public String i;
    public String j;
    public boolean k;
    public boolean l;
    public String m;
    public String n;
    public int o;
    public int p = 1;
    public int q = -1;
    public long r;
    private Fragment s;

    static {
        MovieDetailActivity$a movieDetailActivity$a;
        t = movieDetailActivity$a = new MovieDetailActivity$a(null);
    }

    public static /* synthetic */ void F0() {
        MovieDetailActivity.H0();
    }

    private static final void H0() {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = null;
            object.x(0.0f);
        }
    }

    public cn.a G0() {
        cn.a a9 = cn.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "subjectdetail";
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

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void j() {
        Fragment fragment = this.s;
        boolean bl = fragment instanceof MovieDetailFragment;
        if (bl && (fragment = (bl = fragment instanceof MovieDetailFragment) ? (MovieDetailFragment)fragment : null) != null) {
            ((MovieDetailFragment)fragment).C1();
        }
    }

    public void n0() {
    }

    public void o0() {
        this.v0();
        FrameLayout frameLayout = ((cn.a)this.getMViewBinding()).b();
        a a9 = new a();
        frameLayout.post(a9);
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        com.transsion.baselib.report.l.a.x(3, this);
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isFinishing();
        if (bl) {
            Object object = this.s;
            boolean bl2 = object instanceof MovieDetailFragment;
            if (bl2) {
                object = (MovieDetailFragment)object;
            } else {
                bl = false;
                object = null;
            }
            if (object != null) {
                ((MovieDetailFragment)object).C1();
            }
            object = e.a.b();
            object.i(this);
        }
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
        Object object = this.s;
        if (object == null) {
            object = this.getSupportFragmentManager();
            Intrinsics.g(object, "getSupportFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            MovieDetailFragment movieDetailFragment = MovieDetailFragment.M.a();
            Bundle bundle = new Bundle();
            String string2 = this.i;
            bundle.putString("id", string2);
            string2 = this.j;
            bundle.putString("ops", string2);
            int n8 = this.k;
            bundle.putBoolean("auto_download", n8 != 0);
            n8 = this.l;
            bundle.putBoolean("auto_play", n8 != 0);
            string2 = this.m;
            bundle.putString("auto_play_resource_id", string2);
            string2 = this.n;
            bundle.putString("module_name", string2);
            n8 = this.p;
            bundle.putInt("season", n8);
            n8 = this.q;
            bundle.putInt("subject_type", n8);
            n8 = this.o;
            bundle.putInt("yy_preload_id", n8);
            String string3 = "ts_enter";
            long l8 = this.r;
            bundle.putLong(string3, l8);
            movieDetailFragment.setArguments(bundle);
            int n9 = R$id.container;
            ((w)object).s(n9, movieDetailFragment);
            this.s = movieDetailFragment;
            ((w)object).j();
        }
    }

    public int statusColor() {
        return R$color.black;
    }
}

