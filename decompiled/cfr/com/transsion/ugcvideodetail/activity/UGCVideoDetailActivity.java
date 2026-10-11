/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetail.R$id;
import com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1;
import com.transsion.ugcvideodetail.activity.a;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import java.io.Serializable;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;
import ox.e;
import yr.b;

public final class UGCVideoDetailActivity
extends BaseNewActivity
implements com.transsion.videofloat.manager.c {
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public int r;
    public boolean s;
    public String t;
    private Fragment u;
    private boolean v;
    private final Lazy w;

    public UGCVideoDetailActivity() {
        Object object = new a();
        this.w = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ rv.a F0() {
        return UGCVideoDetailActivity.K0();
    }

    public static final /* synthetic */ void G0(UGCVideoDetailActivity uGCVideoDetailActivity, Fragment fragment, String string2) {
        uGCVideoDetailActivity.J0(fragment, string2);
    }

    public static final /* synthetic */ rv.a H0(UGCVideoDetailActivity uGCVideoDetailActivity) {
        return uGCVideoDetailActivity.L0();
    }

    public static final /* synthetic */ boolean I0(UGCVideoDetailActivity uGCVideoDetailActivity, UGCVideo uGCVideo) {
        return uGCVideoDetailActivity.P0(uGCVideo);
    }

    private final void J0(Fragment fragment, String string2) {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = lg.a.a;
        Object object3 = this.t;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("createFragment: homeTabId:");
        ((StringBuilder)object4).append((String)object3);
        Object object5 = ((StringBuilder)object4).toString();
        a$a.l((a$a)object2, "UGCVideoDetailActivity", (String)object5, false, 4, null);
        object2 = this.i;
        object3 = TuplesKt.a("id", object2);
        object4 = this.l;
        object2 = TuplesKt.a("ugcCategory", object4);
        object5 = this.k;
        object4 = TuplesKt.a("subject_id", object5);
        Object object6 = this.j;
        object5 = TuplesKt.a("collection_id", object6);
        Object object7 = this.m;
        object6 = TuplesKt.a("ops", object7);
        Object object8 = this.n;
        object7 = TuplesKt.a("from_opt_id", object8);
        Object object9 = this.p;
        object8 = TuplesKt.a("parent_video_id", object9);
        Object object10 = this.q;
        object9 = TuplesKt.a("parent_track_id", object10);
        object10 = this.r;
        object10 = TuplesKt.a("ugc_bottom_fragment_selected", object10);
        Serializable serializable = this.s;
        serializable = TuplesKt.a("ugc_without_history", serializable);
        Pair[] pairArray = this.t;
        Pair pair = TuplesKt.a("tab_id", pairArray);
        pairArray = new Pair[]{object3, object2, object4, object5, object6, object7, object8, object9, object10, serializable, pair};
        object3 = d.b(pairArray);
        fragment.setArguments((Bundle)object3);
        int n8 = R$id.container;
        object2 = string2;
        ((w)object).t(n8, fragment, string2);
        this.u = fragment;
        ((w)object).j();
    }

    private static final rv.a K0() {
        return (rv.a)zg.c.e.a().h(rv.a.class);
    }

    private final rv.a L0() {
        return (rv.a)this.w.getValue();
    }

    private final void N0() {
        ProgressBar progressBar = ((qv.a)this.getMViewBinding()).c;
        Intrinsics.g(progressBar, "ugcPbLoading");
        c.k(progressBar);
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1 uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1 = new UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1, 3, null);
    }

    private final boolean P0(UGCVideo uGCVideo) {
        return uGCVideo.isVerticalImmStyle();
    }

    public qv.a M0() {
        qv.a a9 = qv.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public final void O0(String string2) {
        int n8 = this.v;
        if (n8 != 0) {
            return;
        }
        String string3 = UGCVideoType.MUSIC.getValue();
        int n9 = Intrinsics.c(string2, string3);
        n8 = 1;
        n9 = n9 != 0 ? n8 : 3;
        com.transsion.baselib.report.l.a.x(n9, this);
        this.v = n8;
    }

    public String getPageName() {
        return "/ugc_video/detail";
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
        Fragment fragment = this.u;
        boolean bl = fragment instanceof UGCVideoDetailFragment;
        Fragment fragment2 = null;
        if (bl) {
            bl = fragment instanceof UGCVideoDetailFragment;
            if (bl) {
                fragment2 = fragment;
                fragment2 = (UGCVideoDetailFragment)fragment;
            }
            if (fragment2 != null) {
                ((UGCVideoDetailBaseFragment)fragment2).L0();
            }
        } else {
            bl = fragment instanceof UGCImmVideoDetailFragment;
            if (bl) {
                bl = fragment instanceof UGCImmVideoDetailFragment;
                if (bl) {
                    fragment2 = fragment;
                    fragment2 = (UGCImmVideoDetailFragment)fragment;
                }
                if (fragment2 != null) {
                    ((UGCImmVideoDetailFragment)fragment2).Y0();
                }
            }
        }
    }

    public View j0() {
        View view = super.j0();
        b.a(view);
        return view;
    }

    public void n0() {
    }

    public void o0() {
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        String string2 = this.l;
        String string3 = UGCVideoType.SHORT_TV.getValue();
        boolean bl = Intrinsics.c(string2, string3);
        if (bl) {
            this.o = string2 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
        }
        super.onCreate(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        this.j();
        e.a.b().i(this);
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isFinishing();
        if (bl) {
            this.j();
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
    }

    public void s0() {
    }

    public int statusColor() {
        return R$color.black;
    }

    public void t0() {
        Object object = this.u;
        if (object == null) {
            object = this.getSupportFragmentManager();
            String string2 = "VideoDetailFragment";
            this.u = object = ((FragmentManager)object).k0(string2);
            if (object == null) {
                object = this.o;
                string2 = UGCPageStyle.UGC_PAGE_STYLE_HORIZONTAL_VIDEO.getValue();
                int n8 = Intrinsics.c(object, string2);
                if (n8 != 0) {
                    object = UGCVideoDetailFragment.D.a();
                    string2 = "UGCVideoDetailFragment";
                    this.J0((Fragment)object, string2);
                } else {
                    string2 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
                    boolean bl = Intrinsics.c(object, string2);
                    if (bl) {
                        object = com.transsion.baselib.report.l.a;
                        n8 = 2;
                        ((l)object).x(n8, this);
                        object = UGCImmVideoDetailFragment.I.a();
                        string2 = "UGCImmVideoDetailFragment";
                        this.J0((Fragment)object, string2);
                    } else {
                        this.N0();
                    }
                }
            }
        }
    }
}

