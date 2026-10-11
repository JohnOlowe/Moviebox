package com.transsion.search.fragment.values;

import ak.k;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.AccurateSubject;
import com.transsion.search.bean.Count;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.AccurateSubjectView;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kh.a;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import r6.f;
import rq.l;
import xq.e;
import xq.g;
import xq.h;
import xq.i;
import xq.j;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J+\u0010\u0014\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\fJ\u000f\u0010'\u001a\u00020\u0011H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\tJ\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0004R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010<R\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000f0P8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/transsion/search/fragment/values/SearchValuesTypeFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lrq/l;", "<init>", "()V", "", "s0", "", "E0", "()Z", "", "v0", "()Ljava/lang/String;", "F0", "y0", "Lcom/transsion/search/bean/SearchSubject;", "subject", "", "position", "type", "H0", "(Lcom/transsion/search/bean/SearchSubject;II)V", "loadMore", "Lcom/transsion/moviedetailapi/bean/Subject;", "subjectEntity", "u0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "item", "x0", "Lcom/transsion/search/bean/SearchWorkEntity;", "entity", "J0", "(Lcom/transsion/search/bean/SearchWorkEntity;)V", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "w0", "(Landroid/view/LayoutInflater;)Lrq/l;", "getPageStateLayoutTitle", "getScreenType", "()I", "isShowPageStateLayoutTitle", "isShowTitleLayout", "Landroid/view/View;", "getEmptyView", "(Z)Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "initViewData", "initViewModel", "initListener", "retryLoadData", "lazyLoadData", "onResume", "onDestroy", "Lcom/transsion/search/viewmodel/SearchViewModel;", "a", "Lcom/transsion/search/viewmodel/SearchViewModel;", "mSearchViewModel", "b", "I", "page", "c", "perPage", "Lcom/transsion/search/fragment/values/adapter/a;", "d", "Lcom/transsion/search/fragment/values/adapter/a;", "mSubjectAdapter", "e", "Ljava/lang/String;", "mKeyWord", "f", "mType", "Lcom/transsion/search/bean/Count;", "g", "Lcom/transsion/search/bean/Count;", "mCount", "h", "Lcom/transsion/search/bean/SearchWorkEntity;", "mEntity", "", "i", "Ljava/util/List;", "subjectList", "Lcom/transsion/search/bean/AccurateSubject;", "j", "Lcom/transsion/search/bean/AccurateSubject;", "accurateSubject", "k", "Landroid/view/View;", "loadingView", "l", "Z", "isLoading", "Lkh/a;", "m", "Lkh/a;", "exposeUtil", "n", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchValuesTypeFragment extends LazyFragment<l> {

    /* renamed from: n  reason: collision with root package name */
    public static final a f60970n = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private SearchViewModel f60971a;

    /* renamed from: b  reason: collision with root package name */
    private int f60972b = 1;

    /* renamed from: c  reason: collision with root package name */
    private int f60973c = 12;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public com.transsion.search.fragment.values.adapter.a f60974d;

    /* renamed from: e  reason: collision with root package name */
    private String f60975e = "";

    /* renamed from: f  reason: collision with root package name */
    private int f60976f = 1;

    /* renamed from: g  reason: collision with root package name */
    private Count f60977g;

    /* renamed from: h  reason: collision with root package name */
    private SearchWorkEntity f60978h;

    /* renamed from: i  reason: collision with root package name */
    private final List f60979i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private AccurateSubject f60980j;

    /* renamed from: k  reason: collision with root package name */
    private View f60981k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f60982l;

    /* renamed from: m  reason: collision with root package name */
    private final kh.a f60983m = new kh.a();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchValuesTypeFragment f60984a;

        b(SearchValuesTypeFragment searchValuesTypeFragment) {
            this.f60984a = searchValuesTypeFragment;
        }

        public int a() {
            List<Object> data;
            com.transsion.search.fragment.values.adapter.a r02 = this.f60984a.f60974d;
            if (r02 == null || (data = r02.getData()) == null) {
                return 0;
            }
            return data.size();
        }

        public void onItemViewVisible(boolean z10, int i11) {
            SearchSubject searchSubject;
            String str;
            List<Object> data;
            if (z10) {
                com.transsion.search.fragment.values.adapter.a r02 = this.f60984a.f60974d;
                String str2 = null;
                if (r02 == null || (data = r02.getData()) == null) {
                    searchSubject = null;
                } else {
                    searchSubject = (SearchSubject) CollectionsKt.l0(data, i11);
                }
                SearchValuesFragment.a aVar = SearchValuesFragment.f60957j;
                if (searchSubject != null) {
                    str = searchSubject.getSubjectId();
                } else {
                    str = null;
                }
                if (searchSubject != null) {
                    str2 = searchSubject.getOps();
                }
                aVar.d("", str, "", str2, i11, 3);
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60985a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60985a = function1;
        }

        public final Function a() {
            return this.f60985a;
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
            this.f60985a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(SearchValuesTypeFragment searchValuesTypeFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        SearchSubject searchSubject;
        List<Object> data;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        com.transsion.search.fragment.values.adapter.a aVar = searchValuesTypeFragment.f60974d;
        if (aVar == null || (data = aVar.getData()) == null) {
            searchSubject = null;
        } else {
            searchSubject = (SearchSubject) data.get(i11);
        }
        I0(searchValuesTypeFragment, searchSubject, i11, 0, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void B0(SearchValuesTypeFragment searchValuesTypeFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Subject subject;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (view.getId() == R$id.llDownload && !com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            Object obj = baseQuickAdapter.getData().get(i11);
            if (obj instanceof Subject) {
                subject = (Subject) obj;
            } else {
                subject = null;
            }
            searchValuesTypeFragment.u0(subject);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C0(SearchValuesTypeFragment searchValuesTypeFragment, SearchWorkEntity searchWorkEntity) {
        Integer num;
        f h02;
        searchValuesTypeFragment.f60982l = false;
        searchValuesTypeFragment.showContentView();
        if (searchWorkEntity == null) {
            com.transsion.search.fragment.values.adapter.a aVar = searchValuesTypeFragment.f60974d;
            if (!(aVar == null || (h02 = aVar.h0()) == null)) {
                h02.v();
            }
        } else {
            Integer subjectType = searchWorkEntity.getSubjectType();
            Count count = searchValuesTypeFragment.f60977g;
            if (count != null) {
                num = count.getSubjectType();
            } else {
                num = null;
            }
            if (Intrinsics.c(subjectType, num)) {
                searchValuesTypeFragment.J0(searchWorkEntity);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void D0(SearchValuesTypeFragment searchValuesTypeFragment) {
        f h02;
        com.transsion.search.fragment.values.adapter.a aVar = searchValuesTypeFragment.f60974d;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.v();
        }
    }

    private final boolean E0() {
        com.transsion.search.fragment.values.adapter.a aVar;
        List<Object> data;
        if (m.f34545a.e() || (aVar = this.f60974d) == null || (data = aVar.getData()) == null || !data.isEmpty()) {
            return false;
        }
        PageStatusFragment.showNoNetworkView$default(this, false, 1, (Object) null);
        return true;
    }

    private final void F0() {
        e eVar = new e(this);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, eVar);
    }

    /* access modifiers changed from: private */
    public static final Unit G0(SearchValuesTypeFragment searchValuesTypeFragment, AddToDownloadEvent addToDownloadEvent) {
        com.transsion.search.fragment.values.adapter.a aVar;
        List<Object> data;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            com.transsion.search.fragment.values.adapter.a aVar2 = searchValuesTypeFragment.f60974d;
            int i11 = -1;
            int i12 = 0;
            if (aVar2 != null && (data = aVar2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((SearchSubject) it.next()).getSubjectId(), addToDownloadEvent.getSubjectId())) {
                        i11 = i13;
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            if (i11 >= 0 && (aVar = searchValuesTypeFragment.f60974d) != null) {
                if (aVar != null) {
                    i12 = aVar.a0();
                }
                aVar.notifyItemChanged(i11 + i12);
            }
        } catch (Exception unused) {
            a.C0299a.f(lg.a.f27369a, "search", " callback change data fail", false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void H0(SearchSubject searchSubject, int i11, int i12) {
        int i13;
        String deeplink;
        Uri g11;
        SearchSubject searchSubject2 = searchSubject;
        if (searchSubject2 != null) {
            if (i11 >= 0) {
                SearchValuesFragment.a aVar = SearchValuesFragment.f60957j;
                SearchValuesFragment.a.c(aVar, "", searchSubject.getSubjectId(), "", searchSubject.getOps(), i11, i12, aVar.a(), (String) null, 128, (Object) null);
            }
            if (searchSubject.getViewType() == 1) {
                VerticalRank verticalRank = searchSubject.getVerticalRank();
                if (!(verticalRank == null || (deeplink = verticalRank.getDeeplink()) == null || (g11 = com.transsion.baselib.helper.b.f52516a.g(Uri.parse(deeplink))) == null)) {
                    k.o(g11);
                }
            } else if (this.f60976f == 3) {
                Integer subjectType = searchSubject.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                String str = null;
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    Context context = getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    hj.b logViewConfig = getLogViewConfig();
                    if (logViewConfig != null) {
                        str = logViewConfig.f();
                    }
                    DownloadManagerApi.e0(a11, fragmentActivity, str, "", searchSubject.getOps(), "download_subject", false, searchSubject, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
                Navigator c11 = TheRouter.c("/movie/detail");
                Integer subjectType2 = searchSubject.getSubjectType();
                if (subjectType2 != null) {
                    i13 = subjectType2.intValue();
                } else {
                    i13 = SubjectType.MOVIE.getValue();
                }
                Navigator.x(c11.F("subject_type", i13).K("id", searchSubject.getSubjectId()).K("ops", searchSubject.getOps()), requireContext(), (bg.c) null, 2, (Object) null);
                return;
            } else {
                fp.a aVar2 = new fp.a();
                aVar2.o(3);
                aVar2.n(1);
                aVar2.s(searchSubject2);
                String name = fp.a.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar2, 0);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
        }
    }

    static /* synthetic */ void I0(SearchValuesTypeFragment searchValuesTypeFragment, SearchSubject searchSubject, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 3;
        }
        searchValuesTypeFragment.H0(searchSubject, i11, i12);
    }

    private final void J0(SearchWorkEntity searchWorkEntity) {
        int i11;
        int i12;
        List<SearchSubject> list;
        boolean z10;
        com.transsion.search.fragment.values.adapter.a aVar;
        f h02;
        com.transsion.search.fragment.values.adapter.a aVar2;
        f h03;
        f h04;
        com.transsion.search.fragment.values.adapter.a aVar3;
        List<Object> data;
        Pager pager;
        Pager pager2;
        Pager pager3;
        f h05;
        com.transsion.search.fragment.values.adapter.a aVar4 = this.f60974d;
        if (!(aVar4 == null || (h05 = aVar4.h0()) == null)) {
            h05.s();
        }
        if (searchWorkEntity == null || (pager3 = searchWorkEntity.getPager()) == null) {
            i11 = 1;
        } else {
            i11 = pager3.getNextPage();
        }
        this.f60972b = i11;
        if (searchWorkEntity == null || (pager2 = searchWorkEntity.getPager()) == null) {
            i12 = 10;
        } else {
            i12 = pager2.getPerPage();
        }
        this.f60973c = i12;
        if (searchWorkEntity != null) {
            list = searchWorkEntity.getItems();
        } else {
            list = null;
        }
        if (searchWorkEntity == null || (pager = searchWorkEntity.getPager()) == null) {
            z10 = false;
        } else {
            z10 = pager.getHasMore();
        }
        Collection collection = list;
        if ((collection == null || collection.isEmpty()) && (aVar3 = this.f60974d) != null && (data = aVar3.getData()) != null && data.isEmpty()) {
            PageStatusFragment.showEmptyView$default(this, false, 1, (Object) null);
        }
        if (collection == null || collection.isEmpty()) {
            com.transsion.search.fragment.values.adapter.a aVar5 = this.f60974d;
            if (!(aVar5 == null || (h04 = aVar5.h0()) == null)) {
                h04.t(false);
            }
        } else {
            com.transsion.search.fragment.values.adapter.a aVar6 = this.f60974d;
            if (aVar6 != null) {
                aVar6.q(collection);
            }
        }
        if (!(z10 || (aVar2 = this.f60974d) == null || (h03 = aVar2.h0()) == null)) {
            h03.t(false);
        }
        if (searchWorkEntity == null && (aVar = this.f60974d) != null && (h02 = aVar.h0()) != null) {
            h02.v();
        }
    }

    private final void loadMore() {
        RecyclerView recyclerView;
        int i11;
        Integer subjectType;
        if (m.f34545a.e()) {
            SearchViewModel searchViewModel = this.f60971a;
            if (searchViewModel != null) {
                int i12 = this.f60972b;
                int i13 = this.f60973c;
                String v02 = v0();
                Count count = this.f60977g;
                if (count == null || (subjectType = count.getSubjectType()) == null) {
                    i11 = 0;
                } else {
                    i11 = subjectType.intValue();
                }
                searchViewModel.E(i12, i13, v02, i11);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        l lVar = (l) getMViewBinding();
        if (lVar != null && (recyclerView = lVar.f63162b) != null) {
            recyclerView.postDelayed(new g(this), 300);
        }
    }

    private final void s0() {
        AccurateSubject accurateSubject;
        SearchWorkEntity searchWorkEntity = this.f60978h;
        AccurateSubjectView accurateSubjectView = null;
        if (searchWorkEntity != null) {
            accurateSubject = searchWorkEntity.getAccurateSubject();
        } else {
            accurateSubject = null;
        }
        if (accurateSubject != null) {
            Context context = getContext();
            if (context != null) {
                accurateSubjectView = new AccurateSubjectView(context);
            }
            if (accurateSubjectView != null) {
                com.transsion.search.fragment.values.adapter.a aVar = this.f60974d;
                if (aVar != null) {
                    BaseQuickAdapter.y(aVar, accurateSubjectView, 0, 0, 6, (Object) null);
                }
                accurateSubjectView.setData(accurateSubject);
                accurateSubjectView.setOnClickListener(new xq.k(this, accurateSubject));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(SearchValuesTypeFragment searchValuesTypeFragment, AccurateSubject accurateSubject, View view) {
        searchValuesTypeFragment.H0(accurateSubject.getSubject(), 0, 4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0086, code lost:
        if (r6.intValue() != 1) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0092, code lost:
        if (r4.get(0).isMultiResolution() == false) goto L_0x0096;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void u0(com.transsion.moviedetailapi.bean.Subject r19) {
        /*
            r18 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            r1 = 0
            if (r19 == 0) goto L_0x0047
            java.lang.Integer r2 = r19.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r3 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r3 = r3.getValue()
            if (r2 != 0) goto L_0x0012
            goto L_0x0047
        L_0x0012:
            int r2 = r2.intValue()
            if (r2 != r3) goto L_0x0047
            com.transsnet.downloader.DownloadManagerApi$a r2 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r3 = r2.a()
            android.content.Context r2 = r18.getContext()
            kotlin.jvm.internal.Intrinsics.f(r2, r0)
            r4 = r2
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            hj.b r0 = r18.getLogViewConfig()
            if (r0 == 0) goto L_0x0032
            java.lang.String r1 = r0.f()
        L_0x0032:
            r5 = r1
            java.lang.String r7 = r19.getOps()
            r13 = 384(0x180, float:5.38E-43)
            r14 = 0
            java.lang.String r6 = ""
            java.lang.String r8 = "download_subject"
            r9 = 1
            r11 = 0
            r12 = 0
            r10 = r19
            com.transsnet.downloader.DownloadManagerApi.e0(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        L_0x0047:
            ak.t r2 = ak.t.f50110a
            boolean r2 = r2.b()
            if (r2 == 0) goto L_0x0053
            r18.x0(r19)
            return
        L_0x0053:
            java.lang.String r2 = ""
            r3 = 0
            if (r19 == 0) goto L_0x009a
            java.util.List r4 = r19.getResourceDetectors()
            if (r4 == 0) goto L_0x009a
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0095
            java.lang.Object r5 = r4.get(r3)
            com.transsion.moviedetailapi.bean.ResourceDetectors r5 = (com.transsion.moviedetailapi.bean.ResourceDetectors) r5
            java.lang.String r5 = r5.getResourceId()
            if (r5 != 0) goto L_0x0074
            r5 = r2
        L_0x0074:
            java.lang.Object r6 = r4.get(r3)
            com.transsion.moviedetailapi.bean.ResourceDetectors r6 = (com.transsion.moviedetailapi.bean.ResourceDetectors) r6
            java.lang.Integer r6 = r6.getType()
            r7 = 1
            if (r6 != 0) goto L_0x0082
            goto L_0x0088
        L_0x0082:
            int r6 = r6.intValue()
            if (r6 == r7) goto L_0x0097
        L_0x0088:
            java.lang.Object r4 = r4.get(r3)
            com.transsion.moviedetailapi.bean.ResourceDetectors r4 = (com.transsion.moviedetailapi.bean.ResourceDetectors) r4
            boolean r4 = r4.isMultiResolution()
            if (r4 == 0) goto L_0x0096
            goto L_0x0097
        L_0x0095:
            r5 = r2
        L_0x0096:
            r7 = r3
        L_0x0097:
            r10 = r5
            r11 = r7
            goto L_0x009c
        L_0x009a:
            r10 = r2
            r11 = r3
        L_0x009c:
            com.transsnet.downloader.DownloadManagerApi$a r4 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r8 = r4.a()
            if (r19 == 0) goto L_0x00aa
            java.lang.String r5 = r19.getSubjectId()
            r9 = r5
            goto L_0x00ab
        L_0x00aa:
            r9 = r1
        L_0x00ab:
            r13 = 8
            r14 = 0
            r12 = 0
            boolean r5 = com.transsnet.downloader.DownloadManagerApi.x0(r8, r9, r10, r11, r12, r13, r14)
            if (r5 == 0) goto L_0x00da
            if (r19 == 0) goto L_0x00d9
            java.lang.String r7 = r19.getSubjectId()
            if (r7 == 0) goto L_0x00d9
            android.content.Context r8 = r18.getContext()
            if (r8 == 0) goto L_0x00d9
            com.transsnet.downloader.DownloadManagerApi r6 = r4.a()
            hj.b r0 = r18.getLogViewConfig()
            if (r0 == 0) goto L_0x00d1
            java.lang.String r1 = r0.f()
        L_0x00d1:
            r9 = r1
            r11 = 8
            r12 = 0
            r10 = 0
            com.transsnet.downloader.DownloadManagerApi.z0(r6, r7, r8, r9, r10, r11, r12)
        L_0x00d9:
            return
        L_0x00da:
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch:{ all -> 0x00fc }
            if (r19 == 0) goto L_0x00fe
            java.util.List r5 = r19.getResourceDetectors()     // Catch:{ all -> 0x00fc }
            if (r5 == 0) goto L_0x00fe
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6     // Catch:{ all -> 0x00fc }
            boolean r6 = r6.isEmpty()     // Catch:{ all -> 0x00fc }
            if (r6 != 0) goto L_0x00fe
            java.lang.Object r3 = r5.get(r3)     // Catch:{ all -> 0x00fc }
            com.transsion.moviedetailapi.bean.ResourceDetectors r3 = (com.transsion.moviedetailapi.bean.ResourceDetectors) r3     // Catch:{ all -> 0x00fc }
            java.lang.String r3 = r3.getResourceLink()     // Catch:{ all -> 0x00fc }
            if (r3 != 0) goto L_0x00fa
            goto L_0x00fe
        L_0x00fa:
            r2 = r3
            goto L_0x00fe
        L_0x00fc:
            r0 = move-exception
            goto L_0x0137
        L_0x00fe:
            r11 = r2
            com.transsnet.downloader.DownloadManagerApi r5 = r4.a()     // Catch:{ all -> 0x00fc }
            android.content.Context r2 = r18.getContext()     // Catch:{ all -> 0x00fc }
            kotlin.jvm.internal.Intrinsics.f(r2, r0)     // Catch:{ all -> 0x00fc }
            r6 = r2
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6     // Catch:{ all -> 0x00fc }
            hj.b r0 = r18.getLogViewConfig()     // Catch:{ all -> 0x00fc }
            if (r0 == 0) goto L_0x0119
            java.lang.String r0 = r0.f()     // Catch:{ all -> 0x00fc }
            r8 = r0
            goto L_0x011a
        L_0x0119:
            r8 = r1
        L_0x011a:
            java.lang.String r9 = ""
            if (r19 == 0) goto L_0x0122
            java.lang.String r1 = r19.getOps()     // Catch:{ all -> 0x00fc }
        L_0x0122:
            r10 = r1
            java.lang.String r13 = "download_subject"
            r16 = 832(0x340, float:1.166E-42)
            r17 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r7 = r19
            com.transsnet.downloader.DownloadManagerApi.M(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x00fc }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x00fc }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x00fc }
            goto L_0x0140
        L_0x0137:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x0140:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.values.SearchValuesTypeFragment.u0(com.transsion.moviedetailapi.bean.Subject):void");
    }

    private final String v0() {
        SearchValuesFragment searchValuesFragment;
        String o02;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof SearchValuesFragment) {
            searchValuesFragment = (SearchValuesFragment) parentFragment;
        } else {
            searchValuesFragment = null;
        }
        if (searchValuesFragment == null || (o02 = searchValuesFragment.o0()) == null) {
            return "";
        }
        return o02;
    }

    private final void x0(Subject subject) {
        int i11;
        if (subject != null) {
            Navigator c11 = TheRouter.c("/playvideo/detail");
            Integer subjectType = subject.getSubjectType();
            if (subjectType != null) {
                i11 = subjectType.intValue();
            } else {
                i11 = SubjectType.MOVIE.getValue();
            }
            Navigator.x(c11.F("subject_type", i11).K("id", subject.getSubjectId()).K("ops", subject.getOps()), requireContext(), (bg.c) null, 2, (Object) null);
        }
    }

    private final void y0() {
        RecyclerView recyclerView;
        l lVar = (l) getMViewBinding();
        if (lVar != null && (recyclerView = lVar.f63162b) != null) {
            recyclerView.setItemAnimator((RecyclerView.j) null);
            recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 3));
            Context context = recyclerView.getContext();
            Intrinsics.g(context, "getContext(...)");
            com.transsion.search.fragment.values.adapter.a aVar = new com.transsion.search.fragment.values.adapter.a(context);
            aVar.h0().D(new h(this));
            aVar.w1(new i(this));
            aVar.l(R$id.llDownload);
            aVar.s1(new j(this));
            this.f60974d = aVar;
            recyclerView.setAdapter(aVar);
            recyclerView.addItemDecoration(new ig.b(a0.a(4.0f), a0.a(4.0f), a0.a(16.0f), a0.a(16.0f)));
            this.f60983m.n(recyclerView, new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(SearchValuesTypeFragment searchValuesTypeFragment) {
        searchValuesTypeFragment.loadMore();
    }

    public View getEmptyView(boolean z10) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.showData(2, getScreenType(), isShowPageStateLayoutTitle(), getPageStateLayoutTitle(), getEmptyDescText());
        return stateView;
    }

    public View getLoadingView() {
        if (this.f60981k == null) {
            this.f60981k = LayoutInflater.from(requireContext()).inflate(R$layout.loading_search_values_type_fragment_layout, getFlStateView(), false);
        }
        return this.f60981k;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public int getScreenType() {
        return 3;
    }

    public void initViewData() {
        y0();
        F0();
    }

    public void initViewModel() {
        SearchViewModel searchViewModel = (SearchViewModel) new v0((androidx.lifecycle.y0) this).a(SearchViewModel.class);
        searchViewModel.r().j(getViewLifecycleOwner(), new c(new xq.f(this)));
        this.f60971a = searchViewModel;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        Integer num;
        int i11;
        Integer subjectType;
        Integer subjectType2;
        Count count = this.f60977g;
        if (count == null || (subjectType2 = count.getSubjectType()) == null || subjectType2.intValue() != 0) {
            a.C0299a aVar = lg.a.f27369a;
            int i12 = this.f60972b;
            int i13 = this.f60973c;
            String v02 = v0();
            Count count2 = this.f60977g;
            if (count2 != null) {
                num = count2.getSubjectType();
            } else {
                num = null;
            }
            a.C0299a.f(aVar, "search", "SearchValuesTypeFragment --> loadDefaultData() -->  page = " + i12 + " -- perPage = " + i13 + " -- mKeyWord = " + v02 + " -- mCount?.subjectType = " + num, false, 4, (Object) null);
            if (!E0()) {
                showLoadingView();
                if (this.f60982l) {
                    a.C0299a.l(aVar, "search", "SearchValuesTypeFragment --> loadDefaultData() --> isLoading == true", false, 4, (Object) null);
                    return;
                }
                this.f60982l = true;
                SearchViewModel searchViewModel = this.f60971a;
                if (searchViewModel != null) {
                    int i14 = this.f60972b;
                    int i15 = this.f60973c;
                    String v03 = v0();
                    Count count3 = this.f60977g;
                    if (count3 == null || (subjectType = count3.getSubjectType()) == null) {
                        i11 = 0;
                    } else {
                        i11 = subjectType.intValue();
                    }
                    searchViewModel.E(i14, i15, v03, i11);
                    return;
                }
                return;
            }
            return;
        }
        this.f60972b = 2;
        com.transsion.search.fragment.values.adapter.a aVar2 = this.f60974d;
        if (aVar2 != null) {
            aVar2.n1(this.f60979i);
        }
        s0();
    }

    public void onDestroy() {
        super.onDestroy();
        this.f60983m.d();
        com.transsion.search.fragment.values.adapter.a aVar = this.f60974d;
        if (aVar != null) {
            aVar.n1((Collection<Object>) null);
        }
        this.f60982l = false;
        this.f60972b = 1;
    }

    public void onResume() {
        com.transsion.search.fragment.values.adapter.a aVar;
        List<Object> data;
        super.onResume();
        if (!E0() && (aVar = this.f60974d) != null && (data = aVar.getData()) != null && data.isEmpty() && this.f60972b == 1) {
            retryLoadData();
        }
    }

    public void receiveArguments() {
        Integer subjectType;
        Count count;
        super.receiveArguments();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("extend_value_keyword");
            if (string == null) {
                string = "";
            }
            this.f60975e = string;
            Serializable serializable = arguments.getSerializable("extend_value_count");
            if (serializable instanceof Count) {
                count = (Count) serializable;
            } else {
                count = null;
            }
            this.f60977g = count;
            this.f60976f = arguments.getInt("extend_value_type");
        }
        SearchWorkEntity searchWorkEntity = this.f60978h;
        if (searchWorkEntity != null) {
            Count count2 = this.f60977g;
            if (!(count2 == null || (subjectType = count2.getSubjectType()) == null || subjectType.intValue() != 0)) {
                List<SearchSubject> items = searchWorkEntity.getItems();
                if (!items.isEmpty()) {
                    for (SearchSubject add : items) {
                        this.f60979i.add(add);
                    }
                }
            }
            this.f60980j = searchWorkEntity.getAccurateSubject();
        }
    }

    public void retryLoadData() {
        List<Object> data;
        com.transsion.search.fragment.values.adapter.a aVar = this.f60974d;
        if (aVar == null || (data = aVar.getData()) == null || !data.isEmpty()) {
            loadMore();
            return;
        }
        a.C0299a.f(lg.a.f27369a, "search", "SearchValuesTypeFragment --> retryLoadData() --> 重新连接网络的时候 加载数据", false, 4, (Object) null);
        lazyLoadData();
    }

    /* renamed from: w0 */
    public l getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        l c11 = l.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }
}
