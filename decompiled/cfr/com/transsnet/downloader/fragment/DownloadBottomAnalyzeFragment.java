/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import ak.x;
import android.animation.Animator;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.google.android.material.bottomsheet.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.e;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$a;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$b;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$c;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$initData$2$1;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$initData$3$1;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$runnable$1;
import com.transsnet.downloader.fragment.r;
import com.transsnet.downloader.fragment.s;
import com.transsnet.downloader.fragment.t;
import com.transsnet.downloader.fragment.u;
import com.transsnet.downloader.fragment.v;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import oh.b;
import py.y;

public class DownloadBottomAnalyzeFragment
extends BaseDialog {
    public static final DownloadBottomAnalyzeFragment$a v;
    private y c;
    private String d;
    private String e;
    private Subject f;
    private String g;
    private boolean h;
    private String i;
    private boolean j;
    private String k;
    private String l;
    private String m;
    private DownloadBean n;
    private int o;
    private boolean p;
    private final Lazy q;
    private final Lazy r;
    private Function4 s;
    private Function1 t;
    private final DownloadBottomAnalyzeFragment$runnable$1 u;

    static {
        DownloadBottomAnalyzeFragment$a downloadBottomAnalyzeFragment$a;
        v = downloadBottomAnalyzeFragment$a = new DownloadBottomAnalyzeFragment$a(null);
    }

    public DownloadBottomAnalyzeFragment() {
        int n8 = R$layout.fragment_download_res_ana;
        super(n8);
        Object object = "";
        this.d = object;
        this.e = object;
        object = new t();
        this.q = object = LazyKt.b((Function0)object);
        object = new u();
        this.r = object = LazyKt.b((Function0)object);
        this.u = object = new DownloadBottomAnalyzeFragment$runnable$1(this);
    }

    public static final /* synthetic */ String A0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.d;
    }

    public static final /* synthetic */ StartDownloadHelper B0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.L0();
    }

    public static final /* synthetic */ Subject C0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.f;
    }

    public static final /* synthetic */ y D0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.c;
    }

    public static final /* synthetic */ boolean E0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.j;
    }

    public static final /* synthetic */ void F0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, DownloadBean downloadBean) {
        downloadBottomAnalyzeFragment.n = downloadBean;
    }

    public static final /* synthetic */ void G0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, DownloadBean downloadBean) {
        downloadBottomAnalyzeFragment.U0(downloadBean);
    }

    public static final /* synthetic */ void H0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, int n8) {
        downloadBottomAnalyzeFragment.o = n8;
    }

    private static final g I0() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final void J0(String object, String object2, String object3, String string2, String object4, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_from", (String)object2);
        object2 = "subject_id";
        hashMap.put((String)object2, (String)object3);
        String string5 = "post_id";
        hashMap.put(string5, string2);
        hashMap.put("ops", (String)object4);
        string2 = "resource_id";
        hashMap.put(string2, string3);
        hashMap.put("task_id", string4);
        string4 = this.m;
        hashMap.put("module_name", string4);
        object4 = hj.i.a;
        string4 = "download_click";
        if (object == null) {
            object = string4;
        }
        ((hj.i)object4).s((String)object, string4, hashMap);
        object = new Bundle();
        ((BaseBundle)object).putString(string2, string3);
        ((BaseBundle)object).putString((String)object2, (String)object3);
        object2 = com.transsion.baselib.report.e.a;
        object3 = this.getContext();
        ((e)object2).l(string4, (Bundle)object, (Context)object3);
    }

    private final g K0() {
        return (g)this.q.getValue();
    }

    private final StartDownloadHelper L0() {
        return (StartDownloadHelper)this.r.getValue();
    }

    private final void M0() {
        int n8;
        Object object;
        Object object2;
        Object object3;
        int n9;
        Object object4 = this.c;
        if (object4 != null && (object4 = ((y)object4).d) != null) {
            n9 = R$string.download_analyzing;
            object3 = this.getString(n9);
            object2 = this.l;
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object3);
            ((StringBuilder)object).append(" from ");
            ((StringBuilder)object).append((String)object2);
            object3 = ((StringBuilder)object).toString();
            ((TextView)object4).setText((CharSequence)object3);
        }
        if ((n8 = this.h) != 0) {
            object4 = this.getLogViewConfig();
            if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
                object3 = "anima_only";
                object2 = "true";
                object4.put(object3, object2);
            }
            a$a.f(lg.a.a, "downloadAna", "anima only~}", false, 4, null);
            return;
        }
        a$a a$a = lg.a.a;
        object4 = this.f;
        n9 = 1;
        if (object4 == null) {
            n8 = n9;
        } else {
            n8 = 0;
            object4 = null;
        }
        object2 = new StringBuilder();
        object = "single\uff0c initData subject is null = ";
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(n8 != 0);
        ((StringBuilder)object2).append(", ");
        String string2 = ((StringBuilder)object2).toString();
        int n10 = 4;
        String string3 = "downloadAna";
        a$a.f(a$a, string3, string2, false, n10, null);
        object4 = this.i;
        object2 = null;
        if (object4 != null && (n8 = object4.length()) > 0) {
            this.j = n9;
            object4 = DownloadListManager.m;
            object3 = ((DownloadListManager$a)object4).a();
            object = this.f;
            if (object != null) {
                object2 = ((Subject)object).getSubjectId();
            }
            object = this.i;
            Intrinsics.e(object);
            ((DownloadListManager)object3).P((String)object2, (String)object);
            object4 = ((DownloadListManager$a)object4).a().Q();
            if (object4 != null) {
                object3 = new r(this);
                object2 = new DownloadBottomAnalyzeFragment$c((Function1)object3);
                ((LiveData)object4).j(this, (c0)object2);
            }
        } else {
            object4 = this.f;
            if (object4 == null) {
                object4 = DownloadListManager.m.a().z();
                if (object4 != null) {
                    object3 = new s(this);
                    object2 = new DownloadBottomAnalyzeFragment$c((Function1)object3);
                    ((LiveData)object4).j(this, (c0)object2);
                }
            } else if (object4 != null) {
                object = androidx.lifecycle.v.a(this);
                DownloadBottomAnalyzeFragment$initData$3$1 downloadBottomAnalyzeFragment$initData$3$1 = new DownloadBottomAnalyzeFragment$initData$3$1((Subject)object4, this, null);
                int n11 = 3;
                kotlinx.coroutines.i.d((n0)object, null, null, downloadBottomAnalyzeFragment$initData$3$1, n11, null);
            }
        }
    }

    private static final Unit N0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, DownloadUrlBean downloadUrlBean) {
        downloadBottomAnalyzeFragment.j = false;
        downloadBottomAnalyzeFragment.S0(downloadUrlBean);
        return Unit.a;
    }

    private static final Unit O0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, List list2) {
        boolean bl;
        Collection collection = list2;
        collection = list2;
        if (collection != null && !(bl = collection.isEmpty())) {
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(downloadBottomAnalyzeFragment);
            DownloadBottomAnalyzeFragment$initData$2$1 downloadBottomAnalyzeFragment$initData$2$1 = new DownloadBottomAnalyzeFragment$initData$2$1(list2, downloadBottomAnalyzeFragment, null);
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadBottomAnalyzeFragment$initData$2$1, 3, null);
            return Unit.a;
        }
        return Unit.a;
    }

    private final void P0(View object) {
        int n8;
        this.c = object = y.a((View)object);
        if (object != null && (object = ((y)object).c) != null) {
            n8 = 100;
            ((ProgressBar)object).setMax(n8);
        }
        if ((object = this.c) != null && (object = ((y)object).b) != null) {
            ((LottieAnimationView)object).playAnimation();
            n8 = -1;
            ((LottieAnimationView)object).setRepeatCount(n8);
        }
        this.V0();
    }

    public static /* synthetic */ void R0(DownloadBottomAnalyzeFragment object, Function0 function0, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                function0 = null;
            }
            ((DownloadBottomAnalyzeFragment)object).Q0(function0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAnalyzeSuccess");
        throw object;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void S0(DownloadUrlBean downloadUrlBean) {
        int n8 = 0;
        Object object = null;
        Object object2 = downloadUrlBean != null ? downloadUrlBean.getResource() : null;
        if (object2 != null) {
            object2 = downloadUrlBean.getResource();
            if (object2 != null) {
                object = ((DownloadItem)object2).getUrl();
            }
            if (object != null && (n8 = object.length()) != 0) {
                DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2 downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2;
                object2 = downloadUrlBean.getResource();
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = n8 = downloadUrlBean.getTotalEpisode();
                LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
                object = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2;
                DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this;
                downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2 = new DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2((DownloadItem)object2, this, ref$IntRef, downloadUrlBean, null);
                int n9 = 3;
                kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2, n9, null);
                return;
            }
        }
        object = lg.a.a;
        int n10 = 4;
        object2 = "downloadAna";
        String string2 = "url has no resource, open url";
        Object var5_6 = null;
        a$a.f((a$a)object, (String)object2, string2, false, n10, null);
        object = new v(this);
        this.Q0((Function0)object);
    }

    private static final Unit T0(DownloadBottomAnalyzeFragment object) {
        Navigator navigator = TheRouter.c("/web/web");
        String string2 = ((DownloadBottomAnalyzeFragment)object).i;
        navigator = navigator.K("url", string2);
        object = ((Fragment)object).getContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final void U0(DownloadBean downloadBean) {
    }

    private final void V0() {
        Object object;
        Object object2 = this.c;
        if (object2 != null && (object2 = ((y)object2).b) != null) {
            ((LottieAnimationView)object2).setRepeatCount(-1);
            object = x.a;
            boolean bl = ((x)object).a();
            object = bl ? "download_analyzing_anima_night.json" : "download_analyzing_anima.json";
            ((LottieAnimationView)object2).setAnimation((String)object);
            ((LottieAnimationView)object2).playAnimation();
        }
        if ((object2 = this.c) != null && (object2 = ((y)object2).e) != null) {
            object = this.u;
            ((View)object2).post((Runnable)object);
        }
    }

    private static final StartDownloadHelper W0() {
        StartDownloadHelper startDownloadHelper = new StartDownloadHelper();
        return startDownloadHelper;
    }

    public static /* synthetic */ StartDownloadHelper n0() {
        return DownloadBottomAnalyzeFragment.W0();
    }

    public static /* synthetic */ Unit o0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return DownloadBottomAnalyzeFragment.T0(downloadBottomAnalyzeFragment);
    }

    public static /* synthetic */ Unit p0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, DownloadUrlBean downloadUrlBean) {
        return DownloadBottomAnalyzeFragment.N0(downloadBottomAnalyzeFragment, downloadUrlBean);
    }

    public static /* synthetic */ Unit q0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, List list2) {
        return DownloadBottomAnalyzeFragment.O0(downloadBottomAnalyzeFragment, list2);
    }

    public static /* synthetic */ g r0() {
        return DownloadBottomAnalyzeFragment.I0();
    }

    public static final /* synthetic */ void s0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
        downloadBottomAnalyzeFragment.J0(string2, string3, string4, string5, string6, string7, string8);
    }

    public static final /* synthetic */ Function1 t0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.t;
    }

    public static final /* synthetic */ DownloadBean u0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.n;
    }

    public static final /* synthetic */ g v0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.K0();
    }

    public static final /* synthetic */ String w0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.g;
    }

    public static final /* synthetic */ String x0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.e;
    }

    public static final /* synthetic */ int y0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.o;
    }

    public static final /* synthetic */ String z0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        return downloadBottomAnalyzeFragment.k;
    }

    public final void Q0(Function0 function0) {
        int n8;
        Object object;
        Object object2 = this.c;
        if (object2 != null && (object2 = ((y)object2).e) != null) {
            object = this.u;
            ((View)object2).removeCallbacks((Runnable)object);
        }
        if ((object2 = this.c) != null && (object2 = ((y)object2).c) != null) {
            n8 = 100;
            ((ProgressBar)object2).setProgress(n8);
        }
        if ((object2 = this.c) != null && (object2 = ((y)object2).b) != null) {
            object = x.a;
            n8 = ((x)object).a() ? 1 : 0;
            object = n8 != 0 ? "download_analyzing_success_anima_night.json" : "download_analyzing_success_anima.json";
            ((LottieAnimationView)object2).setAnimation((String)object);
            n8 = 0;
            ((LottieAnimationView)object2).setRepeatCount(0);
            object = new DownloadBottomAnalyzeFragment$b(this, function0);
            ((LottieAnimationView)object2).addAnimatorListener((Animator.AnimatorListener)object);
            ((LottieAnimationView)object2).playAnimation();
        }
    }

    public void onCreate(Bundle object) {
        String string2;
        super.onCreate((Bundle)object);
        boolean bl = false;
        object = null;
        this.setCancelable(false);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        Object object2 = this.getArguments();
        Object object3 = "";
        if (object2 == null || (object2 = ((BaseBundle)object2).getString(string2 = "extra_page_from")) == null) {
            object2 = object3;
        }
        this.d = object2;
        object2 = this.getArguments();
        if (object2 == null || (object2 = ((BaseBundle)object2).getString(string2 = "extra_last_page_from")) == null) {
            object2 = object3;
        }
        this.e = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            string2 = "extra_subject";
            object2 = ((Bundle)object2).getSerializable(string2);
        } else {
            n8 = 0;
            object2 = null;
        }
        this.f = object2 = (Subject)object2;
        object2 = this.getArguments();
        if (object2 == null || (object2 = ((BaseBundle)object2).getString(string2 = "extra_group_id")) == null) {
            object2 = object3;
        }
        this.g = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "extra_anima_only";
            bl = ((BaseBundle)object2).getBoolean((String)object);
        }
        this.h = bl;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "extra_link_url"))) == null) {
            object = object3;
        }
        this.i = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "extra_ops"))) == null) {
            object = object3;
        }
        this.k = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "extra_resource"))) == null) {
            object = object3;
        }
        this.l = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object2 = "extra_module_name"))) != null) {
            object3 = object;
        }
        this.m = object3;
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = "page_from";
            object3 = this.d;
            object.put(object2, object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "last_page_from";
            object3 = this.e;
            object.put(object2, object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "ops";
            object3 = this.k;
            object.put(object2, object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "type";
            object3 = "1";
            object.put(object2, object3);
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        Object object2 = lg.a.a;
        int n9 = 4;
        Object object3 = "onCreateDialog: ";
        a a9 = null;
        a$a.f((a$a)object2, "TAG", (String)object3, false, n9, null);
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n10 = this.getTheme();
        object2 = new c((Context)object, n10);
        Window window = ((Dialog)object2).getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = ((Dialog)object2).getWindow()) != null) {
            int n11;
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            object3 = window.getAttributes();
            if (object3 == null) {
                object3 = new WindowManager.LayoutParams();
            }
            a9 = a.a;
            ((WindowManager.LayoutParams)object3).width = n11 = a9.b((Context)object);
            ((WindowManager.LayoutParams)object3).height = n11 = a0.a(168.0f);
            n11 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes((WindowManager.LayoutParams)object3);
        }
        return object2;
    }

    public void onDestroy() {
        Object object = DownloadListManager.m;
        Object object2 = ((DownloadListManager$a)object).a();
        int n8 = 0;
        Integer n9 = null;
        ((DownloadListManager)object2).Y(null);
        ((DownloadListManager$a)object).a().b0(null);
        super.onDestroy();
        object = this.n;
        if (object != null) {
            Function4 function4;
            long l8;
            object2 = ((DownloadBean)object).getSize();
            n8 = 1;
            if (object2 == null || (object2 = b.a(l8 = ((Number)object2).longValue(), n8)) == null) {
                object2 = "";
            }
            if ((function4 = this.s) != null) {
                n9 = n8;
                boolean bl = this.p;
                Boolean bl2 = bl;
                function4.invoke(n9, object2, object, bl2);
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.P0(view);
        this.M0();
    }
}

