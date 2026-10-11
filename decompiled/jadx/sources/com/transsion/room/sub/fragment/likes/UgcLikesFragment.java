package com.transsion.room.sub.fragment.likes;

import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bq.l;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.room.sub.bean.likes.GetUgcVideoLikesBean;
import com.transsion.room.sub.bean.likes.PagerInfoLikes;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.web.api.WebConstants;
import hj.i;
import hq.d;
import hq.e;
import hq.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010/R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010)R\u0018\u0010D\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010/R\u0016\u0010F\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010)¨\u0006H"}, d2 = {"Lcom/transsion/room/sub/fragment/likes/UgcLikesFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lbq/l;", "Lcom/transsion/room/sub/adapter/likes/a;", "<init>", "()V", "", "r0", "z0", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "feedItems", "B0", "(Ljava/util/List;)V", "w0", "Lcom/transsion/room/sub/adapter/likes/c;", "s0", "()Lcom/transsion/room/sub/adapter/likes/c;", "Landroid/view/LayoutInflater;", "inflater", "q0", "(Landroid/view/LayoutInflater;)Lbq/l;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "loadDefaultData", "item", "a", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/room/sub/viewmodel/likes/UgcLikesViewModel;", "Lcom/transsion/room/sub/viewmodel/likes/UgcLikesViewModel;", "viewModel", "b", "Ljava/lang/String;", "pageNext", "c", "userId", "", "d", "Ljava/lang/Boolean;", "hasMoreLikes", "Lsj/b;", "e", "Lsj/b;", "mExposureHelper", "f", "Lcom/transsion/room/sub/adapter/likes/c;", "sFeedAdapter", "g", "Z", "isLoadingLikesFeed", "h", "hasMoreFeedLikes", "", "i", "J", "loadStartTime", "j", "durationLoad", "k", "isFirstFeedDataRequest", "l", "pageFrom", "m", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UgcLikesFragment extends PageStatusFragment<l> implements com.transsion.room.sub.adapter.likes.a {

    /* renamed from: m  reason: collision with root package name */
    public static final a f60565m = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private UgcLikesViewModel f60566a;

    /* renamed from: b  reason: collision with root package name */
    private String f60567b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f60568c = "";

    /* renamed from: d  reason: collision with root package name */
    private Boolean f60569d;

    /* renamed from: e  reason: collision with root package name */
    private sj.b f60570e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public com.transsion.room.sub.adapter.likes.c f60571f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f60572g;

    /* renamed from: h  reason: collision with root package name */
    private Boolean f60573h;

    /* renamed from: i  reason: collision with root package name */
    private long f60574i;

    /* renamed from: j  reason: collision with root package name */
    private String f60575j;

    /* renamed from: k  reason: collision with root package name */
    private Boolean f60576k;

    /* renamed from: l  reason: collision with root package name */
    private String f60577l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UgcLikesFragment f60578a;

        b(UgcLikesFragment ugcLikesFragment) {
            this.f60578a = ugcLikesFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            UGCVideo uGCVideo;
            String str;
            com.transsion.room.sub.adapter.likes.c p02 = this.f60578a.f60571f;
            if (p02 != null && (data = p02.getData()) != null) {
                int size = data.size();
                UgcLikesFragment ugcLikesFragment = this.f60578a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("曝光的位置position: ");
                sb2.append(i11);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("曝光的位置duration: ");
                sb3.append(j11);
                if (i11 < size) {
                    com.transsion.room.sub.adapter.likes.c p03 = ugcLikesFragment.f60571f;
                    String str2 = null;
                    if (p03 != null) {
                        uGCVideo = (UGCVideo) p03.getItem(i11);
                    } else {
                        uGCVideo = null;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("module_name", WebConstants.FIELD_ITEM);
                    if (uGCVideo != null) {
                        str = uGCVideo.getOps();
                    } else {
                        str = null;
                    }
                    hashMap.put("ops", String.valueOf(str));
                    hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
                    if (uGCVideo != null) {
                        str2 = uGCVideo.getSubjectId();
                    }
                    hashMap.put("refer_subject_id", String.valueOf(str2));
                    hashMap.put("content_type", "ugc_video");
                    hashMap.put("browse_duration", String.valueOf(j11));
                    com.transsion.baselib.helper.a.f52514a.e("/ugc/likes", hashMap);
                }
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60579a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60579a = function1;
        }

        public final Function a() {
            return this.f60579a;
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
            this.f60579a.invoke(obj);
        }
    }

    public UgcLikesFragment() {
        Boolean bool = Boolean.FALSE;
        this.f60569d = bool;
        this.f60573h = bool;
        this.f60574i = -1;
        this.f60575j = "0";
        this.f60576k = bool;
        this.f60577l = "";
    }

    /* access modifiers changed from: private */
    public static final void A0(UgcLikesFragment ugcLikesFragment) {
        SwipeRefreshLayout swipeRefreshLayout;
        l lVar = (l) ugcLikesFragment.getMViewBinding();
        if (lVar != null && (swipeRefreshLayout = lVar.f50526b) != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    private final void B0(List list) {
        int i11;
        Boolean bool;
        List<Object> data;
        List<Object> data2;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UgcLikesListFragment", "Likes updateData", false, 4, (Object) null);
        com.transsion.room.sub.adapter.likes.c cVar = this.f60571f;
        int i12 = 0;
        if (cVar == null || (data2 = cVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data2.size();
        }
        UgcLikesViewModel ugcLikesViewModel = this.f60566a;
        if (ugcLikesViewModel != null) {
            bool = Boolean.valueOf(ugcLikesViewModel.h());
        } else {
            bool = null;
        }
        if (Intrinsics.c(bool, Boolean.TRUE) || i11 == 0) {
            com.transsion.room.sub.adapter.likes.c cVar2 = this.f60571f;
            if (cVar2 != null) {
                cVar2.n1(list);
            }
            a.C0299a.f(aVar, "UgcLikesListFragment", "updateData: refresh or first load, replace data. size: " + i11 + " -> " + list.size(), false, 4, (Object) null);
            return;
        }
        com.transsion.room.sub.adapter.likes.c cVar3 = this.f60571f;
        if (cVar3 != null) {
            cVar3.q(list);
        }
        com.transsion.room.sub.adapter.likes.c cVar4 = this.f60571f;
        if (!(cVar4 == null || (data = cVar4.getData()) == null)) {
            i12 = data.size();
        }
        a.C0299a.f(aVar, "UgcLikesListFragment", "updateData: load more, add " + list.size() + " items, list size: " + i11 + " -> " + i12, false, 4, (Object) null);
    }

    private final void r0() {
        RecyclerView recyclerView;
        if (this.f60570e == null) {
            sj.b bVar = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            l lVar = (l) getMViewBinding();
            if (!(lVar == null || (recyclerView = lVar.f50527c) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f60570e = bVar;
        }
    }

    private final com.transsion.room.sub.adapter.likes.c s0() {
        a.C0299a.f(lg.a.f27369a, "UgcLikesListFragment", "Likes initFeedAdapter", false, 4, (Object) null);
        com.transsion.room.sub.adapter.likes.c cVar = new com.transsion.room.sub.adapter.likes.c(new ArrayList(), this.f60570e, false);
        cVar.h0().z(true);
        cVar.h0().y(true);
        cVar.h0().D(new d(this));
        cVar.w1(new e(this));
        this.f60571f = cVar;
        return cVar;
    }

    /* access modifiers changed from: private */
    public static final void t0(UgcLikesFragment ugcLikesFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            UgcLikesViewModel ugcLikesViewModel = ugcLikesFragment.f60566a;
            if (ugcLikesViewModel != null) {
                ugcLikesViewModel.i(ugcLikesFragment.f60567b);
                return;
            }
            return;
        }
        a.C0299a.z(lg.a.f27369a, "UgcLikesListFragment", "initFilmListAdapter: no network, load more failed", false, 4, (Object) null);
        l lVar = (l) ugcLikesFragment.getMViewBinding();
        if (lVar != null && (recyclerView = lVar.f50527c) != null) {
            recyclerView.postDelayed(new f(ugcLikesFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(UgcLikesFragment ugcLikesFragment) {
        r6.f h02;
        com.transsion.room.sub.adapter.likes.c cVar = ugcLikesFragment.f60571f;
        if (cVar != null && (h02 = cVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(UgcLikesFragment ugcLikesFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof UGCVideo) {
            UGCVideo uGCVideo = (UGCVideo) item;
            Navigator K = TheRouter.c("/ugc_video/detail").K("id", uGCVideo.getUgcVideoId());
            UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
            if (belongToCollection != null) {
                str = belongToCollection.getCollectionId();
            } else {
                str = null;
            }
            Navigator.x(K.K("collection_id", str).K("ops", uGCVideo.getOps()).K(WebConstants.PAGE_FROM, "UgcLike Page"), ugcLikesFragment.getActivity(), (bg.c) null, 2, (Object) null);
            new HashMap();
        }
    }

    private final void w0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        SwipeRefreshLayout swipeRefreshLayout;
        a.C0299a.f(lg.a.f27369a, "UgcLikesListFragment", "Likes initLikesFeedRecyclerView", false, 4, (Object) null);
        l lVar = (l) getMViewBinding();
        if (!(lVar == null || (swipeRefreshLayout = lVar.f50526b) == null)) {
            swipeRefreshLayout.setEnabled(true);
            swipeRefreshLayout.setOnRefreshListener(new hq.b(this));
        }
        r0();
        sj.b bVar = this.f60570e;
        if (bVar != null) {
            bVar.f();
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        l lVar2 = (l) getMViewBinding();
        if (!(lVar2 == null || (recyclerView2 = lVar2.f50527c) == null)) {
            recyclerView2.setLayoutManager(staggeredGridLayoutManager);
        }
        com.transsion.room.sub.adapter.likes.c s02 = s0();
        this.f60571f = s02;
        if (s02 != null) {
            s02.Q1(this);
        }
        l lVar3 = (l) getMViewBinding();
        if (lVar3 != null && (recyclerView = lVar3.f50527c) != null) {
            recyclerView.setAdapter(this.f60571f);
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(UgcLikesFragment ugcLikesFragment) {
        a.C0299a.f(lg.a.f27369a, "UgcLikesListFragment", "initRecyclerView: user pull to refresh", false, 4, (Object) null);
        UgcLikesViewModel ugcLikesViewModel = ugcLikesFragment.f60566a;
        if (ugcLikesViewModel != null) {
            ugcLikesViewModel.k();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit y0(UgcLikesFragment ugcLikesFragment, GetUgcVideoLikesBean getUgcVideoLikesBean) {
        Boolean bool;
        Boolean bool2;
        String str;
        List<UGCVideo> list;
        SwipeRefreshLayout swipeRefreshLayout;
        com.transsion.room.sub.adapter.likes.c cVar;
        List<Object> data;
        Integer num;
        String str2;
        HashMap g11;
        List<Object> data2;
        r6.f h02;
        r6.f h03;
        com.transsion.room.sub.adapter.likes.c cVar2;
        r6.f h04;
        PagerInfoLikes pager;
        PagerInfoLikes pager2;
        com.transsion.room.sub.adapter.likes.c cVar3;
        List<Object> data3;
        r6.f h05;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UgcLikesListFragment", "ugcVideoLikeBean:: " + getUgcVideoLikesBean, false, 4, (Object) null);
        UgcLikesViewModel ugcLikesViewModel = ugcLikesFragment.f60566a;
        if (ugcLikesViewModel != null) {
            bool = Boolean.valueOf(ugcLikesViewModel.h());
        } else {
            bool = null;
        }
        Boolean bool3 = Boolean.FALSE;
        if (!Intrinsics.c(bool, bool3) || (cVar3 = ugcLikesFragment.f60571f) == null || (data3 = cVar3.getData()) == null || data3.isEmpty() || getUgcVideoLikesBean != null) {
            if (getUgcVideoLikesBean == null || (pager2 = getUgcVideoLikesBean.getPager()) == null) {
                bool2 = null;
            } else {
                bool2 = Boolean.valueOf(pager2.getHasMore());
            }
            ugcLikesFragment.f60573h = bool2;
            if (getUgcVideoLikesBean == null || (pager = getUgcVideoLikesBean.getPager()) == null) {
                str = null;
            } else {
                str = pager.getNextPage();
            }
            ugcLikesFragment.f60567b = str;
            a.C0299a.f(aVar, "UgcLikesListFragment", "hasMoreFeedLikes " + ugcLikesFragment.f60573h, false, 4, (Object) null);
            com.transsion.room.sub.adapter.likes.c cVar4 = ugcLikesFragment.f60571f;
            if (!(cVar4 == null || (h03 = cVar4.h0()) == null || !h03.r() || (cVar2 = ugcLikesFragment.f60571f) == null || (h04 = cVar2.h0()) == null)) {
                h04.s();
            }
            if (getUgcVideoLikesBean != null) {
                list = getUgcVideoLikesBean.getItems();
            } else {
                list = null;
            }
            if (list != null) {
                List<UGCVideo> items = getUgcVideoLikesBean.getItems();
                if (items != null) {
                    num = Integer.valueOf(items.size());
                } else {
                    num = null;
                }
                a.C0299a.f(aVar, "UgcLikesListFragment", "ugcVideoLikeBean: received " + num + " items, currentListSize=" + ugcLikesFragment.f60571f + "?.data?.size}, hasMore=" + getUgcVideoLikesBean.getPager().getHasMore(), false, 4, (Object) null);
                Boolean bool4 = ugcLikesFragment.f60569d;
                Boolean bool5 = Boolean.TRUE;
                if (!Intrinsics.c(bool4, bool5)) {
                    a.C0299a.f(aVar, "UgcLikesListFragment", "ugcVideoLikeBean: no more data, load more end", false, 4, (Object) null);
                    com.transsion.room.sub.adapter.likes.c cVar5 = ugcLikesFragment.f60571f;
                    if (!(cVar5 == null || (h02 = cVar5.h0()) == null)) {
                        r6.f.u(h02, false, 1, (Object) null);
                    }
                }
                com.transsion.room.sub.adapter.likes.c cVar6 = ugcLikesFragment.f60571f;
                if (cVar6 == null || (data2 = cVar6.getData()) == null || !data2.isEmpty() || num == null || num.intValue() != 0) {
                    if (Intrinsics.c(ugcLikesFragment.f60576k, bool5)) {
                        if (ugcLikesFragment.f60574i > 0) {
                            str2 = String.valueOf(System.currentTimeMillis() - ugcLikesFragment.f60574i);
                        } else {
                            str2 = "0";
                        }
                        ugcLikesFragment.f60575j = str2;
                        ugcLikesFragment.f60576k = bool3;
                        hj.b logViewConfig = ugcLikesFragment.getLogViewConfig();
                        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                            String str3 = (String) g11.put("load_duration", ugcLikesFragment.f60575j);
                        }
                    }
                    List<UGCVideo> items2 = getUgcVideoLikesBean.getItems();
                    Intrinsics.e(items2);
                    ugcLikesFragment.B0(items2);
                    hj.b logViewConfig2 = ugcLikesFragment.getLogViewConfig();
                    if (logViewConfig2 != null) {
                        logViewConfig2.k(true);
                    }
                } else {
                    a.C0299a.f(aVar, "UgcLikesListFragment", "ugcVideoLikeBean: empty data", false, 4, (Object) null);
                    com.transsion.room.sub.adapter.likes.c cVar7 = ugcLikesFragment.f60571f;
                    if (cVar7 != null) {
                        cVar7.Y0(ugcLikesFragment.getEmptyView(false));
                    }
                }
            } else if (Intrinsics.c(bool, Boolean.TRUE) || !((cVar = ugcLikesFragment.f60571f) == null || (data = cVar.getData()) == null || !data.isEmpty())) {
                a.C0299a.f(aVar, "UgcLikesListFragment", "ugcVideoLikeBean: empty data", false, 4, (Object) null);
                com.transsion.room.sub.adapter.likes.c cVar8 = ugcLikesFragment.f60571f;
                if (cVar8 != null) {
                    cVar8.Y0(ugcLikesFragment.getEmptyView(false));
                }
                com.transsion.room.sub.adapter.likes.c cVar9 = ugcLikesFragment.f60571f;
                if (cVar9 != null) {
                    cVar9.n1((Collection<Object>) null);
                }
            }
            l lVar = (l) ugcLikesFragment.getMViewBinding();
            if (!(lVar == null || (swipeRefreshLayout = lVar.f50526b) == null)) {
                swipeRefreshLayout.setRefreshing(false);
            }
            return Unit.f74408a;
        }
        a.C0299a.f(aVar, "UgcLikesListFragment", "ugcVideoLikeBean is null,has no more data ", false, 4, (Object) null);
        com.transsion.room.sub.adapter.likes.c cVar10 = ugcLikesFragment.f60571f;
        if (!(cVar10 == null || (h05 = cVar10.h0()) == null)) {
            r6.f.u(h05, false, 1, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void z0() {
        ConstraintLayout b11;
        a.C0299a.f(lg.a.f27369a, "UgcLikesListFragment", "Likes loadLikesFeedsData", false, 4, (Object) null);
        if (!this.f60572g) {
            this.f60572g = true;
            UgcLikesViewModel ugcLikesViewModel = this.f60566a;
            if (ugcLikesViewModel != null) {
                ugcLikesViewModel.g("1", String.valueOf(this.f60568c));
            }
            l lVar = (l) getMViewBinding();
            if (lVar != null && (b11 = lVar.getRoot()) != null) {
                b11.postDelayed(new hq.a(this), 2000);
            }
        }
    }

    public void a(UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        a.C0299a.f(lg.a.f27369a, "UgcLikesListFragment", " Likes lazyLoadData", false, 4, (Object) null);
        pv.b.b(uGCVideo, (Function1) null, 1, (Object) null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        HashMap g11;
        w0();
        if (this.f60577l.length() == 0) {
            this.f60577l = i.f61672a.i();
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.put(WebConstants.PAGE_FROM, this.f60577l);
        }
    }

    public void initViewModel() {
        b0 f11;
        UgcLikesViewModel ugcLikesViewModel = this.f60566a;
        if (ugcLikesViewModel != null && (f11 = ugcLikesViewModel.f()) != null) {
            f11.j(this, new c(new hq.c(this)));
        }
    }

    public void loadDefaultData() {
        this.f60576k = Boolean.TRUE;
        this.f60574i = System.currentTimeMillis();
        z0();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/ugc/likes", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: q0 */
    public l getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        a.C0299a.f(lg.a.f27369a, "UgcLikesListFragment", "Likes getViewBinding", false, 4, (Object) null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f60566a = (UgcLikesViewModel) new v0((y0) activity).a(UgcLikesViewModel.class);
        }
        l c11 = l.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void retryLoadData() {
        z0();
    }

    public void initListener() {
    }
}
