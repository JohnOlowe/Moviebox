/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import ak.x;
import android.animation.Animator;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment$b;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment$c;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment$runnable$1;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResBaseFragment;
import com.transsnet.downloader.fragment.o1;
import com.transsnet.downloader.fragment.p1;
import com.transsnet.downloader.fragment.q1;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import py.y;

public class DownloadReDetectorAnalysingFragment
extends DownloadReDetectorSingleResBaseFragment {
    public static final DownloadReDetectorAnalysingFragment$a z;
    private String p;
    private Subject q;
    private boolean r;
    private String s;
    private String t;
    private String u;
    private String v;
    private int w;
    private boolean x;
    private final DownloadReDetectorAnalysingFragment$runnable$1 y;

    static {
        DownloadReDetectorAnalysingFragment$a downloadReDetectorAnalysingFragment$a;
        z = downloadReDetectorAnalysingFragment$a = new DownloadReDetectorAnalysingFragment$a(null);
    }

    public DownloadReDetectorAnalysingFragment() {
        Object object = "";
        this.s = object;
        this.t = object;
        this.y = object = new DownloadReDetectorAnalysingFragment$runnable$1(this);
    }

    public static /* synthetic */ Unit T0(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        return DownloadReDetectorAnalysingFragment.f1(downloadReDetectorAnalysingFragment);
    }

    public static /* synthetic */ Unit U0(DownloadUrlBean downloadUrlBean, DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        return DownloadReDetectorAnalysingFragment.g1(downloadUrlBean, downloadReDetectorAnalysingFragment);
    }

    public static /* synthetic */ Unit V0(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment, DownloadUrlBean downloadUrlBean) {
        return DownloadReDetectorAnalysingFragment.b1(downloadReDetectorAnalysingFragment, downloadUrlBean);
    }

    public static final /* synthetic */ int W0(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        return downloadReDetectorAnalysingFragment.w;
    }

    public static final /* synthetic */ boolean X0(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        return downloadReDetectorAnalysingFragment.r;
    }

    public static final /* synthetic */ void Y0(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment, int n8) {
        downloadReDetectorAnalysingFragment.w = n8;
    }

    private final void a1() {
        int n8;
        Object object;
        int n9;
        Object object2;
        Object object3 = this.v;
        if (object3 != null && (object3 = (y)this.getMViewBinding()) != null && (object3 = ((y)object3).d) != null) {
            object2 = new StringBuilder();
            n9 = R$string.download_analyzing;
            object = this.getString(n9);
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" from ");
            object = this.v;
            ((StringBuilder)object2).append((String)object);
            object2 = ((StringBuilder)object2).toString();
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object3 = this.p) != null && (n8 = object3.length()) > 0) {
            n8 = 1;
            this.r = n8;
            object3 = DownloadListManager.m;
            object2 = ((DownloadListManager$a)object3).a();
            object = this.q;
            if (object != null) {
                object = ((Subject)object).getSubjectId();
            } else {
                n9 = 0;
                object = null;
            }
            String string2 = this.p;
            Intrinsics.e(string2);
            ((DownloadListManager)object2).P((String)object, string2);
            object3 = ((DownloadListManager$a)object3).a().Q();
            if (object3 != null) {
                object2 = new o1(this);
                object = new DownloadReDetectorAnalysingFragment$c((Function1)object2);
                ((LiveData)object3).j(this, (c0)object);
            }
        }
    }

    private static final Unit b1(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment, DownloadUrlBean downloadUrlBean) {
        downloadReDetectorAnalysingFragment.r = false;
        downloadReDetectorAnalysingFragment.e1(downloadUrlBean);
        return Unit.a;
    }

    public static /* synthetic */ void d1(DownloadReDetectorAnalysingFragment object, DownloadUrlBean downloadUrlBean, Function0 function0, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                function0 = null;
            }
            ((DownloadReDetectorAnalysingFragment)object).c1(downloadUrlBean, function0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAnalyzeSuccess");
        throw object;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void e1(DownloadUrlBean object) {
        int n8;
        Object object2;
        q1 q12 = null;
        if (object != null) {
            object2 = ((DownloadUrlBean)object).getResource();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null) {
            object2 = ((DownloadUrlBean)object).getResource();
            if (object2 != null) {
                object2 = ((DownloadItem)object2).getUrl();
            } else {
                n8 = 0;
                object2 = null;
            }
            if (object2 != null && (n8 = object2.length()) != 0) {
                q12 = new q1((DownloadUrlBean)object, this);
                this.c1((DownloadUrlBean)object, q12);
                return;
            }
        }
        object2 = a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n9 = 4;
        String string3 = "url has no resource, open url";
        a$a.f((a$a)object2, string2, string3, false, n9, null);
        object = new p1(this);
        this.c1(null, (Function0)object);
    }

    private static final Unit f1(DownloadReDetectorAnalysingFragment object) {
        Navigator navigator = TheRouter.c("/web/web");
        String string2 = ((DownloadReDetectorAnalysingFragment)object).p;
        navigator = navigator.K("url", string2);
        object = ((Fragment)object).getContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private static final Unit g1(DownloadUrlBean object, DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        Object object2 = DownloadUtil.a;
        Subject subject = downloadReDetectorAnalysingFragment.q;
        String string2 = downloadReDetectorAnalysingFragment.s;
        String string3 = downloadReDetectorAnalysingFragment.t;
        String string4 = downloadReDetectorAnalysingFragment.u;
        object = ((DownloadUtil)object2).k((DownloadUrlBean)object, subject, string2, string3, string4);
        object2 = DownloadListManager.m.a();
        ((DownloadListManager)object2).p((DownloadBean)object);
        object = downloadReDetectorAnalysingFragment.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 1;
            object2 = n8;
            ((b0)object).q(object2);
        }
        downloadReDetectorAnalysingFragment.h1();
        return Unit.a;
    }

    private final void h1() {
        this.x = true;
        this.p = "";
        this.r = false;
        this.w = 0;
        DownloadListManager.m.a().b0(null);
    }

    private final void i1() {
        Object object;
        Object object2 = (y)this.getMViewBinding();
        if (object2 != null && (object2 = ((y)object2).b) != null) {
            ((LottieAnimationView)object2).setRepeatCount(-1);
            object = ak.x.a;
            boolean bl = ((x)object).a();
            object = bl ? "download_analyzing_anima_night.json" : "download_analyzing_anima.json";
            ((LottieAnimationView)object2).setAnimation((String)object);
            ((LottieAnimationView)object2).playAnimation();
        }
        if ((object2 = (y)this.getMViewBinding()) != null && (object2 = ((y)object2).e) != null) {
            object = this.y;
            ((View)object2).post((Runnable)object);
        }
    }

    private final void initView() {
        int n8;
        Object object = (y)this.getMViewBinding();
        if (object != null && (object = ((y)object).c) != null) {
            n8 = 100;
            ((ProgressBar)object).setMax(n8);
        }
        if ((object = (y)this.getMViewBinding()) != null && (object = ((y)object).b) != null) {
            ((LottieAnimationView)object).playAnimation();
            n8 = -1;
            ((LottieAnimationView)object).setRepeatCount(n8);
        }
        this.i1();
    }

    public y Z0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = py.y.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void c1(DownloadUrlBean downloadUrlBean, Function0 function0) {
        int n8;
        Object object;
        Object object2 = (y)this.getMViewBinding();
        if (object2 != null && (object2 = ((y)object2).e) != null) {
            object = this.y;
            ((View)object2).removeCallbacks((Runnable)object);
        }
        if ((object2 = (y)this.getMViewBinding()) != null && (object2 = ((y)object2).c) != null) {
            n8 = 100;
            ((ProgressBar)object2).setProgress(n8);
        }
        if ((object2 = (y)this.getMViewBinding()) != null && (object2 = ((y)object2).b) != null) {
            object = ak.x.a;
            n8 = ((x)object).a() ? 1 : 0;
            object = n8 != 0 ? "download_analyzing_success_anima_night.json" : "download_analyzing_success_anima.json";
            ((LottieAnimationView)object2).setAnimation((String)object);
            n8 = 0;
            ((LottieAnimationView)object2).setRepeatCount(0);
            object = new DownloadReDetectorAnalysingFragment$b(this, function0, downloadUrlBean);
            ((LottieAnimationView)object2).addAnimatorListener((Animator.AnimatorListener)object);
            ((LottieAnimationView)object2).playAnimation();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        boolean bl;
        Object object = a.a;
        int n8 = 4;
        String string2 = "DownloadReDetectorAnalysingFragment --> initViewData()";
        a$a.f((a$a)object, "premium_d", string2, false, n8, null);
        object = this.getArguments();
        Object object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_page_from")) == null) {
            object = object2;
        }
        this.s = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_last_page_from")) == null) {
            object = object2;
        }
        this.t = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            bl = false;
            object = null;
        }
        this.q = object = (Subject)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_link_url")) == null) {
            object = object2;
        }
        this.p = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_ops")) == null) {
            object = object2;
        }
        this.u = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_resource")) == null) {
            object = object2;
        }
        this.v = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_download_execute_download";
            bl = ((BaseBundle)object).getBoolean(string2);
        } else {
            bl = false;
            object = null;
        }
        this.O0(bl);
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "extra_module_name")) != null) {
            object2 = object;
        }
        this.P0((String)object2);
    }

    public void initViewModel() {
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        a$a a$a = a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onHiddenChanged, hidden = ");
        charSequence.append(bl);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f(a$a, string2, (String)charSequence, false, n8, null);
        if (!bl && (bl = this.x)) {
            bl = false;
            this.x = false;
            this.i1();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.initView();
        this.a1();
    }

    public void retryLoadData() {
    }
}

