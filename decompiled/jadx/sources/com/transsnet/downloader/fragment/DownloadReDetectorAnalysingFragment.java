package com.transsnet.downloader.fragment;

import ak.x;
import android.animation.Animator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebPageIdentity;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import py.y;

@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0007*\u0001?\b\u0016\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J!\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010#¢\u0006\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010(R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010(R\u0018\u00106\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010(R\u0018\u00108\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u0010(R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010/R\u0014\u0010B\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorAnalysingFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorSingleResBaseFragment;", "Lpy/y;", "<init>", "()V", "", "a1", "initView", "i1", "Lcom/transsnet/downloader/bean/DownloadUrlBean;", "urlBean", "e1", "(Lcom/transsnet/downloader/bean/DownloadUrlBean;)V", "h1", "initViewData", "Landroid/view/LayoutInflater;", "inflater", "Z0", "(Landroid/view/LayoutInflater;)Lpy/y;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewModel", "initListener", "retryLoadData", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "hidden", "onHiddenChanged", "(Z)V", "Lkotlin/Function0;", "animaCallback", "c1", "(Lcom/transsnet/downloader/bean/DownloadUrlBean;Lkotlin/jvm/functions/Function0;)V", "p", "Ljava/lang/String;", "linkUrl", "Lcom/transsion/moviedetailapi/bean/Subject;", "q", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "r", "Z", "isCheckingLinkUrl", "s", "pageFrom", "t", "lastPageFrom", "u", "ops", "v", "resourceFrom", "", "w", "I", "localProgress", "x", "isResetLinkUrl", "com/transsnet/downloader/fragment/DownloadReDetectorAnalysingFragment$runnable$1", "y", "Lcom/transsnet/downloader/fragment/DownloadReDetectorAnalysingFragment$runnable$1;", "runnable", "z", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class DownloadReDetectorAnalysingFragment extends DownloadReDetectorSingleResBaseFragment<y> {

    /* renamed from: z  reason: collision with root package name */
    public static final a f70941z = new a((DefaultConstructorMarker) null);

    /* renamed from: p  reason: collision with root package name */
    private String f70942p;

    /* renamed from: q  reason: collision with root package name */
    private Subject f70943q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f70944r;

    /* renamed from: s  reason: collision with root package name */
    private String f70945s = "";

    /* renamed from: t  reason: collision with root package name */
    private String f70946t = "";

    /* renamed from: u  reason: collision with root package name */
    private String f70947u;

    /* renamed from: v  reason: collision with root package name */
    private String f70948v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public int f70949w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f70950x;

    /* renamed from: y  reason: collision with root package name */
    private final DownloadReDetectorAnalysingFragment$runnable$1 f70951y = new DownloadReDetectorAnalysingFragment$runnable$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorAnalysingFragment a(String str, Subject subject, String str2, String str3, String str4, String str5, Boolean bool, String str6) {
            DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment = new DownloadReDetectorAnalysingFragment();
            downloadReDetectorAnalysingFragment.setArguments(d.b(TuplesKt.a("extra_page_from", str2), TuplesKt.a("extra_last_page_from", str3), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_link_url", str), TuplesKt.a("extra_ops", str4), TuplesKt.a("extra_resource", str5), TuplesKt.a("extra_download_execute_download", bool), TuplesKt.a("extra_module_name", str6)));
            return downloadReDetectorAnalysingFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorAnalysingFragment f70952a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f70953b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ DownloadUrlBean f70954c;

        b(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment, Function0 function0, DownloadUrlBean downloadUrlBean) {
            this.f70952a = downloadReDetectorAnalysingFragment;
            this.f70953b = function0;
            this.f70954c = downloadUrlBean;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationEnd(Animator animator) {
            b0 m11;
            LottieAnimationView lottieAnimationView;
            Intrinsics.h(animator, "animation");
            y yVar = (y) this.f70952a.getMViewBinding();
            if (!(yVar == null || (lottieAnimationView = yVar.f76696b) == null)) {
                lottieAnimationView.removeAnimatorListener(this);
            }
            if (this.f70952a.isAdded() && !this.f70952a.isStateSaved()) {
                Function0 function0 = this.f70953b;
                if (function0 != null) {
                    function0.invoke();
                }
                if (this.f70954c == null) {
                    a.C0299a aVar = lg.a.f27369a;
                    String tag = this.f70952a.getTAG();
                    Intrinsics.g(tag, "<get-TAG>(...)");
                    a.C0299a.f(aVar, tag, "onAnalyzeSuccess ,  close 2", false, 4, (Object) null);
                    DownloadResourcesDetectorViewModel s02 = this.f70952a.s0();
                    if (!(s02 == null || (m11 = s02.m()) == null)) {
                        m11.q(Boolean.TRUE);
                    }
                    this.f70952a.m0();
                }
            }
        }

        public void onAnimationRepeat(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            Intrinsics.h(animator, "animation");
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f70955a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70955a = function1;
        }

        public final Function a() {
            return this.f70955a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f70955a.invoke(obj);
        }
    }

    private final void a1() {
        String str;
        y yVar;
        AppCompatTextView appCompatTextView;
        if (!(this.f70948v == null || (yVar = (y) getMViewBinding()) == null || (appCompatTextView = yVar.f76698d) == null)) {
            appCompatTextView.setText(getString(R$string.download_analyzing) + " from " + this.f70948v);
        }
        String str2 = this.f70942p;
        if (str2 != null && str2.length() > 0) {
            this.f70944r = true;
            DownloadListManager.a aVar = DownloadListManager.f2287m;
            DownloadListManager a11 = aVar.a();
            Subject subject = this.f70943q;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            String str3 = this.f70942p;
            Intrinsics.e(str3);
            a11.P(str, str3);
            b0 Q = aVar.a().Q();
            if (Q != null) {
                Q.j(this, new c(new o1(this)));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit b1(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment, DownloadUrlBean downloadUrlBean) {
        downloadReDetectorAnalysingFragment.f70944r = false;
        downloadReDetectorAnalysingFragment.e1(downloadUrlBean);
        return Unit.f74408a;
    }

    public static /* synthetic */ void d1(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment, DownloadUrlBean downloadUrlBean, Function0 function0, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                function0 = null;
            }
            downloadReDetectorAnalysingFragment.c1(downloadUrlBean, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAnalyzeSuccess");
    }

    private final void e1(DownloadUrlBean downloadUrlBean) {
        DownloadItem downloadItem;
        String str;
        if (downloadUrlBean != null) {
            downloadItem = downloadUrlBean.getResource();
        } else {
            downloadItem = null;
        }
        if (downloadItem != null) {
            DownloadItem resource = downloadUrlBean.getResource();
            if (resource != null) {
                str = resource.getUrl();
            } else {
                str = null;
            }
            if (!(str == null || str.length() == 0)) {
                c1(downloadUrlBean, new q1(downloadUrlBean, this));
                return;
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "url has no resource, open url", false, 4, (Object) null);
        c1((DownloadUrlBean) null, new p1(this));
    }

    /* access modifiers changed from: private */
    public static final Unit f1(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", downloadReDetectorAnalysingFragment.f70942p), downloadReDetectorAnalysingFragment.getContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(DownloadUrlBean downloadUrlBean, DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        b0 p11;
        DownloadListManager.f2287m.a().p(DownloadUtil.f2283a.k(downloadUrlBean, downloadReDetectorAnalysingFragment.f70943q, downloadReDetectorAnalysingFragment.f70945s, downloadReDetectorAnalysingFragment.f70946t, downloadReDetectorAnalysingFragment.f70947u));
        DownloadResourcesDetectorViewModel s02 = downloadReDetectorAnalysingFragment.s0();
        if (!(s02 == null || (p11 = s02.p()) == null)) {
            p11.q(1);
        }
        downloadReDetectorAnalysingFragment.h1();
        return Unit.f74408a;
    }

    private final void h1() {
        this.f70950x = true;
        this.f70942p = "";
        this.f70944r = false;
        this.f70949w = 0;
        DownloadListManager.f2287m.a().b0((b0) null);
    }

    private final void i1() {
        AppCompatTextView appCompatTextView;
        LottieAnimationView lottieAnimationView;
        String str;
        y yVar = (y) getMViewBinding();
        if (!(yVar == null || (lottieAnimationView = yVar.f76696b) == null)) {
            lottieAnimationView.setRepeatCount(-1);
            if (x.f50116a.a()) {
                str = "download_analyzing_anima_night.json";
            } else {
                str = "download_analyzing_anima.json";
            }
            lottieAnimationView.setAnimation(str);
            lottieAnimationView.playAnimation();
        }
        y yVar2 = (y) getMViewBinding();
        if (yVar2 != null && (appCompatTextView = yVar2.f76699e) != null) {
            appCompatTextView.post(this.f70951y);
        }
    }

    private final void initView() {
        LottieAnimationView lottieAnimationView;
        ProgressBar progressBar;
        y yVar = (y) getMViewBinding();
        if (!(yVar == null || (progressBar = yVar.f76697c) == null)) {
            progressBar.setMax(100);
        }
        y yVar2 = (y) getMViewBinding();
        if (!(yVar2 == null || (lottieAnimationView = yVar2.f76696b) == null)) {
            lottieAnimationView.playAnimation();
            lottieAnimationView.setRepeatCount(-1);
        }
        i1();
    }

    /* renamed from: Z0 */
    public y getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        y c11 = y.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void c1(DownloadUrlBean downloadUrlBean, Function0 function0) {
        LottieAnimationView lottieAnimationView;
        String str;
        ProgressBar progressBar;
        AppCompatTextView appCompatTextView;
        y yVar = (y) getMViewBinding();
        if (!(yVar == null || (appCompatTextView = yVar.f76699e) == null)) {
            appCompatTextView.removeCallbacks(this.f70951y);
        }
        y yVar2 = (y) getMViewBinding();
        if (!(yVar2 == null || (progressBar = yVar2.f76697c) == null)) {
            progressBar.setProgress(100);
        }
        y yVar3 = (y) getMViewBinding();
        if (yVar3 != null && (lottieAnimationView = yVar3.f76696b) != null) {
            if (x.f50116a.a()) {
                str = "download_analyzing_success_anima_night.json";
            } else {
                str = "download_analyzing_success_anima.json";
            }
            lottieAnimationView.setAnimation(str);
            lottieAnimationView.setRepeatCount(0);
            lottieAnimationView.addAnimatorListener(new b(this, function0, downloadUrlBean));
            lottieAnimationView.playAnimation();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        String str;
        String str2;
        Serializable serializable;
        String str3;
        String str4;
        String str5;
        boolean z10;
        String string;
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadReDetectorAnalysingFragment --> initViewData()", false, 4, (Object) null);
        Bundle arguments = getArguments();
        String str6 = "";
        if (arguments == null || (str = arguments.getString("extra_page_from")) == null) {
            str = str6;
        }
        this.f70945s = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("extra_last_page_from")) == null) {
            str2 = str6;
        }
        this.f70946t = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.f70943q = (Subject) serializable;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("extra_link_url")) == null) {
            str3 = str6;
        }
        this.f70942p = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str4 = arguments5.getString("extra_ops")) == null) {
            str4 = str6;
        }
        this.f70947u = str4;
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (str5 = arguments6.getString("extra_resource")) == null) {
            str5 = str6;
        }
        this.f70948v = str5;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            z10 = arguments7.getBoolean("extra_download_execute_download");
        } else {
            z10 = false;
        }
        O0(z10);
        Bundle arguments8 = getArguments();
        if (!(arguments8 == null || (string = arguments8.getString("extra_module_name")) == null)) {
            str6 = string;
        }
        P0(str6);
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "onHiddenChanged, hidden = " + z10, false, 4, (Object) null);
        if (!z10 && this.f70950x) {
            this.f70950x = false;
            i1();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initView();
        a1();
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
