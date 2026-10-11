package com.transsnet.downloader.fragment;

import ak.x;
import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.e;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsion.web.api.WebPageIdentity;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import hj.i;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import py.y;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0007*\u0001f\b\u0017\u0018\u0000 j2\u00020\u0001:\u0001kB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JQ\u0010\u001b\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00042\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u0003R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00100R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00100R\u0016\u0010@\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010;R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u00100R\u0018\u0010C\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u00100R\u0018\u0010E\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u00100R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010;R\u001b\u0010S\u001a\u00020N8BX\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0002¢\u0006\f\n\u0004\bU\u0010P\u001a\u0004\bV\u0010WRr\u0010`\u001a^\u0012\u0013\u0012\u00110H¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\\\u0012\u0013\u0012\u00110\u0013¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(]\u0012\u0013\u0012\u00110\u000b¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\f\u0012\u0013\u0012\u001109¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010_R3\u0010e\u001a\u001f\u0012\u0013\u0012\u001109¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(b\u0012\u0004\u0012\u00020\u0004\u0018\u00010a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006l"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadBottomAnalyzeFragment;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "M0", "Landroid/view/View;", "view", "P0", "(Landroid/view/View;)V", "V0", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "U0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "Lcom/transsnet/downloader/bean/DownloadUrlBean;", "urlBean", "S0", "(Lcom/transsnet/downloader/bean/DownloadUrlBean;)V", "", "pageName", "pageFrom", "subjectId", "postId", "ops", "resourceId", "taskId", "J0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "animaCallback", "Q0", "(Lkotlin/jvm/functions/Function0;)V", "onDestroy", "Lpy/y;", "c", "Lpy/y;", "viewBinding", "d", "Ljava/lang/String;", "e", "lastPageFrom", "Lcom/transsion/moviedetailapi/bean/Subject;", "f", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "g", "groupId", "", "h", "Z", "animaOnly", "i", "linkUrl", "j", "isCheckingLinkUrl", "k", "l", "resource", "m", "moduleName", "n", "Lcom/transsion/baselib/db/download/DownloadBean;", "", "o", "I", "localProgress", "p", "isCancel", "Lcom/transsnet/downloader/manager/g;", "q", "Lkotlin/Lazy;", "K0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lcom/transsnet/downloader/manager/StartDownloadHelper;", "r", "L0", "()Lcom/transsnet/downloader/manager/StartDownloadHelper;", "startDownloadHelper", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "count", "formatSize", "s", "Lkotlin/jvm/functions/Function4;", "itemSelectListener", "Lkotlin/Function1;", "isClose", "t", "Lkotlin/jvm/functions/Function1;", "closeListener", "com/transsnet/downloader/fragment/DownloadBottomAnalyzeFragment$runnable$1", "u", "Lcom/transsnet/downloader/fragment/DownloadBottomAnalyzeFragment$runnable$1;", "runnable", "v", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public class DownloadBottomAnalyzeFragment extends BaseDialog {

    /* renamed from: v  reason: collision with root package name */
    public static final a f70854v = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public y f70855c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f70856d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f70857e = "";
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Subject f70858f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f70859g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f70860h;

    /* renamed from: i  reason: collision with root package name */
    private String f70861i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f70862j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f70863k;

    /* renamed from: l  reason: collision with root package name */
    private String f70864l;

    /* renamed from: m  reason: collision with root package name */
    private String f70865m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public DownloadBean f70866n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f70867o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f70868p;

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f70869q = LazyKt.b(new t());

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f70870r = LazyKt.b(new u());

    /* renamed from: s  reason: collision with root package name */
    private Function4 f70871s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public Function1 f70872t;

    /* renamed from: u  reason: collision with root package name */
    private final DownloadBottomAnalyzeFragment$runnable$1 f70873u = new DownloadBottomAnalyzeFragment$runnable$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadBottomAnalyzeFragment f70874a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f70875b;

        b(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Function0 function0) {
            this.f70874a = downloadBottomAnalyzeFragment;
            this.f70875b = function0;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            if (this.f70874a.isAdded() && !this.f70874a.isStateSaved()) {
                Function0 function0 = this.f70875b;
                if (function0 != null) {
                    function0.invoke();
                }
                this.f70874a.dismiss();
            }
            Function1 t02 = this.f70874a.f70872t;
            if (t02 != null) {
                t02.invoke(Boolean.FALSE);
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
        private final /* synthetic */ Function1 f70876a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70876a = function1;
        }

        public final Function a() {
            return this.f70876a;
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
            this.f70876a.invoke(obj);
        }
    }

    public DownloadBottomAnalyzeFragment() {
        super(R$layout.fragment_download_res_ana);
    }

    /* access modifiers changed from: private */
    public static final g I0() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final void J0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap();
        hashMap.put(WebConstants.PAGE_FROM, str2);
        hashMap.put("subject_id", str3);
        hashMap.put("post_id", str4);
        hashMap.put("ops", str5);
        hashMap.put("resource_id", str6);
        hashMap.put("task_id", str7);
        hashMap.put("module_name", this.f70865m);
        i iVar = i.f61672a;
        if (str == null) {
            str = "download_click";
        }
        iVar.s(str, "download_click", hashMap);
        Bundle bundle = new Bundle();
        bundle.putString("resource_id", str6);
        bundle.putString("subject_id", str3);
        e.f1667a.l("download_click", bundle, getContext());
    }

    /* access modifiers changed from: private */
    public final g K0() {
        return (g) this.f70869q.getValue();
    }

    /* access modifiers changed from: private */
    public final StartDownloadHelper L0() {
        return (StartDownloadHelper) this.f70870r.getValue();
    }

    private final void M0() {
        boolean z10;
        HashMap g11;
        AppCompatTextView appCompatTextView;
        y yVar = this.f70855c;
        if (!(yVar == null || (appCompatTextView = yVar.f76698d) == null)) {
            appCompatTextView.setText(getString(R$string.download_analyzing) + " from " + this.f70864l);
        }
        if (this.f70860h) {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                g11.put("anima_only", "true");
            }
            a.C0299a.f(lg.a.f27369a, "downloadAna", "anima only~}", false, 4, (Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        if (this.f70858f == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, "downloadAna", "single， initData subject is null = " + z10 + ", ", false, 4, (Object) null);
        String str = this.f70861i;
        String str2 = null;
        if (str == null || str.length() <= 0) {
            Subject subject = this.f70858f;
            if (subject == null) {
                b0 z11 = DownloadListManager.f2287m.a().z();
                if (z11 != null) {
                    z11.j(this, new c(new s(this)));
                }
            } else if (subject != null) {
                t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadBottomAnalyzeFragment$initData$3$1(subject, this, (Continuation<? super DownloadBottomAnalyzeFragment$initData$3$1>) null), 3, (Object) null);
            }
        } else {
            this.f70862j = true;
            DownloadListManager.a aVar2 = DownloadListManager.f2287m;
            DownloadListManager a11 = aVar2.a();
            Subject subject2 = this.f70858f;
            if (subject2 != null) {
                str2 = subject2.getSubjectId();
            }
            String str3 = this.f70861i;
            Intrinsics.e(str3);
            a11.P(str2, str3);
            b0 Q = aVar2.a().Q();
            if (Q != null) {
                Q.j(this, new c(new r(this)));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit N0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, DownloadUrlBean downloadUrlBean) {
        downloadBottomAnalyzeFragment.f70862j = false;
        downloadBottomAnalyzeFragment.S0(downloadUrlBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, List list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return Unit.f74408a;
        }
        t1 unused = k.d(v.a(downloadBottomAnalyzeFragment), (CoroutineContext) null, (CoroutineStart) null, new DownloadBottomAnalyzeFragment$initData$2$1(list, downloadBottomAnalyzeFragment, (Continuation<? super DownloadBottomAnalyzeFragment$initData$2$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    private final void P0(View view) {
        LottieAnimationView lottieAnimationView;
        ProgressBar progressBar;
        y a11 = y.a(view);
        this.f70855c = a11;
        if (!(a11 == null || (progressBar = a11.f76697c) == null)) {
            progressBar.setMax(100);
        }
        y yVar = this.f70855c;
        if (!(yVar == null || (lottieAnimationView = yVar.f76696b) == null)) {
            lottieAnimationView.playAnimation();
            lottieAnimationView.setRepeatCount(-1);
        }
        V0();
    }

    public static /* synthetic */ void R0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Function0 function0, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                function0 = null;
            }
            downloadBottomAnalyzeFragment.Q0(function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAnalyzeSuccess");
    }

    private final void S0(DownloadUrlBean downloadUrlBean) {
        DownloadItem downloadItem;
        String str = null;
        if (downloadUrlBean != null) {
            downloadItem = downloadUrlBean.getResource();
        } else {
            downloadItem = null;
        }
        if (downloadItem != null) {
            DownloadItem resource = downloadUrlBean.getResource();
            if (resource != null) {
                str = resource.getUrl();
            }
            if (!(str == null || str.length() == 0)) {
                DownloadItem resource2 = downloadUrlBean.getResource();
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = downloadUrlBean.getTotalEpisode();
                t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2(resource2, this, intRef, downloadUrlBean, (Continuation<? super DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2>) null), 3, (Object) null);
                return;
            }
        }
        a.C0299a.f(lg.a.f27369a, "downloadAna", "url has no resource, open url", false, 4, (Object) null);
        Q0(new v(this));
    }

    /* access modifiers changed from: private */
    public static final Unit T0(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", downloadBottomAnalyzeFragment.f70861i), downloadBottomAnalyzeFragment.getContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final void V0() {
        AppCompatTextView appCompatTextView;
        LottieAnimationView lottieAnimationView;
        String str;
        y yVar = this.f70855c;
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
        y yVar2 = this.f70855c;
        if (yVar2 != null && (appCompatTextView = yVar2.f76699e) != null) {
            appCompatTextView.post(this.f70873u);
        }
    }

    /* access modifiers changed from: private */
    public static final StartDownloadHelper W0() {
        return new StartDownloadHelper();
    }

    public final void Q0(Function0 function0) {
        LottieAnimationView lottieAnimationView;
        String str;
        ProgressBar progressBar;
        AppCompatTextView appCompatTextView;
        y yVar = this.f70855c;
        if (!(yVar == null || (appCompatTextView = yVar.f76699e) == null)) {
            appCompatTextView.removeCallbacks(this.f70873u);
        }
        y yVar2 = this.f70855c;
        if (!(yVar2 == null || (progressBar = yVar2.f76697c) == null)) {
            progressBar.setProgress(100);
        }
        y yVar3 = this.f70855c;
        if (yVar3 != null && (lottieAnimationView = yVar3.f76696b) != null) {
            if (x.f50116a.a()) {
                str = "download_analyzing_success_anima_night.json";
            } else {
                str = "download_analyzing_success_anima.json";
            }
            lottieAnimationView.setAnimation(str);
            lottieAnimationView.setRepeatCount(0);
            lottieAnimationView.addAnimatorListener(new b(this, function0));
            lottieAnimationView.playAnimation();
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        Serializable serializable;
        String str3;
        String str4;
        String str5;
        String str6;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        String string;
        super.onCreate(bundle);
        boolean z10 = false;
        setCancelable(false);
        setStyle(0, R$style.BottomDialogTheme);
        Bundle arguments = getArguments();
        String str7 = "";
        if (arguments == null || (str = arguments.getString("extra_page_from")) == null) {
            str = str7;
        }
        this.f70856d = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("extra_last_page_from")) == null) {
            str2 = str7;
        }
        this.f70857e = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.f70858f = (Subject) serializable;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("extra_group_id")) == null) {
            str3 = str7;
        }
        this.f70859g = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            z10 = arguments5.getBoolean("extra_anima_only");
        }
        this.f70860h = z10;
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (str4 = arguments6.getString("extra_link_url")) == null) {
            str4 = str7;
        }
        this.f70861i = str4;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (str5 = arguments7.getString("extra_ops")) == null) {
            str5 = str7;
        }
        this.f70863k = str5;
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (str6 = arguments8.getString("extra_resource")) == null) {
            str6 = str7;
        }
        this.f70864l = str6;
        Bundle arguments9 = getArguments();
        if (!(arguments9 == null || (string = arguments9.getString("extra_module_name")) == null)) {
            str7 = string;
        }
        this.f70865m = str7;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g14 = logViewConfig.g()) == null)) {
            g14.put(WebConstants.PAGE_FROM, this.f70856d);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g13 = logViewConfig2.g()) == null)) {
            g13.put("last_page_from", this.f70857e);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
            g12.put("ops", this.f70863k);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (logViewConfig4 != null && (g11 = logViewConfig4.g()) != null) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "1");
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        a.C0299a.f(lg.a.f27369a, "TAG", "onCreateDialog: ", false, 4, (Object) null);
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = a0.a(168.0f);
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onDestroy() {
        String str;
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        aVar.a().Y((b0) null);
        aVar.a().b0((b0) null);
        super.onDestroy();
        DownloadBean downloadBean = this.f70866n;
        if (downloadBean != null) {
            Long size = downloadBean.getSize();
            if (size == null || (str = oh.b.a(size.longValue(), 1)) == null) {
                str = "";
            }
            Function4 function4 = this.f70871s;
            if (function4 != null) {
                function4.invoke(1, str, downloadBean, Boolean.valueOf(this.f70868p));
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        P0(view);
        M0();
    }

    /* access modifiers changed from: private */
    public final void U0(DownloadBean downloadBean) {
    }
}
