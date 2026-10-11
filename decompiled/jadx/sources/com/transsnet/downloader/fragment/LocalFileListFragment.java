package com.transsnet.downloader.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import bg.c;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.helper.e;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.a0;
import f.h;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R.\u0010+\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017 (*\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010'0'0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/transsnet/downloader/fragment/LocalFileListFragment;", "Lcom/transsnet/downloader/fragment/DownloadedBaseFragment;", "<init>", "()V", "", "loadData", "Lcom/transsion/baselib/db/download/DownloadBean;", "entity", "p1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "initViewModel", "bean", "Landroid/view/View;", "view", "", "position", "X0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "onStart", "", "isShowTitleLayout", "getEmptyView", "(Z)Landroid/view/View;", "", "getPageName", "()Ljava/lang/String;", "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "k", "Lkotlin/Lazy;", "r1", "()Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "mLocalFileViewModel", "l", "Z", "isRequestPermission", "m", "Landroid/view/View;", "mNoPermissionEmptyView", "Landroidx/activity/result/b;", "", "kotlin.jvm.PlatformType", "n", "Landroidx/activity/result/b;", "requestMultiplePermission", "o", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LocalFileListFragment extends DownloadedBaseFragment {

    /* renamed from: o  reason: collision with root package name */
    public static final a f71141o = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f71142k = FragmentViewModelLazyKt.a(this, Reflection.b(LocalFileViewModel.class), new LocalFileListFragment$special$$inlined$activityViewModels$default$1(this), new LocalFileListFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: l  reason: collision with root package name */
    private boolean f71143l;

    /* renamed from: m  reason: collision with root package name */
    private View f71144m;

    /* renamed from: n  reason: collision with root package name */
    private final androidx.activity.result.b f71145n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocalFileListFragment a() {
            return new LocalFileListFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71146a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71146a = function1;
        }

        public final Function a() {
            return this.f71146a;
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
            this.f71146a.invoke(obj);
        }
    }

    public LocalFileListFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new h(), new x6(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f71145n = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        LocalFileViewModel.k(r1(), false, 1, (Object) null);
    }

    private final void p1(DownloadBean downloadBean) {
        t1 unused = k.d(v.a(this), y0.b(), (CoroutineStart) null, new LocalFileListFragment$deleteItem$1(downloadBean, this, (Continuation<? super LocalFileListFragment$deleteItem$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit q1(LocalFileListFragment localFileListFragment) {
        FragmentActivity activity = localFileListFragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return Unit.f74408a;
        }
        a0 a0Var = a0.f72043a;
        if (a0Var.p(activity)) {
            localFileListFragment.f71143l = true;
            a0Var.x();
        } else {
            localFileListFragment.f71145n.a(e.f52519a.a());
        }
        return Unit.f74408a;
    }

    private final LocalFileViewModel r1() {
        return (LocalFileViewModel) this.f71142k.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit s1(LocalFileListFragment localFileListFragment, List list) {
        localFileListFragment.D0(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t1(LocalFileListFragment localFileListFragment, DownloadBean downloadBean) {
        List<Object> data;
        k r02;
        k r03 = localFileListFragment.r0();
        if (r03 == null || (data = r03.getData()) == null) {
            return Unit.f74408a;
        }
        Iterator<Object> it = data.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (Intrinsics.c(((DownloadBean) it.next()).getResourceId(), downloadBean.getResourceId())) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0 && (r02 = localFileListFragment.r0()) != null) {
            r02.notifyItemChanged(i11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, LocalFileListFragment localFileListFragment, int i11, String str, String str2) {
        Intrinsics.h(str, "<unused var>");
        if (Intrinsics.c(str2, "transfer_file_2_mb")) {
            Navigator.x(TheRouter.c("/download/transfer"), downloadMoreDialog.requireContext(), (c) null, 2, (Object) null);
        } else if (Intrinsics.c(str2, RequestParameters.SUBRESOURCE_DELETE)) {
            DownloadConfirmDialog a11 = DownloadConfirmDialog.f70732i.a(Utils.a().getString(R$string.cancel), Utils.a().getString(R$string.delete), Utils.a().getString(R$string.download_delete_tips, new Object[]{downloadBean.getTitleName()}), (String) null);
            a11.s0(new c7(localFileListFragment, downloadBean));
            a11.l0(localFileListFragment, "confirm_Dialog");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v1(LocalFileListFragment localFileListFragment, DownloadBean downloadBean, boolean z10) {
        if (z10) {
            localFileListFragment.p1(downloadBean);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void w1(LocalFileListFragment localFileListFragment, Map map) {
        Intrinsics.h(map, "result");
        if (e.f52519a.c(localFileListFragment.requireContext())) {
            localFileListFragment.loadData();
        }
    }

    public void X0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(CollectionsKt.q(new Pair(Utils.a().getString(R$string.download_transfer_tips), "transfer_file_2_mb")));
        a11.t0(new b7(a11, downloadBean, this));
        a11.l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean z10) {
        if (a0.f72043a.a()) {
            if (R0() == null) {
                f1(super.getEmptyView(false));
            }
            View R0 = R0();
            Intrinsics.e(R0);
            return R0;
        }
        if (this.f71144m == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            StateView stateView = new StateView(requireContext);
            stateView.updateNoContentResId(R$mipmap.ic_no_permission);
            String string = Utils.a().getString(R$string.download_file_permission_tips);
            Intrinsics.g(string, "getString(...)");
            stateView.showData(4, 6, false, "", string);
            String string2 = Utils.a().getString(R$string.download_no_permission_btn);
            Intrinsics.g(string2, "getString(...)");
            stateView.setReTryTxt(string2);
            stateView.retry(new a7(this));
            this.f71144m = stateView;
        }
        View view = this.f71144m;
        Intrinsics.e(view);
        return view;
    }

    public String getPageName() {
        return "file_manager_tab_local_files";
    }

    public void initViewModel() {
        super.initViewModel();
        r1().i().j(this, new b(new y6(this)));
        r1().e().j(this, new b(new z6(this)));
    }

    public void onStart() {
        super.onStart();
        if (this.f71143l) {
            this.f71143l = false;
            loadData();
        }
    }
}
