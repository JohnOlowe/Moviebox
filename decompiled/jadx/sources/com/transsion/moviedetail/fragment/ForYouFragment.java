package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.core.util.k;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import aq.h;
import cn.f;
import cn.y;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.ForYouEduAdapter;
import com.transsion.moviedetail.view.ForYouLoadMoreView;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.RoomEntranceResponse;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsnet.downloader.DownloadManagerApi;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 ~2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002KOB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u001f\u0010\u0013\u001a\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020+H\u0016¢\u0006\u0004\b2\u0010-J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010\u0005J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\u0005J\u000f\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010\u0005J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u000203H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020>2\u0006\u0010=\u001a\u000203H\u0016¢\u0006\u0004\bA\u0010@J\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u000203H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\n2\u0006\u0010H\u001a\u000203H\u0016¢\u0006\u0004\bI\u0010DR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR*\u0010Z\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+0Vj\n\u0012\u0006\u0012\u0004\u0018\u00010+`W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u001b\u0010e\u001a\u00020`8BX\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR$\u0010h\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0018\u0010'\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010jR\u0018\u0010t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010w\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010y\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010vR\u0016\u0010{\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010vR\u0016\u0010}\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010v¨\u0006"}, d2 = {"Lcom/transsion/moviedetail/fragment/ForYouFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/f;", "Lix/a;", "<init>", "()V", "", "z0", "()I", "y0", "", "I0", "x0", "initExposureHelper", "C0", "lazyLoadData", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "list", "M0", "(Ljava/util/List;)V", "", "newList", "currentItemCount", "J0", "(Ljava/util/List;I)Ljava/util/List;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "u0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "s0", "item", "B0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "position", "", "duration", "K0", "(IJ)V", "subject", "L0", "(ILcom/transsion/moviedetailapi/bean/Subject;)V", "localLogPause", "", "pageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "A0", "(Landroid/view/LayoutInflater;)Lcn/f;", "getPageStateLayoutTitle", "", "isAudioShowNoNetworkLayout", "()Z", "initViewData", "initViewModel", "initListener", "retryLoadData", "onPause", "onResume", "onDestroy", "isShowTitleLayout", "Landroid/view/View;", "getLocalNoNetworkView", "(Z)Landroid/view/View;", "getEmptyView", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "fullscreen", "onScreenChange", "Lsj/b;", "a", "Lsj/b;", "mExposureHelper", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "refreshProgress", "Lcom/transsion/moviedetail/fragment/ForYouFragment$b;", "c", "Lcom/transsion/moviedetail/fragment/ForYouFragment$b;", "listExposureCtrl", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "d", "Ljava/util/HashSet;", "subjectIdSet", "e", "I", "pageIndex", "f", "totalRequestCount", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "g", "Lkotlin/Lazy;", "w0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "h", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "forYouAdapter", "i", "Ljava/lang/String;", "curPageName", "j", "curOps", "k", "Lcom/transsion/moviedetailapi/bean/Subject;", "l", "subjectId", "m", "Ljava/lang/Integer;", "subjectType", "n", "Z", "isLocalVideo", "o", "isOutsideVideo", "p", "loading", "q", "isFirst", "r", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ForYouFragment extends PageStatusFragment<f> implements ix.a {

    /* renamed from: r  reason: collision with root package name */
    public static final a f55879r = new a((DefaultConstructorMarker) null);

    /* renamed from: s  reason: collision with root package name */
    private static final String f55880s = "sa_detail_for_you_insert_posts";

    /* renamed from: a  reason: collision with root package name */
    private sj.b f55881a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f55882b;

    /* renamed from: c  reason: collision with root package name */
    private b f55883c;

    /* renamed from: d  reason: collision with root package name */
    private HashSet f55884d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private int f55885e = 1;

    /* renamed from: f  reason: collision with root package name */
    private int f55886f = 30;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f55887g = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new ForYouFragment$special$$inlined$activityViewModels$default$1(this), new ForYouFragment$special$$inlined$activityViewModels$default$2(this));
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public BaseQuickAdapter f55888h;

    /* renamed from: i  reason: collision with root package name */
    private String f55889i;

    /* renamed from: j  reason: collision with root package name */
    private String f55890j;

    /* renamed from: k  reason: collision with root package name */
    private Subject f55891k;

    /* renamed from: l  reason: collision with root package name */
    private String f55892l;

    /* renamed from: m  reason: collision with root package name */
    private Integer f55893m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f55894n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f55895o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f55896p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f55897q = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ForYouFragment a(Subject subject, String str, String str2, boolean z10, boolean z11) {
            ForYouFragment forYouFragment = new ForYouFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("subject", subject);
            bundle.putString("ops", str);
            bundle.putString("page_name", str2);
            bundle.putBoolean("isLocalVideo", z10);
            bundle.putBoolean("isOutsideVideo", z11);
            forYouFragment.setArguments(bundle);
            return forYouFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final RecyclerView f55898a;

        /* renamed from: b  reason: collision with root package name */
        private final Function2 f55899b;

        /* renamed from: c  reason: collision with root package name */
        private final SparseArray f55900c = new SparseArray();

        /* renamed from: d  reason: collision with root package name */
        private int f55901d = -1;

        /* renamed from: e  reason: collision with root package name */
        private int f55902e = -1;

        /* renamed from: f  reason: collision with root package name */
        private int f55903f = 3;

        /* renamed from: g  reason: collision with root package name */
        private List f55904g;

        /* renamed from: h  reason: collision with root package name */
        private int f55905h;

        public b(RecyclerView recyclerView, Function2 function2) {
            Intrinsics.h(recyclerView, "recyclerView");
            Intrinsics.h(function2, "callback");
            this.f55898a = recyclerView;
            this.f55899b = function2;
            List emptyList = Collections.emptyList();
            Intrinsics.g(emptyList, "emptyList(...)");
            this.f55904g = emptyList;
            this.f55905h = i.e(40.0f);
        }

        private final void b(int i11) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "Foryou", new String[]{"reportItemView line:" + i11}, false, 4, (Object) null);
            Long l11 = (Long) this.f55900c.get(i11);
            if (l11 != null) {
                long longValue = l11.longValue();
                if (longValue > 0) {
                    int i12 = this.f55903f;
                    int i13 = i12 * (i11 + 1);
                    for (int i14 = i12 * i11; i14 < i13; i14++) {
                        this.f55899b.invoke(Integer.valueOf(i14), Long.valueOf(SystemClock.elapsedRealtime() - longValue));
                    }
                }
            }
        }

        public final void a() {
            IntIterator a11 = k.a(this.f55900c);
            while (a11.hasNext()) {
                b(((Number) a11.next()).intValue());
            }
            this.f55900c.clear();
        }

        public final void c() {
            d(this.f55901d, this.f55902e);
        }

        public final void d(int i11, int i12) {
            if (i11 >= 0 && i12 >= 0) {
                this.f55901d = i11;
                this.f55902e = i12;
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.r(aVar, "Foryou", new String[]{"scrollWithLine startLine:" + i11 + ", endLine:" + i12}, false, 4, (Object) null);
                ArrayList<Number> arrayList = new ArrayList<>();
                IntIterator a11 = k.a(this.f55900c);
                while (a11.hasNext()) {
                    int intValue = ((Number) a11.next()).intValue();
                    int i13 = this.f55901d;
                    if (intValue >= this.f55902e || i13 > intValue) {
                        b(intValue);
                        arrayList.add(Integer.valueOf(intValue));
                    }
                }
                for (Number intValue2 : arrayList) {
                    this.f55900c.remove(intValue2.intValue());
                }
                int i14 = this.f55902e;
                for (int i15 = this.f55901d; i15 < i14; i15++) {
                    if (((Long) this.f55900c.get(i15)) == null) {
                        this.f55900c.put(i15, Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                }
            }
        }

        public final void e(List list) {
            a();
            if (list == null) {
                list = Collections.emptyList();
                Intrinsics.g(list, "emptyList(...)");
            }
            this.f55904g = list;
        }
    }

    /* compiled from: source */
    public static final class c implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ForYouFragment f55906a;

        c(ForYouFragment forYouFragment) {
            this.f55906a = forYouFragment;
        }

        public void a(int i11, long j11, View view) {
            ForYouFragment forYouFragment = this.f55906a;
            try {
                Result.Companion companion = Result.Companion;
                forYouFragment.K0(i11, j11);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    public static final class d extends RecyclerView.l {
        d() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            if (recyclerView.getChildAdapterPosition(view) != -1) {
                rect.set(dk.a.b(4), dk.a.b(8), dk.a.b(4), 0);
            }
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55907a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55907a = function1;
        }

        public final Function a() {
            return this.f55907a;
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
            this.f55907a.invoke(obj);
        }
    }

    private final void B0(Subject subject) {
        int i11;
        String playUrl;
        String playUrl2;
        Integer subjectType = subject.getSubjectType();
        int value = SubjectType.SHORT_TV.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DownloadManagerApi.e0(a11, (FragmentActivity) context, "subjectdetail", "", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, 384, (Object) null);
        } else if (subject.isJumpBrowser()) {
            PlayUrl playUrl3 = subject.getPlayUrl();
            if (playUrl3 != null && (playUrl2 = playUrl3.getPlayUrl()) != null) {
                ak.k.i(playUrl2);
            }
        } else if (subject.isJumpWebview()) {
            PlayUrl playUrl4 = subject.getPlayUrl();
            if (playUrl4 != null && (playUrl = playUrl4.getPlayUrl()) != null) {
                ak.k.h(playUrl, (String) null, 1, (Object) null);
            }
        } else {
            Navigator c11 = TheRouter.c("/movie/detail");
            Integer subjectType2 = subject.getSubjectType();
            if (subjectType2 != null) {
                i11 = subjectType2.intValue();
            } else {
                i11 = SubjectType.MOVIE.getValue();
            }
            Navigator.x(c11.F("subject_type", i11).K("ops", subject.getOps()).K("id", subject.getSubjectId()), requireContext(), (bg.c) null, 2, (Object) null);
        }
    }

    private final void C0() {
        Integer num = this.f55893m;
        int value = SubjectType.EDUCATION.getValue();
        if (num != null && num.intValue() == value) {
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ForYouFragment$initData$1(this, (Continuation<? super ForYouFragment$initData$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(ForYouFragment forYouFragment) {
        forYouFragment.I0();
    }

    /* access modifiers changed from: private */
    public static final void E0(ForYouFragment forYouFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Subject subject;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        BaseQuickAdapter baseQuickAdapter2 = forYouFragment.f55888h;
        if (baseQuickAdapter2 != null && (subject = (Subject) baseQuickAdapter2.getItem(i11)) != null) {
            Integer subjectType = subject.getSubjectType();
            if (subjectType == null || subjectType.intValue() != -9901) {
                forYouFragment.B0(subject);
            }
            forYouFragment.L0(i11, subject);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F0(ForYouFragment forYouFragment, int i11, long j11) {
        try {
            forYouFragment.K0(i11, j11);
        } catch (Exception unused) {
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G0(RoomEntranceResponse roomEntranceResponse) {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H0(ForYouFragment forYouFragment, List list) {
        forYouFragment.M0(list);
        return Unit.f74408a;
    }

    private final void I0() {
        boolean z10;
        boolean z11 = false;
        if (this.f55894n) {
            MovieDetailViewModel w02 = w0();
            boolean z12 = this.f55895o;
            String str = this.f55892l;
            Integer num = this.f55893m;
            int i11 = this.f55885e + 1;
            this.f55885e = i11;
            Context context = getContext();
            if (context == null || !com.transsion.baseui.util.b.a(context)) {
                z10 = false;
            } else {
                z10 = true;
            }
            w02.s(z12, str, num, i11, z10);
            return;
        }
        MovieDetailViewModel w03 = w0();
        String str2 = this.f55892l;
        Integer num2 = this.f55893m;
        int i12 = this.f55885e + 1;
        this.f55885e = i12;
        Context context2 = getContext();
        if (context2 != null && com.transsion.baseui.util.b.a(context2)) {
            z11 = true;
        }
        w03.t(str2, num2, i12, z11);
    }

    private final List J0(List list, int i11) {
        int z02;
        List list2 = list;
        if (w0().B() && i11 <= (z02 = z0()) && list.size() > z02) {
            a.C0299a.f(lg.a.f27369a, "MovieDetailViewModel", "ForYouFragment 插入推荐帖子", false, 4, (Object) null);
            Subject subject = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
            subject.setSubjectType(Integer.valueOf(com.transsion.moviedetail.adapter.c.I));
            list2.add(z02, subject);
        }
        return list2;
    }

    /* access modifiers changed from: private */
    public final void K0(int i11, long j11) {
        Subject subject;
        boolean z10;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "Foryou", "reportBrowseEvent position:" + i11 + ", duration:" + j11 + " ", false, 4, (Object) null);
        BaseQuickAdapter baseQuickAdapter = this.f55888h;
        if (baseQuickAdapter != null && (subject = (Subject) baseQuickAdapter.getItem(i11)) != null) {
            Integer subjectType = subject.getSubjectType();
            if ((subjectType == null || subjectType.intValue() != -9901) && this.f55884d.add(subject.getSubjectId())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("item_type", "subject");
                linkedHashMap.put("opt_type", "");
                String subjectId = subject.getSubjectId();
                if (subjectId == null) {
                    subjectId = "";
                }
                linkedHashMap.put("subject_id", subjectId);
                linkedHashMap.put("group_id", "");
                String ops = subject.getOps();
                if (ops == null) {
                    ops = "";
                }
                linkedHashMap.put("ops", ops);
                Boolean hasResource = subject.getHasResource();
                if (hasResource != null) {
                    z10 = hasResource.booleanValue();
                } else {
                    z10 = false;
                }
                linkedHashMap.put("has_resource", String.valueOf(z10));
                linkedHashMap.put("deeplink", "");
                linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
                linkedHashMap.put("cover", "");
                linkedHashMap.put("browse_duration", String.valueOf(j11));
                linkedHashMap.put("builtin", "0");
                linkedHashMap.put("tab_name", "for_you");
                com.transsion.baselib.helper.a.f52514a.e("subjectdetail", linkedHashMap);
            }
        }
    }

    private final void L0(int i11, Subject subject) {
        boolean z10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "subject");
        linkedHashMap.put("item_type", "subject");
        String str = "";
        linkedHashMap.put("opt_type", str);
        String subjectId = subject.getSubjectId();
        if (subjectId == null) {
            subjectId = str;
        }
        linkedHashMap.put("subject_id", subjectId);
        String ops = subject.getOps();
        if (ops != null) {
            str = ops;
        }
        linkedHashMap.put("ops", str);
        Boolean hasResource = subject.getHasResource();
        if (hasResource != null) {
            z10 = hasResource.booleanValue();
        } else {
            z10 = false;
        }
        linkedHashMap.put("has_resource", String.valueOf(z10));
        linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        linkedHashMap.put("builtin", "0");
        linkedHashMap.put("tab_name", "for_you");
        com.transsion.baselib.helper.a.f52514a.f("subjectdetail", linkedHashMap);
    }

    private final void M0(List list) {
        List<Object> data;
        BaseQuickAdapter baseQuickAdapter;
        r6.f h02;
        List<Object> list2;
        int i11;
        r6.f h03;
        r6.f h04;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null) {
            logViewConfig2.n(this.f55890j);
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            a.C0299a.f(lg.a.f27369a, "MovieDetailViewModel", "ForYouFragment 没有更多数据了，加载更多结束", false, 4, (Object) null);
            BaseQuickAdapter baseQuickAdapter2 = this.f55888h;
            if (!(baseQuickAdapter2 == null || (h02 = baseQuickAdapter2.h0()) == null)) {
                h02.t(false);
            }
            BaseQuickAdapter baseQuickAdapter3 = this.f55888h;
            if (!(baseQuickAdapter3 == null || (data = baseQuickAdapter3.getData()) == null || !data.isEmpty() || (baseQuickAdapter = this.f55888h) == null)) {
                baseQuickAdapter.Y0(getEmptyView(false));
            }
        } else {
            BaseQuickAdapter baseQuickAdapter4 = this.f55888h;
            if (baseQuickAdapter4 == null || (list2 = baseQuickAdapter4.getData()) == null) {
                list2 = CollectionsKt.l();
            }
            Iterable<Subject> iterable = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
            for (Subject subjectId : iterable) {
                arrayList.add(subjectId.getSubjectId());
            }
            Set W0 = CollectionsKt.W0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object next : list) {
                if (!W0.contains(((Subject) next).getSubjectId())) {
                    arrayList2.add(next);
                }
            }
            BaseQuickAdapter baseQuickAdapter5 = this.f55888h;
            if (baseQuickAdapter5 != null) {
                i11 = baseQuickAdapter5.getItemCount();
            } else {
                i11 = 0;
            }
            if (arrayList2.isEmpty() || i11 >= this.f55886f) {
                a.C0299a.f(lg.a.f27369a, "MovieDetailViewModel", "ForYouFragment 全部去重或超出最大上限，加载更多结束 totalCount:" + i11, false, 4, (Object) null);
                BaseQuickAdapter baseQuickAdapter6 = this.f55888h;
                if (!(baseQuickAdapter6 == null || (h03 = baseQuickAdapter6.h0()) == null)) {
                    h03.t(false);
                }
            } else {
                a.C0299a.f(lg.a.f27369a, "MovieDetailViewModel", "ForYouFragment count: " + (arrayList2.size() + i11), false, 4, (Object) null);
                List J0 = J0(CollectionsKt.U0(arrayList2), i11);
                BaseQuickAdapter baseQuickAdapter7 = this.f55888h;
                if (!(baseQuickAdapter7 == null || (h04 = baseQuickAdapter7.h0()) == null)) {
                    h04.s();
                }
                BaseQuickAdapter baseQuickAdapter8 = this.f55888h;
                if (baseQuickAdapter8 != null) {
                    baseQuickAdapter8.q(J0);
                }
                b bVar = this.f55883c;
                if (bVar != null) {
                    bVar.e(J0);
                }
            }
        }
        s0();
        this.f55896p = false;
    }

    private final void initExposureHelper() {
        RecyclerView recyclerView;
        sj.b bVar = new sj.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        f fVar = (f) getMViewBinding();
        if (!(fVar == null || (recyclerView = fVar.f50769b) == null)) {
            recyclerView.addOnScrollListener(bVar);
        }
        this.f55881a = bVar;
    }

    private final void lazyLoadData() {
        String value;
        boolean z10;
        if (getParentFragment() != null) {
            w0().A().j(this, new e(new b(this)));
            boolean z11 = false;
            if (this.f55894n) {
                if (!m.f34545a.e()) {
                    BaseQuickAdapter baseQuickAdapter = this.f55888h;
                    if (baseQuickAdapter != null) {
                        baseQuickAdapter.Y0(getLocalNoNetworkView(false));
                        return;
                    }
                    return;
                }
                MovieDetailViewModel w02 = w0();
                boolean z12 = this.f55895o;
                String str = this.f55892l;
                Integer num = this.f55893m;
                Context context = getContext();
                if (context == null || !com.transsion.baseui.util.b.a(context)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                w02.s(z12, str, num, 0, z10);
            }
            ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), f55880s, false, 2, (Object) null);
            if (!(d11 == null || (value = d11.getValue()) == null)) {
                z11 = Boolean.parseBoolean(value);
            }
            if (z11 && h.f50200a.b() && !this.f55894n && !this.f55895o) {
                Integer num2 = this.f55893m;
                int value2 = SubjectType.TV.getValue();
                if (num2 == null || num2.intValue() != value2) {
                    Integer num3 = this.f55893m;
                    int value3 = SubjectType.MOVIE.getValue();
                    if (num3 == null || num3.intValue() != value3) {
                        return;
                    }
                }
                a.C0299a.f(lg.a.f27369a, "MovieDetailViewModel", "ForYouFragment 请求推荐帖子------", false, 4, (Object) null);
                w0().J();
            }
        }
    }

    private final void localLogPause() {
        sj.b bVar = this.f55881a;
        if (bVar != null) {
            bVar.f();
        }
    }

    private final String pageName() {
        String str = this.f55889i;
        if (str == null) {
            return "";
        }
        return str;
    }

    private final void s0() {
        ViewPropertyAnimator animate;
        ImageView imageView = this.f55882b;
        if (imageView != null && (animate = imageView.animate()) != null) {
            animate.cancel();
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(ForYouFragment forYouFragment, View view) {
        forYouFragment.retryLoadData();
    }

    private final BaseQuickAdapter u0() {
        Integer num = this.f55893m;
        int value = SubjectType.EDUCATION.getValue();
        if (num != null && num.intValue() == value) {
            return new ForYouEduAdapter(new ArrayList());
        }
        String str = this.f55889i;
        if (str == null) {
            str = "subjectdetail";
        }
        return new com.transsion.moviedetail.adapter.c(this, str, z0(), w0(), this.f55891k);
    }

    /* access modifiers changed from: private */
    public static final void v0(ForYouFragment forYouFragment, View view) {
        forYouFragment.retryLoadData();
    }

    private final MovieDetailViewModel w0() {
        return (MovieDetailViewModel) this.f55887g.getValue();
    }

    private final int x0() {
        Integer num = this.f55893m;
        int value = SubjectType.MUSIC.getValue();
        if (num == null || num.intValue() != value) {
            Integer num2 = this.f55893m;
            int value2 = SubjectType.EDUCATION.getValue();
            if (num2 != null && num2.intValue() == value2) {
                return 4;
            }
            return 6;
        }
        return 4;
    }

    private final int y0() {
        String str;
        Integer v11;
        ConfigBean c11 = sm.f.f2508c.a().c("sa_for_you_request_count", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || (v11 = StringsKt.v(str)) == null) {
            return 30;
        }
        return v11.intValue();
    }

    private final int z0() {
        if (this.f55891k == null) {
            return 3;
        }
        Integer num = this.f55893m;
        int value = SubjectType.MUSIC.getValue();
        if (num != null && num.intValue() == value) {
            return 2;
        }
        Integer num2 = this.f55893m;
        int value2 = SubjectType.EDUCATION.getValue();
        if (num2 != null && num2.intValue() == value2) {
            return 2;
        }
        Subject subject = this.f55891k;
        Intrinsics.e(subject);
        LayoutStyle style = subject.getStyle();
        if (style != null) {
            return style.getColNum();
        }
        return 3;
    }

    /* renamed from: A0 */
    public f getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        f c11 = f.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public View getEmptyView(boolean z10) {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_state_view, (ViewGroup) null);
        y a11 = y.a(inflate);
        Intrinsics.g(a11, "bind(...)");
        a11.f50951b.setImageResource(R$mipmap.ic_no_content);
        a11.f50952c.setText(inflate.getResources().getString(R$string.no_content));
        a11.f50953d.setOnClickListener(new c(this));
        Intrinsics.g(inflate, "apply(...)");
        return inflate;
    }

    public View getLocalNoNetworkView(boolean z10) {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_state_view, (ViewGroup) null);
        y a11 = y.a(inflate);
        Intrinsics.g(a11, "bind(...)");
        a11.f50953d.setOnClickListener(new h(this));
        Intrinsics.g(inflate, "apply(...)");
        return inflate;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        initExposureHelper();
    }

    public void initViewData() {
        Serializable serializable;
        Subject subject;
        String str;
        String str2;
        boolean z10;
        String str3;
        HashMap g11;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        hj.b logViewConfig;
        HashMap g12;
        Bundle arguments = getArguments();
        Integer num = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("subject");
        } else {
            serializable = null;
        }
        if (serializable instanceof Subject) {
            subject = (Subject) serializable;
        } else {
            subject = null;
        }
        this.f55891k = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("page_name");
        } else {
            str = null;
        }
        this.f55889i = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("ops");
        } else {
            str2 = null;
        }
        this.f55890j = str2;
        Bundle arguments4 = getArguments();
        boolean z11 = false;
        if (arguments4 != null) {
            z10 = arguments4.getBoolean("isLocalVideo");
        } else {
            z10 = false;
        }
        this.f55894n = z10;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            z11 = arguments5.getBoolean("isOutsideVideo");
        }
        this.f55895o = z11;
        this.f55886f = y0();
        Subject subject2 = this.f55891k;
        if (subject2 != null) {
            str3 = subject2.getSubjectId();
        } else {
            str3 = null;
        }
        this.f55892l = str3;
        Subject subject3 = this.f55891k;
        if (subject3 != null) {
            num = subject3.getSubjectType();
        }
        this.f55893m = num;
        String str4 = this.f55892l;
        if (!(str4 == null || (logViewConfig = getLogViewConfig()) == null || (g12 = logViewConfig.g()) == null)) {
            String str5 = (String) g12.put("subject_id", str4);
        }
        BaseQuickAdapter u02 = u0();
        r6.f h02 = u02.h0();
        h02.C(new ForYouLoadMoreView());
        h02.z(true);
        h02.y(true);
        h02.E(x0());
        h02.D(new e(this));
        u02.w1(new f(this));
        this.f55888h = u02;
        f fVar = (f) getMViewBinding();
        if (!(fVar == null || (recyclerView2 = fVar.f50769b) == null)) {
            recyclerView2.addItemDecoration(new d());
            StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(z0(), 1);
            staggeredGridLayoutManager.f0(2);
            recyclerView2.setLayoutManager(staggeredGridLayoutManager);
            recyclerView2.setAdapter(this.f55888h);
        }
        f fVar2 = (f) getMViewBinding();
        if (!(fVar2 == null || (recyclerView = fVar2.f50769b) == null)) {
            this.f55883c = new b(recyclerView, new g(this));
        }
        C0();
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null && (g11 = logViewConfig2.g()) != null) {
            String str6 = (String) g11.put("subpage_name", "for_you");
        }
    }

    public void initViewModel() {
        w0().I().j(this, new e(new d()));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(pageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        s0();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
                localLogPause();
            } else {
                logResume();
            }
        }
        com.transsion.baseui.activity.k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onPause() {
        super.onPause();
        localLogPause();
        b bVar = this.f55883c;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void onResume() {
        super.onResume();
        b bVar = this.f55883c;
        if (bVar != null) {
            bVar.c();
        }
        if (this.f55897q) {
            this.f55897q = false;
            lazyLoadData();
        }
    }

    public void onScreenChange(boolean z10) {
        if (!isAdded() || isHidden() || !isResumed()) {
            return;
        }
        if (z10) {
            logPause();
            localLogPause();
            return;
        }
        logResume();
    }

    public void retryLoadData() {
        lazyLoadData();
    }
}
