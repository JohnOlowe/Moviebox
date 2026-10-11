package com.transsnet.downloader.fragment;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadedListFragment;", "Lcom/transsnet/downloader/fragment/DownloadedBaseFragment;", "<init>", "()V", "", "l1", "n1", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "", "isShowTitleLayout", "Landroid/view/View;", "getEmptyView", "(Z)Landroid/view/View;", "getPageName", "k", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadedListFragment extends DownloadedBaseFragment {

    /* renamed from: k  reason: collision with root package name */
    public static final a f71110k = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadedListFragment a() {
            return new DownloadedListFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71111a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71111a = function1;
        }

        public final Function a() {
            return this.f71111a;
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
            this.f71111a.invoke(obj);
        }
    }

    private final void l1() {
        DownloadViewModel.N(s0(), false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit m1(DownloadedListFragment downloadedListFragment) {
        Navigator.x(TheRouter.c("/home/movieFilter").F("tabId", 2), downloadedListFragment.requireContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final void n1() {
        m5 m5Var = new m5(this);
        String name = my.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, m5Var);
    }

    /* access modifiers changed from: private */
    public static final Unit o1(DownloadedListFragment downloadedListFragment, my.a aVar) {
        Intrinsics.h(aVar, "it");
        try {
            downloadedListFragment.l1();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p1(DownloadedListFragment downloadedListFragment, List list) {
        downloadedListFragment.D0(list);
        return Unit.f74408a;
    }

    public View getEmptyView(boolean z10) {
        if (R0() == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            StateView stateView = new StateView(requireContext);
            String string = stateView.getContext().getString(R$string.download_no_historical_tips);
            Intrinsics.g(string, "getString(...)");
            stateView.showData(4, 6, false, "", string);
            String string2 = stateView.getContext().getString(R$string.download_empty_find_free_source);
            Intrinsics.g(string2, "getString(...)");
            stateView.setReTryTxt(string2);
            stateView.retry(new k5(this));
            f1(stateView);
        }
        View R0 = R0();
        Intrinsics.e(R0);
        return R0;
    }

    public String getPageName() {
        return DownloadPageType.DOWNLOAD.getPageName();
    }

    public String getPageStateLayoutTitle() {
        String string;
        Context context = getContext();
        if (context == null || (string = context.getString(R$string.download_no_historical_tips)) == null) {
            return "";
        }
        return string;
    }

    public void initViewData() {
        super.initViewData();
        n1();
    }

    public void initViewModel() {
        super.initViewModel();
        s0().O().j(this, new b(new l5(this)));
    }
}
