/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Handler;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.r0;
import com.transsion.subtitle.VideoSubtitleControl;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import vo.c;

public final class LocalVideoDetailFragment$d
implements c {
    final /* synthetic */ LocalVideoDetailFragment a;

    LocalVideoDetailFragment$d(LocalVideoDetailFragment localVideoDetailFragment) {
        this.a = localVideoDetailFragment;
    }

    public static /* synthetic */ void c(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment$d.d(localVideoDetailFragment);
    }

    private static final void d(LocalVideoDetailFragment localVideoDetailFragment) {
        boolean bl = LocalVideoDetailFragment.m1(localVideoDetailFragment);
        if (!bl) {
            a$a a$a = lg.a.a;
            String string2 = LocalVideoDetailFragment.e1(localVideoDetailFragment);
            int n8 = 4;
            String string3 = "2------ playNextVideo, postDelayed start video";
            a$a.f(a$a, string2, string3, false, n8, null);
            LocalVideoDetailFragment.N0(localVideoDetailFragment);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void a(DownloadBean downloadBean, boolean bl) {
        void var13_17;
        Intrinsics.h(downloadBean, "bean");
        a$a a$a = lg.a.a;
        int n8 = 4;
        boolean bl3 = false;
        Object object = a$a;
        a$a.v(a$a, "LocalVideoMiddle", "onNext", false, n8, null);
        object = this.a;
        Object object2 = LocalVideoDetailFragment.Q0((LocalVideoDetailFragment)object);
        Object object3 = this.a;
        long l8 = LocalVideoDetailFragment.Z0((LocalVideoDetailFragment)object3);
        LocalVideoDetailFragment.u1((LocalVideoDetailFragment)object, (DownloadBean)object2, l8, bl);
        LocalVideoDetailFragment.R0(this.a).H();
        LocalVideoDetailFragment.R0(this.a).o();
        LocalVideoDetailFragment.P1(this.a);
        Object object4 = LocalVideoDetailFragment.W0(this.a);
        boolean bl2 = true;
        if (object4 != null) {
            boolean bl4 = false;
            object2 = null;
            c0.c((c0)object4, false, bl2 ? 1 : 0, null);
        }
        if ((object4 = LocalVideoDetailFragment.W0(this.a)) != null) {
            ((c0)object4).g();
        }
        if ((object4 = LocalVideoDetailFragment.W0(this.a)) != null) {
            ((c0)object4).a();
        }
        LocalVideoDetailFragment.M1(this.a, false);
        LocalVideoDetailFragment.G1(this.a, false);
        object4 = this.a;
        object2 = downloadBean.getName();
        object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        LocalVideoDetailFragment.F1((LocalVideoDetailFragment)object4, (String)object2);
        object4 = this.a;
        object2 = downloadBean.getPostId();
        if (object2 == null) {
            object2 = object3;
        }
        LocalVideoDetailFragment.J1((LocalVideoDetailFragment)object4, (String)object2);
        object4 = this.a;
        object2 = downloadBean.getSubjectId();
        if (object2 == null) {
            object2 = object3;
        }
        LocalVideoDetailFragment.O1((LocalVideoDetailFragment)object4, (String)object2);
        object4 = this.a;
        int n9 = downloadBean.getStatus();
        int n10 = 5;
        if (n9 == n10) {
            boolean bl5 = bl2;
        } else {
            boolean bl6 = false;
            object2 = null;
        }
        LocalVideoDetailFragment.w1((LocalVideoDetailFragment)object4, (boolean)var13_17);
        object4 = this.a;
        int n11 = LocalVideoDetailFragment.P0((LocalVideoDetailFragment)object4);
        LocalVideoDetailFragment.z1((LocalVideoDetailFragment)object4, bl2 ^= n11);
        object4 = this.a;
        object = downloadBean.getResourceId();
        if (object == null) {
            object = object3;
        }
        LocalVideoDetailFragment.N1((LocalVideoDetailFragment)object4, (String)object);
        object4 = this.a;
        object = downloadBean.getUrl();
        LocalVideoDetailFragment.S1((LocalVideoDetailFragment)object4, (String)object);
        object4 = this.a;
        object = downloadBean.getPath();
        if (object != null) {
            object3 = object;
        }
        LocalVideoDetailFragment.E1((LocalVideoDetailFragment)object4, (String)object3);
        object4 = this.a;
        bl = LocalVideoDetailFragment.l1((LocalVideoDetailFragment)object4);
        if (bl) {
            LocalVideoDetailFragment.R0(this.a).k(downloadBean);
            object4 = this.a;
            object = LocalVideoDetailFragment.R0((LocalVideoDetailFragment)object4).h(downloadBean);
            LocalVideoDetailFragment.L1((LocalVideoDetailFragment)object4, (String)object);
        }
        LocalVideoDetailFragment.x1(this.a, downloadBean);
        LocalVideoDetailFragment.j1(this.a);
        LocalVideoDetailFragment.d1(this.a).clear();
        object4 = LocalVideoDetailFragment.c1(this.a);
        if (object4 != null) {
            ((VideoSubtitleControl)object4).Z();
        }
        LocalVideoDetailFragment.i1(this.a, false);
        object2 = LocalVideoDetailFragment.e1(this.a);
        int n12 = downloadBean.getEpse();
        bl = LocalVideoDetailFragment.l1(this.a);
        object = new StringBuilder();
        ((StringBuilder)object).append("playNextVideo, episode = :");
        ((StringBuilder)object).append(n12);
        ((StringBuilder)object).append("\uff0c isDownloadingPlay = ");
        ((StringBuilder)object).append(bl);
        object3 = ((StringBuilder)object).toString();
        object = a$a;
        a$a.f(a$a, (String)object2, (String)object3, false, 4, null);
        LocalVideoDetailFragment.H1(this.a, 0L);
        LocalVideoDetailFragment.K1(this.a, false);
        LocalVideoDetailFragment.R1(this.a, 0.0f);
    }

    public void b(DownloadBean object) {
        Intrinsics.h(object, "bean");
        LocalVideoDetailFragment.A1(this.a, false);
        object = LocalVideoDetailFragment.a1(this.a);
        LocalVideoDetailFragment localVideoDetailFragment = this.a;
        r0 r02 = new r0(localVideoDetailFragment);
        ((Handler)object).postDelayed(r02, 5000L);
    }
}

