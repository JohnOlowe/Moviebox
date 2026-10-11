package com.transsnet.downloader.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.memberapi.IMemberApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.downloader.widget.DownloadPathEntranceView;
import com.transsnet.downloader.widget.DownloadView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ok.b;
import py.g0;
import py.s0;

@SourceDebugExtension
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorSingleResFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorSingleResBaseFragment;", "Lpy/g0;", "<init>", "()V", "", "Z0", "h1", "initViewData", "onResume", "v0", "x0", "w0", "y0", "Landroid/view/LayoutInflater;", "inflater", "a1", "(Landroid/view/LayoutInflater;)Lpy/g0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "Lcom/transsion/baselib/db/download/DownloadBean;", "item", "Q0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "p", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadReDetectorSingleResFragment extends DownloadReDetectorSingleResBaseFragment<g0> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f71080p = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorSingleResFragment a(String str) {
            DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment = new DownloadReDetectorSingleResFragment();
            downloadReDetectorSingleResFragment.setArguments(d.b(TuplesKt.a("extra_module_name", str)));
            return downloadReDetectorSingleResFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements ok.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorSingleResFragment f71081a;

        b(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment) {
            this.f71081a = downloadReDetectorSingleResFragment;
        }

        public void a(boolean z10) {
            b.a.a(this, z10);
        }

        public void onFail() {
            ok.c cVar = ok.c.f62876a;
            String classTag = this.f71081a.getClassTag();
            cVar.a(classTag + " --> interception() --> onFail() --> 失败了");
        }

        public void onSuccess() {
            this.f71081a.R0();
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71082a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71082a = function1;
        }

        public final Function a() {
            return this.f71082a;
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
            this.f71082a.invoke(obj);
        }
    }

    private final void Z0() {
        DownloadPathEntranceView downloadPathEntranceView;
        DownloadPathEntranceView downloadPathEntranceView2;
        if (G0()) {
            g0 g0Var = (g0) getMViewBinding();
            if (g0Var != null && (downloadPathEntranceView2 = g0Var.f76450i) != null) {
                downloadPathEntranceView2.onPermissionDenied();
                return;
            }
            return;
        }
        g0 g0Var2 = (g0) getMViewBinding();
        if (g0Var2 != null && (downloadPathEntranceView = g0Var2.f76450i) != null) {
            downloadPathEntranceView.onPermissionRefresh();
        }
    }

    /* access modifiers changed from: private */
    public static final void b1(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        downloadReDetectorSingleResFragment.m0();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002f, code lost:
        if (r3.isMultiresolution() == true) goto L_0x0033;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c1(com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment r8, android.view.View r9) {
        /*
            nh.m r9 = nh.m.f34545a
            boolean r9 = r9.e()
            if (r9 != 0) goto L_0x0010
            uh.b$a r8 = uh.b.f35468a
            int r9 = com.tn.lib.widget.R$string.no_network_toast
            r8.d(r9)
            return
        L_0x0010:
            com.transsnet.downloader.DownloadManagerApi$a r9 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r0 = r9.a()
            com.transsion.baselib.db.download.DownloadBean r1 = r8.K0()
            r2 = 0
            if (r1 == 0) goto L_0x0022
            java.lang.String r1 = r1.getResourceId()
            goto L_0x0023
        L_0x0022:
            r1 = r2
        L_0x0023:
            com.transsion.baselib.db.download.DownloadBean r3 = r8.K0()
            r4 = 0
            if (r3 == 0) goto L_0x0032
            boolean r3 = r3.isMultiresolution()
            r5 = 1
            if (r3 != r5) goto L_0x0032
            goto L_0x0033
        L_0x0032:
            r5 = r4
        L_0x0033:
            boolean r0 = r0.w0(r2, r1, r4, r5)
            if (r0 == 0) goto L_0x005a
            com.transsion.baselib.db.download.DownloadBean r0 = r8.K0()
            if (r0 == 0) goto L_0x0059
            java.lang.String r2 = r0.getSubjectId()
            if (r2 == 0) goto L_0x0059
            com.transsnet.downloader.DownloadManagerApi r1 = r9.a()
            android.content.Context r3 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.e(r3)
            r6 = 8
            r7 = 0
            java.lang.String r4 = "Download_Dialog"
            r5 = 0
            com.transsnet.downloader.DownloadManagerApi.z0(r1, r2, r3, r4, r5, r6, r7)
        L_0x0059:
            return
        L_0x005a:
            java.lang.Class<com.transsion.commercializationapi.ITaskCenterApi> r9 = com.transsion.commercializationapi.ITaskCenterApi.class
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.Object r9 = com.therouter.TheRouter.d(r9, r0)
            com.transsion.commercializationapi.ITaskCenterApi r9 = (com.transsion.commercializationapi.ITaskCenterApi) r9
            if (r9 == 0) goto L_0x008a
            com.transsion.baselib.db.download.DownloadBean r0 = r8.K0()
            if (r0 == 0) goto L_0x0075
            int r0 = r0.getResolution()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0076
        L_0x0075:
            r0 = r2
        L_0x0076:
            com.transsion.baselib.db.download.DownloadBean r1 = r8.K0()
            if (r1 == 0) goto L_0x0080
            java.lang.String r2 = r1.getGenre()
        L_0x0080:
            com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment$b r1 = new com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment$b
            r1.<init>(r8)
            com.transsion.memberapi.MemberSceneType r8 = com.transsion.memberapi.MemberSceneType.SCENE_HDDL
            r9.f(r0, r2, r1, r8)
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment.c1(com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final Unit d1(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        b0 p11;
        Intrinsics.h(view, "it");
        DownloadResourcesDetectorViewModel s02 = downloadReDetectorSingleResFragment.s0();
        if (!(s02 == null || (p11 = s02.p()) == null)) {
            p11.q(4);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit e1(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        Intrinsics.h(view, "it");
        DownloadUtil downloadUtil = DownloadUtil.f2283a;
        if (downloadUtil.D()) {
            if (downloadReDetectorSingleResFragment.G0()) {
                downloadReDetectorSingleResFragment.F0();
            }
            return Unit.f74408a;
        } else if (downloadReDetectorSingleResFragment.t0()) {
            downloadReDetectorSingleResFragment.C0(false);
            com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("download_root_path_permission_first", false);
            downloadReDetectorSingleResFragment.r0().a(downloadUtil.v());
            return Unit.f74408a;
        } else {
            if (downloadUtil.F(downloadReDetectorSingleResFragment)) {
                downloadReDetectorSingleResFragment.D0(true);
                a0.f72043a.x();
            } else {
                downloadReDetectorSingleResFragment.r0().a(downloadUtil.v());
            }
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f1(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, my.b bVar) {
        DownloadPathEntranceView downloadPathEntranceView;
        if (bVar == null) {
            return Unit.f74408a;
        }
        downloadReDetectorSingleResFragment.B0(bVar);
        a.C0299a aVar = lg.a.f27369a;
        String tag = downloadReDetectorSingleResFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        String d11 = bVar.d();
        a.C0299a.f(aVar, tag, "path select path = " + d11 + " ", false, 4, (Object) null);
        g0 g0Var = (g0) downloadReDetectorSingleResFragment.getMViewBinding();
        if (!(g0Var == null || (downloadPathEntranceView = g0Var.f76450i) == null)) {
            downloadPathEntranceView.updatePathName(bVar.d(), bVar.a());
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, List list) {
        DownloadPathEntranceView downloadPathEntranceView;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            my.b bVar = (my.b) it.next();
            if (bVar.f()) {
                downloadReDetectorSingleResFragment.B0(bVar);
                a.C0299a aVar = lg.a.f27369a;
                String tag = downloadReDetectorSingleResFragment.getTAG();
                Intrinsics.g(tag, "<get-TAG>(...)");
                String d11 = bVar.d();
                a.C0299a.f(aVar, tag, "cur download path = " + d11 + " ", false, 4, (Object) null);
                com.transsion.baselib.report.launch.b bVar2 = com.transsion.baselib.report.launch.b.f1681a;
                bVar2.b().putString("download_root_path", bVar.b());
                bVar2.b().putString("download_root_path_name", bVar.d());
                bVar2.b().putInt("download_root_path_type", bVar.e());
                g0 g0Var = (g0) downloadReDetectorSingleResFragment.getMViewBinding();
                if (g0Var != null && (downloadPathEntranceView = g0Var.f76450i) != null) {
                    downloadPathEntranceView.updatePathName(bVar.d(), bVar.a());
                }
            }
        }
        return Unit.f74408a;
    }

    private final void h1() {
        DownloadView downloadView;
        String str;
        g0 g0Var = (g0) getMViewBinding();
        if (g0Var != null && (downloadView = g0Var.f76447f) != null) {
            DownloadBean K0 = K0();
            if (K0 != null) {
                str = K0.getResourceId();
            } else {
                str = null;
            }
            DownloadView.setShowType$default(downloadView, (String) null, str, Boolean.FALSE, false, 0, 24, (Object) null);
        }
    }

    public void Q0(DownloadBean downloadBean) {
        String str;
        long j11;
        s0 s0Var;
        AppCompatImageView appCompatImageView;
        Integer requireMemberType;
        s0 s0Var2;
        AppCompatImageView appCompatImageView2;
        s0 s0Var3;
        AppCompatImageView appCompatImageView3;
        s0 s0Var4;
        AppCompatTextView appCompatTextView;
        s0 s0Var5;
        AppCompatTextView appCompatTextView2;
        s0 s0Var6;
        AppCompatTextView appCompatTextView3;
        Intrinsics.h(downloadBean, WebConstants.FIELD_ITEM);
        if (isAdded() && !isDetached() && !isRemoving()) {
            g0 g0Var = (g0) getMViewBinding();
            if (!(g0Var == null || (s0Var6 = g0Var.f76443b) == null || (appCompatTextView3 = s0Var6.f76632g) == null)) {
                appCompatTextView3.setText(downloadBean.getTotalTitleName());
            }
            g0 g0Var2 = (g0) getMViewBinding();
            if (!(g0Var2 == null || (s0Var5 = g0Var2.f76443b) == null || (appCompatTextView2 = s0Var5.f76629d) == null)) {
                jg.c.g(appCompatTextView2);
            }
            if (TextUtils.isEmpty(downloadBean.getSizeFormat())) {
                Long size = downloadBean.getSize();
                if (size != null) {
                    str = oh.b.a(size.longValue(), 1);
                } else {
                    str = null;
                }
            } else {
                str = downloadBean.getSizeFormat();
            }
            Long duration = downloadBean.getDuration();
            if (duration != null) {
                j11 = duration.longValue();
            } else {
                j11 = 0;
            }
            String str2 = str + " · " + TimeUtilKt.n(j11 * ((long) 1000));
            g0 g0Var3 = (g0) getMViewBinding();
            if (!(g0Var3 == null || (s0Var4 = g0Var3.f76443b) == null || (appCompatTextView = s0Var4.f76630e) == null)) {
                appCompatTextView.setText(str2);
            }
            g0 g0Var4 = (g0) getMViewBinding();
            if (!(g0Var4 == null || (s0Var3 = g0Var4.f76443b) == null || (appCompatImageView3 = s0Var3.f76627b) == null)) {
                appCompatImageView3.setSelected(true);
            }
            boolean z10 = false;
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                z10 = iMemberApi.B();
            }
            if (!z10 || (requireMemberType = downloadBean.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                g0 g0Var5 = (g0) getMViewBinding();
                if (!(g0Var5 == null || (s0Var = g0Var5.f76443b) == null || (appCompatImageView = s0Var.f76628c) == null)) {
                    jg.c.g(appCompatImageView);
                }
            } else {
                g0 g0Var6 = (g0) getMViewBinding();
                if (!(g0Var6 == null || (s0Var2 = g0Var6.f76443b) == null || (appCompatImageView2 = s0Var2.f76628c) == null)) {
                    jg.c.k(appCompatImageView2);
                }
            }
            h1();
        }
    }

    /* renamed from: a1 */
    public g0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        g0 c11 = g0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        DownloadView downloadView;
        ImageView imageView;
        g0 g0Var = (g0) getMViewBinding();
        if (!(g0Var == null || (imageView = g0Var.f76444c) == null)) {
            imageView.setOnClickListener(new v4(this));
        }
        g0 g0Var2 = (g0) getMViewBinding();
        if (g0Var2 != null && (downloadView = g0Var2.f76447f) != null) {
            downloadView.setOnClickListener(new w4(this));
        }
    }

    public void initViewData() {
        String str;
        DownloadPathEntranceView downloadPathEntranceView;
        LinearLayoutCompat linearLayoutCompat;
        ViewGroup.LayoutParams layoutParams;
        HashMap g11;
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadReDetectorSingleResFragment --> initViewData()", false, 4, (Object) null);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("extra_module_name")) == null) {
            str = "";
        }
        P0(str);
        O0(true);
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "1");
        }
        g0 g0Var = (g0) getMViewBinding();
        if (!(g0Var == null || (linearLayoutCompat = g0Var.f76446e) == null || (layoutParams = linearLayoutCompat.getLayoutParams()) == null)) {
            layoutParams.height = q0();
        }
        g0 g0Var2 = (g0) getMViewBinding();
        if (!(g0Var2 == null || (downloadPathEntranceView = g0Var2.f76450i) == null)) {
            downloadPathEntranceView.setChangeClickCallback(new x4(this));
            downloadPathEntranceView.setPermissionClickCallback(new y4(this));
        }
        Z0();
    }

    public void initViewModel() {
        b0 r11;
        b0 B;
        super.initViewModel();
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "single， initViewModel  ", false, 4, (Object) null);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            DownloadResourcesDetectorViewModel s02 = s0();
            if (!(s02 == null || (B = s02.B()) == null)) {
                B.j(parentFragment, new c(new t4(this)));
            }
            DownloadResourcesDetectorViewModel s03 = s0();
            if (!(s03 == null || (r11 = s03.r()) == null)) {
                r11.j(parentFragment, new c(new u4(this)));
            }
        }
        DownloadResourcesDetectorViewModel s04 = s0();
        if (s04 != null) {
            s04.v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void onResume() {
        super.onResume();
        Z0();
    }

    public void v0() {
        DownloadPathEntranceView downloadPathEntranceView;
        super.v0();
        g0 g0Var = (g0) getMViewBinding();
        if (g0Var != null && (downloadPathEntranceView = g0Var.f76450i) != null) {
            downloadPathEntranceView.onPermissionGranted();
        }
    }

    public void w0() {
        DownloadPathEntranceView downloadPathEntranceView;
        super.w0();
        g0 g0Var = (g0) getMViewBinding();
        if (g0Var != null && (downloadPathEntranceView = g0Var.f76450i) != null) {
            downloadPathEntranceView.onPermissionDenied();
        }
    }

    public void x0() {
        DownloadPathEntranceView downloadPathEntranceView;
        super.x0();
        if (G0()) {
            F0();
            return;
        }
        g0 g0Var = (g0) getMViewBinding();
        if (g0Var != null && (downloadPathEntranceView = g0Var.f76450i) != null) {
            downloadPathEntranceView.onPermissionGranted();
        }
    }

    public void y0() {
        DownloadPathEntranceView downloadPathEntranceView;
        super.y0();
        g0 g0Var = (g0) getMViewBinding();
        if (g0Var != null && (downloadPathEntranceView = g0Var.f76450i) != null) {
            downloadPathEntranceView.onPermissionRefresh();
        }
    }

    public void retryLoadData() {
    }
}
