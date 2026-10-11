/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.activity;

import android.os.Bundle;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.videofloat.manager.c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import ox.e;
import qv.a;

public final class UGCLocalVideoDetailActivity
extends BaseNewActivity
implements c {
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    private Fragment n;
    private boolean o;

    public a F0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public final void G0(String string2) {
        int n8 = this.o;
        if (n8 != 0) {
            return;
        }
        String string3 = UGCVideoType.MUSIC.getValue();
        int n9 = Intrinsics.c(string2, string3);
        n8 = 1;
        n9 = n9 != 0 ? n8 : 3;
        com.transsion.baselib.report.l.a.x(n9, this);
        this.o = n8;
    }

    public String getPageName() {
        return "/ugc_video/local_detail";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return false;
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

    public void j() {
        Fragment fragment = this.n;
        boolean bl = fragment instanceof UGCLocalVideoDetailFragment;
        if (bl && (fragment = (bl = fragment instanceof UGCLocalVideoDetailFragment) ? (UGCLocalVideoDetailFragment)fragment : null) != null) {
            ((UGCVideoDetailBaseFragment)fragment).L0();
        }
    }

    public void n0() {
    }

    public void o0() {
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        this.j();
        e.a.b().i(this);
    }

    public void onPause() {
        Fragment fragment;
        boolean bl;
        super.onPause();
        boolean bl2 = this.isFinishing();
        if (bl2 && (bl = (fragment = this.n) instanceof UGCLocalVideoDetailFragment)) {
            bl = fragment instanceof UGCLocalVideoDetailFragment;
            if (bl) {
                fragment = (UGCLocalVideoDetailFragment)fragment;
            } else {
                bl2 = false;
                fragment = null;
            }
            if (fragment != null) {
                ((UGCVideoDetailBaseFragment)fragment).L0();
            }
        }
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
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
    }

    public int statusColor() {
        return R$color.black;
    }

    public void t0() {
        Object object = this.n;
        if (object == null) {
            object = this.getSupportFragmentManager();
            String string2 = "VideoDetailFragment";
            this.n = object = ((FragmentManager)object).k0(string2);
            if (object == null) {
                object = this.getSupportFragmentManager();
                Intrinsics.g(object, "getSupportFragmentManager(...)");
                object = ((FragmentManager)object).p();
                Intrinsics.g(object, "beginTransaction()");
                UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment = UGCLocalVideoDetailFragment.u.a();
                Object object2 = this.i;
                Object object3 = TuplesKt.a("id", object2);
                Object object4 = this.j;
                object2 = TuplesKt.a("resource_id", object4);
                Object object5 = this.k;
                object4 = TuplesKt.a("ugcCategory", object5);
                Object object6 = this.l;
                object5 = TuplesKt.a("parent_video_id", object6);
                Pair[] pairArray = this.m;
                object6 = TuplesKt.a("parent_track_id", pairArray);
                int n8 = 5;
                pairArray = new Pair[n8];
                pairArray[0] = object3;
                pairArray[1] = object2;
                pairArray[2] = object4;
                pairArray[3] = object5;
                pairArray[4] = object6;
                object3 = d.b(pairArray);
                uGCLocalVideoDetailFragment.setArguments((Bundle)object3);
                int n9 = R$id.container;
                ((w)object).t(n9, uGCLocalVideoDetailFragment, string2);
                this.n = uGCLocalVideoDetailFragment;
                ((w)object).j();
            }
        }
    }
}

