package com.transsion.videodetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.util.b;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.player.longvideo.helper.o0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jx.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\f\u001a\u00020\n2#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R3\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/transsion/videodetail/VideoDetailAudioTrackSelectDialog;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Ljx/c;", "<init>", "()V", "Lkotlin/Function1;", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "Lkotlin/ParameterName;", "name", "info", "", "callback", "z0", "(Lkotlin/jvm/functions/Function1;)V", "", "subjectId", "A0", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "u0", "(Landroid/view/LayoutInflater;)Ljx/c;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "b", "Ljava/lang/String;", "mSubjectId", "Lcom/transsion/videodetail/adapter/a;", "c", "Lcom/transsion/videodetail/adapter/a;", "adapter", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "d", "Lkotlin/Lazy;", "s0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "Lcom/transsion/player/longvideo/helper/o0;", "e", "t0", "()Lcom/transsion/player/longvideo/helper/o0;", "subtitleViewModel", "", "f", "J", "lastClickTime", "g", "Lkotlin/jvm/functions/Function1;", "audioSelectCallback", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class VideoDetailAudioTrackSelectDialog extends BaseBottomDialogFragment<c> {

    /* renamed from: b  reason: collision with root package name */
    private String f69734b;

    /* renamed from: c  reason: collision with root package name */
    private com.transsion.videodetail.adapter.a f69735c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69736d = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$1(this), new VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f69737e = FragmentViewModelLazyKt.a(this, Reflection.b(o0.class), new VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$3(this), new VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: f  reason: collision with root package name */
    private long f69738f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f69739g;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69740a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69740a = function1;
        }

        public final Function a() {
            return this.f69740a;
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
            this.f69740a.invoke(obj);
        }
    }

    private final MovieDetailViewModel s0() {
        return (MovieDetailViewModel) this.f69736d.getValue();
    }

    private final o0 t0() {
        return (o0) this.f69737e.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit v0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, List list) {
        Integer num;
        ProgressBar progressBar;
        a.C0299a aVar = lg.a.f27369a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        aVar.c("Audio_Subtitle", "AudioTrack ---- use subtitle " + num, true);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                eu.a aVar2 = (eu.a) it.next();
                DubsInfo dubsInfo = new DubsInfo((String) null, aVar2.b().getLanName(), aVar2.b().getLan(), false, 9, (DefaultConstructorMarker) null);
                dubsInfo.setSelected(aVar2.f());
                dubsInfo.setSubtitle(true);
                arrayList.add(dubsInfo);
            }
        }
        c cVar = (c) videoDetailAudioTrackSelectDialog.getMViewBinding();
        if (!(cVar == null || (progressBar = cVar.f74264d) == null)) {
            jg.c.g(progressBar);
        }
        com.transsion.videodetail.adapter.a aVar3 = videoDetailAudioTrackSelectDialog.f69735c;
        if (aVar3 != null) {
            aVar3.n1(arrayList);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, Pair pair) {
        List list;
        ProgressBar progressBar;
        List<DubsInfo> dubs;
        Subject subject = (Subject) pair.getSecond();
        if (subject == null || (dubs = subject.getDubs()) == null) {
            list = CollectionsKt.l();
        } else {
            Iterable<DubsInfo> iterable = dubs;
            list = new ArrayList(CollectionsKt.v(iterable, 10));
            for (DubsInfo dubsInfo : iterable) {
                a.C0299a aVar = lg.a.f27369a;
                String subjectId = dubsInfo.getSubjectId();
                String str = videoDetailAudioTrackSelectDialog.f69734b;
                a.C0299a.g(aVar, "The dubsInfo.id is " + subjectId + ", the subjectId: $" + str, false, 2, (Object) null);
                dubsInfo.setSelected(Intrinsics.c(dubsInfo.getSubjectId(), videoDetailAudioTrackSelectDialog.f69734b));
                list.add(dubsInfo);
            }
        }
        if (list.size() > 1) {
            c cVar = (c) videoDetailAudioTrackSelectDialog.getMViewBinding();
            if (!(cVar == null || (progressBar = cVar.f74264d) == null)) {
                jg.c.g(progressBar);
            }
            com.transsion.videodetail.adapter.a aVar2 = videoDetailAudioTrackSelectDialog.f69735c;
            if (aVar2 != null) {
                aVar2.n1(list);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void x0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, View view) {
        BaseBottomDialogFragment.m0(videoDetailAudioTrackSelectDialog, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void y0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, com.transsion.videodetail.adapter.a aVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (videoDetailAudioTrackSelectDialog.f69738f == 0 || System.currentTimeMillis() - videoDetailAudioTrackSelectDialog.f69738f > 1000) {
            videoDetailAudioTrackSelectDialog.f69738f = System.currentTimeMillis();
            DubsInfo dubsInfo = (DubsInfo) aVar.getItem(i11);
            if (dubsInfo.isSubtitle()) {
                List<eu.a> list = (List) videoDetailAudioTrackSelectDialog.t0().c().f();
                if (list != null) {
                    for (eu.a aVar2 : list) {
                        if (Intrinsics.c(aVar2.b().getLan(), dubsInfo.getLanCode())) {
                            aVar2.l(true);
                            a.C0299a aVar3 = lg.a.f27369a;
                            String lanName = aVar2.b().getLanName();
                            String lan = aVar2.b().getLan();
                            boolean d11 = aVar2.d();
                            aVar3.c("Audio_Subtitle", "详情页 字幕选择了, name:" + lanName + ", " + lan + ", " + d11, true);
                            videoDetailAudioTrackSelectDialog.t0().b().n(aVar2);
                        } else {
                            aVar2.l(false);
                        }
                    }
                }
            } else {
                Function1 function1 = videoDetailAudioTrackSelectDialog.f69739g;
                if (function1 != null) {
                    function1.invoke(aVar.getItem(i11));
                }
            }
            BaseBottomDialogFragment.m0(videoDetailAudioTrackSelectDialog, false, 1, (Object) null);
        }
    }

    public final void A0(String str) {
        Intrinsics.h(str, "subjectId");
        this.f69734b = str;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        List<DubsInfo> list;
        List<DubsInfo> dubs;
        RecyclerView.m mVar;
        c cVar = (c) getMViewBinding();
        int i11 = 0;
        if (cVar != null) {
            cVar.f74263c.setOnClickListener(new t0(this));
            ProgressBar progressBar = cVar.f74264d;
            Intrinsics.g(progressBar, "pbLoading");
            jg.c.k(progressBar);
            RecyclerView recyclerView = cVar.f74265e;
            Context context = getContext();
            if (context == null || !b.a(context)) {
                mVar = new NpaLinearLayoutManager(requireContext(), 1, false);
            } else {
                mVar = new NpaGridLayoutManager(requireContext(), 2);
            }
            recyclerView.setLayoutManager(mVar);
            RecyclerView recyclerView2 = cVar.f74265e;
            com.transsion.videodetail.adapter.a aVar = new com.transsion.videodetail.adapter.a();
            this.f69735c = aVar;
            aVar.w1(new u0(this, aVar));
            recyclerView2.setAdapter(aVar);
        }
        MovieDetailViewModel s02 = s0();
        s02.F().j(this, new a(new v0(this)));
        Pair pair = (Pair) s02.F().f();
        if (pair != null) {
            Subject subject = (Subject) pair.getSecond();
            if (subject != null) {
                list = subject.getDubs();
            } else {
                list = null;
            }
            Collection collection = list;
            if (collection != null && !collection.isEmpty()) {
                Subject subject2 = (Subject) pair.getSecond();
                if (!(subject2 == null || (dubs = subject2.getDubs()) == null)) {
                    i11 = dubs.size();
                }
                if (i11 > 1) {
                    return;
                }
            }
        }
        lg.a.f27369a.c("Audio_Subtitle", "AudioTrack try use subtitle~~~", true);
        t0().c().j(this, new a(new w0(this)));
    }

    /* renamed from: u0 */
    public c getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        c c11 = c.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void z0(Function1 function1) {
        this.f69739g = function1;
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
