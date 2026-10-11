package com.transsion.audio.fragment;

import ak.k;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import ao.e;
import bj.c;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.audio.adapter.SubjectListAdapter;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.SubjectListViewModel;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.room.api.IAudioApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.bean.DownloadListBean;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import mo.d;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 q2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J)\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J!\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J\u0019\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u0002002\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b2\u00103J!\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b8\u0010/R\u0018\u0010;\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010:R\u0018\u0010B\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010:R\u0018\u0010D\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010:R$\u0010L\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010S\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010NR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010NR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010NR\u0016\u0010Z\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010NR\u001b\u0010`\u001a\u00020[8BX\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001b\u0010e\u001a\u00020a8BX\u0002¢\u0006\f\n\u0004\bb\u0010]\u001a\u0004\bc\u0010dR\u001d\u0010j\u001a\u0004\u0018\u00010f8BX\u0002¢\u0006\f\n\u0004\bg\u0010]\u001a\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010:R\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/transsion/audio/fragment/SubjectListFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lbj/c;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "", "loadMore", "u0", "", "", "page", "perPage", "E0", "(ZII)V", "Lcom/transsnet/downloader/bean/DownloadListBean;", "bean", "I0", "(Lcom/transsnet/downloader/bean/DownloadListBean;)V", "", "subjectId", "subjectType", "y0", "(Ljava/lang/String;I)V", "Lcom/transsion/moviedetailapi/DownloadItem;", "download", "Lcom/transsion/baselib/db/audio/AudioBean;", "item", "H0", "(Lcom/transsion/moviedetailapi/DownloadItem;Lcom/transsion/baselib/db/audio/AudioBean;)V", "Landroid/view/LayoutInflater;", "inflater", "x0", "(Landroid/view/LayoutInflater;)Lbj/c;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "onResume", "onPause", "Lao/e;", "mediaSource", "onPrepare", "(Lao/e;)V", "", "progress", "onProgress", "(JLao/e;)V", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onCompletion", "a", "Ljava/lang/String;", "subjectCover", "Lcom/transsion/audio/adapter/SubjectListAdapter;", "b", "Lcom/transsion/audio/adapter/SubjectListAdapter;", "mAdapter", "c", "d", "groupId", "e", "subjectTitle", "Lcom/transsion/audio/fragment/AudioBottomSheetFragment;", "f", "Lcom/transsion/audio/fragment/AudioBottomSheetFragment;", "getParent", "()Lcom/transsion/audio/fragment/AudioBottomSheetFragment;", "setParent", "(Lcom/transsion/audio/fragment/AudioBottomSheetFragment;)V", "parent", "g", "I", "getTotalEpisode", "()I", "setTotalEpisode", "(I)V", "totalEpisode", "h", "currentPage", "i", "j", "currentPageUp", "k", "currentPageDown", "Lcom/transsion/audio/viewmodel/SubjectListViewModel;", "l", "Lkotlin/Lazy;", "w0", "()Lcom/transsion/audio/viewmodel/SubjectListViewModel;", "subjectListViewModel", "Ljj/a;", "m", "v0", "()Ljj/a;", "audioDao", "Lcom/transsion/room/api/IAudioApi;", "n", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "o", "previousUrl", "Ljava/util/concurrent/atomic/AtomicBoolean;", "p", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mIsStop", "q", "Audio_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubjectListFragment extends BaseFragment<c> implements f {

    /* renamed from: q  reason: collision with root package name */
    public static final a f52160q = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final String f52161r = "SubjectListFragment";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f52162a = "";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public SubjectListAdapter f52163b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f52164c = "";
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f52165d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f52166e = "";

    /* renamed from: f  reason: collision with root package name */
    private AudioBottomSheetFragment f52167f;

    /* renamed from: g  reason: collision with root package name */
    private int f52168g;

    /* renamed from: h  reason: collision with root package name */
    private int f52169h = 1;

    /* renamed from: i  reason: collision with root package name */
    private int f52170i = 8;

    /* renamed from: j  reason: collision with root package name */
    private int f52171j = 1;

    /* renamed from: k  reason: collision with root package name */
    private int f52172k = 1;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f52173l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f52174m;

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f52175n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public String f52176o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public AtomicBoolean f52177p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return SubjectListFragment.f52161r;
        }

        public final SubjectListFragment b(String str) {
            SubjectListFragment subjectListFragment = new SubjectListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("subjectId", str);
            subjectListFragment.setArguments(bundle);
            return subjectListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f52178a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f52178a = function1;
        }

        public final Function a() {
            return this.f52178a;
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
            this.f52178a.invoke(obj);
        }
    }

    public SubjectListFragment() {
        SubjectListFragment$special$$inlined$viewModels$default$1 subjectListFragment$special$$inlined$viewModels$default$1 = new SubjectListFragment$special$$inlined$viewModels$default$1(this);
        this.f52173l = FragmentViewModelLazyKt.a(this, Reflection.b(SubjectListViewModel.class), new SubjectListFragment$special$$inlined$viewModels$default$2(subjectListFragment$special$$inlined$viewModels$default$1), new SubjectListFragment$special$$inlined$viewModels$default$3(subjectListFragment$special$$inlined$viewModels$default$1, this));
        this.f52174m = LazyKt.b(new m());
        this.f52175n = LazyKt.b(new n());
        this.f52176o = "";
        this.f52177p = new AtomicBoolean(false);
    }

    /* access modifiers changed from: private */
    public static final Unit A0(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean) {
        subjectListFragment.I0(downloadListBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void B0(SubjectListFragment subjectListFragment) {
        subjectListFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void C0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof DownloadItem) {
            DownloadItem downloadItem = (DownloadItem) item;
            if (TextUtils.isEmpty(downloadItem.getPostId())) {
                uh.b.f35468a.e("This page is unavailable");
            } else {
                k.p(TheRouter.c("/post/detail").K(WebConstants.PAGE_FROM, "audio_list").K("id", downloadItem.getPostId()).K("media_type", MediaType.AUDIO.getValue()).z("video_load_more", true));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(SubjectListFragment subjectListFragment) {
        subjectListFragment.u0();
    }

    private final void E0(boolean z10, int i11, int i12) {
        SubjectListViewModel.h(w0(), z10, this.f52164c, String.valueOf(i11), i12, 0, 0, 0, 48, (Object) null);
    }

    static /* synthetic */ void F0(SubjectListFragment subjectListFragment, boolean z10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 8;
        }
        subjectListFragment.E0(z10, i11, i12);
    }

    /* access modifiers changed from: private */
    public static final IAudioApi G0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final void H0(DownloadItem downloadItem, AudioBean audioBean) {
        long j11;
        List<Object> data;
        SubjectListAdapter subjectListAdapter;
        SubjectListAdapter subjectListAdapter2 = this.f52163b;
        if (!(subjectListAdapter2 == null || (data = subjectListAdapter2.getData()) == null)) {
            int i11 = 0;
            for (Object next : data) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                if (Intrinsics.c(downloadItem, (DownloadItem) next) && (subjectListAdapter = this.f52163b) != null) {
                    subjectListAdapter.notifyItemChanged(i11, downloadItem);
                }
                i11 = i12;
            }
        }
        Long readProcess = audioBean.getReadProcess();
        if (readProcess != null) {
            j11 = readProcess.longValue();
        } else {
            j11 = 0;
        }
        String url = downloadItem.getUrl();
        String url2 = downloadItem.getUrl();
        if (url2 == null) {
            url2 = "";
        }
        onProgress(j11, new e(url, url2, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
    }

    private final void I0(DownloadListBean downloadListBean) {
        String str;
        ShapeableImageView shapeableImageView;
        List<DownloadItem> list;
        r6.f h02;
        List<Object> list2;
        boolean z10;
        SubjectListAdapter subjectListAdapter;
        r6.f h03;
        SwipeRefreshLayout swipeRefreshLayout;
        c cVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        RecyclerView recyclerView;
        int i11;
        r6.f h04;
        SubjectListAdapter subjectListAdapter2;
        r6.f h05;
        String nextPage;
        List<Object> data;
        AppCompatTextView appCompatTextView;
        String str2;
        LinearLayoutCompat linearLayoutCompat;
        Cover cover;
        if (downloadListBean == null || (cover = downloadListBean.getCover()) == null || (str = cover.getUrl()) == null) {
            str = "";
        }
        c cVar2 = (c) getMViewBinding();
        if (cVar2 != null) {
            shapeableImageView = cVar2.f50296c;
        } else {
            shapeableImageView = null;
        }
        Context context = getContext();
        if (!(context == null || TextUtils.isEmpty(str) || shapeableImageView == null)) {
            ej.f.f61182a.m(context).g(str).d(shapeableImageView);
        }
        c cVar3 = (c) getMViewBinding();
        if (!(cVar3 == null || (linearLayoutCompat = cVar3.f50297d) == null)) {
            linearLayoutCompat.setOnClickListener(new o(this, downloadListBean));
        }
        c cVar4 = (c) getMViewBinding();
        if (!(cVar4 == null || (appCompatTextView = cVar4.f50300g) == null)) {
            if (downloadListBean != null) {
                str2 = downloadListBean.getSubjectTitle();
            } else {
                str2 = null;
            }
            appCompatTextView.setText(str2);
        }
        if (downloadListBean != null) {
            list = downloadListBean.getItems();
        } else {
            list = null;
        }
        if (list == null || list.isEmpty()) {
            SubjectListAdapter subjectListAdapter3 = this.f52163b;
            if (subjectListAdapter3 != null && (h02 = subjectListAdapter3.h0()) != null) {
                r6.f.u(h02, false, 1, (Object) null);
                return;
            }
            return;
        }
        SubjectListAdapter subjectListAdapter4 = this.f52163b;
        if (subjectListAdapter4 == null || (data = subjectListAdapter4.getData()) == null || !data.isEmpty()) {
            SubjectListAdapter subjectListAdapter5 = this.f52163b;
            if (subjectListAdapter5 == null || (list2 = subjectListAdapter5.getData()) == null) {
                list2 = CollectionsKt.l();
            }
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                if (!list2.contains((DownloadItem) next)) {
                    arrayList.add(next);
                }
            }
            if (downloadListBean.getLoadMore()) {
                SubjectListAdapter subjectListAdapter6 = this.f52163b;
                if (subjectListAdapter6 != null) {
                    subjectListAdapter6.q(arrayList);
                }
                Pager pager = downloadListBean.getPager();
                if (pager == null || (nextPage = pager.getNextPage()) == null) {
                    i11 = 1;
                } else {
                    i11 = Integer.parseInt(nextPage);
                }
                this.f52171j = i11;
                SubjectListAdapter subjectListAdapter7 = this.f52163b;
                if (!(subjectListAdapter7 == null || (h04 = subjectListAdapter7.h0()) == null || !h04.r() || (subjectListAdapter2 = this.f52163b) == null || (h05 = subjectListAdapter2.h0()) == null)) {
                    h05.s();
                }
            } else {
                SubjectListAdapter subjectListAdapter8 = this.f52163b;
                if (subjectListAdapter8 != null) {
                    subjectListAdapter8.o(0, arrayList);
                }
                c cVar5 = (c) getMViewBinding();
                if (!(cVar5 == null || (recyclerView = cVar5.f50298e) == null)) {
                    recyclerView.scrollToPosition(arrayList.size() - 1);
                }
                c cVar6 = (c) getMViewBinding();
                if (!(cVar6 == null || (swipeRefreshLayout = cVar6.f50299f) == null || !swipeRefreshLayout.isRefreshing() || (cVar = (c) getMViewBinding()) == null || (swipeRefreshLayout2 = cVar.f50299f) == null)) {
                    swipeRefreshLayout2.setRefreshing(false);
                }
                this.f52172k--;
            }
            Pager pager2 = downloadListBean.getPager();
            if (pager2 != null) {
                z10 = Intrinsics.c(pager2.getHasMore(), Boolean.FALSE);
            } else {
                z10 = false;
            }
            if (z10 && (subjectListAdapter = this.f52163b) != null && (h03 = subjectListAdapter.h0()) != null) {
                r6.f.u(h03, false, 1, (Object) null);
                return;
            }
            return;
        }
        SubjectListAdapter subjectListAdapter9 = this.f52163b;
        if (subjectListAdapter9 != null) {
            subjectListAdapter9.n1(list);
        }
    }

    /* access modifiers changed from: private */
    public static final void J0(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean, View view) {
        int i11;
        String str = subjectListFragment.f52164c;
        if (downloadListBean != null) {
            i11 = downloadListBean.getSubjectType();
        } else {
            i11 = SubjectType.MOVIE.getValue();
        }
        subjectListFragment.y0(str, i11);
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi) this.f52175n.getValue();
    }

    private final void loadMore() {
        F0(this, true, this.f52171j, 0, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final jj.a t0() {
        Application a11 = Utils.a();
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Intrinsics.e(a11);
        return g1Var.b(a11).o1();
    }

    private final void u0() {
        if (this.f52169h >= 1) {
            F0(this, false, this.f52172k, 0, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final jj.a v0() {
        return (jj.a) this.f52174m.getValue();
    }

    private final SubjectListViewModel w0() {
        return (SubjectListViewModel) this.f52173l.getValue();
    }

    private final void y0(String str, int i11) {
        k.p(TheRouter.c("/movie/detail").F("subject_type", i11).K("id", str));
    }

    /* access modifiers changed from: private */
    public static final Unit z0(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean) {
        int i11;
        String str;
        int i12;
        boolean z10;
        SubjectListAdapter subjectListAdapter;
        r6.f h02;
        c cVar;
        SwipeRefreshLayout swipeRefreshLayout;
        if (downloadListBean != null) {
            Integer totalEpisode = downloadListBean.getTotalEpisode();
            if (totalEpisode != null) {
                i11 = totalEpisode.intValue();
            } else {
                i11 = 0;
            }
            subjectListFragment.f52168g = i11;
            Cover cover = downloadListBean.getCover();
            if (cover != null) {
                str = cover.getUrl();
            } else {
                str = null;
            }
            subjectListFragment.f52162a = str;
            subjectListFragment.f52165d = downloadListBean.getGroupId();
            subjectListFragment.f52166e = downloadListBean.getSubjectTitle();
            subjectListFragment.I0(downloadListBean);
            Integer position = downloadListBean.getPosition();
            if (position != null) {
                i12 = (position.intValue() / subjectListFragment.f52170i) + 1;
            } else {
                i12 = 1;
            }
            subjectListFragment.f52169h = i12;
            subjectListFragment.f52172k = i12 - 1;
            subjectListFragment.f52171j = i12 + 1;
            if (!(i12 >= 1 || (cVar = (c) subjectListFragment.getMViewBinding()) == null || (swipeRefreshLayout = cVar.f50299f) == null)) {
                swipeRefreshLayout.setEnabled(false);
            }
            Pager pager = downloadListBean.getPager();
            if (pager != null) {
                z10 = Intrinsics.c(pager.getHasMore(), Boolean.FALSE);
            } else {
                z10 = false;
            }
            if (!(!z10 || (subjectListAdapter = subjectListFragment.f52163b) == null || (h02 = subjectListAdapter.h0()) == null)) {
                r6.f.u(h02, false, 1, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public void initData(View view, Bundle bundle) {
        String str;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        HistoryListManager.f52262e.b().v().j(this, new b(new k(this)));
        w0().f().j(this, new b(new l(this)));
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("subjectId");
        } else {
            str = null;
        }
        this.f52164c = str;
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        RecyclerView recyclerView2;
        SwipeRefreshLayout swipeRefreshLayout2;
        ViewGroup.LayoutParams layoutParams;
        int i11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Fragment parentFragment = getParentFragment();
        Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.audio.fragment.AudioBottomSheetFragment");
        this.f52167f = (AudioBottomSheetFragment) parentFragment;
        c cVar = (c) getMViewBinding();
        if (!(cVar == null || (swipeRefreshLayout2 = cVar.f50299f) == null || (layoutParams = swipeRefreshLayout2.getLayoutParams()) == null)) {
            AudioBottomSheetFragment audioBottomSheetFragment = this.f52167f;
            if (audioBottomSheetFragment != null) {
                i11 = audioBottomSheetFragment.D0() - a0.a(104.0f);
            } else {
                i11 = 0;
            }
            layoutParams.height = i11;
        }
        c cVar2 = (c) getMViewBinding();
        if (!(cVar2 == null || (recyclerView2 = cVar2.f50298e) == null)) {
            recyclerView2.setLayoutManager(new NpaLinearLayoutManager(getContext()));
        }
        SubjectListAdapter subjectListAdapter = new SubjectListAdapter(new ArrayList());
        subjectListAdapter.h0().z(true);
        subjectListAdapter.h0().D(new h(this));
        subjectListAdapter.w1(new i());
        subjectListAdapter.J1(new SubjectListFragment$initView$1$3(this));
        this.f52163b = subjectListAdapter;
        c cVar3 = (c) getMViewBinding();
        if (!(cVar3 == null || (swipeRefreshLayout = cVar3.f50299f) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new j(this));
        }
        c cVar4 = (c) getMViewBinding();
        if (cVar4 != null && (recyclerView = cVar4.f50298e) != null) {
            recyclerView.setAdapter(this.f52163b);
        }
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        f.a.e(this, eVar);
        Object unused = j.b((CoroutineContext) null, new SubjectListFragment$onCompletion$1(eVar, this, (Continuation<? super SubjectListFragment$onCompletion$1>) null), 1, (Object) null);
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPause() {
        super.onPause();
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.removePlayerListener(this);
        }
    }

    public void onPlayError(PlayError playError, e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        uh.b.f35468a.e(String.valueOf(playError.getErrorMessage()));
        Object unused = j.b((CoroutineContext) null, new SubjectListFragment$onPlayError$1(this, (Continuation<? super SubjectListFragment$onPlayError$1>) null), 1, (Object) null);
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        String str;
        String str2;
        f.a.w(this, eVar);
        a.C0299a aVar = lg.a.f27369a;
        String str3 = f52161r;
        String str4 = this.f52176o;
        if (eVar != null) {
            str = eVar.k();
        } else {
            str = null;
        }
        boolean z10 = !TextUtils.equals(str4, str);
        String str5 = this.f52176o;
        if (eVar != null) {
            str2 = eVar.k();
        } else {
            str2 = null;
        }
        a.C0299a.f(aVar, str3, "onPrepare  " + z10 + "  previousUrl " + str5 + " url " + str2, false, 4, (Object) null);
        Object unused = j.b((CoroutineContext) null, new SubjectListFragment$onPrepare$1(eVar, this, (Continuation<? super SubjectListFragment$onPrepare$1>) null), 1, (Object) null);
    }

    public void onProgress(long j11, e eVar) {
        f.a.y(this, j11, eVar);
        Object unused = j.b((CoroutineContext) null, new SubjectListFragment$onProgress$1(eVar, this, j11, (Continuation<? super SubjectListFragment$onProgress$1>) null), 1, (Object) null);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onResume() {
        super.onResume();
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.addPlayerListener(this);
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(e eVar) {
        f.a.F(this, eVar);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(e eVar) {
        f.a.I(this, eVar);
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    /* renamed from: x0 */
    public c getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        c c11 = c.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }
}
