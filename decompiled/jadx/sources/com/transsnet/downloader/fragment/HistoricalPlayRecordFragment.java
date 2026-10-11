package com.transsnet.downloader.fragment;

import android.content.Intent;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.o;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.activity.AllHistoricalPlayRecordActivity;
import com.transsnet.downloader.adapter.t0;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.dialog.ClearHistoryDialog;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import f.j;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import my.e;
import py.i0;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\u0004R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u00102\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010.0.0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/transsnet/downloader/fragment/HistoricalPlayRecordFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lpy/i0;", "<init>", "()V", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", "position", "", "E0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Landroid/view/View;I)V", "t0", "(I)V", "D0", "", "getPageName", "()Ljava/lang/String;", "w0", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "Landroid/view/LayoutInflater;", "inflater", "v0", "(Landroid/view/LayoutInflater;)Lpy/i0;", "getPageStateLayoutTitle", "initViewData", "initViewModel", "initListener", "retryLoadData", "loadDefaultData", "Lcom/transsnet/downloader/adapter/t0;", "a", "Lcom/transsnet/downloader/adapter/t0;", "mHistoricalPlayRecordAdapter", "Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "b", "Lkotlin/Lazy;", "u0", "()Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "mViewModel", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "c", "Landroidx/activity/result/b;", "startActivity", "Landroid/widget/FrameLayout;", "d", "Landroid/widget/FrameLayout;", "mHistoryContainer", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class HistoricalPlayRecordFragment extends PageStatusFragment<i0> {

    /* renamed from: a  reason: collision with root package name */
    private final t0 f71129a = new t0();

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71130b = LazyKt.b(new k6());

    /* renamed from: c  reason: collision with root package name */
    private final androidx.activity.result.b f71131c;

    /* renamed from: d  reason: collision with root package name */
    private FrameLayout f71132d;

    /* compiled from: source */
    public static final class a extends RecyclerView.l {
        a() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = a0.a(16.0f);
            }
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71133a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71133a = function1;
        }

        public final Function a() {
            return this.f71133a;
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
            this.f71133a.invoke(obj);
        }
    }

    public HistoricalPlayRecordFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new l6(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f71131c = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final boolean A0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        historicalPlayRecordFragment.E0(baseQuickAdapter, view, i11);
        return true;
    }

    /* access modifiers changed from: private */
    public static final Unit B0(HistoricalPlayRecordFragment historicalPlayRecordFragment, List list) {
        ViewGroup.LayoutParams layoutParams;
        ViewParent viewParent;
        ViewParent viewParent2;
        ViewParent viewParent3;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (list.isEmpty()) {
            FrameLayout frameLayout = historicalPlayRecordFragment.f71132d;
            if (frameLayout != null) {
                layoutParams = frameLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            FrameLayout frameLayout2 = historicalPlayRecordFragment.f71132d;
            if (frameLayout2 != null) {
                frameLayout2.setLayoutParams(layoutParams);
            }
            FrameLayout frameLayout3 = historicalPlayRecordFragment.f71132d;
            if (frameLayout3 != null) {
                viewParent = frameLayout3.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent == null) {
                FrameLayout frameLayout4 = historicalPlayRecordFragment.f71132d;
                if (frameLayout4 != null) {
                    viewParent2 = frameLayout4.getParent();
                } else {
                    viewParent2 = null;
                }
                Intrinsics.f(viewParent2, "null cannot be cast to non-null type android.view.ViewGroup");
                if (((ViewGroup) viewParent2).getParent() != null) {
                    FrameLayout frameLayout5 = historicalPlayRecordFragment.f71132d;
                    if (frameLayout5 != null) {
                        viewParent3 = frameLayout5.getParent();
                    } else {
                        viewParent3 = null;
                    }
                    Intrinsics.f(viewParent3, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewParent parent = ((ViewGroup) viewParent3).getParent();
                    Intrinsics.f(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) parent).invalidate();
                }
            }
            historicalPlayRecordFragment.f71129a.Y0(PageStatusFragment.getEmptyView$default(historicalPlayRecordFragment, false, 1, (Object) null));
        } else {
            FrameLayout frameLayout6 = historicalPlayRecordFragment.f71132d;
            if (frameLayout6 != null) {
                layoutParams2 = frameLayout6.getLayoutParams();
            }
            if (layoutParams2 != null) {
                layoutParams2.height = -2;
            }
            FrameLayout frameLayout7 = historicalPlayRecordFragment.f71132d;
            if (frameLayout7 != null) {
                frameLayout7.setLayoutParams(layoutParams2);
            }
            if (list.size() >= 10) {
                historicalPlayRecordFragment.f71129a.n1(list.subList(0, 10));
            } else {
                historicalPlayRecordFragment.f71129a.n1(list);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final HistoricalPlayRecordViewModel C0() {
        return new HistoricalPlayRecordViewModel();
    }

    private final void D0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        boolean z10;
        HistoricalPlayRecordBean historical;
        HistoricalPlayRecordBean historical2;
        DownloadBean video;
        if (view.getId() == R$id.historyRoot) {
            Object obj = baseQuickAdapter.getData().get(i11);
            String str = null;
            if (obj instanceof HistoricalPlayRecordMultipleEntity) {
                historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) obj;
            } else {
                historicalPlayRecordMultipleEntity = null;
            }
            if (!(historicalPlayRecordMultipleEntity == null || (historical2 = historicalPlayRecordMultipleEntity.getHistorical()) == null || historical2.getType() != 2 || (video = historical2.getVideo()) == null || video.getFileType() != 2)) {
                DownloadBean video2 = historical2.getVideo();
                if (video2 != null) {
                    str = video2.getPath();
                }
                if (!com.transsnet.downloader.viewmodel.a0.f72043a.o(str)) {
                    HistoricalPlayRecordBean historical3 = historicalPlayRecordMultipleEntity.getHistorical();
                    if (historical3 != null) {
                        historical3.setLocalFileDelete(Boolean.TRUE);
                    }
                    this.f71129a.notifyItemChanged(i11);
                    return;
                }
            }
            if (historicalPlayRecordMultipleEntity == null || (historical = historicalPlayRecordMultipleEntity.getHistorical()) == null) {
                z10 = false;
            } else {
                z10 = Intrinsics.c(historical.isLocalFileDelete(), Boolean.TRUE);
            }
            if (z10) {
                uh.b.f35468a.e(getString(R$string.download_no_local_file_tips));
            } else {
                u0().c0(historicalPlayRecordMultipleEntity, requireActivity(), getPageName());
            }
        }
    }

    private final void E0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ClearHistoryDialog clearHistoryDialog = new ClearHistoryDialog();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        clearHistoryDialog.r0(childFragmentManager, "javaClass", "clear", new r6(this, baseQuickAdapter, i11));
    }

    /* access modifiers changed from: private */
    public static final Unit F0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, int i11) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        HistoricalPlayRecordViewModel u02 = historicalPlayRecordFragment.u0();
        Object f02 = baseQuickAdapter.f0(i11);
        if (f02 instanceof HistoricalPlayRecordMultipleEntity) {
            historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) f02;
        } else {
            historicalPlayRecordMultipleEntity = null;
        }
        u02.B(historicalPlayRecordMultipleEntity, new s6(i11, baseQuickAdapter, historicalPlayRecordFragment));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G0(int i11, BaseQuickAdapter baseQuickAdapter, HistoricalPlayRecordFragment historicalPlayRecordFragment) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        if (i11 >= baseQuickAdapter.getData().size()) {
            return Unit.f74408a;
        }
        HistoricalPlayRecordViewModel u02 = historicalPlayRecordFragment.u0();
        Object obj = baseQuickAdapter.getData().get(i11);
        if (obj instanceof HistoricalPlayRecordMultipleEntity) {
            historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) obj;
        } else {
            historicalPlayRecordMultipleEntity = null;
        }
        u02.B(historicalPlayRecordMultipleEntity, new t6(historicalPlayRecordFragment, i11));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H0(HistoricalPlayRecordFragment historicalPlayRecordFragment, int i11) {
        historicalPlayRecordFragment.t0(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void I0(HistoricalPlayRecordFragment historicalPlayRecordFragment, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            historicalPlayRecordFragment.loadDefaultData();
        }
    }

    private final String getPageName() {
        return "historical_play_record";
    }

    private final void t0(int i11) {
        if (i11 < this.f71129a.getData().size()) {
            this.f71129a.getData().remove(i11);
            this.f71129a.notifyItemRemoved(i11);
        }
    }

    private final HistoricalPlayRecordViewModel u0() {
        return (HistoricalPlayRecordViewModel) this.f71130b.getValue();
    }

    private final void w0() {
        q6 q6Var = new q6(this);
        String name = e.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, q6Var);
    }

    /* access modifiers changed from: private */
    public static final Unit x0(HistoricalPlayRecordFragment historicalPlayRecordFragment, e eVar) {
        Intrinsics.h(eVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            historicalPlayRecordFragment.loadDefaultData();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void y0(HistoricalPlayRecordFragment historicalPlayRecordFragment, View view) {
        historicalPlayRecordFragment.f71131c.a(new Intent(historicalPlayRecordFragment.requireContext(), AllHistoricalPlayRecordActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void z0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        historicalPlayRecordFragment.D0(baseQuickAdapter, view, i11);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        TnTextView tnTextView;
        RecyclerView recyclerView;
        o oVar = o.f52727a;
        i0 i0Var = (i0) getMViewBinding();
        if (i0Var != null) {
            tnTextView = i0Var.f76475c;
        } else {
            tnTextView = null;
        }
        oVar.a(new View[]{tnTextView}, new m6(this));
        i0 i0Var2 = (i0) getMViewBinding();
        if (i0Var2 != null && (recyclerView = i0Var2.f76474b) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
            recyclerView.setAdapter(this.f71129a);
            t0 t0Var = this.f71129a;
            t0Var.l(R$id.historyRoot);
            t0Var.s1(new n6(this));
            t0Var.y1(new o6(this));
            recyclerView.addItemDecoration(new a());
        }
    }

    public void initViewModel() {
        u0().I().j(this, new b(new p6(this)));
        w0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void loadDefaultData() {
        u0().i0(0);
        HistoricalPlayRecordViewModel.X(u0(), false, false, 2, (Object) null);
    }

    /* renamed from: v0 */
    public i0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i0 c11 = i0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
