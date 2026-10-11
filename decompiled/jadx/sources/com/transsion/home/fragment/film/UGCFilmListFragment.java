package com.transsion.home.fragment.film;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.gslb.Utils;
import com.transsion.home.adapter.e;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.home.bean.UgcGenreTopRespGenreItem;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.viewmodel.UGCFilmListViewModel;
import com.transsion.home.viewmodel.UGCRankingViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.web.api.WebConstants;
import ej.f;
import gl.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kl.g;
import kl.h;
import kl.i;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import nh.m;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u001d\u0010\u0012\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0004J\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010\u0004J\u001f\u00101\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00100\u001a\u00020\u0018¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0018¢\u0006\u0004\b7\u0010\u001aR\u0018\u00104\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010A\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010<R\u0016\u0010C\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010<R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010<R\u0016\u0010O\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010<R\u0016\u0010S\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010<R\u0018\u0010V\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010N¨\u0006b"}, d2 = {"Lcom/transsion/home/fragment/film/UGCFilmListFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lgl/n;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Cover;", "cover", "", "G0", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "B0", "Lcom/transsion/home/adapter/e;", "x0", "()Lcom/transsion/home/adapter/e;", "reload", "", "Lcom/transsion/home/bean/UgcGenreTopRespGenreItem;", "filmList", "K0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "w0", "(Landroid/view/LayoutInflater;)Lgl/n;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "receiveArguments", "initViewData", "hideLoading", "startLoading", "initViewModel", "initListener", "", "isMonitorNetworkState", "()Z", "hidden", "onHiddenChanged", "(Z)V", "onPause", "retryLoadData", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroy", "Lcom/transsion/home/bean/UGCRankAllData;", "data", "rankCategory", "L0", "(Lcom/transsion/home/bean/UGCRankAllData;Ljava/lang/String;)V", "Lcom/transsion/home/viewmodel/UGCRankingViewModel;", "viewModel", "H0", "(Lcom/transsion/home/viewmodel/UGCRankingViewModel;)V", "getPageName", "Lcom/transsion/home/viewmodel/UGCFilmListViewModel;", "a", "Lcom/transsion/home/viewmodel/UGCFilmListViewModel;", "b", "Ljava/lang/String;", "tabId", "c", "fromOptId", "d", "filmType", "e", "mFilmListTitle", "Lhl/b;", "f", "Lhl/b;", "mExposureHelper", "g", "Lcom/transsion/home/adapter/e;", "mFilmListAdapter", "h", "mFilmListCover", "i", "Z", "isRankingMode", "j", "rankingCategory", "k", "videoType", "l", "Lcom/transsion/home/viewmodel/UGCRankingViewModel;", "rankingViewModel", "Lnl/a;", "m", "Lnl/a;", "headerMaskManager", "", "n", "J", "firstLoadStartTimeMillis", "o", "hasRecordedFirstLoadDuration", "p", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCFilmListFragment extends PageStatusFragment<n> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f54064p = new a((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    public static final int f54065q = 8;

    /* renamed from: a  reason: collision with root package name */
    private UGCFilmListViewModel f54066a;

    /* renamed from: b  reason: collision with root package name */
    private String f54067b = "0";

    /* renamed from: c  reason: collision with root package name */
    private String f54068c = "";

    /* renamed from: d  reason: collision with root package name */
    private String f54069d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f54070e = "";

    /* renamed from: f  reason: collision with root package name */
    private hl.b f54071f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public e f54072g;

    /* renamed from: h  reason: collision with root package name */
    private String f54073h = "";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f54074i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f54075j = "";

    /* renamed from: k  reason: collision with root package name */
    private String f54076k = "";

    /* renamed from: l  reason: collision with root package name */
    private UGCRankingViewModel f54077l;

    /* renamed from: m  reason: collision with root package name */
    private nl.a f54078m;

    /* renamed from: n  reason: collision with root package name */
    private long f54079n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f54080o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ UGCFilmListFragment b(a aVar, String str, String str2, String str3, boolean z10, String str4, String str5, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                z10 = false;
            }
            return aVar.a(str, str2, str3, z10, str4, str5);
        }

        public final UGCFilmListFragment a(String str, String str2, String str3, boolean z10, String str4, String str5) {
            Intrinsics.h(str, "tabId");
            Intrinsics.h(str2, "filmType");
            Intrinsics.h(str3, "mFilmListTitle");
            Intrinsics.h(str4, "videoType");
            Intrinsics.h(str5, "fromOptId");
            UGCFilmListFragment uGCFilmListFragment = new UGCFilmListFragment();
            uGCFilmListFragment.setArguments(d.b(TuplesKt.a("tabId", str), TuplesKt.a("filmType", str2), TuplesKt.a("filmListTitle", str3), TuplesKt.a("onlyShowList", Boolean.valueOf(z10)), TuplesKt.a("videoType", str4), TuplesKt.a("fromOptId", str5)));
            return uGCFilmListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCFilmListFragment f54081a;

        b(UGCFilmListFragment uGCFilmListFragment) {
            this.f54081a = uGCFilmListFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            UGCContent uGCContent;
            String str;
            String str2;
            String str3;
            String str4;
            UGCVideo video;
            String ops;
            UGCVideo video2;
            UGCVideo video3;
            UGCVideo video4;
            UGCVideoBelongToCollection belongToCollection;
            List<Object> data;
            e s02 = this.f54081a.f54072g;
            if (s02 == null || (data = s02.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i11 < i12) {
                e s03 = this.f54081a.f54072g;
                if (s03 != null) {
                    uGCContent = (UGCContent) s03.getItem(i11);
                } else {
                    uGCContent = null;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("browse_duration", String.valueOf(j11));
                hashMap.put("module_name", WebConstants.FIELD_ITEM);
                if (this.f54081a.f54074i) {
                    hashMap.put("rank_category", this.f54081a.f54075j);
                }
                String str5 = "";
                if (uGCContent == null || (video4 = uGCContent.getVideo()) == null || (belongToCollection = video4.getBelongToCollection()) == null || (str = belongToCollection.getCollectionId()) == null) {
                    str = str5;
                }
                hashMap.put("belong_to_collection_id", str);
                if (uGCContent == null || (video3 = uGCContent.getVideo()) == null || (str2 = video3.getUgcVideoId()) == null) {
                    str2 = str5;
                }
                hashMap.put("content_id", str2);
                if (uGCContent == null || (video2 = uGCContent.getVideo()) == null || (str3 = video2.getSubjectId()) == null) {
                    str3 = str5;
                }
                hashMap.put("refer_subject_id", str3);
                hashMap.put("content_type", "ugc_video");
                if (!(uGCContent == null || (video = uGCContent.getVideo()) == null || (ops = video.getOps()) == null)) {
                    str5 = ops;
                }
                hashMap.put("ops", str5);
                if (this.f54081a.f54074i) {
                    str4 = this.f54081a.f54075j;
                } else {
                    str4 = this.f54081a.f54070e;
                }
                hashMap.put(CampaignEx.JSON_KEY_TITLE, str4);
                com.transsion.baselib.helper.a.f52514a.e(this.f54081a.getPageName(), hashMap);
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54082a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54082a = function1;
        }

        public final Function a() {
            return this.f54082a;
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
            this.f54082a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(UGCFilmListFragment uGCFilmListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        String str2;
        String ops;
        UGCVideoBelongToCollection belongToCollection;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof UGCContent) {
            UGCContent uGCContent = (UGCContent) item;
            String str3 = null;
            ov.c.f(uGCContent, (Integer) null, (String) null, 3, (Object) null);
            UGCVideo video = uGCContent.getVideo();
            if (video != null) {
                str = video.getUgcVideoId();
            } else {
                str = null;
            }
            UGCVideo video2 = uGCContent.getVideo();
            if (!(video2 == null || (belongToCollection = video2.getBelongToCollection()) == null)) {
                str3 = belongToCollection.getCollectionId();
            }
            a.C0299a.f(lg.a.f27369a, "FilmListFragment", "initFilmListAdapter: item clicked, position=" + i11 + ", topicType=" + uGCContent.getTopicType() + ", videoId=" + str + ", collectionId=" + str3, false, 4, (Object) null);
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", WebConstants.FIELD_ITEM);
            if (uGCFilmListFragment.f54074i) {
                hashMap.put("rank_category", uGCFilmListFragment.f54075j);
            }
            String str4 = "";
            if (str3 == null) {
                str3 = str4;
            }
            hashMap.put("belong_to_collection_id", str3);
            if (str == null) {
                str = str4;
            }
            hashMap.put("content_id", str);
            UGCVideo video3 = uGCContent.getVideo();
            if (video3 == null || (str2 = video3.getSubjectId()) == null) {
                str2 = str4;
            }
            hashMap.put("refer_subject_id", str2);
            hashMap.put("content_type", "ugc_video");
            UGCVideo video4 = uGCContent.getVideo();
            if (!(video4 == null || (ops = video4.getOps()) == null)) {
                str4 = ops;
            }
            hashMap.put("ops", str4);
            com.transsion.baselib.helper.a.f52514a.f(uGCFilmListFragment.getPageName(), hashMap);
        }
    }

    private final void B0() {
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (swipeRefreshLayout = nVar.f61490f) == null)) {
            swipeRefreshLayout.setEnabled(true);
            swipeRefreshLayout.setOnRefreshListener(new kl.e(this));
        }
        n nVar2 = (n) getMViewBinding();
        if (nVar2 != null && (recyclerView = nVar2.f61489e) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setItemAnimator((RecyclerView.j) null);
            hl.b bVar = new hl.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            bVar.l(2);
            recyclerView.addOnScrollListener(bVar);
            this.f54071f = bVar;
            recyclerView.setAdapter(x0());
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(UGCFilmListFragment uGCFilmListFragment) {
        a.C0299a.f(lg.a.f27369a, "FilmListFragment", "initRecyclerView: user pull to refresh", false, 4, (Object) null);
        hl.b bVar = uGCFilmListFragment.f54071f;
        if (bVar != null) {
            bVar.e();
        }
        if (uGCFilmListFragment.f54074i) {
            UGCRankingViewModel uGCRankingViewModel = uGCFilmListFragment.f54077l;
            if (uGCRankingViewModel != null) {
                uGCRankingViewModel.n();
                return;
            }
            return;
        }
        UGCFilmListViewModel uGCFilmListViewModel = uGCFilmListFragment.f54066a;
        if (uGCFilmListViewModel != null) {
            uGCFilmListViewModel.p();
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(UGCFilmListFragment uGCFilmListFragment, View view) {
        FragmentActivity activity = uGCFilmListFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit E0(UGCFilmListFragment uGCFilmListFragment, String str) {
        String str2;
        TitleLayout titleLayout;
        TitleLayout titleLayout2;
        TnTextView titleView;
        CharSequence text;
        if (!uGCFilmListFragment.f54074i) {
            n nVar = (n) uGCFilmListFragment.getMViewBinding();
            if (nVar == null || (titleLayout2 = nVar.f61491g) == null || (titleView = titleLayout2.getTitleView()) == null || (text = titleView.getText()) == null) {
                str2 = null;
            } else {
                str2 = text.toString();
            }
            if ((str2 == null || str2.length() == 0) && str != null && str.length() > 0) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "FilmListFragment", "filmListDescLiveData: set title from desc='" + str + "'", false, 4, (Object) null);
                uGCFilmListFragment.f54070e = str;
                n nVar2 = (n) uGCFilmListFragment.getMViewBinding();
                if (!(nVar2 == null || (titleLayout = nVar2.f61491g) == null)) {
                    titleLayout.setTitleText(str);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(UGCFilmListFragment uGCFilmListFragment, List list) {
        List list2;
        Integer num;
        boolean z10;
        e eVar;
        List<Object> data;
        SwipeRefreshLayout swipeRefreshLayout;
        boolean z11;
        Integer num2;
        Boolean bool;
        List<Object> data2;
        f h02;
        List<Object> data3;
        HashMap g11;
        List<Object> data4;
        f h03;
        e eVar2;
        f h04;
        SwipeRefreshLayout swipeRefreshLayout2;
        if (list != null) {
            Iterable<UgcGenreTopRespGenreItem> iterable = list;
            list2 = new ArrayList(CollectionsKt.v(iterable, 10));
            for (UgcGenreTopRespGenreItem ugcContent : iterable) {
                list2.add(ugcContent.getUgcContent());
            }
        } else {
            list2 = CollectionsKt.l();
        }
        a.C0299a aVar = lg.a.f27369a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        int size = list2.size();
        if (list == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, "FilmListFragment", "filmListLiveData: data received, rawItems=" + num + ", flattened=" + size + ", isNull=" + z10 + ", isRankingMode=" + uGCFilmListFragment.f54074i, false, 4, (Object) null);
        if (!uGCFilmListFragment.f54074i) {
            uGCFilmListFragment.showContentView();
        }
        n nVar = (n) uGCFilmListFragment.getMViewBinding();
        if (!(nVar == null || (swipeRefreshLayout2 = nVar.f61490f) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        e eVar3 = uGCFilmListFragment.f54072g;
        if (!(eVar3 == null || (h03 = eVar3.h0()) == null || !h03.r() || (eVar2 = uGCFilmListFragment.f54072g) == null || (h04 = eVar2.h0()) == null)) {
            h04.s();
        }
        if (list != null) {
            e eVar4 = uGCFilmListFragment.f54072g;
            if (eVar4 == null || (data4 = eVar4.getData()) == null || !data4.isEmpty()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!uGCFilmListFragment.f54074i && z11 && !uGCFilmListFragment.f54080o && uGCFilmListFragment.f54079n > 0) {
                long currentTimeMillis = System.currentTimeMillis() - uGCFilmListFragment.f54079n;
                hj.b logViewConfig = uGCFilmListFragment.getLogViewConfig();
                if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                    g11.put("load_duration", String.valueOf(currentTimeMillis));
                }
                uGCFilmListFragment.f54080o = true;
            }
            int size2 = list2.size();
            e eVar5 = uGCFilmListFragment.f54072g;
            if (eVar5 == null || (data3 = eVar5.getData()) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(data3.size());
            }
            UGCFilmListViewModel uGCFilmListViewModel = uGCFilmListFragment.f54066a;
            if (uGCFilmListViewModel != null) {
                bool = Boolean.valueOf(uGCFilmListViewModel.l());
            } else {
                bool = null;
            }
            a.C0299a.f(aVar, "FilmListFragment", "filmListLiveData: received " + size2 + " contents, currentListSize=" + num2 + ", hasMore=" + bool, false, 4, (Object) null);
            UGCFilmListViewModel uGCFilmListViewModel2 = uGCFilmListFragment.f54066a;
            if (uGCFilmListViewModel2 == null || !uGCFilmListViewModel2.l()) {
                a.C0299a.f(aVar, "FilmListFragment", "filmListLiveData: no more data, load more end", false, 4, (Object) null);
                e eVar6 = uGCFilmListFragment.f54072g;
                if (!(eVar6 == null || (h02 = eVar6.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
            }
            e eVar7 = uGCFilmListFragment.f54072g;
            if (eVar7 == null || (data2 = eVar7.getData()) == null || !data2.isEmpty() || size2 != 0) {
                uGCFilmListFragment.K0(list);
            } else {
                a.C0299a.f(aVar, "FilmListFragment", "filmListLiveData: empty data, isRankingMode=" + uGCFilmListFragment.f54074i, false, 4, (Object) null);
                if (!uGCFilmListFragment.f54074i) {
                    uGCFilmListFragment.showEmptyView(true);
                }
            }
            hj.b logViewConfig2 = uGCFilmListFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
        } else {
            aVar.i("FilmListFragment", "filmListLiveData: data is null, isRankingMode=" + uGCFilmListFragment.f54074i, true);
            n nVar2 = (n) uGCFilmListFragment.getMViewBinding();
            if (!(nVar2 == null || (swipeRefreshLayout = nVar2.f61490f) == null)) {
                swipeRefreshLayout.setRefreshing(false);
            }
            if (!uGCFilmListFragment.f54074i && (eVar = uGCFilmListFragment.f54072g) != null && (data = eVar.getData()) != null && data.isEmpty()) {
                uGCFilmListFragment.showEmptyView(true);
            }
        }
        return Unit.f74408a;
    }

    private final void G0(Cover cover) {
        String averageHueDark;
        Object obj;
        ImageView imageView;
        String str;
        String str2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            n nVar = (n) getMViewBinding();
            String str3 = "";
            if (!(nVar == null || (imageView = nVar.f61487c) == null)) {
                f.b m11 = ej.f.f61182a.m(activity);
                if (cover == null || (str = cover.getUrl()) == null) {
                    str = str3;
                }
                f.b g11 = m11.g(str);
                if (cover == null || (str2 = cover.getThumbnail()) == null) {
                    str2 = str3;
                }
                g11.l(str2).d(imageView);
            }
            if (cover != null && (averageHueDark = cover.getAverageHueDark()) != null) {
                Unit unit = null;
                if (StringsKt.c0(averageHueDark, Utils.SEPARATOR, false, 2, (Object) null)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        String averageHueDark2 = cover.getAverageHueDark();
                        if (averageHueDark2 != null) {
                            str3 = averageHueDark2;
                        }
                        int parseColor = Color.parseColor(str3);
                        nl.a aVar = this.f54078m;
                        if (aVar != null) {
                            aVar.a(Integer.valueOf(parseColor));
                            unit = Unit.f74408a;
                        }
                        obj = Result.m1constructorimpl(unit);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    if (Result.m4exceptionOrNullimpl(obj) != null) {
                        a.C0299a.l(lg.a.f27369a, "FilmListFragment", "initRecyclerView: parseColor failed, use default color", false, 4, (Object) null);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit I0(UGCFilmListFragment uGCFilmListFragment, UGCRankAllData uGCRankAllData) {
        Integer num;
        RecyclerView recyclerView;
        r6.f h02;
        Pager pager;
        List<UGCContent> items;
        a.C0299a aVar = lg.a.f27369a;
        Boolean bool = null;
        if (uGCRankAllData == null || (items = uGCRankAllData.getItems()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(items.size());
        }
        if (!(uGCRankAllData == null || (pager = uGCRankAllData.getPager()) == null)) {
            bool = pager.getHasMore();
        }
        a.C0299a.f(aVar, "FilmListFragment", "loadMoreLiveData: received data, items size=" + num + ", hasMore=" + bool, false, 4, (Object) null);
        if (uGCRankAllData == null) {
            a.C0299a.z(aVar, "FilmListFragment", "loadMoreLiveData: data is null, load more failed", false, 4, (Object) null);
            e eVar = uGCFilmListFragment.f54072g;
            if (!(eVar == null || (h02 = eVar.h0()) == null)) {
                h02.v();
            }
        } else {
            List<UGCContent> items2 = uGCRankAllData.getItems();
            if (items2 == null) {
                items2 = CollectionsKt.l();
            }
            List<UGCContent> list = items2;
            a.C0299a.f(aVar, "FilmListFragment", "loadMoreLiveData: add " + list.size() + " items to list", false, 4, (Object) null);
            e eVar2 = uGCFilmListFragment.f54072g;
            if (eVar2 != null) {
                eVar2.q(list);
            }
            n nVar = (n) uGCFilmListFragment.getMViewBinding();
            if (!(nVar == null || (recyclerView = nVar.f61489e) == null)) {
                recyclerView.postDelayed(new kl.f(uGCFilmListFragment, uGCRankAllData), 300);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void J0(UGCFilmListFragment uGCFilmListFragment, UGCRankAllData uGCRankAllData) {
        boolean z10;
        r6.f h02;
        r6.f h03;
        e eVar;
        r6.f h04;
        e eVar2 = uGCFilmListFragment.f54072g;
        if (!(eVar2 == null || (h03 = eVar2.h0()) == null || !h03.r() || (eVar = uGCFilmListFragment.f54072g) == null || (h04 = eVar.h0()) == null)) {
            h04.s();
        }
        Pager pager = uGCRankAllData.getPager();
        if (pager != null) {
            z10 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (!z10) {
            a.C0299a.f(lg.a.f27369a, "FilmListFragment", "loadMoreLiveData: no more data, load more end", false, 4, (Object) null);
            e eVar3 = uGCFilmListFragment.f54072g;
            if (eVar3 != null && (h02 = eVar3.h0()) != null) {
                r6.f.u(h02, false, 1, (Object) null);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: boolean} */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b9, code lost:
        if (r5 != false) goto L_0x00bb;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void K0(java.util.List r14) {
        /*
            r13 = this;
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x000b:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto L_0x0021
            java.lang.Object r1 = r14.next()
            com.transsion.home.bean.UgcGenreTopRespGenreItem r1 = (com.transsion.home.bean.UgcGenreTopRespGenreItem) r1
            com.transsion.ugcvideodetail.api.bean.UGCContent r1 = r1.getUgcContent()
            if (r1 == 0) goto L_0x000b
            r0.add(r1)
            goto L_0x000b
        L_0x0021:
            com.transsion.home.adapter.e r14 = r13.f54072g
            r1 = 0
            if (r14 == 0) goto L_0x0031
            java.util.List r14 = r14.getData()
            if (r14 == 0) goto L_0x0031
            int r14 = r14.size()
            goto L_0x0032
        L_0x0031:
            r14 = r1
        L_0x0032:
            com.transsion.home.viewmodel.UGCFilmListViewModel r2 = r13.f54066a
            if (r2 == 0) goto L_0x003b
            boolean r2 = r2.n()
            goto L_0x003c
        L_0x003b:
            r2 = r1
        L_0x003c:
            java.lang.String r3 = " -> "
            r4 = 0
            if (r2 != 0) goto L_0x0088
            if (r14 != 0) goto L_0x0044
            goto L_0x0088
        L_0x0044:
            com.transsion.home.adapter.e r5 = r13.f54072g
            if (r5 == 0) goto L_0x004b
            r5.q(r0)
        L_0x004b:
            com.transsion.home.adapter.e r5 = r13.f54072g
            if (r5 == 0) goto L_0x0059
            java.util.List r5 = r5.getData()
            if (r5 == 0) goto L_0x0059
            int r1 = r5.size()
        L_0x0059:
            lg.a$a r5 = lg.a.f27369a
            int r6 = r0.size()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "updateData: load more, add "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " items, list size: "
            r7.append(r6)
            r7.append(r14)
            r7.append(r3)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "FilmListFragment"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            goto L_0x0114
        L_0x0088:
            hl.b r5 = r13.f54071f
            if (r5 == 0) goto L_0x008f
            r5.e()
        L_0x008f:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.k0(r0)
            com.transsion.ugcvideodetail.api.bean.UGCContent r5 = (com.transsion.ugcvideodetail.api.bean.UGCContent) r5
            if (r5 == 0) goto L_0x00a2
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.getVideo()
            if (r5 == 0) goto L_0x00a2
            java.lang.String r5 = r5.getCategory()
            goto L_0x00a3
        L_0x00a2:
            r5 = r4
        L_0x00a3:
            com.transsion.ugcvideodetail.api.UGCVideoType r6 = com.transsion.ugcvideodetail.api.UGCVideoType.EDUCATION
            java.lang.String r6 = r6.getValue()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 != 0) goto L_0x00bb
            com.transsion.home.adapter.e r5 = r13.f54072g
            if (r5 == 0) goto L_0x00b8
            boolean r5 = r5.Q1()
            goto L_0x00b9
        L_0x00b8:
            r5 = r1
        L_0x00b9:
            if (r5 == 0) goto L_0x00bc
        L_0x00bb:
            r1 = 1
        L_0x00bc:
            com.transsion.home.adapter.e r5 = r13.f54072g
            if (r5 == 0) goto L_0x00c3
            r5.R1(r1)
        L_0x00c3:
            com.transsion.home.adapter.e r1 = r13.f54072g
            if (r1 == 0) goto L_0x00ca
            r1.n1(r0)
        L_0x00ca:
            hj.b r1 = r13.getLogViewConfig()
            if (r1 == 0) goto L_0x00ef
            java.util.HashMap r1 = r1.g()
            if (r1 == 0) goto L_0x00ef
            java.lang.Object r5 = kotlin.collections.CollectionsKt.k0(r0)
            com.transsion.ugcvideodetail.api.bean.UGCContent r5 = (com.transsion.ugcvideodetail.api.bean.UGCContent) r5
            if (r5 == 0) goto L_0x00e9
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.getVideo()
            if (r5 == 0) goto L_0x00e9
            java.lang.String r5 = r5.getOps()
            goto L_0x00ea
        L_0x00e9:
            r5 = r4
        L_0x00ea:
            java.lang.String r6 = "ops"
            r1.put(r6, r5)
        L_0x00ef:
            lg.a$a r7 = lg.a.f27369a
            int r1 = r0.size()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "updateData: refresh or first load, replace data. size: "
            r5.append(r6)
            r5.append(r14)
            r5.append(r3)
            r5.append(r1)
            java.lang.String r9 = r5.toString()
            r11 = 4
            r12 = 0
            java.lang.String r8 = "FilmListFragment"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
        L_0x0114:
            if (r2 != 0) goto L_0x0118
            if (r14 != 0) goto L_0x0154
        L_0x0118:
            boolean r14 = r0.isEmpty()
            if (r14 != 0) goto L_0x0154
            java.lang.Object r14 = kotlin.collections.CollectionsKt.k0(r0)
            com.transsion.ugcvideodetail.api.bean.UGCContent r14 = (com.transsion.ugcvideodetail.api.bean.UGCContent) r14
            if (r14 == 0) goto L_0x0135
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = r14.getVideo()
            if (r0 == 0) goto L_0x0135
            com.transsion.moviedetailapi.bean.Cover r0 = r0.getCover()
            if (r0 != 0) goto L_0x0133
            goto L_0x0135
        L_0x0133:
            r4 = r0
            goto L_0x0141
        L_0x0135:
            if (r14 == 0) goto L_0x0141
            com.transsion.ugcvideodetail.api.bean.UGCCollection r14 = r14.getCollection()
            if (r14 == 0) goto L_0x0141
            com.transsion.moviedetailapi.bean.Cover r4 = r14.getCover()
        L_0x0141:
            lg.a$a r5 = lg.a.f27369a
            r9 = 4
            r10 = 0
            java.lang.String r6 = "FilmListFragment"
            java.lang.String r7 = "updateData: refresh or first load, set top "
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            boolean r14 = r13.f54074i
            if (r14 != 0) goto L_0x0154
            r13.G0(r4)
        L_0x0154:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.film.UGCFilmListFragment.K0(java.util.List):void");
    }

    private final void reload() {
        if (m.f34545a.e()) {
            loadDefaultData();
            return;
        }
        showLoadingView();
        showNoNetworkViewDelayed();
    }

    private final e x0() {
        boolean z10 = false;
        if (HomeTabId.Companion.h(StringsKt.v(this.f54067b), false) || StringsKt.H(UGCVideoType.EDUCATION.getValue(), this.f54076k, true)) {
            z10 = true;
        }
        e eVar = new e(new ArrayList(), this.f54071f, this.f54074i, z10);
        eVar.h0().z(true);
        eVar.h0().y(true);
        eVar.h0().D(new g(this));
        eVar.w1(new h(this));
        this.f54072g = eVar;
        Intrinsics.e(eVar);
        return eVar;
    }

    /* access modifiers changed from: private */
    public static final void y0(UGCFilmListFragment uGCFilmListFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            a.C0299a aVar = lg.a.f27369a;
            boolean z10 = uGCFilmListFragment.f54074i;
            a.C0299a.f(aVar, "FilmListFragment", "initFilmListAdapter: trigger load more, isRankingMode=" + z10, false, 4, (Object) null);
            if (uGCFilmListFragment.f54074i) {
                UGCRankingViewModel uGCRankingViewModel = uGCFilmListFragment.f54077l;
                if (uGCRankingViewModel != null) {
                    uGCRankingViewModel.m();
                    return;
                }
                return;
            }
            UGCFilmListViewModel uGCFilmListViewModel = uGCFilmListFragment.f54066a;
            if (uGCFilmListViewModel != null) {
                uGCFilmListViewModel.o();
                return;
            }
            return;
        }
        a.C0299a.z(lg.a.f27369a, "FilmListFragment", "initFilmListAdapter: no network, load more failed", false, 4, (Object) null);
        n nVar = (n) uGCFilmListFragment.getMViewBinding();
        if (nVar != null && (recyclerView = nVar.f61489e) != null) {
            recyclerView.postDelayed(new i(uGCFilmListFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(UGCFilmListFragment uGCFilmListFragment) {
        r6.f h02;
        e eVar = uGCFilmListFragment.f54072g;
        if (eVar != null && (h02 = eVar.h0()) != null) {
            h02.v();
        }
    }

    public final void H0(UGCRankingViewModel uGCRankingViewModel) {
        Intrinsics.h(uGCRankingViewModel, "viewModel");
        a.C0299a.f(lg.a.f27369a, "FilmListFragment", "setupRankingViewModel: setup ranking mode, disable self error handling", false, 4, (Object) null);
        this.f54077l = uGCRankingViewModel;
        this.f54074i = true;
        uGCRankingViewModel.j().p(this);
        uGCRankingViewModel.j().j(this, new c(new kl.d(this)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x013d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L0(com.transsion.home.bean.UGCRankAllData r11, java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r0 = "rankCategory"
            kotlin.jvm.internal.Intrinsics.h(r12, r0)
            lg.a$a r0 = lg.a.f27369a
            r7 = 0
            if (r11 == 0) goto L_0x0019
            java.util.List r1 = r11.getItems()
            if (r1 == 0) goto L_0x0019
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x001a
        L_0x0019:
            r1 = r7
        L_0x001a:
            if (r11 == 0) goto L_0x0021
            java.lang.String r2 = r11.getTitle()
            goto L_0x0022
        L_0x0021:
            r2 = r7
        L_0x0022:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "updateRankData: items size="
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = ", title="
            r3.append(r1)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "FilmListFragment"
            r4 = 0
            r1 = r0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            r8 = 1
            r10.f54074i = r8
            r9 = 0
            if (r11 == 0) goto L_0x0177
            java.util.List r1 = r11.getItems()
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0177
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x005a
            goto L_0x0177
        L_0x005a:
            hl.b r1 = r10.f54071f
            if (r1 == 0) goto L_0x0061
            r1.e()
        L_0x0061:
            r10.f54075j = r12
            hj.b r1 = r10.getLogViewConfig()
            if (r1 == 0) goto L_0x006c
            r1.m(r9)
        L_0x006c:
            hj.b r1 = r10.getLogViewConfig()
            if (r1 == 0) goto L_0x0075
            r1.k(r8)
        L_0x0075:
            hj.b r1 = r10.getLogViewConfig()
            if (r1 == 0) goto L_0x008a
            java.util.HashMap r1 = r1.g()
            if (r1 == 0) goto L_0x008a
            boolean r2 = r10.f54074i
            if (r2 == 0) goto L_0x008a
            java.lang.String r2 = "rank_category"
            r1.put(r2, r12)
        L_0x008a:
            java.util.List r12 = r11.getItems()
            if (r12 == 0) goto L_0x0099
            int r12 = r12.size()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x009a
        L_0x0099:
            r12 = r7
        L_0x009a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "updateRankData: items from "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r12 = " ugcContent"
            r1.append(r12)
            java.lang.String r3 = r1.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "FilmListFragment"
            r4 = 0
            r1 = r0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            java.util.List r12 = r11.getItems()
            if (r12 == 0) goto L_0x00d2
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r12)
            com.transsion.ugcvideodetail.api.bean.UGCContent r12 = (com.transsion.ugcvideodetail.api.bean.UGCContent) r12
            if (r12 == 0) goto L_0x00d2
            com.transsion.ugcvideodetail.api.bean.UGCVideo r12 = r12.getVideo()
            if (r12 == 0) goto L_0x00d2
            java.lang.String r12 = r12.getCategory()
            goto L_0x00d3
        L_0x00d2:
            r12 = r7
        L_0x00d3:
            com.transsion.ugcvideodetail.api.UGCVideoType r1 = com.transsion.ugcvideodetail.api.UGCVideoType.EDUCATION
            java.lang.String r1 = r1.getValue()
            boolean r12 = kotlin.jvm.internal.Intrinsics.c(r12, r1)
            if (r12 != 0) goto L_0x00ee
            com.transsion.home.adapter.e r12 = r10.f54072g
            if (r12 == 0) goto L_0x00e8
            boolean r12 = r12.Q1()
            goto L_0x00e9
        L_0x00e8:
            r12 = r9
        L_0x00e9:
            if (r12 == 0) goto L_0x00ec
            goto L_0x00ee
        L_0x00ec:
            r12 = r9
            goto L_0x00ef
        L_0x00ee:
            r12 = r8
        L_0x00ef:
            com.transsion.home.adapter.e r1 = r10.f54072g
            if (r1 == 0) goto L_0x00f6
            r1.R1(r12)
        L_0x00f6:
            com.transsion.home.adapter.e r12 = r10.f54072g
            if (r12 == 0) goto L_0x0103
            java.util.List r1 = r11.getItems()
            java.util.Collection r1 = (java.util.Collection) r1
            r12.n1(r1)
        L_0x0103:
            com.transsion.moviedetailapi.bean.Pager r11 = r11.getPager()
            if (r11 == 0) goto L_0x0114
            java.lang.Boolean r11 = r11.getHasMore()
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r12)
            goto L_0x0115
        L_0x0114:
            r11 = r9
        L_0x0115:
            if (r11 == 0) goto L_0x013d
            r5 = 4
            r6 = 0
            java.lang.String r2 = "FilmListFragment"
            java.lang.String r3 = "updateRankData: has more data, enable load more"
            r4 = 0
            r1 = r0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            com.transsion.home.adapter.e r11 = r10.f54072g
            if (r11 == 0) goto L_0x012f
            r6.f r11 = r11.h0()
            if (r11 == 0) goto L_0x012f
            r11.z(r8)
        L_0x012f:
            com.transsion.home.adapter.e r11 = r10.f54072g
            if (r11 == 0) goto L_0x0155
            r6.f r11 = r11.h0()
            if (r11 == 0) goto L_0x0155
            r11.y(r8)
            goto L_0x0155
        L_0x013d:
            r5 = 4
            r6 = 0
            java.lang.String r2 = "FilmListFragment"
            java.lang.String r3 = "updateRankData: no more data, load more end"
            r4 = 0
            r1 = r0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            com.transsion.home.adapter.e r11 = r10.f54072g
            if (r11 == 0) goto L_0x0155
            r6.f r11 = r11.h0()
            if (r11 == 0) goto L_0x0155
            r6.f.u(r11, r9, r8, r7)
        L_0x0155:
            g4.a r11 = r10.getMViewBinding()
            gl.n r11 = (gl.n) r11
            if (r11 == 0) goto L_0x0164
            androidx.recyclerview.widget.RecyclerView r11 = r11.f61489e
            if (r11 == 0) goto L_0x0164
            r11.scrollToPosition(r9)
        L_0x0164:
            g4.a r11 = r10.getMViewBinding()
            gl.n r11 = (gl.n) r11
            if (r11 == 0) goto L_0x0173
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r11 = r11.f61490f
            if (r11 == 0) goto L_0x0173
            r11.setRefreshing(r9)
        L_0x0173:
            r10.showContentView()
            return
        L_0x0177:
            r10.f54075j = r12
            r10.showEmptyView(r9)
            r5 = 4
            r6 = 0
            java.lang.String r2 = "FilmListFragment"
            java.lang.String r3 = "updateRankData: data is null"
            r4 = 0
            r1 = r0
            lg.a.C0299a.z(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.film.UGCFilmListFragment.L0(com.transsion.home.bean.UGCRankAllData, java.lang.String):void");
    }

    public final String getPageName() {
        if (this.f54074i) {
            return "/home/ugc_ranking";
        }
        return "/home/ugc_film_list";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void hideLoading() {
        SwipeRefreshLayout swipeRefreshLayout;
        n nVar = (n) getMViewBinding();
        if (nVar != null && (swipeRefreshLayout = nVar.f61490f) != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v1, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v3, types: [android.view.ViewGroup$LayoutParams, androidx.constraintlayout.widget.ConstraintLayout$b] */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initViewData() {
        /*
            r9 = this;
            boolean r0 = r9.f54074i
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x006d
            lg.a$a r3 = lg.a.f27369a
            r7 = 4
            r8 = 0
            java.lang.String r4 = "FilmListFragment"
            java.lang.String r5 = "initViewData: onlyShowList mode, hide header views"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            g4.a r0 = r9.getMViewBinding()
            gl.n r0 = (gl.n) r0
            if (r0 == 0) goto L_0x0021
            com.tn.lib.view.TitleLayout r0 = r0.f61491g
            if (r0 == 0) goto L_0x0021
            jg.c.g(r0)
        L_0x0021:
            g4.a r0 = r9.getMViewBinding()
            gl.n r0 = (gl.n) r0
            if (r0 == 0) goto L_0x0030
            android.widget.ImageView r0 = r0.f61487c
            if (r0 == 0) goto L_0x0030
            jg.c.g(r0)
        L_0x0030:
            g4.a r0 = r9.getMViewBinding()
            gl.n r0 = (gl.n) r0
            if (r0 == 0) goto L_0x003f
            android.view.View r0 = r0.f61488d
            if (r0 == 0) goto L_0x003f
            jg.c.g(r0)
        L_0x003f:
            g4.a r0 = r9.getMViewBinding()
            gl.n r0 = (gl.n) r0
            if (r0 == 0) goto L_0x004e
            android.view.View r0 = r0.f61486b
            if (r0 == 0) goto L_0x004e
            jg.c.g(r0)
        L_0x004e:
            g4.a r0 = r9.getMViewBinding()
            gl.n r0 = (gl.n) r0
            if (r0 == 0) goto L_0x00cb
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f61490f
            if (r0 == 0) goto L_0x00cb
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            boolean r4 = r3 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r4 == 0) goto L_0x0065
            r1 = r3
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
        L_0x0065:
            if (r1 == 0) goto L_0x00cb
            r1.f9206i = r2
            r0.setLayoutParams(r1)
            goto L_0x00cb
        L_0x006d:
            g4.a r0 = r9.getMViewBinding()
            gl.n r0 = (gl.n) r0
            if (r0 == 0) goto L_0x00ab
            com.tn.lib.view.TitleLayout r0 = r0.f61491g
            if (r0 == 0) goto L_0x00ab
            kl.a r3 = new kl.a
            r3.<init>(r9)
            r0.setLeftOnclick(r3)
            oh.h r3 = oh.h.f34729a
            android.content.Context r4 = r0.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)
            int r3 = r3.d(r4)
            r0.setPadding(r2, r3, r2, r2)
            android.content.res.Resources r2 = r0.getResources()
            int r3 = com.tn.lib.widget.R$color.white_100
            int r2 = r2.getColor(r3)
            r0.setTitleTextColor(r2)
            java.lang.String r2 = r9.f54070e
            r0.setTitleText((java.lang.String) r2)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.setTitleMaxWidth(r2)
        L_0x00ab:
            nl.a r0 = new nl.a
            g4.a r2 = r9.getMViewBinding()
            gl.n r2 = (gl.n) r2
            if (r2 == 0) goto L_0x00b8
            android.widget.ImageView r2 = r2.f61487c
            goto L_0x00b9
        L_0x00b8:
            r2 = r1
        L_0x00b9:
            g4.a r3 = r9.getMViewBinding()
            gl.n r3 = (gl.n) r3
            if (r3 == 0) goto L_0x00c3
            android.view.View r1 = r3.f61486b
        L_0x00c3:
            r0.<init>(r2, r1)
            r9.f54078m = r0
            r9.pageStateFitStatusBar()
        L_0x00cb:
            r9.B0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.film.UGCFilmListFragment.initViewData():void");
    }

    public void initViewModel() {
        b0 k11;
        b0 j11;
        if (this.f54074i) {
            a.C0299a.f(lg.a.f27369a, "FilmListFragment", "initViewModel: ranking mode, skip init self viewmodel", false, 4, (Object) null);
            return;
        }
        UGCFilmListViewModel uGCFilmListViewModel = (UGCFilmListViewModel) new v0((y0) this).a(UGCFilmListViewModel.class);
        this.f54066a = uGCFilmListViewModel;
        if (uGCFilmListViewModel != null) {
            uGCFilmListViewModel.m(this.f54069d);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f54069d;
        a.C0299a.f(aVar, "FilmListFragment", "initViewModel: ViewModel initialized with filmListId=" + str, false, 4, (Object) null);
        if (!this.f54080o && this.f54079n == 0) {
            this.f54079n = System.currentTimeMillis();
        }
        UGCFilmListViewModel uGCFilmListViewModel2 = this.f54066a;
        if (!(uGCFilmListViewModel2 == null || (j11 = uGCFilmListViewModel2.j()) == null)) {
            j11.j(this, new c(new kl.b(this)));
        }
        UGCFilmListViewModel uGCFilmListViewModel3 = this.f54066a;
        if (uGCFilmListViewModel3 != null && (k11 = uGCFilmListViewModel3.k()) != null) {
            k11.j(this, new c(new kl.c(this)));
        }
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void loadDefaultData() {
        a.C0299a aVar = lg.a.f27369a;
        boolean z10 = this.f54074i;
        a.C0299a.f(aVar, "FilmListFragment", "loadDefaultData: start loading default data, isRankingMode=" + z10, false, 4, (Object) null);
        if (this.f54074i) {
            a.C0299a.f(aVar, "FilmListFragment", "loadDefaultData: ranking mode, skip self loading", false, 4, (Object) null);
        } else if (m.f34545a.e()) {
            showLoadingView();
            if (!this.f54080o && this.f54079n == 0) {
                this.f54079n = System.currentTimeMillis();
            }
            UGCFilmListViewModel uGCFilmListViewModel = this.f54066a;
            if (uGCFilmListViewModel != null) {
                uGCFilmListViewModel.p();
            }
        } else {
            a.C0299a.z(aVar, "FilmListFragment", "loadDefaultData: no network available", false, 4, (Object) null);
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        hl.b bVar = this.f54071f;
        if (bVar != null) {
            bVar.e();
        }
        this.f54071f = null;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            logPause();
        } else {
            logResume();
        }
    }

    public void onPause() {
        super.onPause();
        hl.b bVar = this.f54071f;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void receiveArguments() {
        HashMap g11;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("tabId", "0");
            Intrinsics.g(string, "getString(...)");
            this.f54067b = string;
            String string2 = arguments.getString("filmType", "");
            Intrinsics.g(string2, "getString(...)");
            this.f54069d = string2;
            String string3 = arguments.getString("filmListTitle", "");
            Intrinsics.g(string3, "getString(...)");
            this.f54070e = string3;
            this.f54074i = arguments.getBoolean("onlyShowList", false);
            String string4 = arguments.getString("videoType", "");
            Intrinsics.g(string4, "getString(...)");
            this.f54076k = string4;
            String string5 = arguments.getString("fromOptId", "");
            Intrinsics.g(string5, "getString(...)");
            this.f54068c = string5;
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f54069d;
        String str2 = this.f54070e;
        String str3 = this.f54073h;
        boolean z10 = this.f54074i;
        a.C0299a.f(aVar, "FilmListFragment", "receiveArguments: filmListId=" + str + ", title=" + str2 + ", cover=" + str3 + ", onlyShowList=" + z10, false, 4, (Object) null);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            g11.put(WebConstants.PAGE_FROM, hj.i.f61672a.i());
        }
    }

    public void retryLoadData() {
        List<Object> data;
        a.C0299a aVar = lg.a.f27369a;
        boolean z10 = this.f54074i;
        a.C0299a.f(aVar, "FilmListFragment", "retryLoadData: retry loading data, isRankingMode=" + z10, false, 4, (Object) null);
        if (this.f54074i) {
            a.C0299a.f(aVar, "FilmListFragment", "retryLoadData: ranking mode, skip self retry", false, 4, (Object) null);
            return;
        }
        e eVar = this.f54072g;
        if (eVar == null || (data = eVar.getData()) == null || !data.isEmpty()) {
            e eVar2 = this.f54072g;
            if (eVar2 != null && eVar2.h0().i() == LoadMoreStatus.Fail) {
                eVar2.h0().w();
                return;
            }
            return;
        }
        reload();
    }

    public final void startLoading() {
        SwipeRefreshLayout swipeRefreshLayout;
        n nVar = (n) getMViewBinding();
        if (nVar != null && (swipeRefreshLayout = nVar.f61490f) != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
    }

    /* renamed from: w0 */
    public n getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n c11 = n.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }
}
