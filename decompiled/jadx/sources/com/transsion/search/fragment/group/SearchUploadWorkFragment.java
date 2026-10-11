package com.transsion.search.fragment.group;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.SearchManager;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.PagerEntity;
import com.transsion.search.bean.SearchGroupEntity;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.viewmodel.SearchWorkViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J5\u0010\u001d\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010I\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010DR\u0016\u0010L\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lcom/transsion/search/fragment/group/SearchUploadWorkFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lrq/e;", "<init>", "()V", "", "initHistory", "t0", "", "clear", "resetContent", "(Z)V", "I0", "searchJob", "initViewModel", "Landroid/view/View;", "emptyView", "()Landroid/view/View;", "showHistory", "L0", "show", "J0", "K0", "", "group_id", "subject_id", "opt", "", "position", "reportClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Landroid/view/LayoutInflater;", "inflater", "w0", "(Landroid/view/LayoutInflater;)Lrq/e;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "lazyLoadData", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Z", "isRefreshing", "Lcom/transsion/search/fragment/group/g0;", "b", "Lcom/transsion/search/fragment/group/g0;", "mSearchWorkAdapter", "Lcom/transsion/search/fragment/group/adapter/c;", "c", "Lcom/transsion/search/fragment/group/adapter/c;", "mHistoryAdapter", "Lcom/transsion/search/viewmodel/SearchWorkViewModel;", "d", "Lkotlin/Lazy;", "v0", "()Lcom/transsion/search/viewmodel/SearchWorkViewModel;", "mViewModel", "Lcom/transsion/search/viewmodel/SearchViewModel;", "e", "Lcom/transsion/search/viewmodel/SearchViewModel;", "mSearchViewModel", "f", "I", "mType", "g", "page", "h", "perPage", "i", "Ljava/lang/String;", "mKeyword", "j", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchUploadWorkFragment extends BaseFragment<rq.e> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f60815j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private boolean f60816a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public g0 f60817b;

    /* renamed from: c  reason: collision with root package name */
    private com.transsion.search.fragment.group.adapter.c f60818c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f60819d;

    /* renamed from: e  reason: collision with root package name */
    private SearchViewModel f60820e;

    /* renamed from: f  reason: collision with root package name */
    private int f60821f;

    /* renamed from: g  reason: collision with root package name */
    private int f60822g = 1;

    /* renamed from: h  reason: collision with root package name */
    private int f60823h = 10;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String f60824i = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchUploadWorkFragment a(int i11) {
            SearchUploadWorkFragment searchUploadWorkFragment = new SearchUploadWorkFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(NativeComponentConstants.KEY_COMPONENT_TYPE, i11);
            searchUploadWorkFragment.setArguments(bundle);
            return searchUploadWorkFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadWorkFragment f60825a;

        b(SearchUploadWorkFragment searchUploadWorkFragment) {
            this.f60825a = searchUploadWorkFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            r6.f h02;
            List<Object> data;
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            g0 n02 = this.f60825a.f60817b;
            if (n02 == null || (data = n02.getData()) == null || !data.isEmpty()) {
                g0 n03 = this.f60825a.f60817b;
                if (n03 != null && (h02 = n03.h0()) != null) {
                    h02.w();
                    return;
                }
                return;
            }
            this.f60825a.searchJob();
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    public static final class d implements TextView.OnEditorActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadWorkFragment f60827a;

        d(SearchUploadWorkFragment searchUploadWorkFragment) {
            this.f60827a = searchUploadWorkFragment;
        }

        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            CharSequence charSequence;
            if (i11 != 0 && i11 != 3) {
                return false;
            }
            SearchUploadWorkFragment searchUploadWorkFragment = this.f60827a;
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            searchUploadWorkFragment.f60824i = StringsKt.n1(String.valueOf(charSequence)).toString();
            this.f60827a.searchJob();
            return true;
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadWorkFragment f60828a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ rq.e f60829b;

        e(SearchUploadWorkFragment searchUploadWorkFragment, rq.e eVar) {
            this.f60828a = searchUploadWorkFragment;
            this.f60829b = eVar;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            FragmentActivity activity;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 1 && (activity = this.f60828a.getActivity()) != null) {
                rq.e eVar = this.f60829b;
                if (KeyboardUtils.g(activity)) {
                    KeyboardUtils.e(eVar.f63123c);
                }
            }
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60830a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60830a = function1;
        }

        public final Function a() {
            return this.f60830a;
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
            this.f60830a.invoke(obj);
        }
    }

    public SearchUploadWorkFragment() {
        SearchUploadWorkFragment$special$$inlined$viewModels$default$1 searchUploadWorkFragment$special$$inlined$viewModels$default$1 = new SearchUploadWorkFragment$special$$inlined$viewModels$default$1(this);
        this.f60819d = FragmentViewModelLazyKt.a(this, Reflection.b(SearchWorkViewModel.class), new SearchUploadWorkFragment$special$$inlined$viewModels$default$2(searchUploadWorkFragment$special$$inlined$viewModels$default$1), new SearchUploadWorkFragment$special$$inlined$viewModels$default$3(searchUploadWorkFragment$special$$inlined$viewModels$default$1, this));
    }

    /* access modifiers changed from: private */
    public static final Unit A0(SearchUploadWorkFragment searchUploadWorkFragment, SearchWorkEntity searchWorkEntity) {
        ArrayList arrayList;
        boolean z10;
        int i11;
        int i12;
        HashMap g11;
        Pager pager;
        List<Object> data;
        ProgressBar progressBar;
        Pager pager2;
        Pager pager3;
        Pager pager4;
        List<SearchSubject> items;
        Boolean bool = null;
        if (searchWorkEntity == null || (items = searchWorkEntity.getItems()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object next : items) {
                if (!((SearchSubject) next).isJumpBrowser()) {
                    arrayList.add(next);
                }
            }
        }
        if (searchWorkEntity == null || (pager4 = searchWorkEntity.getPager()) == null) {
            z10 = false;
        } else {
            z10 = pager4.getHasMore();
        }
        if (searchWorkEntity == null || (pager3 = searchWorkEntity.getPager()) == null) {
            i11 = 1;
        } else {
            i11 = pager3.getNextPage();
        }
        searchUploadWorkFragment.f60822g = i11;
        if (searchWorkEntity == null || (pager2 = searchWorkEntity.getPager()) == null) {
            i12 = 10;
        } else {
            i12 = pager2.getPerPage();
        }
        searchUploadWorkFragment.f60823h = i12;
        rq.e eVar = (rq.e) searchUploadWorkFragment.getMViewBinding();
        if (!(eVar == null || (progressBar = eVar.f63126f) == null)) {
            jg.c.g(progressBar);
        }
        g0 g0Var = searchUploadWorkFragment.f60817b;
        if (g0Var != null) {
            g0Var.h0().s();
            g0 g0Var2 = searchUploadWorkFragment.f60817b;
            if (!(g0Var2 == null || (data = g0Var2.getData()) == null)) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            if ((arrayList == null || arrayList.isEmpty()) && Intrinsics.c(bool, Boolean.TRUE) && (searchUploadWorkFragment.f60822g == 1 || !(searchWorkEntity == null || (pager = searchWorkEntity.getPager()) == null || pager.getPage() != 1))) {
                g0Var.q1(new ArrayList());
                g0Var.Y0(searchUploadWorkFragment.emptyView());
                searchUploadWorkFragment.L0(false);
                g0Var.z1(true);
            }
            if (arrayList == null || arrayList.isEmpty()) {
                g0Var.h0().t(false);
            } else {
                if (searchUploadWorkFragment.f60816a) {
                    searchUploadWorkFragment.f60816a = false;
                    g0 g0Var3 = searchUploadWorkFragment.f60817b;
                    if (g0Var3 != null) {
                        g0Var3.n1(arrayList);
                    }
                } else {
                    g0 g0Var4 = searchUploadWorkFragment.f60817b;
                    if (g0Var4 != null) {
                        g0Var4.q(arrayList);
                    }
                }
                hj.b logViewConfig = searchUploadWorkFragment.getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
                hj.b logViewConfig2 = searchUploadWorkFragment.getLogViewConfig();
                if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                    g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(searchUploadWorkFragment.f60821f));
                }
                searchUploadWorkFragment.L0(false);
            }
            if (!z10) {
                g0Var.h0().t(false);
            }
            if (searchWorkEntity == null) {
                g0Var.h0().v();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void B0(View view, boolean z10) {
        view.dispatchWindowFocusChanged(z10);
    }

    /* access modifiers changed from: private */
    public static final void C0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        searchUploadWorkFragment.searchJob();
    }

    /* access modifiers changed from: private */
    public static final void D0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        searchUploadWorkFragment.resetContent(false);
    }

    /* access modifiers changed from: private */
    public static final void E0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        searchUploadWorkFragment.I0();
        FragmentActivity activity = searchUploadWorkFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void F0(SearchUploadWorkFragment searchUploadWorkFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            SearchViewModel searchViewModel = searchUploadWorkFragment.f60820e;
            if (searchViewModel != null) {
                searchViewModel.D(searchUploadWorkFragment.f60822g, searchUploadWorkFragment.f60823h, searchUploadWorkFragment.f60824i);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        rq.e eVar = (rq.e) searchUploadWorkFragment.getMViewBinding();
        if (eVar != null && (recyclerView = eVar.f63128h) != null) {
            recyclerView.postDelayed(new u(searchUploadWorkFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(SearchUploadWorkFragment searchUploadWorkFragment) {
        r6.f h02;
        g0 g0Var = searchUploadWorkFragment.f60817b;
        if (g0Var != null && (h02 = g0Var.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(SearchUploadWorkFragment searchUploadWorkFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<Object> data;
        SearchSubject searchSubject;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        g0 g0Var = searchUploadWorkFragment.f60817b;
        if (g0Var != null && (data = g0Var.getData()) != null && (searchSubject = (SearchSubject) data.get(i11)) != null) {
            searchUploadWorkFragment.reportClick("", searchSubject.getSubjectId(), searchSubject.getOps(), i11);
            fp.a aVar = new fp.a();
            aVar.o(3);
            aVar.n(1);
            aVar.s(searchSubject);
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
            FragmentActivity activity = searchUploadWorkFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    private final void I0() {
        pq.a aVar = new pq.a();
        String name = pq.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    /* access modifiers changed from: private */
    public final void J0(boolean z10) {
        rq.e eVar = (rq.e) getMViewBinding();
        if (eVar == null) {
            return;
        }
        if (z10) {
            TextView textView = eVar.f63129i;
            Intrinsics.g(textView, "searchTV");
            jg.c.k(textView);
            AppCompatImageView appCompatImageView = eVar.f63122b;
            Intrinsics.g(appCompatImageView, "clearIV");
            jg.c.g(appCompatImageView);
            return;
        }
        TextView textView2 = eVar.f63129i;
        Intrinsics.g(textView2, "searchTV");
        jg.c.g(textView2);
        AppCompatImageView appCompatImageView2 = eVar.f63122b;
        Intrinsics.g(appCompatImageView2, "clearIV");
        jg.c.k(appCompatImageView2);
    }

    private final void K0() {
        uh.b.f35468a.d(R$string.no_network_toast);
        L0(false);
        g0 g0Var = this.f60817b;
        if (g0Var != null) {
            g0Var.Y0(emptyView());
        }
        g0 g0Var2 = this.f60817b;
        if (g0Var2 != null) {
            g0Var2.q1(new ArrayList());
        }
    }

    private final void L0(boolean z10) {
        int i11;
        rq.e eVar = (rq.e) getMViewBinding();
        if (eVar != null) {
            TextView textView = eVar.f63127g;
            Intrinsics.g(textView, "recentTV");
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            if (z10) {
                eVar.f63128h.setAdapter(this.f60818c);
                com.transsion.search.fragment.group.adapter.c cVar = this.f60818c;
                if (cVar != null) {
                    cVar.n1((Collection) v0().h().f());
                    return;
                }
                return;
            }
            eVar.f63128h.setAdapter(this.f60817b);
        }
    }

    private final View emptyView() {
        EditText editText;
        Editable editable = null;
        View inflate = getLayoutInflater().inflate(R$layout.view_search_manager_empty, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R$id.tv_empty_tips);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.iv_tips);
        AppCompatTextView appCompatTextView = (AppCompatTextView) inflate.findViewById(R$id.tv_retry);
        if (m.f34545a.e()) {
            rq.e eVar = (rq.e) getMViewBinding();
            if (!(eVar == null || (editText = eVar.f63123c) == null)) {
                editable = editText.getText();
            }
            String valueOf = String.valueOf(editable);
            String string = getString(com.transsion.search.R$string.user_works_empty);
            textView.setText(string + " \"" + valueOf + "\"");
            appCompatTextView.setVisibility(8);
            imageView.setImageResource(R$mipmap.ic_no_content);
        } else {
            textView.setText(com.transsion.baseui.R$string.base_network_fail);
            imageView.setImageResource(R$mipmap.ic_no_network);
            appCompatTextView.setVisibility(0);
            appCompatTextView.setOnClickListener(new d0(this));
        }
        Intrinsics.e(inflate);
        return inflate;
    }

    private final void initHistory() {
        com.transsion.search.fragment.group.adapter.c cVar = new com.transsion.search.fragment.group.adapter.c(new ArrayList());
        cVar.h0().D(new v(this, cVar));
        cVar.w1(new w(this));
        this.f60818c = cVar;
    }

    private final void initViewModel() {
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        SearchViewModel searchViewModel = (SearchViewModel) new v0((y0) requireActivity).a(SearchViewModel.class);
        searchViewModel.o().j(getViewLifecycleOwner(), new f(new e0(this)));
        searchViewModel.q().j(getViewLifecycleOwner(), new f(new f0(this)));
        this.f60820e = searchViewModel;
    }

    private final void reportClick(String str, String str2, String str3, int i11) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "";
        }
        hashMap.put("group_id", str);
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("subject_id", str2);
        hashMap.put("sequence", String.valueOf(i11));
        if (str3 == null) {
            str3 = "";
        }
        hashMap.put("ops", str3);
        com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
    }

    /* access modifiers changed from: private */
    public final void resetContent(boolean z10) {
        List<Object> list;
        EditText editText;
        if (!z10) {
            rq.e eVar = (rq.e) getMViewBinding();
            if (!(eVar == null || (editText = eVar.f63123c) == null)) {
                editText.setText("");
            }
            this.f60824i = "";
        }
        g0 g0Var = this.f60817b;
        if (g0Var != null) {
            g0Var.q1(new ArrayList());
        }
        g0 g0Var2 = this.f60817b;
        if (g0Var2 != null) {
            g0Var2.H0();
        }
        rq.e eVar2 = (rq.e) getMViewBinding();
        if (eVar2 != null) {
            boolean z11 = true;
            L0(true);
            TextView textView = eVar2.f63127g;
            Intrinsics.g(textView, "recentTV");
            com.transsion.search.fragment.group.adapter.c cVar = this.f60818c;
            if (cVar != null) {
                list = cVar.getData();
            } else {
                list = null;
            }
            Collection collection = list;
            int i11 = 0;
            if (collection != null && !collection.isEmpty()) {
                z11 = false;
            }
            if (z11) {
                i11 = 8;
            }
            textView.setVisibility(i11);
            KeyboardUtils.i(eVar2.f63123c);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        searchUploadWorkFragment.searchJob();
    }

    /* access modifiers changed from: private */
    public final void searchJob() {
        EditText editText;
        ProgressBar progressBar;
        if (TextUtils.isEmpty(this.f60824i)) {
            h hVar = h.f33286a;
            hVar.e(16);
            hVar.l(getString(com.transsion.search.R$string.tips_movie));
            return;
        }
        this.f60816a = true;
        SearchManager.f33514f.a().g(this.f60824i);
        rq.e eVar = (rq.e) getMViewBinding();
        if (eVar != null) {
            editText = eVar.f63123c;
        } else {
            editText = null;
        }
        Intrinsics.e(editText);
        KeyboardUtils.e(editText);
        if (!m.f34545a.e()) {
            K0();
            return;
        }
        rq.e eVar2 = (rq.e) getMViewBinding();
        if (!(eVar2 == null || (progressBar = eVar2.f63126f) == null)) {
            jg.c.k(progressBar);
        }
        J0(false);
        this.f60822g = 1;
        SearchViewModel searchViewModel = this.f60820e;
        if (searchViewModel != null) {
            searchViewModel.D(1, this.f60823h, this.f60824i);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "search");
        hashMap.put(MBridgeConstans.KEY_WORD, this.f60824i);
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(this.f60821f));
        com.transsion.baselib.helper.a.f52514a.f("searchpage", hashMap);
    }

    private final void t0() {
        v0().k(true);
        v0().h().j(this, new f(new t(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit u0(SearchUploadWorkFragment searchUploadWorkFragment, List list) {
        rq.e eVar;
        TextView textView;
        Collection collection = list;
        if (!((collection != null && !collection.isEmpty()) || (eVar = (rq.e) searchUploadWorkFragment.getMViewBinding()) == null || (textView = eVar.f63127g) == null)) {
            jg.c.g(textView);
        }
        com.transsion.search.fragment.group.adapter.c cVar = searchUploadWorkFragment.f60818c;
        if (cVar != null) {
            cVar.n1(collection);
        }
        return Unit.f74408a;
    }

    private final SearchWorkViewModel v0() {
        return (SearchWorkViewModel) this.f60819d.getValue();
    }

    /* access modifiers changed from: private */
    public static final void x0(SearchUploadWorkFragment searchUploadWorkFragment, com.transsion.search.fragment.group.adapter.c cVar) {
        if (!searchUploadWorkFragment.v0().g()) {
            cVar.h0().t(false);
        } else {
            SearchWorkViewModel.l(searchUploadWorkFragment.v0(), false, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(SearchUploadWorkFragment searchUploadWorkFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<Object> data;
        VideoDetailPlayBean videoDetailPlayBean;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        com.transsion.search.fragment.group.adapter.c cVar = searchUploadWorkFragment.f60818c;
        if (cVar != null && (data = cVar.getData()) != null && (videoDetailPlayBean = (VideoDetailPlayBean) data.get(i11)) != null) {
            searchUploadWorkFragment.reportClick("", videoDetailPlayBean.getSubjectId(), "", i11);
            fp.a aVar = new fp.a();
            aVar.o(3);
            aVar.n(1);
            fp.a t11 = aVar.t(videoDetailPlayBean.getSubjectId(), videoDetailPlayBean.getSubjectType(), videoDetailPlayBean.getTitle(), videoDetailPlayBean.getCoverUrl(), videoDetailPlayBean.getThumbnail());
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            Intrinsics.e(t11);
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, t11, 0);
            FragmentActivity activity = searchUploadWorkFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit z0(SearchUploadWorkFragment searchUploadWorkFragment, SearchGroupEntity searchGroupEntity) {
        int i11;
        int i12;
        ProgressBar progressBar;
        PagerEntity pager;
        PagerEntity pager2;
        String nextPage;
        Integer v11;
        if (searchGroupEntity == null || (pager2 = searchGroupEntity.getPager()) == null || (nextPage = pager2.getNextPage()) == null || (v11 = StringsKt.v(nextPage)) == null) {
            i11 = 1;
        } else {
            i11 = v11.intValue();
        }
        searchUploadWorkFragment.f60822g = i11;
        if (searchGroupEntity == null || (pager = searchGroupEntity.getPager()) == null) {
            i12 = 10;
        } else {
            i12 = pager.getPerPage();
        }
        searchUploadWorkFragment.f60823h = i12;
        rq.e eVar = (rq.e) searchUploadWorkFragment.getMViewBinding();
        if (!(eVar == null || (progressBar = eVar.f63126f) == null)) {
            jg.c.g(progressBar);
        }
        return Unit.f74408a;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        setNetListener(new b(this));
    }

    public void lazyLoadData() {
        t0();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("searchpage", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroyView() {
        ProgressBar progressBar;
        rq.e eVar = (rq.e) getMViewBinding();
        if (!(eVar == null || (progressBar = eVar.f63126f) == null)) {
            jg.c.g(progressBar);
        }
        super.onDestroyView();
    }

    public void onViewCreated(View view, Bundle bundle) {
        int i11;
        r6.f fVar;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt(NativeComponentConstants.KEY_COMPONENT_TYPE);
        } else {
            i11 = 1;
        }
        this.f60821f = i11;
        g0 g0Var = new g0(new ArrayList());
        g0Var.h0().D(new x(this));
        g0Var.w1(new y(this));
        this.f60817b = g0Var;
        initHistory();
        rq.e eVar = (rq.e) getMViewBinding();
        if (eVar != null) {
            eVar.f63128h.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            eVar.f63128h.setAdapter(this.f60818c);
            RecyclerView recyclerView = eVar.f63128h;
            g0 g0Var2 = this.f60817b;
            r6.f fVar2 = null;
            if (g0Var2 != null) {
                fVar = g0Var2.h0();
            } else {
                fVar = null;
            }
            recyclerView.addOnScrollListener(new fk.a(fVar));
            RecyclerView recyclerView2 = eVar.f63128h;
            com.transsion.search.fragment.group.adapter.c cVar = this.f60818c;
            if (cVar != null) {
                fVar2 = cVar.h0();
            }
            recyclerView2.addOnScrollListener(new fk.a(fVar2));
            initViewModel();
            eVar.f63123c.setOnFocusChangeListener(new z());
            eVar.f63129i.setOnClickListener(new a0(this));
            eVar.f63123c.addTextChangedListener(new c(this));
            eVar.f63123c.setOnEditorActionListener(new d(this));
            eVar.f63122b.setOnClickListener(new b0(this));
            ProgressBar progressBar = eVar.f63126f;
            Intrinsics.g(progressBar, "loadView");
            jg.c.g(progressBar);
            eVar.f63124d.setOnClickListener(new c0(this));
            eVar.f63123c.requestFocus();
            KeyboardUtils.i(eVar.f63123c);
            hj.b logViewConfig = getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            eVar.f63128h.addOnScrollListener(new e(this, eVar));
        }
    }

    /* renamed from: w0 */
    public rq.e getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        rq.e c11 = rq.e.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadWorkFragment f60826a;

        c(SearchUploadWorkFragment searchUploadWorkFragment) {
            this.f60826a = searchUploadWorkFragment;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            if (editable != null) {
                i11 = editable.length();
            } else {
                i11 = 0;
            }
            if (i11 == 0) {
                this.f60826a.resetContent(true);
            }
            this.f60826a.f60824i = StringsKt.n1(String.valueOf(editable)).toString();
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f60826a.J0(true);
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
