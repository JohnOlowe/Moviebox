package com.transsion.subtitle.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.subtitle.R$drawable;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.bean.SubtitleSearchListBean;
import com.transsion.subtitle.h;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle.view.SubtitleDialogLoadMoreView;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import hj.i;
import hu.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0013\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0006J!\u0010!\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0006J\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010/J#\u00103\u001a\u00020\t2\n\u00102\u001a\u000600j\u0002`12\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0006J\u0017\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b8\u00109J/\u0010>\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010<2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010\u0006J\u000f\u0010A\u001a\u00020\tH\u0002¢\u0006\u0004\bA\u0010\u0006J\u0017\u0010B\u001a\u00020\t2\u0006\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010'J%\u0010F\u001a\b\u0012\u0004\u0012\u00020\b0C2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010CH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010\u0006J\u000f\u0010J\u001a\u00020\tH\u0002¢\u0006\u0004\bJ\u0010\u0006J%\u0010M\u001a\u00020\t2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\b0C2\u0006\u0010L\u001a\u00020\u001dH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\t2\u0006\u0010O\u001a\u00020\u001dH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\tH\u0002¢\u0006\u0004\bR\u0010\u0006J\u000f\u0010S\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010\u0006J\u000f\u0010T\u001a\u00020\tH\u0002¢\u0006\u0004\bT\u0010\u0006J\u0017\u0010W\u001a\u00020\u00102\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u00102\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bY\u0010XJ\u0017\u0010Z\u001a\u00020\u00102\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bZ\u0010XJ)\u0010]\u001a\u00020\u00102\u0006\u0010V\u001a\u00020U2\u0006\u0010[\u001a\u00020\u001a2\b\b\u0002\u0010\\\u001a\u00020\u001dH\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\t2\u0006\u0010_\u001a\u00020\bH\u0002¢\u0006\u0004\b`\u0010'J\u001f\u0010c\u001a\u00020\t2\u0006\u0010a\u001a\u00020\u001d2\u0006\u0010b\u001a\u00020(H\u0002¢\u0006\u0004\bc\u0010dR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010o\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010t\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010sR\u0016\u0010v\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010nR\u001c\u0010y\u001a\b\u0012\u0004\u0012\u00020<0w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010xR\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u00107\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010nR\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R&\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020(0\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/subtitle/fragment/SubtitleSearchResultListFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lfu/b;", "Lcom/transsion/subtitle_download/a;", "Lhu/c;", "<init>", "()V", "Lkotlin/Function1;", "Leu/a;", "", "callback", "U0", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "T0", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "E0", "(Landroid/view/LayoutInflater;)Lfu/b;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "initListener", "initViewData", "initViewModel", "lazyLoadData", "loadDefaultData", "bean", "g", "(Leu/a;)V", "", "progress", "Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;", "dbBean", "onDownloading", "(ILcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "onComplete", "(Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onFail", "(Ljava/lang/Exception;Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "onDestroy", "retryLoadData", "searchName", "Q0", "(Ljava/lang/String;)V", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "Lcom/transsion/baselib/db/download/SubtitleLanguageMapBean;", "languageBean", "S0", "(Lcom/transsion/baselib/db/download/DownloadBean;Lcom/transsion/baselib/db/download/SubtitleLanguageMapBean;Ljava/lang/String;)V", "K0", "w0", "Y0", "", "Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "items", "F0", "(Ljava/util/List;)Ljava/util/List;", "loadData", "P0", "loadMore", "list", "hasMore", "Z0", "(Ljava/util/List;Z)V", "show", "W0", "(Z)V", "X0", "showEmpty", "V0", "Landroid/content/Context;", "context", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "D0", "C0", "desText", "showLeftBtn", "y0", "(Landroid/content/Context;Ljava/lang/String;Z)Landroid/view/View;", "item", "x0", "isSuccess", "type", "R0", "(ZI)V", "Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;", "a", "Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;", "viewModel", "Lcom/transsion/subtitle/adapter/c;", "b", "Lcom/transsion/subtitle/adapter/c;", "resultAdapter", "c", "Ljava/lang/String;", "nextPage", "d", "pageName", "Lcom/transsion/subtitle/fragment/i;", "Lcom/transsion/subtitle/fragment/i;", "keyword", "f", "languages", "", "Ljava/util/List;", "languageList", "h", "Lcom/transsion/baselib/db/download/DownloadBean;", "i", "j", "Lcom/transsion/baselib/db/download/SubtitleLanguageMapBean;", "k", "Leu/a;", "currentSelectItem", "", "l", "Ljava/util/Map;", "curDownloadedMap", "m", "I", "currentSelectPosition", "n", "Lkotlin/jvm/functions/Function1;", "selectSubtitleCallback", "o", "Lkotlin/jvm/functions/Function0;", "onGetDataResultCallback", "p", "Z", "hasSubDownloading", "q", "isOpenSubtitle", "r", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleSearchResultListFragment extends LazyFragment<fu.b> implements com.transsion.subtitle_download.a, hu.c {

    /* renamed from: r  reason: collision with root package name */
    public static final a f66966r = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private SubtitleDownloadViewModel f66967a;

    /* renamed from: b  reason: collision with root package name */
    private com.transsion.subtitle.adapter.c f66968b;

    /* renamed from: c  reason: collision with root package name */
    private String f66969c = "1";

    /* renamed from: d  reason: collision with root package name */
    private String f66970d;

    /* renamed from: e  reason: collision with root package name */
    private i f66971e;

    /* renamed from: f  reason: collision with root package name */
    private String f66972f = "";

    /* renamed from: g  reason: collision with root package name */
    private List f66973g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private DownloadBean f66974h;

    /* renamed from: i  reason: collision with root package name */
    private String f66975i;

    /* renamed from: j  reason: collision with root package name */
    private SubtitleLanguageMapBean f66976j;

    /* renamed from: k  reason: collision with root package name */
    private eu.a f66977k;

    /* renamed from: l  reason: collision with root package name */
    private Map f66978l = new LinkedHashMap();

    /* renamed from: m  reason: collision with root package name */
    private int f66979m = -1;

    /* renamed from: n  reason: collision with root package name */
    private Function1 f66980n;

    /* renamed from: o  reason: collision with root package name */
    private Function0 f66981o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f66982p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f66983q = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubtitleSearchResultListFragment a(DownloadBean downloadBean, SubtitleLanguageMapBean subtitleLanguageMapBean, String str, String str2) {
            SubtitleSearchResultListFragment subtitleSearchResultListFragment = new SubtitleSearchResultListFragment();
            subtitleSearchResultListFragment.S0(downloadBean, subtitleLanguageMapBean, str);
            subtitleSearchResultListFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("KEY_PAGE_NAME", str2)));
            return subtitleSearchResultListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleSearchResultListFragment f66984a;

        b(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
            this.f66984a = subtitleSearchResultListFragment;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0 && !recyclerView.canScrollVertically(1)) {
                this.f66984a.K0();
            }
        }
    }

    /* compiled from: source */
    public static final class c extends DiffUtil.e {
        c() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(eu.a aVar, eu.a aVar2) {
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            if (!Intrinsics.c(aVar.b().getId(), aVar2.b().getId()) || !Intrinsics.c(aVar.b().getUrl(), aVar2.b().getUrl()) || aVar.b().getStatus() != aVar2.b().getStatus()) {
                return false;
            }
            return true;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(eu.a aVar, eu.a aVar2) {
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            return Intrinsics.c(aVar.b().getUrl(), aVar2.b().getUrl());
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66985a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66985a = function1;
        }

        public final Function a() {
            return this.f66985a;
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
            this.f66985a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, DefaultView defaultView, View view) {
        subtitleSearchResultListFragment.W0(true);
        subtitleSearchResultListFragment.loadData();
        defaultView.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void B0(DefaultView defaultView, View view) {
        try {
            Result.Companion companion = Result.Companion;
            NetworkUtils.v();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final View C0(Context context) {
        String string = context.getString(R$string.subtitle_load_failed);
        Intrinsics.g(string, "getString(...)");
        return z0(this, context, string, false, 4, (Object) null);
    }

    private final View D0(Context context) {
        String string = context.getString(com.tn.lib.widget.R$string.no_network_title);
        Intrinsics.g(string, "getString(...)");
        return y0(context, string, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x016c  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0182  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x01e1  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x01fa  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x01ff  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0217 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0130  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List F0(java.util.List r40) {
        /*
            r39 = this;
            r0 = r39
            if (r40 != 0) goto L_0x000a
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            return r1
        L_0x000a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.transsion.baselib.db.download.DownloadBean r2 = r0.f66974h
            if (r2 == 0) goto L_0x0018
            java.lang.String r2 = r2.getSubjectId()
            goto L_0x0019
        L_0x0018:
            r2 = 0
        L_0x0019:
            if (r2 == 0) goto L_0x002d
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0022
            goto L_0x002d
        L_0x0022:
            com.transsion.baselib.db.download.DownloadBean r2 = r0.f66974h
            if (r2 == 0) goto L_0x002b
            java.lang.String r2 = r2.getSubjectId()
            goto L_0x0035
        L_0x002b:
            r2 = 0
            goto L_0x0035
        L_0x002d:
            com.transsion.baselib.db.download.DownloadBean r2 = r0.f66974h
            if (r2 == 0) goto L_0x002b
            java.lang.String r2 = r2.getResourceId()
        L_0x0035:
            com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel r4 = r0.f66967a
            if (r4 == 0) goto L_0x0047
            androidx.lifecycle.b0 r4 = r4.m()
            if (r4 == 0) goto L_0x0047
            java.lang.Object r4 = r4.f()
            java.util.Map r4 = (java.util.Map) r4
            r15 = r4
            goto L_0x0048
        L_0x0047:
            r15 = 0
        L_0x0048:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            r33 = 2
            r14 = 1
            if (r4 == 0) goto L_0x0059
            boolean r4 = r4.isUGCVideo()
            if (r4 != r14) goto L_0x0059
            r4 = 4
            r34 = r4
            goto L_0x0068
        L_0x0059:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x0066
            boolean r4 = r4.isStream()
            if (r4 != r14) goto L_0x0066
            r34 = r33
            goto L_0x0068
        L_0x0066:
            r34 = r14
        L_0x0068:
            r4 = r40
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r35 = r4.iterator()
        L_0x0070:
            boolean r4 = r35.hasNext()
            if (r4 == 0) goto L_0x021f
            java.lang.Object r4 = r35.next()
            r36 = r4
            com.transsion.moviedetailapi.bean.SubtitleItem r36 = (com.transsion.moviedetailapi.bean.SubtitleItem) r36
            java.lang.String r4 = r36.getId()
            java.lang.String r5 = ""
            if (r4 != 0) goto L_0x0088
            r6 = r5
            goto L_0x0089
        L_0x0088:
            r6 = r4
        L_0x0089:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x0096
            java.lang.String r4 = r4.getSubtitleResId()
            if (r4 != 0) goto L_0x0094
            goto L_0x0096
        L_0x0094:
            r7 = r4
            goto L_0x00a0
        L_0x0096:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x009f
            java.lang.String r4 = r4.getPostIdNotNull()
            goto L_0x0094
        L_0x009f:
            r7 = r5
        L_0x00a0:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x00b8
            boolean r4 = r4.isOutside()
            if (r4 != r14) goto L_0x00b8
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x00b5
            java.lang.String r4 = r4.getPostIdNotNull()
        L_0x00b2:
            r16 = r4
            goto L_0x00cb
        L_0x00b5:
            r16 = 0
            goto L_0x00cb
        L_0x00b8:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x00c2
            java.lang.String r4 = r4.getPostId()
            if (r4 != 0) goto L_0x00b2
        L_0x00c2:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x00b5
            java.lang.String r4 = r4.getResourceId()
            goto L_0x00b2
        L_0x00cb:
            java.lang.String r4 = r36.getUrl()
            if (r4 != 0) goto L_0x00d3
            r10 = r5
            goto L_0x00d4
        L_0x00d3:
            r10 = r4
        L_0x00d4:
            if (r15 == 0) goto L_0x00fc
            java.lang.String r4 = r36.getId()
            boolean r4 = r15.containsKey(r4)
            if (r4 != r14) goto L_0x00fc
            java.lang.String r4 = r36.getId()
            java.lang.Object r4 = r15.get(r4)
            eu.a r4 = (eu.a) r4
            if (r4 == 0) goto L_0x00fc
            com.transsion.subtitle_download.db.SubtitleDownloadTable r4 = r4.b()
            if (r4 == 0) goto L_0x00fc
            java.lang.String r4 = r4.getPath()
            if (r4 != 0) goto L_0x00f9
            goto L_0x00fc
        L_0x00f9:
            r24 = r4
            goto L_0x00fe
        L_0x00fc:
            r24 = r5
        L_0x00fe:
            java.lang.String r8 = r36.getLan()
            java.lang.String r4 = r36.getLanName()
            if (r4 != 0) goto L_0x010a
            r9 = r5
            goto L_0x010b
        L_0x010a:
            r9 = r4
        L_0x010b:
            java.lang.String r17 = r36.getName()
            java.lang.Long r11 = r36.getSize()
            java.lang.Integer r4 = r36.getEpisode()
            r12 = 0
            if (r4 == 0) goto L_0x0121
            int r4 = r4.intValue()
            r18 = r4
            goto L_0x0123
        L_0x0121:
            r18 = r12
        L_0x0123:
            java.lang.Integer r4 = r36.getSeason()
            if (r4 == 0) goto L_0x0130
            int r4 = r4.intValue()
            r19 = r4
            goto L_0x0132
        L_0x0130:
            r19 = r12
        L_0x0132:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x0140
            java.lang.String r4 = r4.getSubjectName()
            if (r4 != 0) goto L_0x013d
            goto L_0x0140
        L_0x013d:
            r21 = r4
            goto L_0x014e
        L_0x0140:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x0149
            java.lang.String r4 = r4.getName()
            goto L_0x014a
        L_0x0149:
            r4 = 0
        L_0x014a:
            if (r4 != 0) goto L_0x013d
            r21 = r5
        L_0x014e:
            if (r15 == 0) goto L_0x0173
            java.lang.String r4 = r36.getId()
            boolean r4 = r15.containsKey(r4)
            if (r4 != r14) goto L_0x0173
            java.lang.String r4 = r36.getId()
            java.lang.Object r4 = r15.get(r4)
            eu.a r4 = (eu.a) r4
            if (r4 == 0) goto L_0x0173
            com.transsion.subtitle_download.db.SubtitleDownloadTable r4 = r4.b()
            if (r4 == 0) goto L_0x0173
            int r4 = r4.getStatus()
            r22 = r4
            goto L_0x0175
        L_0x0173:
            r22 = r12
        L_0x0175:
            java.lang.Integer r4 = r36.getType()
            if (r4 == 0) goto L_0x0182
            int r4 = r4.intValue()
            r28 = r4
            goto L_0x0184
        L_0x0182:
            r28 = r33
        L_0x0184:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x018f
            java.lang.String r4 = r4.getUgcVideoId()
            r29 = r4
            goto L_0x0191
        L_0x018f:
            r29 = 0
        L_0x0191:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x019c
            java.lang.String r4 = r4.getUgcVideoCollectionId()
            r30 = r4
            goto L_0x019e
        L_0x019c:
            r30 = 0
        L_0x019e:
            com.transsion.baselib.db.download.DownloadBean r4 = r0.f66974h
            if (r4 == 0) goto L_0x01a9
            java.lang.String r4 = r4.getOps()
            r37 = r4
            goto L_0x01ab
        L_0x01a9:
            r37 = 0
        L_0x01ab:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = new com.transsion.subtitle_download.db.SubtitleDownloadTable
            r4 = r5
            r31 = 7635328(0x748180, float:1.0699373E-38)
            r32 = 0
            r12 = 0
            r13 = 0
            r20 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r3 = r5
            r5 = r6
            r6 = r34
            r14 = r28
            r38 = r15
            r15 = r16
            r16 = r17
            r17 = r2
            r28 = r29
            r29 = r30
            r30 = r37
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            eu.a r4 = new eu.a
            r4.<init>(r3)
            boolean r3 = r36.isOpenSubNewApi()
            if (r3 == 0) goto L_0x01ed
            java.lang.String r3 = r36.getFileId()
            r4.i(r3)
            r3 = 1
            r4.j(r3)
            goto L_0x01ee
        L_0x01ed:
            r3 = 1
        L_0x01ee:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r4.b()
            java.lang.String r5 = r5.getId()
            com.transsion.baselib.db.download.DownloadBean r6 = r0.f66974h
            if (r6 == 0) goto L_0x01ff
            java.lang.String r6 = r6.getSubtitleSelectId()
            goto L_0x0200
        L_0x01ff:
            r6 = 0
        L_0x0200:
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            r4.l(r5)
            boolean r5 = r4.f()
            if (r5 == 0) goto L_0x0217
            java.util.Map r5 = r0.f66978l
            r6 = -1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.put(r4, r6)
        L_0x0217:
            r1.add(r4)
            r14 = r3
            r15 = r38
            goto L_0x0070
        L_0x021f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.fragment.SubtitleSearchResultListFragment.F0(java.util.List):java.util.List");
    }

    /* access modifiers changed from: private */
    public static final void G0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        subtitleSearchResultListFragment.K0();
    }

    /* access modifiers changed from: private */
    public static final void H0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        com.transsion.subtitle.adapter.c cVar;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.subtitle.bean.VideoSubtitleBean");
        eu.a aVar = (eu.a) item;
        if (aVar.b().getStatus() != 2) {
            if (!aVar.d() && subtitleSearchResultListFragment.f66982p) {
                uh.b.f35468a.d(R$string.subtitle_is_downloading);
            } else if (!aVar.f()) {
                aVar.l(true);
                if (subtitleSearchResultListFragment.f66979m != i11) {
                    eu.a aVar2 = subtitleSearchResultListFragment.f66977k;
                    if (aVar2 != null) {
                        aVar2.l(false);
                    }
                    int i12 = subtitleSearchResultListFragment.f66979m;
                    if (i12 >= 0 && (cVar = subtitleSearchResultListFragment.f66968b) != null) {
                        cVar.notifyItemChanged(i12, subtitleSearchResultListFragment.f66977k);
                    }
                    String str = subtitleSearchResultListFragment.f66970d;
                    if (str == null) {
                        str = "";
                    }
                    aVar.k(str);
                    subtitleSearchResultListFragment.f66977k = aVar;
                    subtitleSearchResultListFragment.f66979m = i11;
                    com.transsion.subtitle.adapter.c cVar2 = subtitleSearchResultListFragment.f66968b;
                    if (cVar2 != null) {
                        cVar2.notifyItemChanged(i11, aVar);
                    }
                    a.C0299a aVar3 = lg.a.f27369a;
                    String name = aVar.b().getName();
                    int status = aVar.b().getStatus();
                    a.C0299a.f(aVar3, "ORSubtitle_search", "select item = " + name + ", position = " + i11 + "， status:" + status, false, 4, (Object) null);
                    if (aVar.d()) {
                        Function1 function1 = subtitleSearchResultListFragment.f66980n;
                        if (function1 != null) {
                            function1.invoke(aVar);
                            return;
                        }
                        return;
                    }
                    aVar.b().setStatus(2);
                    String id2 = aVar.b().getId();
                    String name2 = aVar.b().getName();
                    boolean e11 = aVar.e();
                    a.C0299a.r(aVar3, "ORSubtitle_search", new String[]{"itemClick, resourceId:" + id2 + ", name:" + name2 + " index:" + i11 + ", isOpenSubNewApi:" + e11}, false, 4, (Object) null);
                    subtitleSearchResultListFragment.f66978l.put(aVar, Integer.valueOf(i11));
                    subtitleSearchResultListFragment.x0(aVar);
                    return;
                }
                subtitleSearchResultListFragment.f66979m = -1;
                subtitleSearchResultListFragment.f66977k = null;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit I0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleSearchListBean subtitleSearchListBean) {
        boolean z10;
        String str;
        Boolean hasMore;
        f h02;
        f h03;
        com.transsion.subtitle.adapter.c cVar;
        f h04;
        List<Object> data;
        boolean z11 = false;
        subtitleSearchResultListFragment.W0(false);
        Function0 function0 = subtitleSearchResultListFragment.f66981o;
        if (function0 != null) {
            function0.invoke();
        }
        if (subtitleSearchListBean == null || subtitleSearchListBean.getSearchType() != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        subtitleSearchResultListFragment.f66983q = z10;
        if (subtitleSearchListBean == null || !subtitleSearchListBean.isRefresh()) {
            subtitleSearchResultListFragment.R0(false, 2);
        } else {
            subtitleSearchResultListFragment.R0(true, subtitleSearchListBean.getSearchType());
        }
        if (subtitleSearchListBean == null) {
            com.transsion.subtitle.adapter.c cVar2 = subtitleSearchResultListFragment.f66968b;
            if (cVar2 == null || (data = cVar2.getData()) == null || data.size() != 0) {
                com.transsion.subtitle.adapter.c cVar3 = subtitleSearchResultListFragment.f66968b;
                if (!(cVar3 == null || (h03 = cVar3.h0()) == null || !h03.r() || (cVar = subtitleSearchResultListFragment.f66968b) == null || (h04 = cVar.h0()) == null)) {
                    h04.v();
                }
                com.transsion.subtitle.adapter.c cVar4 = subtitleSearchResultListFragment.f66968b;
                if (!(cVar4 == null || (h02 = cVar4.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
            } else if (m.f34545a.e()) {
                subtitleSearchResultListFragment.V0();
            } else {
                subtitleSearchResultListFragment.X0();
            }
            return Unit.f74408a;
        }
        Pager pager = subtitleSearchListBean.getPager();
        if (pager == null || (str = pager.getNextPage()) == null) {
            str = "1";
        }
        subtitleSearchResultListFragment.f66969c = str;
        List F0 = subtitleSearchResultListFragment.F0(subtitleSearchListBean.getItems());
        Pager pager2 = subtitleSearchListBean.getPager();
        if (!(pager2 == null || (hasMore = pager2.getHasMore()) == null)) {
            z11 = hasMore.booleanValue();
        }
        subtitleSearchResultListFragment.Z0(F0, z11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, eu.a aVar) {
        if (aVar != null) {
            String url = aVar.b().getUrl();
            if (url == null || url.length() == 0) {
                aVar.b().setStatus(6);
                subtitleSearchResultListFragment.Y0(aVar);
            } else {
                subtitleSearchResultListFragment.x0(aVar);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void K0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        f h02;
        f h03;
        if (!this.f66983q) {
            com.transsion.subtitle.adapter.c cVar = this.f66968b;
            if (cVar != null && (h03 = cVar.h0()) != null && h03.r()) {
                return;
            }
            if (m.f34545a.e()) {
                com.transsion.subtitle.adapter.c cVar2 = this.f66968b;
                if (!(cVar2 == null || (h02 = cVar2.h0()) == null)) {
                    h02.w();
                }
                fu.b bVar = (fu.b) getMViewBinding();
                if (bVar != null && (recyclerView2 = bVar.f73096d) != null) {
                    recyclerView2.postDelayed(new n(this), 300);
                    return;
                }
                return;
            }
            uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
            fu.b bVar2 = (fu.b) getMViewBinding();
            if (bVar2 != null && (recyclerView = bVar2.f73096d) != null) {
                recyclerView.postDelayed(new o(this), 500);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        subtitleSearchResultListFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void M0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        f h02;
        com.transsion.subtitle.adapter.c cVar = subtitleSearchResultListFragment.f66968b;
        if (cVar != null && (h02 = cVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        List<Object> data;
        String str;
        Object obj;
        com.transsion.subtitle.adapter.c cVar = subtitleSearchResultListFragment.f66968b;
        if (cVar != null && (data = cVar.getData()) != null) {
            Iterator it = data.iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((eu.a) obj).b().getId(), subtitleDownloadTable.getId())) {
                    break;
                }
            }
            eu.a aVar = (eu.a) obj;
            if (aVar != null) {
                aVar.h(subtitleDownloadTable);
                a.C0299a aVar2 = lg.a.f27369a;
                String a11 = com.transsion.baselib.report.a.f52567a.a();
                DownloadBean downloadBean = subtitleSearchResultListFragment.f66974h;
                if (downloadBean != null) {
                    str = downloadBean.getTotalTitleName();
                }
                boolean z10 = true;
                aVar2.c(a11, "搜索字幕下载成功，name = " + str + ", subtype = " + aVar.b().getType() + ", download subtitleName = " + aVar.b().getSubtitleName() + ", lan = " + aVar.b().getLan() + "~", true);
                com.transsion.subtitle.adapter.c cVar2 = subtitleSearchResultListFragment.f66968b;
                Intrinsics.e(cVar2);
                if (cVar2.getData().indexOf(aVar) != subtitleSearchResultListFragment.f66979m) {
                    z10 = false;
                }
                aVar.l(z10);
                subtitleSearchResultListFragment.Y0(aVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        List<Object> data;
        Object obj;
        subtitleSearchResultListFragment.f66979m = -1;
        String str = null;
        subtitleSearchResultListFragment.f66977k = null;
        com.transsion.subtitle.adapter.c cVar = subtitleSearchResultListFragment.f66968b;
        if (cVar != null && (data = cVar.getData()) != null) {
            Iterator it = data.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((eu.a) obj).b().getId(), subtitleDownloadTable.getId())) {
                    break;
                }
            }
            eu.a aVar = (eu.a) obj;
            if (aVar != null) {
                aVar.h(subtitleDownloadTable);
                a.C0299a aVar2 = lg.a.f27369a;
                String a11 = com.transsion.baselib.report.a.f52567a.a();
                DownloadBean downloadBean = subtitleSearchResultListFragment.f66974h;
                if (downloadBean != null) {
                    str = downloadBean.getTotalTitleName();
                }
                aVar2.x(a11, "搜索字幕下载失败TnT，name = " + str + ", subtype = " + aVar.b().getType() + ", download subtitleName = " + aVar.b().getSubtitleName() + ", lan = " + aVar.b().getLan() + "~ , url：" + aVar.b().getUrl(), true);
                subtitleSearchResultListFragment.Y0(aVar);
            }
        }
    }

    private final void P0() {
        this.f66969c = "1";
        com.transsion.subtitle.adapter.c cVar = this.f66968b;
        if (cVar != null) {
            cVar.n1(CollectionsKt.l());
        }
        if (!m.f34545a.e()) {
            X0();
            return;
        }
        W0(true);
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.f66967a;
        if (subtitleDownloadViewModel != null) {
            SubtitleDownloadViewModel.u(subtitleDownloadViewModel, this.f66971e, this.f66972f, this.f66973g, this.f66974h, this.f66969c, 0, 32, (Object) null);
        }
    }

    private final void R0(boolean z10, int i11) {
        DownloadBean downloadBean;
        SubtitleLanguageMapBean subtitleLanguageMapBean;
        String lan;
        String str;
        String str2 = this.f66970d;
        if (str2 != null && (downloadBean = this.f66974h) != null && (subtitleLanguageMapBean = this.f66976j) != null && (lan = subtitleLanguageMapBean.getLan()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z10) {
                str = "1";
            } else {
                str = "0";
            }
            linkedHashMap.put("result", str);
            linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(i11));
            linkedHashMap.put("lan", lan);
            String resourceId = downloadBean.getResourceId();
            String str3 = "";
            if (resourceId == null) {
                resourceId = str3;
            }
            linkedHashMap.put("resource_id", resourceId);
            String subjectId = downloadBean.getSubjectId();
            if (subjectId != null) {
                str3 = subjectId;
            }
            linkedHashMap.put("subject_id", str3);
            if (downloadBean.getEp() > 0) {
                linkedHashMap.put("ep", String.valueOf(downloadBean.getEp()));
            }
            if (downloadBean.getSe() > 0) {
                linkedHashMap.put("se", String.valueOf(downloadBean.getSe()));
            }
            i.f61672a.s(str2, "subtitle_search", linkedHashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void S0(DownloadBean downloadBean, SubtitleLanguageMapBean subtitleLanguageMapBean, String str) {
        this.f66974h = downloadBean;
        this.f66975i = str;
        if (subtitleLanguageMapBean != null) {
            this.f66976j = subtitleLanguageMapBean;
            this.f66972f = subtitleLanguageMapBean.getLan();
            this.f66973g.add(subtitleLanguageMapBean);
        }
    }

    private final void V0() {
        Context context = getContext();
        if (context != null) {
            a.C0299a.f(lg.a.f27369a, "ORSubtitle_search", "showFail~", false, 4, (Object) null);
            W0(false);
            com.transsion.subtitle.adapter.c cVar = this.f66968b;
            if (cVar != null) {
                cVar.Y0(C0(context));
            }
        }
    }

    private final void W0(boolean z10) {
        LinearLayoutCompat linearLayoutCompat;
        int i11;
        fu.b bVar = (fu.b) getMViewBinding();
        if (bVar != null && (linearLayoutCompat = bVar.f73095c) != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            linearLayoutCompat.setVisibility(i11);
        }
    }

    private final void X0() {
        Context context = getContext();
        if (context != null) {
            a.C0299a.f(lg.a.f27369a, "ORSubtitle_search", "showNotNet~", false, 4, (Object) null);
            W0(false);
            com.transsion.subtitle.adapter.c cVar = this.f66968b;
            if (cVar != null) {
                cVar.Y0(D0(context));
            }
        }
    }

    private final void Y0(eu.a aVar) {
        int indexOf;
        com.transsion.subtitle.adapter.c cVar;
        com.transsion.subtitle.adapter.c cVar2 = this.f66968b;
        if (cVar2 != null && (indexOf = cVar2.getData().indexOf(aVar)) >= 0 && isAdded() && (cVar = this.f66968b) != null) {
            cVar.notifyItemChanged(indexOf, aVar);
        }
    }

    private final void Z0(List list, boolean z10) {
        List<Object> list2;
        f h02;
        f h03;
        com.transsion.subtitle.adapter.c cVar;
        f h04;
        List<Object> data;
        f h05;
        f h06;
        com.transsion.subtitle.adapter.c cVar2;
        f h07;
        f h08;
        List<Object> data2;
        if (list.isEmpty()) {
            com.transsion.subtitle.adapter.c cVar3 = this.f66968b;
            if (!(cVar3 == null || (data2 = cVar3.getData()) == null || data2.size() != 0)) {
                if (m.f34545a.e()) {
                    showEmpty();
                } else {
                    X0();
                }
            }
            com.transsion.subtitle.adapter.c cVar4 = this.f66968b;
            if (cVar4 != null && (h08 = cVar4.h0()) != null) {
                f.u(h08, false, 1, (Object) null);
                return;
            }
            return;
        }
        com.transsion.subtitle.adapter.c cVar5 = this.f66968b;
        if (cVar5 == null || (data = cVar5.getData()) == null || !data.isEmpty()) {
            com.transsion.subtitle.adapter.c cVar6 = this.f66968b;
            if (cVar6 == null || (list2 = cVar6.getData()) == null) {
                list2 = CollectionsKt.l();
            }
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                eu.a aVar = (eu.a) next;
                Iterable iterable = list2;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.c(aVar.b().getUrl(), ((eu.a) it.next()).b().getUrl())) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                arrayList.add(next);
            }
            if (arrayList.isEmpty()) {
                a.C0299a.f(lg.a.f27369a, "ORSubtitle_search", "全部去重了~", false, 4, (Object) null);
                return;
            }
            com.transsion.subtitle.adapter.c cVar7 = this.f66968b;
            if (cVar7 != null) {
                cVar7.q(arrayList);
            }
            if (z10) {
                com.transsion.subtitle.adapter.c cVar8 = this.f66968b;
                if (cVar8 != null && (h03 = cVar8.h0()) != null && h03.r() && (cVar = this.f66968b) != null && (h04 = cVar.h0()) != null) {
                    h04.s();
                    return;
                }
                return;
            }
            com.transsion.subtitle.adapter.c cVar9 = this.f66968b;
            if (cVar9 != null && (h02 = cVar9.h0()) != null) {
                f.u(h02, false, 1, (Object) null);
                return;
            }
            return;
        }
        com.transsion.subtitle.adapter.c cVar10 = this.f66968b;
        if (cVar10 != null) {
            cVar10.n1(list);
        }
        if (z10) {
            com.transsion.subtitle.adapter.c cVar11 = this.f66968b;
            if (cVar11 != null && (h06 = cVar11.h0()) != null && h06.r() && (cVar2 = this.f66968b) != null && (h07 = cVar2.h0()) != null) {
                h07.s();
                return;
            }
            return;
        }
        com.transsion.subtitle.adapter.c cVar12 = this.f66968b;
        if (cVar12 != null && (h05 = cVar12.h0()) != null) {
            f.u(h05, false, 1, (Object) null);
        }
    }

    private final View getEmptyView(Context context) {
        String string = context.getString(R$string.subtitle_no_subtitles_found);
        Intrinsics.g(string, "getString(...)");
        return z0(this, context, string, false, 4, (Object) null);
    }

    private final void loadData() {
        if (!m.f34545a.e()) {
            X0();
            return;
        }
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.f66967a;
        if (subtitleDownloadViewModel != null) {
            SubtitleDownloadViewModel.u(subtitleDownloadViewModel, this.f66971e, this.f66972f, this.f66973g, this.f66974h, this.f66969c, 0, 32, (Object) null);
        }
    }

    private final void loadMore() {
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.f66967a;
        if (subtitleDownloadViewModel != null) {
            SubtitleDownloadViewModel.u(subtitleDownloadViewModel, this.f66971e, this.f66972f, this.f66973g, this.f66974h, this.f66969c, 0, 32, (Object) null);
        }
    }

    private final void showEmpty() {
        Context context = getContext();
        if (context != null) {
            a.C0299a.f(lg.a.f27369a, "ORSubtitle_search", "showEmpty~", false, 4, (Object) null);
            W0(false);
            com.transsion.subtitle.adapter.c cVar = this.f66968b;
            if (cVar != null) {
                cVar.Y0(getEmptyView(context));
            }
        }
    }

    private final void w0() {
        h.a aVar = h.f2110a;
        aVar.b().b(this);
        aVar.b().d(this);
    }

    private final void x0(eu.a aVar) {
        String str;
        String url;
        if (!aVar.e() || !((url = aVar.b().getUrl()) == null || url.length() == 0)) {
            this.f66982p = true;
            a.C0299a aVar2 = lg.a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            DownloadBean downloadBean = this.f66974h;
            if (downloadBean != null) {
                str = downloadBean.getTotalTitleName();
            } else {
                str = null;
            }
            int type = aVar.b().getType();
            String subtitleName = aVar.b().getSubtitleName();
            String id2 = aVar.b().getId();
            aVar2.c(a11, "搜索下载字幕，name = " + str + ", subtype = " + type + ", download subtitleName = " + subtitleName + ", subResourceId = " + id2 + "~", true);
            aVar.b().setSetImmediately(true);
            h.f2110a.b().j(aVar);
            return;
        }
        lg.a.f27369a.c(com.transsion.baselib.report.a.f52567a.a(), "搜索下载字幕，是opensubtitle 新api，需要先请求才能下载", true);
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.f66967a;
        if (subtitleDownloadViewModel != null) {
            subtitleDownloadViewModel.k(aVar);
        }
    }

    private final View y0(Context context, String str, boolean z10) {
        int i11;
        DefaultView defaultView = new DefaultView(context, DefaultView.ModelStyle.MODEL_STYLE_NIGHT);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_DES_BTN);
        defaultView.setDescText(str);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_NO_IMAGE);
        defaultView.setBtnVisibility(0);
        String string = context.getString(com.transsion.baseui.R$string.retry_text);
        Intrinsics.g(string, "getString(...)");
        defaultView.setBtnText(string);
        defaultView.setTipOperationVisibility(8);
        defaultView.setBtnBg(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.post_detail_shape_subtitle_empty_btn_bg));
        defaultView.setBtnTextColor(-1);
        defaultView.setBackgroundColor(0);
        defaultView.setBtnClickListener(new p(this, defaultView));
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        defaultView.setLeftBtnVisibility(i11);
        String string2 = context.getString(com.tn.lib.widget.R$string.go_to_setting);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setLeftBtnText(string2);
        defaultView.setLeftBtnBg(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.post_detail_shape_subtitle_empty_btn_bg));
        defaultView.setLeftBtnTextColor(-1);
        defaultView.setLeftBtnClickListener(new q(defaultView));
        defaultView.setTitleViewVisibility(8);
        int a11 = a0.a(16.0f);
        defaultView.setPadding(a11, a0.a(30.0f), a11, 0);
        defaultView.setVisibility(0);
        return defaultView;
    }

    static /* synthetic */ View z0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, Context context, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return subtitleSearchResultListFragment.y0(context, str, z10);
    }

    /* renamed from: E0 */
    public fu.b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        fu.b c11 = fu.b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void J(boolean z10, DownloadBean downloadBean) {
        c.a.a(this, z10, downloadBean);
    }

    public final void Q0(String str) {
        int i11;
        if (str != null && str.length() != 0) {
            this.f66975i = str;
            DownloadBean downloadBean = this.f66974h;
            int i12 = 0;
            if (downloadBean != null) {
                i11 = downloadBean.getSe();
            } else {
                i11 = 0;
            }
            DownloadBean downloadBean2 = this.f66974h;
            if (downloadBean2 != null) {
                i12 = downloadBean2.getEp();
            }
            this.f66971e = new i(str, i11, i12);
            P0();
        }
    }

    public final void T0(Function0 function0) {
        this.f66981o = function0;
    }

    public final void U0(Function1 function1) {
        this.f66980n = function1;
    }

    public void g(eu.a aVar) {
        com.transsion.subtitle.adapter.c cVar;
        List<Object> data;
        Intrinsics.h(aVar, "bean");
        for (Map.Entry entry : this.f66978l.entrySet()) {
            eu.a aVar2 = (eu.a) entry.getKey();
            int intValue = ((Number) entry.getValue()).intValue();
            if (!Intrinsics.c(aVar.b().getId(), aVar2.b().getId())) {
                a.C0299a aVar3 = lg.a.f27369a;
                String id2 = aVar2.b().getId();
                String name = aVar2.b().getName();
                a.C0299a.v(aVar3, "ORSubtitle_search", "subtitleSelected, resourceId = " + id2 + ", name = " + name, false, 4, (Object) null);
                try {
                    Result.Companion companion = Result.Companion;
                    aVar2.l(false);
                    if (intValue < 0) {
                        com.transsion.subtitle.adapter.c cVar2 = this.f66968b;
                        if (cVar2 == null || (data = cVar2.getData()) == null) {
                            intValue = -1;
                        } else {
                            intValue = data.indexOf(aVar2);
                        }
                    }
                    a.C0299a.v(aVar3, "ORSubtitle_search", "subtitleSelected2, index = " + intValue, false, 4, (Object) null);
                    if (intValue >= 0 && (cVar = this.f66968b) != null) {
                        cVar.notifyItemChanged(intValue, aVar2);
                    }
                    Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m1constructorimpl(ResultKt.a(th2));
                }
            }
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initViewData(view, bundle);
        fu.b bVar = (fu.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f73096d) != null) {
            recyclerView.addOnScrollListener(new b(this));
        }
    }

    public void initViewModel() {
        String str;
        int i11;
        b0 l11;
        b0 o11;
        String subtitleResId;
        SubtitleDownloadViewModel subtitleDownloadViewModel = (SubtitleDownloadViewModel) new v0((y0) this).a(SubtitleDownloadViewModel.class);
        DownloadBean downloadBean = this.f66974h;
        if (!(downloadBean == null || (subtitleResId = downloadBean.getSubtitleResId()) == null)) {
            subtitleDownloadViewModel.g(subtitleResId);
        }
        this.f66967a = subtitleDownloadViewModel;
        String str2 = this.f66975i;
        if (str2 == null || str2.length() == 0) {
            str = SubtitleSearchHelper.f2113c.a().e(this.f66974h);
        } else {
            str = this.f66975i;
            Intrinsics.e(str);
        }
        DownloadBean downloadBean2 = this.f66974h;
        int i12 = 0;
        if (downloadBean2 != null) {
            i11 = downloadBean2.getSe();
        } else {
            i11 = 0;
        }
        DownloadBean downloadBean3 = this.f66974h;
        if (downloadBean3 != null) {
            i12 = downloadBean3.getEp();
        }
        this.f66971e = new i(str, i11, i12);
        SubtitleDownloadViewModel subtitleDownloadViewModel2 = this.f66967a;
        if (!(subtitleDownloadViewModel2 == null || (o11 = subtitleDownloadViewModel2.o()) == null)) {
            o11.j(this, new d(new j(this)));
        }
        SubtitleDownloadViewModel subtitleDownloadViewModel3 = this.f66967a;
        if (subtitleDownloadViewModel3 != null && (l11 = subtitleDownloadViewModel3.l()) != null) {
            l11.j(this, new d(new k(this)));
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void lazyLoadData() {
        w0();
        W0(true);
        loadData();
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.f66982p = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new r(this, subtitleDownloadTable));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        h.a aVar = h.f2110a;
        aVar.b().c(this);
        aVar.b().f(this);
    }

    public void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
    }

    public void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.f66982p = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new s(this, subtitleDownloadTable));
        }
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.a(this, subtitleDownloadTable);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.b(this, subtitleDownloadTable);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f66970d = arguments.getString("KEY_PAGE_NAME", "");
        }
    }

    public void retryLoadData() {
        W0(true);
        loadData();
    }

    public void initViewData() {
        RecyclerView recyclerView;
        com.transsion.subtitle.adapter.c cVar = new com.transsion.subtitle.adapter.c(true, new ArrayList());
        cVar.h0().C(new SubtitleDialogLoadMoreView());
        cVar.h0().z(true);
        cVar.h0().y(true);
        cVar.h0().E(2);
        cVar.h0().D(new l(this));
        cVar.R0(new c());
        cVar.w1(new m(this));
        this.f66968b = cVar;
        fu.b bVar = (fu.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f73096d) != null) {
            recyclerView.setAdapter(this.f66968b);
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
        }
    }

    public void initListener() {
    }

    public void loadDefaultData() {
    }
}
