package com.transsion.videodetail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.services.s3.model.BucketVersioningConfiguration;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.helper.o0;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsnet.downloader.R$string;
import ig.e;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jg.c;
import jn.f;
import jx.d;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u0017\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J2\u00103\u001a\u00020\u00072#\u00102\u001a\u001f\u0012\u0013\u0012\u00110.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u0007\u0018\u00010-¢\u0006\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0002¢\u0006\f\n\u0004\bQ\u00107\u001a\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR3\u0010Z\u001a\u001f\u0012\u0013\u0012\u00110.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u0007\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010NR\u0016\u0010a\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010VR\u0016\u0010c\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010\\R\u0014\u0010e\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010\\¨\u0006g"}, d2 = {"Lcom/transsion/videodetail/VideoEpisodeFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Ljx/d;", "<init>", "()V", "", "showGrid", "", "C0", "(Z)V", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "seasonsList", "u0", "(Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;)V", "R0", "", "Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "list", "S0", "(Ljava/util/List;)V", "item", "M0", "(Lcom/transsion/videodetail/bean/VideoDetailMediaSource;)V", "", "position", "O0", "(I)V", "season", "N0", "playingSource", "Q0", "Landroid/view/LayoutInflater;", "inflater", "t0", "(Landroid/view/LayoutInflater;)Ljx/d;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "Lkotlin/Function1;", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "Lkotlin/ParameterName;", "name", "info", "callback", "P0", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "q0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "Lcom/transsion/videodetail/VideoDetailViewModel;", "b", "s0", "()Lcom/transsion/videodetail/VideoDetailViewModel;", "videoDetailViewModel", "Lcom/transsion/videodetail/adapter/b;", "c", "Lcom/transsion/videodetail/adapter/b;", "videoDetailEpisodeAdapter", "Lcom/transsion/moviedetailapi/bean/Subject;", "d", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "", "e", "J", "lastClickTime", "", "f", "Ljava/lang/String;", "moduleName", "Lcom/transsion/player/longvideo/helper/o0;", "g", "r0", "()Lcom/transsion/player/longvideo/helper/o0;", "subtitleViewModel", "h", "Z", "isAudioDubs", "i", "Lkotlin/jvm/functions/Function1;", "audioSelectCallback", "j", "I", "curSeason", "k", "curEpTabTitle", "l", "isSeasonTab", "m", "seasonsCount", "n", "scrollOffset", "o", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoEpisodeFragment extends BaseFragment<d> {

    /* renamed from: o  reason: collision with root package name */
    public static final a f69765o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69766a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new VideoEpisodeFragment$special$$inlined$activityViewModels$default$1(this), new VideoEpisodeFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69767b = FragmentViewModelLazyKt.a(this, Reflection.b(VideoDetailViewModel.class), new VideoEpisodeFragment$special$$inlined$activityViewModels$default$3(this), new VideoEpisodeFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: c  reason: collision with root package name */
    private com.transsion.videodetail.adapter.b f69768c;

    /* renamed from: d  reason: collision with root package name */
    private Subject f69769d;

    /* renamed from: e  reason: collision with root package name */
    private long f69770e;

    /* renamed from: f  reason: collision with root package name */
    private String f69771f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f69772g = FragmentViewModelLazyKt.a(this, Reflection.b(o0.class), new VideoEpisodeFragment$special$$inlined$activityViewModels$default$5(this), new VideoEpisodeFragment$special$$inlined$activityViewModels$default$6(this));

    /* renamed from: h  reason: collision with root package name */
    private boolean f69773h;

    /* renamed from: i  reason: collision with root package name */
    private Function1 f69774i;

    /* renamed from: j  reason: collision with root package name */
    private int f69775j = 1;

    /* renamed from: k  reason: collision with root package name */
    private String f69776k = "1-50";

    /* renamed from: l  reason: collision with root package name */
    private boolean f69777l = true;

    /* renamed from: m  reason: collision with root package name */
    private int f69778m = 1;

    /* renamed from: n  reason: collision with root package name */
    private final int f69779n = ((y.e() / 2) - a0.a(88.0f));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69780a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69780a = function1;
        }

        public final Function a() {
            return this.f69780a;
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
            this.f69780a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A0(VideoEpisodeFragment videoEpisodeFragment, Pair pair) {
        BLTextView bLTextView;
        a.C0299a aVar = lg.a.f27369a;
        Object first = pair.getFirst();
        Object second = pair.getSecond();
        a.C0299a.f(aVar, "VideoDetailEpisode", "字幕选择了, name:" + first + ", " + second, false, 4, (Object) null);
        if (videoEpisodeFragment.f69773h) {
            a.C0299a.f(aVar, "VideoDetailEpisode", "字幕选择了, 是多配音，不展示字幕", false, 4, (Object) null);
            return Unit.f74408a;
        } else if (Intrinsics.c(pair.getFirst(), BucketVersioningConfiguration.OFF)) {
            a.C0299a.f(aVar, "VideoDetailEpisode", "关闭了字幕，文案不更改", false, 4, (Object) null);
            return Unit.f74408a;
        } else {
            d dVar = (d) videoEpisodeFragment.getMViewBinding();
            if (!(dVar == null || (bLTextView = dVar.f74275i) == null)) {
                bLTextView.setText((CharSequence) pair.getFirst());
            }
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit B0(VideoEpisodeFragment videoEpisodeFragment, List list) {
        BLTextView bLTextView;
        BLTextView bLTextView2;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            d dVar = (d) videoEpisodeFragment.getMViewBinding();
            if (!(dVar == null || (bLTextView = dVar.f74275i) == null)) {
                c.g(bLTextView);
            }
            return Unit.f74408a;
        }
        d dVar2 = (d) videoEpisodeFragment.getMViewBinding();
        if (!(dVar2 == null || (bLTextView2 = dVar2.f74275i) == null)) {
            c.k(bLTextView2);
        }
        return Unit.f74408a;
    }

    private final void C0(boolean z10) {
        RecyclerView recyclerView;
        float f11;
        int i11;
        Integer subjectType;
        d dVar = (d) getMViewBinding();
        if (dVar != null && (recyclerView = dVar.f74274h) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
            if (z10) {
                f11 = 0.0f;
            } else {
                f11 = 4.0f;
            }
            recyclerView.addItemDecoration(new e(8.0f, 0.0f, f11, 12.0f, 2, (DefaultConstructorMarker) null));
            Subject subject = this.f69769d;
            if (subject == null || (subjectType = subject.getSubjectType()) == null) {
                i11 = SubjectType.MOVIE.getValue();
            } else {
                i11 = subjectType.intValue();
            }
            com.transsion.videodetail.adapter.b bVar = new com.transsion.videodetail.adapter.b(i11, z10, R$layout.item_video_detail_episode);
            bVar.w1(new i1(this, bVar));
            this.f69768c = bVar;
            recyclerView.setAdapter(bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(VideoEpisodeFragment videoEpisodeFragment, com.transsion.videodetail.adapter.b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (videoEpisodeFragment.f69770e == 0 || System.currentTimeMillis() - videoEpisodeFragment.f69770e > 1000) {
            videoEpisodeFragment.f69770e = System.currentTimeMillis();
            videoEpisodeFragment.s0().C((VideoDetailMediaSource) bVar.f0(i11));
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        String subjectId;
        Fragment parentFragment;
        a.C0299a.f(lg.a.f27369a, "VideoEpisodeFragment", "innerTvTitle click then switch audio track", false, 4, (Object) null);
        Subject subject = videoEpisodeFragment.f69769d;
        if (subject != null && (subjectId = subject.getSubjectId()) != null && (parentFragment = videoEpisodeFragment.getParentFragment()) != null) {
            VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog = new VideoDetailAudioTrackSelectDialog();
            videoDetailAudioTrackSelectDialog.A0(subjectId);
            videoDetailAudioTrackSelectDialog.n0(parentFragment, R$id.fl_bottom_dialog_container);
            videoDetailAudioTrackSelectDialog.z0(new j1(videoEpisodeFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F0(VideoEpisodeFragment videoEpisodeFragment, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "it");
        Function1 function1 = videoEpisodeFragment.f69774i;
        if (function1 != null) {
            function1.invoke(dubsInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void G0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        Integer num;
        Fragment parentFragment = videoEpisodeFragment.getParentFragment();
        if (parentFragment != null) {
            VideoDetailSeasonsSelectFragment.a aVar = VideoDetailSeasonsSelectFragment.f56045h;
            ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) videoEpisodeFragment.s0().z().f();
            Subject subject = videoEpisodeFragment.f69769d;
            if (subject != null) {
                num = subject.getSubjectType();
            } else {
                num = null;
            }
            VideoDetailSeasonsSelectFragment a11 = aVar.a(resourcesSeasonList, num);
            a11.x0(videoEpisodeFragment.f69775j);
            a11.n0(parentFragment, R$id.fl_bottom_dialog_container);
            a11.w0(new h1(videoEpisodeFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit H0(VideoEpisodeFragment videoEpisodeFragment, int i11) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "VideoDetailEpisode", "setSeasonSelectCallback, season:" + i11, false, 4, (Object) null);
        videoEpisodeFragment.f69775j = i11;
        videoEpisodeFragment.N0(i11);
        videoEpisodeFragment.R0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void I0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        Fragment parentFragment;
        Subject subject = videoEpisodeFragment.f69769d;
        if (subject != null && (parentFragment = videoEpisodeFragment.getParentFragment()) != null) {
            VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment = new VideoDetailAllEpisodesFragment();
            videoDetailAllEpisodesFragment.H0(subject, videoEpisodeFragment.f69775j, (ResourcesSeasonList) videoEpisodeFragment.s0().z().f());
            videoDetailAllEpisodesFragment.n0(parentFragment, R$id.fl_bottom_dialog_container);
            videoDetailAllEpisodesFragment.I0(new g1(videoEpisodeFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit J0(VideoEpisodeFragment videoEpisodeFragment, VideoDetailMediaSource videoDetailMediaSource) {
        if (videoEpisodeFragment.f69770e == 0 || System.currentTimeMillis() - videoEpisodeFragment.f69770e > 1000) {
            videoEpisodeFragment.f69770e = System.currentTimeMillis();
            videoEpisodeFragment.M0(videoDetailMediaSource);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void K0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        List<ResourceDetectors> resourceDetectors;
        ResourceDetectors resourceDetectors2;
        String str;
        Subject subject = videoEpisodeFragment.f69769d;
        if (subject != null && (resourceDetectors = subject.getResourceDetectors()) != null && (resourceDetectors2 = (ResourceDetectors) CollectionsKt.k0(resourceDetectors)) != null) {
            ResourceDetectorDialogFragment.a aVar = ResourceDetectorDialogFragment.f55941e;
            Subject subject2 = videoEpisodeFragment.f69769d;
            if (subject2 == null || (str = subject2.getTitle()) == null) {
                str = "";
            }
            ResourceDetectorDialogFragment a11 = aVar.a(str, resourceDetectors2);
            FragmentManager childFragmentManager = videoEpisodeFragment.getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            a11.show(childFragmentManager, "ResourceDetectorFragment --> ");
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Subject subject = videoEpisodeFragment.f69769d;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), videoEpisodeFragment.getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void M0(VideoDetailMediaSource videoDetailMediaSource) {
        List<Object> data;
        s0().C(videoDetailMediaSource);
        com.transsion.videodetail.adapter.b bVar = this.f69768c;
        int i11 = -1;
        int i12 = 0;
        if (bVar != null && (data = bVar.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VideoDetailMediaSource videoDetailMediaSource2 = (VideoDetailMediaSource) it.next();
                if (videoDetailMediaSource != null && videoDetailMediaSource2.getSe() == videoDetailMediaSource.getSe() && videoDetailMediaSource2.getEp() == videoDetailMediaSource.getEp()) {
                    i11 = i13;
                    break;
                }
                i13++;
            }
        }
        if (i11 >= 0) {
            com.transsion.videodetail.adapter.b bVar2 = this.f69768c;
            if (bVar2 != null) {
                i12 = bVar2.getItemCount();
            }
            if (i11 < i12) {
                O0(i11);
            }
        }
    }

    private final void N0(int i11) {
        this.f69775j = i11;
        q0().K().q(Integer.valueOf(i11));
        com.transsion.videodetail.adapter.b bVar = this.f69768c;
        if (bVar != null) {
            bVar.n1(com.transsion.videodetail.util.d.f69987a.a(s0(), i11));
        }
    }

    private final void O0(int i11) {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (i11 >= 0) {
            try {
                d dVar = (d) getMViewBinding();
                if (!(dVar == null || (recyclerView2 = dVar.f74274h) == null)) {
                    recyclerView2.scrollToPosition(i11);
                }
                d dVar2 = (d) getMViewBinding();
                if (dVar2 == null || (recyclerView = dVar2.f74274h) == null) {
                    mVar = null;
                } else {
                    mVar = recyclerView.getLayoutManager();
                }
                if (mVar instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mVar;
                    int i12 = this.f69779n;
                    if (i12 <= 0) {
                        i12 = 0;
                    }
                    linearLayoutManager.scrollToPositionWithOffset(i11, i12);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private final void Q0(VideoDetailMediaSource videoDetailMediaSource) {
        Integer num;
        Integer num2;
        Integer num3;
        boolean z10;
        List<ResourcesSeason> seasons;
        com.transsion.videodetail.adapter.b bVar = this.f69768c;
        if (bVar != null) {
            bVar.F1(videoDetailMediaSource);
        }
        a.C0299a aVar = lg.a.f27369a;
        if (videoDetailMediaSource != null) {
            num = Integer.valueOf(videoDetailMediaSource.getSe());
        } else {
            num = null;
        }
        if (videoDetailMediaSource != null) {
            num2 = Integer.valueOf(videoDetailMediaSource.getEp());
        } else {
            num2 = null;
        }
        a.C0299a.f(aVar, "VideoDetailEpisode", "setPlayingItem,--------, se:" + num + ", ep:" + num2, false, 4, (Object) null);
        int i11 = 1;
        int i12 = 0;
        if (this.f69777l) {
            ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) s0().z().f();
            if (resourcesSeasonList != null && (seasons = resourcesSeasonList.getSeasons()) != null) {
                Iterator<ResourcesSeason> it = seasons.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i12 = -1;
                        break;
                    }
                    ResourcesSeason next = it.next();
                    if (videoDetailMediaSource != null && next.getSe() == videoDetailMediaSource.getSe()) {
                        break;
                    }
                    i12++;
                }
            }
            if (i12 > 0) {
                if (videoDetailMediaSource != null) {
                    i11 = videoDetailMediaSource.getSe();
                }
                this.f69775j = i11;
                a.C0299a.f(lg.a.f27369a, "VideoDetailEpisode", "setPlayingItem,  curSeason：" + i11, false, 4, (Object) null);
                N0(this.f69775j);
                return;
            }
            return;
        }
        Map map = (Map) s0().t().f();
        if (map != null) {
            int i13 = 0;
            for (Map.Entry entry : map.entrySet()) {
                if (!((Collection) entry.getValue()).isEmpty()) {
                    IntRange intRange = new IntRange(((VideoDetailMediaSource) CollectionsKt.i0((List) entry.getValue())).getEp(), ((VideoDetailMediaSource) CollectionsKt.u0((List) entry.getValue())).getEp());
                    if (videoDetailMediaSource != null) {
                        num3 = Integer.valueOf(videoDetailMediaSource.getEp());
                    } else {
                        num3 = null;
                    }
                    if (num3 == null || !intRange.o(num3.intValue())) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        String str = (String) entry.getKey();
                        this.f69776k = str;
                        a.C0299a.f(lg.a.f27369a, "VideoDetailEpisode", "setPlayingItem,index:" + i13 + ", EpTabTitle:" + str, false, 4, (Object) null);
                    }
                }
                i13++;
            }
        }
    }

    private final void R0() {
        d dVar;
        BLTextView bLTextView;
        BLTextView bLTextView2;
        Subject subject = this.f69769d;
        String str = null;
        if (subject == null || !subject.isTvType()) {
            Subject subject2 = this.f69769d;
            if (subject2 != null && subject2.isEduType() && (dVar = (d) getMViewBinding()) != null && (bLTextView = dVar.f74272f) != null) {
                Context context = getContext();
                if (context != null) {
                    str = context.getString(R$string.download_video_detail_unit_index, new Object[]{f.a(this.f69775j)});
                }
                bLTextView.setText(str);
                return;
            }
            return;
        }
        d dVar2 = (d) getMViewBinding();
        if (dVar2 != null && (bLTextView2 = dVar2.f74272f) != null) {
            Context context2 = getContext();
            if (context2 != null) {
                str = context2.getString(R$string.download_video_detail_season_index, new Object[]{f.a(this.f69775j)});
            }
            bLTextView2.setText(str);
        }
    }

    private final void S0(List list) {
        String str;
        BLTextView bLTextView;
        Subject subject;
        RecyclerView recyclerView;
        float f11;
        RecyclerView recyclerView2;
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            int i11 = 0;
            boolean z10 = true;
            if (list.size() > 1 && (subject = this.f69769d) != null && subject.isMovieType()) {
                d dVar = (d) getMViewBinding();
                if (!(dVar == null || (recyclerView2 = dVar.f74274h) == null || recyclerView2.getItemDecorationCount() <= 0)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        recyclerView2.removeItemDecorationAt(0);
                        Result.m1constructorimpl(Unit.f74408a);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        Result.m1constructorimpl(ResultKt.a(th2));
                    }
                }
                d dVar2 = (d) getMViewBinding();
                if (!(dVar2 == null || (recyclerView = dVar2.f74274h) == null)) {
                    if (list.size() > 6) {
                        f11 = 12.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    recyclerView.addItemDecoration(new e(8.0f, 0.0f, 12.0f, f11, 2, (DefaultConstructorMarker) null));
                }
            }
            d dVar3 = (d) getMViewBinding();
            if (!(dVar3 == null || (bLTextView = dVar3.f74276j) == null)) {
                if (list.size() <= 6) {
                    z10 = false;
                }
                if (!z10) {
                    i11 = 8;
                }
                bLTextView.setVisibility(i11);
            }
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) CollectionsKt.k0(list);
            if (videoDetailMediaSource != null && videoDetailMediaSource.getSe() == 0 && videoDetailMediaSource.getEp() == 0) {
                Subject subject2 = this.f69769d;
                if (subject2 != null) {
                    str = subject2.getTitle();
                } else {
                    str = null;
                }
                videoDetailMediaSource.setName(str);
            }
            com.transsion.videodetail.adapter.b bVar = this.f69768c;
            if (bVar != null) {
                bVar.n1(com.transsion.videodetail.util.d.f69987a.a(s0(), this.f69775j));
            }
        }
    }

    private final MovieDetailViewModel q0() {
        return (MovieDetailViewModel) this.f69766a.getValue();
    }

    private final o0 r0() {
        return (o0) this.f69772g.getValue();
    }

    private final VideoDetailViewModel s0() {
        return (VideoDetailViewModel) this.f69767b.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void u0(com.transsion.moviedetailapi.bean.ResourcesSeasonList r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L_0x0010
            java.util.List r0 = r7.getSeasons()
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 != r1) goto L_0x0010
            return
        L_0x0010:
            if (r7 == 0) goto L_0x005a
            java.util.List r7 = r7.getSeasons()
            if (r7 == 0) goto L_0x005a
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0054
            java.lang.Object r0 = r7.next()
            boolean r1 = r7.hasNext()
            if (r1 != 0) goto L_0x002f
            goto L_0x004b
        L_0x002f:
            r1 = r0
            com.transsion.moviedetailapi.bean.ResourcesSeason r1 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r1
            int r1 = r1.getSe()
        L_0x0036:
            java.lang.Object r2 = r7.next()
            r3 = r2
            com.transsion.moviedetailapi.bean.ResourcesSeason r3 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r3
            int r3 = r3.getSe()
            if (r1 <= r3) goto L_0x0045
            r0 = r2
            r1 = r3
        L_0x0045:
            boolean r2 = r7.hasNext()
            if (r2 != 0) goto L_0x0036
        L_0x004b:
            com.transsion.moviedetailapi.bean.ResourcesSeason r0 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r0
            if (r0 == 0) goto L_0x005a
            int r7 = r0.getSe()
            goto L_0x005c
        L_0x0054:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException
            r7.<init>()
            throw r7
        L_0x005a:
            int r7 = r6.f69775j
        L_0x005c:
            lg.a$a r0 = lg.a.f27369a
            int r1 = r6.f69775j
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "initCurSeason, minSeason:"
            r2.append(r3)
            r2.append(r7)
            java.lang.String r3 = "， curSeason："
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "VideoDetailEpisode"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            int r0 = r6.f69775j
            if (r0 >= r7) goto L_0x008a
            r6.f69775j = r7
            r6.R0()
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.VideoEpisodeFragment.u0(com.transsion.moviedetailapi.bean.ResourcesSeasonList):void");
    }

    /* access modifiers changed from: private */
    public static final Unit v0(VideoEpisodeFragment videoEpisodeFragment, ResourcesSeasonList resourcesSeasonList) {
        Subject subject;
        videoEpisodeFragment.u0(resourcesSeasonList);
        videoEpisodeFragment.hideLoading();
        Subject subject2 = videoEpisodeFragment.f69769d;
        boolean z10 = true;
        if ((subject2 == null || !subject2.isTvType()) && ((subject = videoEpisodeFragment.f69769d) == null || !subject.isEduType())) {
            z10 = false;
        }
        videoEpisodeFragment.C0(z10);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(VideoEpisodeFragment videoEpisodeFragment, List list) {
        videoEpisodeFragment.S0(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(VideoEpisodeFragment videoEpisodeFragment, VideoDetailMediaSource videoDetailMediaSource) {
        videoEpisodeFragment.Q0(videoDetailMediaSource);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y0(VideoEpisodeFragment videoEpisodeFragment, Integer num) {
        videoEpisodeFragment.R0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z0(VideoEpisodeFragment videoEpisodeFragment, ResourcesSeasonList resourcesSeasonList) {
        int i11;
        BLTextView bLTextView;
        BLTextView bLTextView2;
        BLTextView bLTextView3;
        List<ResourcesSeason> seasons;
        if (resourcesSeasonList == null || (seasons = resourcesSeasonList.getSeasons()) == null) {
            i11 = 1;
        } else {
            i11 = seasons.size();
        }
        videoEpisodeFragment.f69778m = i11;
        d dVar = (d) videoEpisodeFragment.getMViewBinding();
        if (!(dVar == null || (bLTextView = dVar.f74272f) == null || bLTextView.getVisibility() != 0)) {
            if (i11 == 1) {
                d dVar2 = (d) videoEpisodeFragment.getMViewBinding();
                if (!(dVar2 == null || (bLTextView3 = dVar2.f74272f) == null)) {
                    c.g(bLTextView3);
                }
            } else {
                d dVar3 = (d) videoEpisodeFragment.getMViewBinding();
                if (!(dVar3 == null || (bLTextView2 = dVar3.f74272f) == null)) {
                    c.k(bLTextView2);
                }
            }
        }
        return Unit.f74408a;
    }

    public final void P0(Function1 function1) {
        this.f69774i = function1;
    }

    public void initData(View view, Bundle bundle) {
        BLTextView bLTextView;
        Subject subject;
        BLTextView bLTextView2;
        boolean z10;
        Object obj;
        BLTextView bLTextView3;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        s0().z().j(this, new b(new o1(this)));
        s0().s().j(this, new b(new p1(this)));
        s0().x().j(this, new b(new q1(this)));
        q0().K().j(this, new b(new r1(this)));
        s0().z().j(this, new b(new s1(this)));
        Subject subject2 = this.f69769d;
        int i11 = 0;
        if (subject2 != null) {
            String subjectId = subject2.getSubjectId();
            List<DubsInfo> dubs = subject2.getDubs();
            if (dubs == null || !(!dubs.isEmpty()) || dubs.size() <= 1) {
                z10 = false;
            } else {
                z10 = true;
            }
            this.f69773h = z10;
            if (dubs != null) {
                Iterator it = dubs.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.c(((DubsInfo) obj).getSubjectId(), subjectId)) {
                        break;
                    }
                }
                DubsInfo dubsInfo = (DubsInfo) obj;
                if (dubsInfo != null && this.f69773h) {
                    dubsInfo.setSelected(true);
                    d dVar = (d) getMViewBinding();
                    if (!(dVar == null || (bLTextView3 = dVar.f74275i) == null)) {
                        bLTextView3.setText(dubsInfo.getLanName());
                    }
                }
            }
        }
        Subject subject3 = this.f69769d;
        if ((subject3 == null || !subject3.isMovieType()) && ((subject = this.f69769d) == null || !subject.isTvType())) {
            d dVar2 = (d) getMViewBinding();
            if (!(dVar2 == null || (bLTextView2 = dVar2.f74275i) == null)) {
                c.g(bLTextView2);
            }
        } else {
            d dVar3 = (d) getMViewBinding();
            if (!(dVar3 == null || (bLTextView = dVar3.f74275i) == null)) {
                if (!this.f69773h) {
                    i11 = 8;
                }
                bLTextView.setVisibility(i11);
            }
        }
        r0().d().j(this, new b(new e1(this)));
        r0().c().j(this, new b(new f1(this)));
    }

    public void initView(View view, Bundle bundle) {
        BLTextView bLTextView;
        BLTextView bLTextView2;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        List<ResourceDetectors> resourceDetectors;
        ResourceDetectors resourceDetectors2;
        d dVar;
        AppCompatTextView appCompatTextView3;
        BLTextView bLTextView3;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        d dVar2 = (d) getMViewBinding();
        if (!(dVar2 == null || (bLTextView3 = dVar2.f74276j) == null)) {
            bLTextView3.setOnClickListener(new d1(this));
        }
        Subject subject = this.f69769d;
        if (!(subject == null || (resourceDetectors = subject.getResourceDetectors()) == null || (resourceDetectors2 = (ResourceDetectors) CollectionsKt.k0(resourceDetectors)) == null || (dVar = (d) getMViewBinding()) == null || (appCompatTextView3 = dVar.f74270d) == null)) {
            appCompatTextView3.setText(resourceDetectors2.getUploadBy());
        }
        k1 k1Var = new k1(this);
        d dVar3 = (d) getMViewBinding();
        if (!(dVar3 == null || (appCompatTextView2 = dVar3.f74269c) == null)) {
            appCompatTextView2.setOnClickListener(k1Var);
        }
        d dVar4 = (d) getMViewBinding();
        if (!(dVar4 == null || (appCompatTextView = dVar4.f74270d) == null)) {
            appCompatTextView.setOnClickListener(k1Var);
        }
        d dVar5 = (d) getMViewBinding();
        if (!(dVar5 == null || (appCompatImageView = dVar5.f74268b) == null)) {
            appCompatImageView.setOnClickListener(new l1(this));
        }
        d dVar6 = (d) getMViewBinding();
        if (!(dVar6 == null || (bLTextView2 = dVar6.f74275i) == null)) {
            bLTextView2.setOnClickListener(new m1(this));
        }
        d dVar7 = (d) getMViewBinding();
        if (!(dVar7 == null || (bLTextView = dVar7.f74272f) == null)) {
            bLTextView.setOnClickListener(new n1(this));
        }
        d dVar8 = (d) getMViewBinding();
        if (dVar8 != null) {
            Subject subject2 = this.f69769d;
            String str = null;
            if (subject2 == null || !subject2.isTvType()) {
                Subject subject3 = this.f69769d;
                if (subject3 == null || !subject3.isEduType()) {
                    BLTextView bLTextView4 = dVar8.f74272f;
                    Intrinsics.g(bLTextView4, "ivSeasons");
                    c.g(bLTextView4);
                    return;
                }
                BLTextView bLTextView5 = dVar8.f74272f;
                Intrinsics.g(bLTextView5, "ivSeasons");
                c.k(bLTextView5);
                BLTextView bLTextView6 = dVar8.f74272f;
                Context context = getContext();
                if (context != null) {
                    str = context.getString(R$string.download_video_detail_unit_index, new Object[]{f.a(this.f69775j)});
                }
                bLTextView6.setText(str);
                return;
            }
            BLTextView bLTextView7 = dVar8.f74272f;
            Intrinsics.g(bLTextView7, "ivSeasons");
            c.k(bLTextView7);
            BLTextView bLTextView8 = dVar8.f74272f;
            Context context2 = getContext();
            if (context2 != null) {
                str = context2.getString(R$string.download_video_detail_season_index, new Object[]{f.a(this.f69775j)});
            }
            bLTextView8.setText(str);
        }
    }

    public void onCreate(Bundle bundle) {
        Serializable serializable;
        Subject subject;
        int i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("data_key_resource_detectors");
        } else {
            serializable = null;
        }
        if (serializable instanceof Subject) {
            subject = (Subject) serializable;
        } else {
            subject = null;
        }
        this.f69769d = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("module_name");
        }
        this.f69771f = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt("season");
        } else {
            i11 = 1;
        }
        this.f69775j = i11;
    }

    /* renamed from: t0 */
    public d getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        d c11 = d.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }
}
