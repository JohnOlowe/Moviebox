package com.transsion.postdetail.ui.fragment.favorite;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.postdetail.bean.favorite.FeedFavorData;
import com.transsion.postdetail.bean.favorite.Pager;
import com.transsion.postdetail.viewmodel.ugcfavorite.UgcFavoriteViewModel;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import cp.d;
import cp.e;
import cp.g;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import r6.f;
import so.k;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010)R\u0018\u0010B\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u00102R\u0016\u0010D\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010=R\u0014\u0010F\u001a\u00020\u00168\u0002XD¢\u0006\u0006\n\u0004\bE\u0010)R\u0016\u0010H\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010)¨\u0006J"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/favorite/UgcFavoriteFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lso/k;", "Lcom/transsion/postdetail/ui/adapter/favorite/a;", "<init>", "()V", "", "t0", "Lcom/transsion/postdetail/ui/adapter/favorite/b;", "w0", "()Lcom/transsion/postdetail/ui/adapter/favorite/b;", "C0", "u0", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "feedItems", "E0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "s0", "(Landroid/view/LayoutInflater;)Lso/k;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "loadDefaultData", "item", "a", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/postdetail/viewmodel/ugcfavorite/UgcFavoriteViewModel;", "Lcom/transsion/postdetail/viewmodel/ugcfavorite/UgcFavoriteViewModel;", "viewModel", "b", "Ljava/lang/String;", "pageNext", "c", "userId", "", "d", "Z", "isLoadingFavoriteFeed", "e", "Ljava/lang/Boolean;", "hasMoreFeedFavorite", "f", "Lcom/transsion/postdetail/ui/adapter/favorite/b;", "sFeedAdapter", "Lsj/b;", "g", "Lsj/b;", "mExposureHelper", "", "h", "J", "firstLoadStartTimeMillis", "i", "durationLoad", "j", "isFirstFeedDataRequest", "k", "loadStartTime", "l", "PAGE_NAME", "m", "pageFrom", "n", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UgcFavoriteFragment extends PageStatusFragment<k> implements com.transsion.postdetail.ui.adapter.favorite.a {

    /* renamed from: n  reason: collision with root package name */
    public static final a f58583n = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private UgcFavoriteViewModel f58584a;

    /* renamed from: b  reason: collision with root package name */
    private String f58585b = "1";

    /* renamed from: c  reason: collision with root package name */
    private String f58586c = "";

    /* renamed from: d  reason: collision with root package name */
    private boolean f58587d;

    /* renamed from: e  reason: collision with root package name */
    private Boolean f58588e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public com.transsion.postdetail.ui.adapter.favorite.b f58589f;

    /* renamed from: g  reason: collision with root package name */
    private sj.b f58590g;

    /* renamed from: h  reason: collision with root package name */
    private long f58591h;

    /* renamed from: i  reason: collision with root package name */
    private String f58592i;

    /* renamed from: j  reason: collision with root package name */
    private Boolean f58593j;

    /* renamed from: k  reason: collision with root package name */
    private long f58594k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final String f58595l;

    /* renamed from: m  reason: collision with root package name */
    private String f58596m;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UgcFavoriteFragment a() {
            Bundle bundle = new Bundle();
            a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "favorite newInstance", false, 4, (Object) null);
            UgcFavoriteFragment ugcFavoriteFragment = new UgcFavoriteFragment();
            ugcFavoriteFragment.setArguments(bundle);
            return ugcFavoriteFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UgcFavoriteFragment f58597a;

        b(UgcFavoriteFragment ugcFavoriteFragment) {
            this.f58597a = ugcFavoriteFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            UGCVideo uGCVideo;
            String str;
            com.transsion.postdetail.ui.adapter.favorite.b r02 = this.f58597a.f58589f;
            if (r02 != null && (data = r02.getData()) != null) {
                int size = data.size();
                UgcFavoriteFragment ugcFavoriteFragment = this.f58597a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("曝光的位置position: ");
                sb2.append(i11);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("曝光的位置duration: ");
                sb3.append(j11);
                if (i11 < size) {
                    com.transsion.postdetail.ui.adapter.favorite.b r03 = ugcFavoriteFragment.f58589f;
                    String str2 = null;
                    if (r03 != null) {
                        uGCVideo = (UGCVideo) r03.getItem(i11);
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
                    com.transsion.baselib.helper.a.f52514a.e(ugcFavoriteFragment.f58595l, hashMap);
                }
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58598a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58598a = function1;
        }

        public final Function a() {
            return this.f58598a;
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
            this.f58598a.invoke(obj);
        }
    }

    public UgcFavoriteFragment() {
        Boolean bool = Boolean.FALSE;
        this.f58588e = bool;
        this.f58592i = "0";
        this.f58593j = bool;
        this.f58594k = -1;
        this.f58595l = "/ugc/favorite";
        this.f58596m = "";
    }

    /* access modifiers changed from: private */
    public static final void A0(UgcFavoriteFragment ugcFavoriteFragment, View view) {
        FragmentActivity activity = ugcFavoriteFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit B0(UgcFavoriteFragment ugcFavoriteFragment, FeedFavorData feedFavorData) {
        Boolean bool;
        String str;
        List<UGCVideo> list;
        Integer num;
        String str2;
        HashMap g11;
        com.transsion.postdetail.ui.adapter.favorite.b bVar;
        List<Object> data;
        f h02;
        f h03;
        f h04;
        f h05;
        com.transsion.postdetail.ui.adapter.favorite.b bVar2;
        f h06;
        Pager pager;
        Pager pager2;
        List<Object> data2;
        f h07;
        com.transsion.postdetail.ui.adapter.favorite.b bVar3 = ugcFavoriteFragment.f58589f;
        Boolean bool2 = null;
        if (bVar3 == null || (data2 = bVar3.getData()) == null || data2.isEmpty() || feedFavorData != null) {
            if (feedFavorData == null || (pager2 = feedFavorData.getPager()) == null) {
                bool = null;
            } else {
                bool = Boolean.valueOf(pager2.getHasMore());
            }
            ugcFavoriteFragment.f58588e = bool;
            if (feedFavorData == null || (pager = feedFavorData.getPager()) == null) {
                str = null;
            } else {
                str = pager.getNextPage();
            }
            ugcFavoriteFragment.f58585b = str;
            com.transsion.postdetail.ui.adapter.favorite.b bVar4 = ugcFavoriteFragment.f58589f;
            if (!(bVar4 == null || (h05 = bVar4.h0()) == null || !h05.r() || (bVar2 = ugcFavoriteFragment.f58589f) == null || (h06 = bVar2.h0()) == null)) {
                h06.s();
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "UgcFavoriteListFragment", "favorite hasMore:" + ugcFavoriteFragment.f58588e, false, 4, (Object) null);
            a.C0299a.f(aVar, "UgcFavoriteListFragment", "favorite pageNext:" + ugcFavoriteFragment.f58585b, false, 4, (Object) null);
            if (feedFavorData != null) {
                list = feedFavorData.getItems();
            } else {
                list = null;
            }
            if (list != null) {
                List<UGCVideo> items = feedFavorData.getItems();
                if (items != null) {
                    num = Integer.valueOf(items.size());
                } else {
                    num = null;
                }
                a.C0299a.f(aVar, "UgcFavoriteListFragment", "ugcFavoriteBean: received " + num + " items, currentListSize=" + ugcFavoriteFragment.f58589f + "?.data?.size}, hasMore=" + feedFavorData.getPager().getHasMore(), false, 4, (Object) null);
                Boolean bool3 = ugcFavoriteFragment.f58588e;
                Boolean bool4 = Boolean.TRUE;
                if (!Intrinsics.c(bool3, bool4) || ugcFavoriteFragment.f58588e == null) {
                    a.C0299a.f(aVar, "UgcFavoriteListFragment", "ugcVideoFavoriteBean: no more data, load more end", false, 4, (Object) null);
                    com.transsion.postdetail.ui.adapter.favorite.b bVar5 = ugcFavoriteFragment.f58589f;
                    if (!(bVar5 == null || (h04 = bVar5.h0()) == null)) {
                        f.u(h04, false, 1, (Object) null);
                    }
                    com.transsion.postdetail.ui.adapter.favorite.b bVar6 = ugcFavoriteFragment.f58589f;
                    if (!(bVar6 == null || (h03 = bVar6.h0()) == null)) {
                        h03.z(false);
                    }
                    com.transsion.postdetail.ui.adapter.favorite.b bVar7 = ugcFavoriteFragment.f58589f;
                    if (!(bVar7 == null || (h02 = bVar7.h0()) == null)) {
                        h02.y(false);
                    }
                }
                com.transsion.postdetail.ui.adapter.favorite.b bVar8 = ugcFavoriteFragment.f58589f;
                if (bVar8 == null || (data = bVar8.getData()) == null || !data.isEmpty() || num == null || num.intValue() != 0) {
                    UgcFavoriteViewModel ugcFavoriteViewModel = ugcFavoriteFragment.f58584a;
                    if (ugcFavoriteViewModel != null) {
                        bool2 = Boolean.valueOf(ugcFavoriteViewModel.g());
                    }
                    if (num != null && num.intValue() == 0 && Intrinsics.c(bool2, bool4) && (bVar = ugcFavoriteFragment.f58589f) != null) {
                        bVar.Y0(ugcFavoriteFragment.getEmptyView(false));
                    }
                    if (Intrinsics.c(ugcFavoriteFragment.f58593j, bool4)) {
                        if (ugcFavoriteFragment.f58594k > 0) {
                            str2 = String.valueOf(System.currentTimeMillis() - ugcFavoriteFragment.f58594k);
                        } else {
                            str2 = "0";
                        }
                        ugcFavoriteFragment.f58592i = str2;
                        ugcFavoriteFragment.f58593j = Boolean.FALSE;
                        hj.b logViewConfig = ugcFavoriteFragment.getLogViewConfig();
                        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                            String str3 = (String) g11.put("load_duration", ugcFavoriteFragment.f58592i);
                        }
                    }
                    List<UGCVideo> items2 = feedFavorData.getItems();
                    Intrinsics.e(items2);
                    ugcFavoriteFragment.E0(items2);
                    hj.b logViewConfig2 = ugcFavoriteFragment.getLogViewConfig();
                    if (logViewConfig2 != null) {
                        logViewConfig2.k(true);
                    }
                } else {
                    a.C0299a.f(aVar, "UgcFavoriteListFragment", "ugcFavoriteLikeBean: empty data", false, 4, (Object) null);
                    com.transsion.postdetail.ui.adapter.favorite.b bVar9 = ugcFavoriteFragment.f58589f;
                    if (bVar9 != null) {
                        bVar9.Y0(ugcFavoriteFragment.getEmptyView(false));
                    }
                }
            }
            return Unit.f74408a;
        }
        a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "feedFavoriteData is null,has no more data ", false, 4, (Object) null);
        com.transsion.postdetail.ui.adapter.favorite.b bVar10 = ugcFavoriteFragment.f58589f;
        if (!(bVar10 == null || (h07 = bVar10.h0()) == null)) {
            f.u(h07, false, 1, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void C0() {
        ConstraintLayout b11;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UgcFavoriteListFragment", "favorite loadFavoriteFeedsData", false, 4, (Object) null);
        if (!this.f58587d) {
            this.f58587d = true;
            a.C0299a.f(aVar, "UgcFavoriteListFragment", "favorite loadFavoriteFeedsData 11", false, 4, (Object) null);
            UgcFavoriteViewModel ugcFavoriteViewModel = this.f58584a;
            if (ugcFavoriteViewModel != null) {
                ugcFavoriteViewModel.f(String.valueOf(this.f58585b), String.valueOf(this.f58586c));
            }
            k kVar = (k) getMViewBinding();
            if (kVar != null && (b11 = kVar.getRoot()) != null) {
                b11.postDelayed(new cp.c(this), 2000);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(UgcFavoriteFragment ugcFavoriteFragment) {
        SwipeRefreshLayout swipeRefreshLayout;
        k kVar = (k) ugcFavoriteFragment.getMViewBinding();
        if (kVar != null && (swipeRefreshLayout = kVar.f63406e) != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    private final void E0(List list) {
        int i11;
        Boolean bool;
        List<Object> data;
        List<Object> data2;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UgcFavoriteListFragment", "favorite updateData", false, 4, (Object) null);
        com.transsion.postdetail.ui.adapter.favorite.b bVar = this.f58589f;
        int i12 = 0;
        if (bVar == null || (data2 = bVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data2.size();
        }
        UgcFavoriteViewModel ugcFavoriteViewModel = this.f58584a;
        if (ugcFavoriteViewModel != null) {
            bool = Boolean.valueOf(ugcFavoriteViewModel.g());
        } else {
            bool = null;
        }
        Boolean bool2 = bool;
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.c(bool2, bool3) || i11 == 0) {
            com.transsion.postdetail.ui.adapter.favorite.b bVar2 = this.f58589f;
            if (bVar2 != null) {
                bVar2.n1(list);
            }
            a.C0299a.f(aVar, "UgcFavoriteListFragment", "updateData: refresh or first load, replace data. size: " + i11 + " -> " + list.size(), false, 4, (Object) null);
        } else {
            com.transsion.postdetail.ui.adapter.favorite.b bVar3 = this.f58589f;
            if (bVar3 != null) {
                bVar3.q(list);
            }
            com.transsion.postdetail.ui.adapter.favorite.b bVar4 = this.f58589f;
            if (!(bVar4 == null || (data = bVar4.getData()) == null)) {
                i12 = data.size();
            }
            a.C0299a.f(aVar, "UgcFavoriteListFragment", "updateData: load more, add " + list.size() + " items, list size: " + i11 + " -> " + i12, false, 4, (Object) null);
        }
        if ((Intrinsics.c(bool2, bool3) || i11 == 0) && !list.isEmpty()) {
            UGCVideo uGCVideo = (UGCVideo) CollectionsKt.k0(list);
        }
    }

    private final void t0() {
        RecyclerView recyclerView;
        if (this.f58590g == null) {
            sj.b bVar = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            k kVar = (k) getMViewBinding();
            if (!(kVar == null || (recyclerView = kVar.f63408g) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f58590g = bVar;
        }
    }

    private final void u0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        SwipeRefreshLayout swipeRefreshLayout;
        a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "favorite initFavoriteFeedRecyclerView", false, 4, (Object) null);
        k kVar = (k) getMViewBinding();
        if (!(kVar == null || (swipeRefreshLayout = kVar.f63406e) == null)) {
            swipeRefreshLayout.setEnabled(true);
            swipeRefreshLayout.setOnRefreshListener(new d(this));
        }
        t0();
        sj.b bVar = this.f58590g;
        if (bVar != null) {
            bVar.f();
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        k kVar2 = (k) getMViewBinding();
        if (!(kVar2 == null || (recyclerView2 = kVar2.f63408g) == null)) {
            recyclerView2.setLayoutManager(staggeredGridLayoutManager);
        }
        com.transsion.postdetail.ui.adapter.favorite.b w02 = w0();
        this.f58589f = w02;
        if (w02 != null) {
            w02.Q1(this);
        }
        k kVar3 = (k) getMViewBinding();
        if (kVar3 != null && (recyclerView = kVar3.f63408g) != null) {
            recyclerView.setAdapter(this.f58589f);
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(UgcFavoriteFragment ugcFavoriteFragment) {
        SwipeRefreshLayout swipeRefreshLayout;
        a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "initRecyclerView: user pull to refresh", false, 4, (Object) null);
        UgcFavoriteViewModel ugcFavoriteViewModel = ugcFavoriteFragment.f58584a;
        if (ugcFavoriteViewModel != null) {
            ugcFavoriteViewModel.i();
        }
        k kVar = (k) ugcFavoriteFragment.getMViewBinding();
        if (kVar != null && (swipeRefreshLayout = kVar.f63406e) != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    private final com.transsion.postdetail.ui.adapter.favorite.b w0() {
        a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "favorite initFeedAdapter", false, 4, (Object) null);
        com.transsion.postdetail.ui.adapter.favorite.b bVar = new com.transsion.postdetail.ui.adapter.favorite.b(new ArrayList(), this.f58590g, false);
        bVar.h0().z(true);
        bVar.h0().y(true);
        bVar.h0().E(1);
        bVar.h0().D(new e(this));
        bVar.w1(new cp.f());
        this.f58589f = bVar;
        Intrinsics.e(bVar);
        return bVar;
    }

    /* access modifiers changed from: private */
    public static final void x0(UgcFavoriteFragment ugcFavoriteFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "initUgcFavoriteListAdapter: trigger load more", false, 4, (Object) null);
            UgcFavoriteViewModel ugcFavoriteViewModel = ugcFavoriteFragment.f58584a;
            if (ugcFavoriteViewModel != null) {
                ugcFavoriteViewModel.h(ugcFavoriteFragment.f58585b);
                return;
            }
            return;
        }
        a.C0299a.z(lg.a.f27369a, "UgcFavoriteListFragment", "initUgcFavoriteListAdapter: no network, load more failed", false, 4, (Object) null);
        k kVar = (k) ugcFavoriteFragment.getMViewBinding();
        if (kVar != null && (recyclerView = kVar.f63408g) != null) {
            recyclerView.postDelayed(new g(ugcFavoriteFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(UgcFavoriteFragment ugcFavoriteFragment) {
        f h02;
        com.transsion.postdetail.ui.adapter.favorite.b bVar = ugcFavoriteFragment.f58589f;
        if (bVar != null && (h02 = bVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (baseQuickAdapter.getItem(i11) instanceof UGCVideo) {
            new HashMap();
        }
    }

    public void a(UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "favorite onClickVideoDetailItem", false, 4, (Object) null);
        pv.b.b(uGCVideo, (Function1) null, 1, (Object) null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        HashMap g11;
        ImageView imageView;
        this.f58591h = SystemClock.elapsedRealtime();
        u0();
        k kVar = (k) getMViewBinding();
        if (!(kVar == null || (imageView = kVar.f63404c) == null)) {
            imageView.setOnClickListener(new cp.b(this));
        }
        if (this.f58596m.length() == 0) {
            this.f58596m = i.f61672a.i();
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.put(WebConstants.PAGE_FROM, this.f58596m);
        }
    }

    public void initViewModel() {
        b0 e11;
        UgcFavoriteViewModel ugcFavoriteViewModel = this.f58584a;
        if (ugcFavoriteViewModel != null && (e11 = ugcFavoriteViewModel.e()) != null) {
            e11.j(this, new c(new cp.a(this)));
        }
    }

    public void loadDefaultData() {
        this.f58593j = Boolean.TRUE;
        this.f58594k = System.currentTimeMillis();
        C0();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(this.f58595l, false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void retryLoadData() {
        C0();
    }

    /* renamed from: s0 */
    public k getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f58584a = (UgcFavoriteViewModel) new v0((y0) activity).a(UgcFavoriteViewModel.class);
        }
        a.C0299a.f(lg.a.f27369a, "UgcFavoriteListFragment", "favorite getViewBinding", false, 4, (Object) null);
        k c11 = k.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }
}
