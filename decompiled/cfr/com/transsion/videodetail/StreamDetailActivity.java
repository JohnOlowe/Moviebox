/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import cn.a;
import com.transsion.baselib.report.l;
import com.transsion.moviedetail.R$id;
import com.transsion.videodetail.BaseDetailActivity;
import com.transsion.videodetail.StreamDetailActivity$a;
import com.transsion.videodetail.StreamDetailFragment;
import com.transsion.videofloat.manager.c;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import ox.e;

public final class StreamDetailActivity
extends BaseDetailActivity
implements c {
    public static final StreamDetailActivity$a v;
    public long u;

    static {
        StreamDetailActivity$a streamDetailActivity$a;
        v = streamDetailActivity$a = new StreamDetailActivity$a(null);
    }

    public a J0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "subjectdetail";
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public void j() {
        Fragment fragment = this.G0();
        boolean bl = fragment instanceof StreamDetailFragment;
        fragment = bl ? (StreamDetailFragment)fragment : null;
        if (fragment != null) {
            ((StreamDetailFragment)fragment).Y1();
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.transsion.baselib.report.l.a.x(3, this);
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isFinishing();
        if (bl) {
            Object object = this.G0();
            boolean bl2 = object instanceof StreamDetailFragment;
            if (bl2) {
                object = (StreamDetailFragment)object;
            } else {
                bl = false;
                object = null;
            }
            if (object != null) {
                ((StreamDetailFragment)object).Y1();
            }
            object = e.a.b();
            object.i(this);
        }
    }

    public void onResume() {
        super.onResume();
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
        Object object = this.G0();
        if (object == null) {
            object = this.getSupportFragmentManager();
            String string2 = "VideoDetailFragment";
            object = ((FragmentManager)object).k0(string2);
            this.H0((Fragment)object);
            object = this.G0();
            if (object == null) {
                object = this.getSupportFragmentManager();
                Intrinsics.g(object, "getSupportFragmentManager(...)");
                object = ((FragmentManager)object).p();
                Intrinsics.g(object, "beginTransaction()");
                StreamDetailFragment streamDetailFragment = StreamDetailFragment.T.a();
                Bundle bundle = new Bundle();
                String string3 = this.i;
                bundle.putString("id", string3);
                string3 = this.j;
                bundle.putString("ops", string3);
                int n8 = this.k;
                bundle.putBoolean("auto_download", n8 != 0);
                n8 = this.l;
                bundle.putBoolean("auto_play", n8 != 0);
                string3 = this.m;
                bundle.putString("auto_play_resource_id", string3);
                string3 = this.n;
                bundle.putString("module_name", string3);
                n8 = this.o;
                bundle.putInt("yy_preload_id", n8);
                n8 = this.p;
                bundle.putInt("season", n8);
                n8 = this.q;
                bundle.putInt("episode", n8);
                String string4 = "ts_enter";
                long l8 = this.u;
                bundle.putLong(string4, l8);
                streamDetailFragment.setArguments(bundle);
                int n9 = R$id.container;
                ((w)object).t(n9, streamDetailFragment, string2);
                this.H0(streamDetailFragment);
                ((w)object).j();
            }
        }
    }
}

