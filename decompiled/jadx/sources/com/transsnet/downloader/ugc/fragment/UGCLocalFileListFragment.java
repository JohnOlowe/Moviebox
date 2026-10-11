package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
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
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.a0;
import f.h;
import java.util.ArrayList;
import java.util.Collection;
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

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010)R.\u00102\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001c /*\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010.0.0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCLocalFileListFragment;", "Lcom/transsnet/downloader/ugc/fragment/UGCStaggeredListBaseFragment;", "<init>", "()V", "", "loadData", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "B1", "(Ljava/util/List;)V", "entity", "s1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "initViewModel", "initListener", "bean", "Landroid/view/View;", "view", "", "position", "S0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "onStart", "", "isShowTitleLayout", "getEmptyView", "(Z)Landroid/view/View;", "", "E0", "()Ljava/lang/String;", "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "l", "Lkotlin/Lazy;", "v1", "()Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "mLocalFileViewModel", "m", "Z", "isRequestPermission", "n", "Landroid/view/View;", "mNoPermissionEmptyView", "o", "mEmptyView", "Landroidx/activity/result/b;", "", "kotlin.jvm.PlatformType", "p", "Landroidx/activity/result/b;", "requestMultiplePermission", "q", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCLocalFileListFragment extends UGCStaggeredListBaseFragment {

    /* renamed from: q  reason: collision with root package name */
    public static final a f71720q = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f71721l = FragmentViewModelLazyKt.a(this, Reflection.b(LocalFileViewModel.class), new UGCLocalFileListFragment$special$$inlined$activityViewModels$default$1(this), new UGCLocalFileListFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: m  reason: collision with root package name */
    private boolean f71722m;

    /* renamed from: n  reason: collision with root package name */
    private View f71723n;

    /* renamed from: o  reason: collision with root package name */
    private View f71724o;

    /* renamed from: p  reason: collision with root package name */
    private final androidx.activity.result.b f71725p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCLocalFileListFragment a() {
            return new UGCLocalFileListFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71726a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71726a = function1;
        }

        public final Function a() {
            return this.f71726a;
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
            this.f71726a.invoke(obj);
        }
    }

    public UGCLocalFileListFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new h(), new k0(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f71725p = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void A1(UGCLocalFileListFragment uGCLocalFileListFragment, Map map) {
        Intrinsics.h(map, "result");
        if (e.f52519a.c(uGCLocalFileListFragment.requireContext())) {
            uGCLocalFileListFragment.loadData();
        }
    }

    private final void B1(List<DownloadBean> list) {
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            arrayList.add(c.d.f71598a);
        } else {
            String C0 = C0();
            if (!Intrinsics.c(C0, "ugc_home")) {
                Intrinsics.c(C0, "ugc_sub");
            } else if (list.size() > 3) {
                list = list.subList(0, 3);
            }
            for (DownloadBean bVar : list) {
                arrayList.add(new c.b(bVar));
            }
        }
        a1(arrayList);
        UGCDownloadStaggeredAdapter D0 = D0();
        if (D0 != null) {
            D0.n1(arrayList);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig == null || !logViewConfig.i()) {
            u0();
            hj.b logViewConfig2 = getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
        }
        b1();
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        LocalFileViewModel.k(v1(), false, 1, (Object) null);
    }

    private final void s1(DownloadBean downloadBean) {
        t1 unused = k.d(v.a(this), y0.b(), (CoroutineStart) null, new UGCLocalFileListFragment$deleteItem$1(downloadBean, this, (Continuation<? super UGCLocalFileListFragment$deleteItem$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit t1(UGCLocalFileListFragment uGCLocalFileListFragment) {
        Navigator.x(TheRouter.c("/home/movieFilter").F("tabId", 2), uGCLocalFileListFragment.requireContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u1(UGCLocalFileListFragment uGCLocalFileListFragment) {
        FragmentActivity activity = uGCLocalFileListFragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return Unit.f74408a;
        }
        a0 a0Var = a0.f72043a;
        if (a0Var.p(activity)) {
            uGCLocalFileListFragment.f71722m = true;
            a0Var.x();
        } else {
            uGCLocalFileListFragment.f71725p.a(e.f52519a.a());
        }
        return Unit.f74408a;
    }

    private final LocalFileViewModel v1() {
        return (LocalFileViewModel) this.f71721l.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit w1(UGCLocalFileListFragment uGCLocalFileListFragment, List list) {
        uGCLocalFileListFragment.B1(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x1(UGCLocalFileListFragment uGCLocalFileListFragment, DownloadBean downloadBean) {
        UGCDownloadStaggeredAdapter D0;
        List<Object> data;
        UGCDownloadStaggeredAdapter D02 = uGCLocalFileListFragment.D0();
        int i11 = -1;
        if (D02 != null && (data = D02.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c cVar = (c) it.next();
                if ((cVar instanceof c.b) && Intrinsics.c(((c.b) cVar).b().getResourceId(), downloadBean.getResourceId())) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        if (i11 >= 0 && (D0 = uGCLocalFileListFragment.D0()) != null) {
            D0.notifyItemChanged(i11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, UGCLocalFileListFragment uGCLocalFileListFragment, int i11, String str, String str2) {
        Intrinsics.h(str, "<unused var>");
        if (Intrinsics.c(str2, "transfer_file_2_mb")) {
            Navigator.x(TheRouter.c("/download/transfer"), downloadMoreDialog.requireContext(), (bg.c) null, 2, (Object) null);
        } else if (Intrinsics.c(str2, RequestParameters.SUBRESOURCE_DELETE)) {
            DownloadConfirmDialog a11 = DownloadConfirmDialog.f70732i.a(Utils.a().getString(R$string.cancel), Utils.a().getString(R$string.delete), Utils.a().getString(R$string.download_delete_tips, new Object[]{downloadBean.getTitleName()}), (String) null);
            a11.s0(new m0(uGCLocalFileListFragment, downloadBean));
            a11.l0(uGCLocalFileListFragment, "confirm_Dialog");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z1(UGCLocalFileListFragment uGCLocalFileListFragment, DownloadBean downloadBean, boolean z10) {
        if (z10) {
            uGCLocalFileListFragment.s1(downloadBean);
        }
        return Unit.f74408a;
    }

    public String E0() {
        String str;
        if (Intrinsics.c(C0(), "ugc_sub")) {
            str = "/download/ugc_my_downloaded";
        } else {
            str = "/download/ugc_downloaded";
        }
        return str + "_local_files";
    }

    public void S0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(CollectionsKt.q(new Pair(Utils.a().getString(R$string.download_transfer_tips), "transfer_file_2_mb")));
        a11.t0(new l0(a11, downloadBean, this));
        a11.l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean z10) {
        if (a0.f72043a.a()) {
            if (this.f71724o == null) {
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                StateView stateView = new StateView(requireContext);
                String string = stateView.getContext().getString(R$string.download_no_historical_tips);
                Intrinsics.g(string, "getString(...)");
                stateView.showData(4, 6, false, "", string);
                String string2 = stateView.getContext().getString(R$string.download_empty_find_free_source);
                Intrinsics.g(string2, "getString(...)");
                stateView.setReTryTxt(string2);
                stateView.retry(new i0(this));
                this.f71724o = stateView;
            }
            View view = this.f71724o;
            Intrinsics.e(view);
            return view;
        }
        if (this.f71723n == null) {
            Context requireContext2 = requireContext();
            Intrinsics.g(requireContext2, "requireContext(...)");
            StateView stateView2 = new StateView(requireContext2);
            stateView2.updateNoContentResId(R$mipmap.ic_no_permission);
            String string3 = Utils.a().getString(R$string.download_file_permission_tips);
            Intrinsics.g(string3, "getString(...)");
            stateView2.showData(4, 6, false, "", string3);
            String string4 = Utils.a().getString(R$string.download_no_permission_btn);
            Intrinsics.g(string4, "getString(...)");
            stateView2.setReTryTxt(string4);
            stateView2.retry(new j0(this));
            this.f71723n = stateView2;
        }
        View view2 = this.f71723n;
        Intrinsics.e(view2);
        return view2;
    }

    public void initListener() {
        super.initListener();
    }

    public void initViewModel() {
        super.initViewModel();
        v1().i().j(this, new b(new g0(this)));
        v1().e().j(this, new b(new h0(this)));
    }

    public void onStart() {
        super.onStart();
        if (this.f71722m) {
            this.f71722m = false;
            loadData();
        }
    }
}
