package com.transsion.usercenter.profile.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import fw.s0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010(R$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/transsion/usercenter/profile/fragment/UserProfileVideoFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lfw/s0;", "<init>", "()V", "", "u0", "r0", "n0", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "l0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "Landroid/view/View;", "j0", "()Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "k0", "(Landroid/view/LayoutInflater;)Lfw/s0;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "onPause", "Lcom/transsion/usercenter/profile/adapter/c;", "a", "Lcom/transsion/usercenter/profile/adapter/c;", "mAdapter", "Lcom/transsion/usercenter/profile/viewmodel/UserProfileVideoViewModel;", "b", "Lkotlin/Lazy;", "i0", "()Lcom/transsion/usercenter/profile/viewmodel/UserProfileVideoViewModel;", "mViewModel", "", "c", "Z", "isPendingRefresh", "", "d", "J", "firstLoadStartTimeMillis", "e", "hasRecordedFirstLoadDuration", "Lcom/transsion/usercenter/profile/fragment/UserProfileVideoFragment$b;", "f", "Lcom/transsion/usercenter/profile/fragment/UserProfileVideoFragment$b;", "getLoadDurationCallback", "()Lcom/transsion/usercenter/profile/fragment/UserProfileVideoFragment$b;", "m0", "(Lcom/transsion/usercenter/profile/fragment/UserProfileVideoFragment$b;)V", "loadDurationCallback", "Lsj/b;", "g", "Lsj/b;", "exposureHelper", "", "h", "Ljava/lang/String;", "targetUserId", "i", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserProfileVideoFragment extends BaseFragment<s0> {

    /* renamed from: i  reason: collision with root package name */
    public static final a f69286i = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public com.transsion.usercenter.profile.adapter.c f69287a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69288b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f69289c;

    /* renamed from: d  reason: collision with root package name */
    private long f69290d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f69291e;

    /* renamed from: f  reason: collision with root package name */
    private b f69292f;

    /* renamed from: g  reason: collision with root package name */
    private sj.b f69293g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public String f69294h = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserProfileVideoFragment a(String str) {
            UserProfileVideoFragment userProfileVideoFragment = new UserProfileVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("userId", str);
            userProfileVideoFragment.setArguments(bundle);
            return userProfileVideoFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void a(Long l11, String str, UGCVideo uGCVideo);
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69295a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69295a = function1;
        }

        public final Function a() {
            return this.f69295a;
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
            this.f69295a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class d implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UserProfileVideoFragment f69296a;

        d(UserProfileVideoFragment userProfileVideoFragment) {
            this.f69296a = userProfileVideoFragment;
        }

        public void a(int i11, long j11, View view) {
            UGCVideo uGCVideo;
            String str;
            String str2;
            String str3;
            UserInfo i12;
            com.transsion.usercenter.profile.adapter.c g02 = this.f69296a.f69287a;
            if (g02 != null && (uGCVideo = (UGCVideo) CollectionsKt.l0(g02.getData(), i11)) != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("browse_duration", String.valueOf(j11));
                hashMap.put("module_name", WebConstants.FIELD_ITEM);
                hashMap.put("page_tab_name", this.f69296a.getString(R$string.profile_video));
                UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
                String str4 = "";
                if (belongToCollection == null || (str = belongToCollection.getCollectionId()) == null) {
                    str = str4;
                }
                hashMap.put("belong_to_collection_id", str);
                String ugcVideoId = uGCVideo.getUgcVideoId();
                if (ugcVideoId == null) {
                    ugcVideoId = str4;
                }
                hashMap.put("content_id", ugcVideoId);
                String subjectId = uGCVideo.getSubjectId();
                if (subjectId == null) {
                    subjectId = str4;
                }
                hashMap.put("refer_subject_id", subjectId);
                hashMap.put("content_type", "ugc_video");
                String ops = uGCVideo.getOps();
                if (ops != null) {
                    str4 = ops;
                }
                hashMap.put("ops", str4);
                String h02 = this.f69296a.f69294h;
                ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
                if (iLoginApi == null || (i12 = iLoginApi.i()) == null) {
                    str2 = null;
                } else {
                    str2 = i12.getUserId();
                }
                if (Intrinsics.c(h02, str2)) {
                    str3 = "me";
                } else {
                    str3 = "others";
                }
                hashMap.put("uploader_type", str3);
                com.transsion.baselib.helper.a.f52514a.e("Userpage", hashMap);
            }
        }
    }

    public UserProfileVideoFragment() {
        UserProfileVideoFragment$special$$inlined$viewModels$default$1 userProfileVideoFragment$special$$inlined$viewModels$default$1 = new UserProfileVideoFragment$special$$inlined$viewModels$default$1(this);
        this.f69288b = FragmentViewModelLazyKt.a(this, Reflection.b(UserProfileVideoViewModel.class), new UserProfileVideoFragment$special$$inlined$viewModels$default$2(userProfileVideoFragment$special$$inlined$viewModels$default$1), new UserProfileVideoFragment$special$$inlined$viewModels$default$3(userProfileVideoFragment$special$$inlined$viewModels$default$1, this));
    }

    private final UserProfileVideoViewModel i0() {
        return (UserProfileVideoViewModel) this.f69288b.getValue();
    }

    private final View j0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.showData(2, 1, false, "", "");
        return stateView;
    }

    private final void l0(UGCVideo uGCVideo) {
        a.C0299a aVar = lg.a.f27369a;
        String ugcVideoId = uGCVideo.getUgcVideoId();
        aVar.c("Userpage", "click item id=" + ugcVideoId, false);
        ov.c.i(uGCVideo, (Integer) null, (String) null, 3, (Object) null);
    }

    private final void n0() {
        i0().q().j(this, new c(new z(this)));
        i0().s().j(this, new c(new a0(this)));
        i0().p().j(this, new c(new b0(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit o0(UserProfileVideoFragment userProfileVideoFragment, Boolean bool) {
        SwipeRefreshLayout swipeRefreshLayout;
        s0 s0Var = (s0) userProfileVideoFragment.getMViewBinding();
        if (!(s0Var == null || (swipeRefreshLayout = s0Var.f73520c) == null)) {
            swipeRefreshLayout.setRefreshing(Intrinsics.c(bool, Boolean.TRUE));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p0(UserProfileVideoFragment userProfileVideoFragment, String str) {
        com.transsion.usercenter.profile.adapter.c cVar;
        f h02;
        if (!(str == null || (cVar = userProfileVideoFragment.f69287a) == null || (h02 = cVar.h0()) == null)) {
            h02.v();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q0(UserProfileVideoFragment userProfileVideoFragment, UGCVideoList uGCVideoList) {
        List<UGCVideo> list;
        boolean z10;
        String str;
        UGCVideo uGCVideo;
        List<UGCVideo> items;
        List<UGCVideo> items2;
        UGCVideo uGCVideo2;
        Pager pager;
        com.transsion.usercenter.profile.adapter.c cVar = userProfileVideoFragment.f69287a;
        if (cVar == null) {
            return Unit.f74408a;
        }
        if (uGCVideoList == null || (list = uGCVideoList.getItems()) == null) {
            list = CollectionsKt.l();
        }
        if (uGCVideoList == null || (pager = uGCVideoList.getPager()) == null) {
            z10 = false;
        } else {
            z10 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
        }
        boolean isEmpty = cVar.getData().isEmpty();
        if (userProfileVideoFragment.f69289c && isEmpty && !userProfileVideoFragment.f69291e && userProfileVideoFragment.f69290d > 0) {
            Long valueOf = Long.valueOf(System.currentTimeMillis() - userProfileVideoFragment.f69290d);
            userProfileVideoFragment.f69291e = true;
            userProfileVideoFragment.f69290d = 0;
            if (uGCVideoList == null || (items2 = uGCVideoList.getItems()) == null || (uGCVideo2 = (UGCVideo) CollectionsKt.k0(items2)) == null || (str = uGCVideo2.getOps()) == null) {
                str = "";
            }
            b bVar = userProfileVideoFragment.f69292f;
            if (bVar != null) {
                if (uGCVideoList == null || (items = uGCVideoList.getItems()) == null) {
                    uGCVideo = null;
                } else {
                    uGCVideo = (UGCVideo) CollectionsKt.k0(items);
                }
                bVar.a(valueOf, str, uGCVideo);
            }
        }
        if (userProfileVideoFragment.f69289c) {
            if (!list.isEmpty()) {
                cVar.n1(list);
            } else if (cVar.getData().isEmpty()) {
                cVar.n1((Collection<Object>) null);
                cVar.Y0(userProfileVideoFragment.j0());
            }
            userProfileVideoFragment.f69289c = false;
        } else {
            Collection collection = list;
            if (!collection.isEmpty()) {
                cVar.q(collection);
            }
        }
        if (z10) {
            cVar.h0().s();
        } else {
            f.u(cVar.h0(), false, 1, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void r0() {
        RecyclerView recyclerView;
        s0 s0Var = (s0) getMViewBinding();
        if (s0Var != null && (recyclerView = s0Var.f73519b) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 1, false));
            sj.b bVar = new sj.b(0.6f, new d(this), false, 4, (DefaultConstructorMarker) null);
            bVar.n(2);
            this.f69293g = bVar;
            com.transsion.usercenter.profile.adapter.c cVar = new com.transsion.usercenter.profile.adapter.c(new ArrayList(), this.f69293g);
            cVar.w1(new w(cVar, this));
            cVar.h0().y(true);
            cVar.h0().E(2);
            cVar.h0().D(new x(this));
            this.f69287a = cVar;
            recyclerView.setAdapter(cVar);
            sj.b bVar2 = this.f69293g;
            if (bVar2 != null) {
                recyclerView.addOnScrollListener(bVar2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(com.transsion.usercenter.profile.adapter.c cVar, UserProfileVideoFragment userProfileVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        String str2;
        String str3;
        UserInfo i12;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        UGCVideo uGCVideo = (UGCVideo) CollectionsKt.l0(cVar.getData(), i11);
        if (uGCVideo != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", WebConstants.FIELD_ITEM);
            hashMap.put("page_tab_name", userProfileVideoFragment.getString(R$string.profile_video));
            UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
            String str4 = "";
            if (belongToCollection == null || (str = belongToCollection.getCollectionId()) == null) {
                str = str4;
            }
            hashMap.put("belong_to_collection_id", str);
            String ugcVideoId = uGCVideo.getUgcVideoId();
            if (ugcVideoId == null) {
                ugcVideoId = str4;
            }
            hashMap.put("content_id", ugcVideoId);
            String subjectId = uGCVideo.getSubjectId();
            if (subjectId == null) {
                subjectId = str4;
            }
            hashMap.put("refer_subject_id", subjectId);
            hashMap.put("content_type", "ugc_video");
            String ops = uGCVideo.getOps();
            if (ops != null) {
                str4 = ops;
            }
            hashMap.put("ops", str4);
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            String str5 = userProfileVideoFragment.f69294h;
            ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
            if (iLoginApi == null || (i12 = iLoginApi.i()) == null) {
                str2 = null;
            } else {
                str2 = i12.getUserId();
            }
            if (Intrinsics.c(str5, str2)) {
                str3 = "me";
            } else {
                str3 = "others";
            }
            hashMap.put("uploader_type", str3);
            com.transsion.baselib.helper.a.f52514a.f("Userpage", hashMap);
            userProfileVideoFragment.l0(uGCVideo);
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(UserProfileVideoFragment userProfileVideoFragment) {
        lg.a.f27369a.c("Userpage", "onLoadMore", false);
        userProfileVideoFragment.f69289c = false;
        userProfileVideoFragment.i0().u();
    }

    private final void u0() {
        SwipeRefreshLayout swipeRefreshLayout;
        s0 s0Var = (s0) getMViewBinding();
        if (s0Var != null && (swipeRefreshLayout = s0Var.f73520c) != null) {
            Context context = swipeRefreshLayout.getContext();
            if (context != null) {
                swipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.b.getColor(context, R$color.bg_01));
                swipeRefreshLayout.setColorSchemeColors(androidx.core.content.b.getColor(context, R$color.main_gradient_center), androidx.core.content.b.getColor(context, R$color.main_gradient_start));
            }
            swipeRefreshLayout.setOnRefreshListener(new y(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(UserProfileVideoFragment userProfileVideoFragment) {
        lg.a.f27369a.c("Userpage", "onRefresh", false);
        if (!userProfileVideoFragment.f69291e && userProfileVideoFragment.f69290d == 0) {
            userProfileVideoFragment.f69290d = System.currentTimeMillis();
        }
        sj.b bVar = userProfileVideoFragment.f69293g;
        if (bVar != null) {
            bVar.f();
        }
        userProfileVideoFragment.f69289c = true;
        userProfileVideoFragment.i0().w();
    }

    public void initData(View view, Bundle bundle) {
        String str;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("userId")) == null) {
            str = "";
        }
        this.f69294h = str;
        i0().t(this.f69294h);
        n0();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        u0();
        r0();
    }

    /* renamed from: k0 */
    public s0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        s0 c11 = s0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
        lg.a.f27369a.c("Userpage", "lazyLoadData -> refresh", false);
        if (!this.f69291e && this.f69290d == 0) {
            this.f69290d = System.currentTimeMillis();
        }
        sj.b bVar = this.f69293g;
        if (bVar != null) {
            bVar.f();
        }
        this.f69289c = true;
        i0().w();
    }

    public final void m0(b bVar) {
        this.f69292f = bVar;
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f69293g;
        if (bVar != null) {
            bVar.f();
        }
    }
}
