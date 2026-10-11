package com.transsion.videodetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.view.BLTextView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.util.d;
import com.transsnet.downloader.R$string;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jg.c;
import jn.f;
import jx.b;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import lg.a;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J4\u0010'\u001a\u00020\u00052%\u0010&\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"¢\u0006\u0004\b'\u0010(R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR5\u0010G\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/transsion/videodetail/VideoDetailAllEpisodesFragment;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Ljx/b;", "<init>", "()V", "", "K0", "", "season", "G0", "(I)V", "Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "playingSource", "J0", "(Lcom/transsion/videodetail/bean/VideoDetailMediaSource;)V", "y0", "Landroid/view/LayoutInflater;", "inflater", "x0", "(Landroid/view/LayoutInflater;)Ljx/b;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "Lcom/transsion/moviedetailapi/bean/Subject;", "mSubject", "curSeason", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "seasonList", "H0", "(Lcom/transsion/moviedetailapi/bean/Subject;ILcom/transsion/moviedetailapi/bean/ResourcesSeasonList;)V", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "callback", "I0", "(Lkotlin/jvm/functions/Function1;)V", "b", "Lcom/transsion/moviedetailapi/bean/Subject;", "c", "I", "d", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "Lcom/transsion/videodetail/adapter/b;", "e", "Lcom/transsion/videodetail/adapter/b;", "videoDetailEpisodeAdapter", "Lcom/transsion/videodetail/VideoDetailViewModel;", "f", "Lkotlin/Lazy;", "w0", "()Lcom/transsion/videodetail/VideoDetailViewModel;", "videoDetailViewModel", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "g", "v0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "", "h", "J", "lastClickTime", "i", "Ljava/lang/Integer;", "seasonsCount", "j", "Lkotlin/jvm/functions/Function1;", "episodeSelectCallback", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class VideoDetailAllEpisodesFragment extends BaseBottomDialogFragment<b> {

    /* renamed from: b  reason: collision with root package name */
    private Subject f69724b;

    /* renamed from: c  reason: collision with root package name */
    private int f69725c = 1;

    /* renamed from: d  reason: collision with root package name */
    private ResourcesSeasonList f69726d;

    /* renamed from: e  reason: collision with root package name */
    private com.transsion.videodetail.adapter.b f69727e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f69728f = FragmentViewModelLazyKt.a(this, Reflection.b(VideoDetailViewModel.class), new VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$1(this), new VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f69729g = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$3(this), new VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: h  reason: collision with root package name */
    private long f69730h;

    /* renamed from: i  reason: collision with root package name */
    private Integer f69731i;

    /* renamed from: j  reason: collision with root package name */
    private Function1 f69732j;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69733a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69733a = function1;
        }

        public final Function a() {
            return this.f69733a;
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
            this.f69733a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, View view) {
        videoDetailAllEpisodesFragment.l0(true);
    }

    /* access modifiers changed from: private */
    public static final void B0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, com.transsion.videodetail.adapter.b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (videoDetailAllEpisodesFragment.f69730h == 0 || System.currentTimeMillis() - videoDetailAllEpisodesFragment.f69730h > 1000) {
            videoDetailAllEpisodesFragment.f69730h = System.currentTimeMillis();
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) bVar.f0(i11);
            Function1 function1 = videoDetailAllEpisodesFragment.f69732j;
            if (function1 != null) {
                function1.invoke(videoDetailMediaSource);
            }
            BaseBottomDialogFragment.m0(videoDetailAllEpisodesFragment, false, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, View view) {
        Integer num = videoDetailAllEpisodesFragment.f69731i;
        Integer num2 = null;
        if (num == null) {
            Subject subject = videoDetailAllEpisodesFragment.f69724b;
            if (subject != null) {
                num = subject.getSeNum();
            } else {
                num = null;
            }
        }
        if (num != null) {
            VideoDetailSeasonsSelectFragment.a aVar = VideoDetailSeasonsSelectFragment.f56045h;
            ResourcesSeasonList resourcesSeasonList = videoDetailAllEpisodesFragment.f69726d;
            Subject subject2 = videoDetailAllEpisodesFragment.f69724b;
            if (subject2 != null) {
                num2 = subject2.getSubjectType();
            }
            VideoDetailSeasonsSelectFragment a11 = aVar.a(resourcesSeasonList, num2);
            a11.x0(videoDetailAllEpisodesFragment.f69725c);
            a11.n0(videoDetailAllEpisodesFragment, R$id.fl_season_container);
            a11.w0(new s0(videoDetailAllEpisodesFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit D0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, int i11) {
        videoDetailAllEpisodesFragment.f69725c = i11;
        videoDetailAllEpisodesFragment.G0(i11);
        videoDetailAllEpisodesFragment.K0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, ResourcesSeasonList resourcesSeasonList) {
        Integer num;
        AppCompatTextView appCompatTextView;
        BLTextView bLTextView;
        AppCompatTextView appCompatTextView2;
        BLTextView bLTextView2;
        List<ResourcesSeason> seasons;
        if (resourcesSeasonList == null || (seasons = resourcesSeasonList.getSeasons()) == null) {
            num = 1;
        } else {
            num = Integer.valueOf(seasons.size());
        }
        videoDetailAllEpisodesFragment.f69731i = num;
        if (num.intValue() == 1) {
            b bVar = (b) videoDetailAllEpisodesFragment.getMViewBinding();
            if (!(bVar == null || (bLTextView2 = bVar.f74260h) == null)) {
                c.h(bLTextView2);
            }
            b bVar2 = (b) videoDetailAllEpisodesFragment.getMViewBinding();
            if (!(bVar2 == null || (appCompatTextView2 = bVar2.f74259g) == null)) {
                c.k(appCompatTextView2);
            }
        } else {
            b bVar3 = (b) videoDetailAllEpisodesFragment.getMViewBinding();
            if (!(bVar3 == null || (bLTextView = bVar3.f74260h) == null)) {
                c.k(bLTextView);
            }
            b bVar4 = (b) videoDetailAllEpisodesFragment.getMViewBinding();
            if (!(bVar4 == null || (appCompatTextView = bVar4.f74259g) == null)) {
                c.h(appCompatTextView);
            }
        }
        videoDetailAllEpisodesFragment.K0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, VideoDetailMediaSource videoDetailMediaSource) {
        videoDetailAllEpisodesFragment.J0(videoDetailMediaSource);
        return Unit.f74408a;
    }

    private final void G0(int i11) {
        this.f69725c = i11;
        v0().K().q(Integer.valueOf(i11));
        com.transsion.videodetail.adapter.b bVar = this.f69727e;
        if (bVar != null) {
            bVar.n1(d.f69987a.a(w0(), i11));
        }
    }

    private final void J0(VideoDetailMediaSource videoDetailMediaSource) {
        Integer num;
        Integer num2;
        int i11;
        Integer num3;
        boolean z10;
        int i12;
        List<ResourcesSeason> seasons;
        com.transsion.videodetail.adapter.b bVar = this.f69727e;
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
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) w0().z().f();
        if (resourcesSeasonList != null && (seasons = resourcesSeasonList.getSeasons()) != null) {
            Iterator<ResourcesSeason> it = seasons.iterator();
            i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                ResourcesSeason next = it.next();
                if (videoDetailMediaSource != null && next.getSe() == videoDetailMediaSource.getSe()) {
                    break;
                }
                i11++;
            }
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            if (videoDetailMediaSource != null) {
                i12 = videoDetailMediaSource.getSe();
            } else {
                i12 = 1;
            }
            this.f69725c = i12;
        }
        Map map = (Map) w0().t().f();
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
                        a.C0299a.f(lg.a.f27369a, "VideoDetailEpisode", "setPlayingItem,index:" + i13 + ", EpTabTitle:" + entry.getKey(), false, 4, (Object) null);
                    }
                }
                i13++;
            }
        }
    }

    private final void K0() {
        AppCompatTextView appCompatTextView;
        BLTextView bLTextView;
        AppCompatTextView appCompatTextView2;
        BLTextView bLTextView2;
        Subject subject = this.f69724b;
        String str = null;
        if (subject != null) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.EDUCATION.getValue();
            if (subjectType != null && subjectType.intValue() == value) {
                b bVar = (b) getMViewBinding();
                if (!(bVar == null || (bLTextView2 = bVar.f74260h) == null)) {
                    Context context = getContext();
                    if (context != null) {
                        str = context.getString(R$string.download_video_detail_unit_index, new Object[]{f.a(this.f69725c)});
                    }
                    bLTextView2.setText(str);
                }
                b bVar2 = (b) getMViewBinding();
                if (bVar2 != null && (appCompatTextView2 = bVar2.f74259g) != null) {
                    appCompatTextView2.setText(Utils.a().getString(R$string.download_series_all_lessons));
                    return;
                }
                return;
            }
        }
        b bVar3 = (b) getMViewBinding();
        if (!(bVar3 == null || (bLTextView = bVar3.f74260h) == null)) {
            Context context2 = getContext();
            if (context2 != null) {
                str = context2.getString(R$string.download_video_detail_season_index, new Object[]{f.a(this.f69725c)});
            }
            bLTextView.setText(str);
        }
        b bVar4 = (b) getMViewBinding();
        if (bVar4 != null && (appCompatTextView = bVar4.f74259g) != null) {
            appCompatTextView.setText(Utils.a().getString(R$string.download_series_all_episodes));
        }
    }

    private final MovieDetailViewModel v0() {
        return (MovieDetailViewModel) this.f69729g.getValue();
    }

    private final VideoDetailViewModel w0() {
        return (VideoDetailViewModel) this.f69728f.getValue();
    }

    private final void y0() {
        ProgressBar progressBar;
        a.C0299a.f(lg.a.f27369a, "VideoDetailEpisode", "initFirstData,--------", false, 4, (Object) null);
        b bVar = (b) getMViewBinding();
        if (!(bVar == null || (progressBar = bVar.f74257e) == null)) {
            c.g(progressBar);
        }
        com.transsion.videodetail.adapter.b bVar2 = this.f69727e;
        if (bVar2 != null) {
            bVar2.n1(d.f69987a.a(w0(), this.f69725c));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit z0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, Integer num) {
        videoDetailAllEpisodesFragment.K0();
        return Unit.f74408a;
    }

    public final void H0(Subject subject, int i11, ResourcesSeasonList resourcesSeasonList) {
        Intrinsics.h(subject, "mSubject");
        this.f69724b = subject;
        this.f69725c = i11;
        this.f69726d = resourcesSeasonList;
    }

    public final void I0(Function1 function1) {
        this.f69732j = function1;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        String str;
        b bVar = (b) getMViewBinding();
        if (bVar != null) {
            bVar.f74256d.setOnClickListener(new m0(this));
            BLTextView bLTextView = bVar.f74260h;
            Context context = getContext();
            if (context != null) {
                str = context.getString(R$string.download_video_detail_season_index, new Object[]{f.a(this.f69725c)});
            } else {
                str = null;
            }
            bLTextView.setText(str);
            RecyclerView recyclerView = bVar.f74258f;
            int a11 = a0.a(4.0f);
            recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 6));
            int i11 = a11 * 2;
            recyclerView.addItemDecoration(new ig.b(a11, a11, i11, i11));
            com.transsion.videodetail.adapter.b bVar2 = new com.transsion.videodetail.adapter.b(SubjectType.TV.getValue(), false, R$layout.item_video_detail_episode);
            bVar2.w1(new n0(this, bVar2));
            this.f69727e = bVar2;
            bVar.f74258f.setAdapter(bVar2);
            y0();
            bVar.f74260h.setOnClickListener(new o0(this));
        }
        w0().z().j(this, new a(new p0(this)));
        w0().x().j(this, new a(new q0(this)));
        v0().K().j(this, new a(new r0(this)));
    }

    /* renamed from: x0 */
    public b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        b c11 = b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
