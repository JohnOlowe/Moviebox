package com.transsion.videodetail.music.ui;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.videodetail.R$drawable;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.videodetail.music.widget.MusicLikedListEmptyView;
import fo.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jx.e;
import ko.l0;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lj.c;
import nh.m;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001e\u001a\u00020\u00042\u000e\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u001f\u0010$\u001a\u00020\u00042\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u0019\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b.\u0010*J\u0019\u0010/\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b/\u0010,J\u0017\u00100\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b0\u0010*J\u001f\u00104\u001a\u00020\u00042\u0006\u00101\u001a\u00020'2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\b\u0012\u0004\u0012\u000207062\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b>\u0010?R \u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010H\u001a\u00020C8BX\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0002¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/transsion/videodetail/music/ui/MusicTabLikedFragment;", "Lcom/transsion/videodetail/music/ui/BaseMusicLikedFragment;", "<init>", "()V", "", "initViewData", "initListener", "initViewModel", "Lao/e;", "mediaSource", "onCompletion", "(Lao/e;)V", "", "getPageName", "()Ljava/lang/String;", "subjectId", "path", "", "fromItemClick", "G0", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/transsion/videodetail/music/bean/MusicLikedUITypeEnum;", "x0", "()Lcom/transsion/videodetail/music/bean/MusicLikedUITypeEnum;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", "position", "F0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Landroid/view/View;I)V", "H0", "E0", "Lkotlin/Function0;", "exploreNowCallback", "m1", "(Lkotlin/jvm/functions/Function0;)V", "d1", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "p1", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "i1", "(Ljava/lang/String;)V", "f1", "n1", "h1", "k1", "mMovieDetailBean", "Lcom/transsion/moviedetailapi/bean/Trailer;", "trailer", "l1", "(Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/moviedetailapi/bean/Trailer;)V", "", "Lgo/c;", "Z0", "(Lcom/transsion/moviedetailapi/bean/Trailer;)Ljava/util/List;", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "j1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "Y0", "(Lcom/transsion/baselib/db/download/DownloadBean;)Ljava/util/List;", "d", "Lkotlin/jvm/functions/Function0;", "mExploreNowCallback", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "e", "Lkotlin/Lazy;", "X0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "Lfo/a;", "f", "Lfo/a;", "playerControl", "Llj/c;", "g", "W0", "()Llj/c;", "downloadDao", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MusicTabLikedFragment extends BaseMusicLikedFragment {

    /* renamed from: d  reason: collision with root package name */
    private Function0 f69880d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f69881e = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new MusicTabLikedFragment$special$$inlined$activityViewModels$default$1(this), new MusicTabLikedFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: f  reason: collision with root package name */
    private fo.a f69882f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f69883g = LazyKt.b(new g0());

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f69884a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.videodetail.music.bean.MusicLoopEnum[] r0 = com.transsion.videodetail.music.bean.MusicLoopEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.videodetail.music.bean.MusicLoopEnum r1 = com.transsion.videodetail.music.bean.MusicLoopEnum.NORMAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.videodetail.music.bean.MusicLoopEnum r1 = com.transsion.videodetail.music.bean.MusicLoopEnum.LIST_LOOP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.videodetail.music.bean.MusicLoopEnum r1 = com.transsion.videodetail.music.bean.MusicLoopEnum.SINGLE_LOOP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f69884a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.ui.MusicTabLikedFragment.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69885a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69885a = function1;
        }

        public final Function a() {
            return this.f69885a;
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
            this.f69885a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final c V0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).p1();
    }

    /* access modifiers changed from: private */
    public final c W0() {
        return (c) this.f69883g.getValue();
    }

    private final MovieDetailViewModel X0() {
        return (MovieDetailViewModel) this.f69881e.getValue();
    }

    private final List Y0(DownloadBean downloadBean) {
        String str;
        String str2;
        String str3;
        String str4;
        String l11;
        String l12;
        ArrayList arrayList = new ArrayList();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            str = "";
        } else {
            str = resourceId;
        }
        String path = downloadBean.getPath();
        if (path == null) {
            str2 = "";
        } else {
            str2 = path;
        }
        Long size = downloadBean.getSize();
        if (size == null || (l12 = size.toString()) == null) {
            str3 = "";
        } else {
            str3 = l12;
        }
        Long duration = downloadBean.getDuration();
        if (duration == null || (l11 = duration.toString()) == null) {
            str4 = "";
        } else {
            str4 = l11;
        }
        arrayList.add(new go.c(playMimeType, str, str2, "", str3, str4, "", (String) null, 128, (DefaultConstructorMarker) null));
        return arrayList;
    }

    private final List Z0(Trailer trailer) {
        String str;
        String str2;
        String str3;
        String str4;
        Integer duration;
        String num;
        Long size;
        String l11;
        String url;
        String videoId;
        ArrayList arrayList = new ArrayList();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        PreVideoAddress videoAddress = trailer.getVideoAddress();
        if (videoAddress == null || (videoId = videoAddress.getVideoId()) == null) {
            str = "";
        } else {
            str = videoId;
        }
        PreVideoAddress videoAddress2 = trailer.getVideoAddress();
        if (videoAddress2 == null || (url = videoAddress2.getUrl()) == null) {
            str2 = "";
        } else {
            str2 = url;
        }
        PreVideoAddress videoAddress3 = trailer.getVideoAddress();
        if (videoAddress3 == null || (size = videoAddress3.getSize()) == null || (l11 = size.toString()) == null) {
            str3 = "";
        } else {
            str3 = l11;
        }
        PreVideoAddress videoAddress4 = trailer.getVideoAddress();
        if (videoAddress4 == null || (duration = videoAddress4.getDuration()) == null || (num = duration.toString()) == null) {
            str4 = "";
        } else {
            str4 = num;
        }
        arrayList.add(new go.c(playMimeType, str, str2, "", str3, str4, "", (String) null, 128, (DefaultConstructorMarker) null));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void a1(MusicTabLikedFragment musicTabLikedFragment, View view) {
        Function0 function0 = musicTabLikedFragment.f69880d;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void b1(MusicTabLikedFragment musicTabLikedFragment, View view) {
        musicTabLikedFragment.d1();
    }

    /* access modifiers changed from: private */
    public static final Unit c1(MusicTabLikedFragment musicTabLikedFragment, Pair pair) {
        kx.a aVar = kx.a.f75619a;
        String classTag = musicTabLikedFragment.getClassTag();
        aVar.a(classTag + " --> initViewModel() --> showPlayer(it.second)");
        Subject subject = (Subject) pair.getSecond();
        if (subject != null) {
            musicTabLikedFragment.p1(subject);
            musicTabLikedFragment.n1(subject);
        }
        return Unit.f74408a;
    }

    private final void d1() {
        List<Object> data;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        MusicLikedDbBean musicLikedDbBean;
        MusicLikedDbBean musicLikedDbBean2;
        g h11 = l0.f2391a.h();
        String str8 = null;
        if (h11 == null || !h11.isPlaying()) {
            MediaItem q11 = MusicFloatManager.f52649h.b().q();
            if (q11 == null) {
                com.transsion.videodetail.music.adapter.a t02 = t0();
                if (t02 != null && (data = t02.getData()) != null) {
                    Iterator it = data.iterator();
                    while (it.hasNext()) {
                        MusicLikedMultiItemEntity musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) it.next();
                        if (m.f34545a.e()) {
                            MusicLikedDbBean musicLikedDbBean3 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean3 != null) {
                                str = musicLikedDbBean3.getSubjectId();
                            } else {
                                str = null;
                            }
                            MusicLikedDbBean musicLikedDbBean4 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean4 != null) {
                                str2 = musicLikedDbBean4.getPath();
                            } else {
                                str2 = null;
                            }
                            G0(str, str2, false);
                            kx.a aVar = kx.a.f75619a;
                            String classTag = getClassTag();
                            MusicLikedDbBean musicLikedDbBean5 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean5 != null) {
                                str3 = musicLikedDbBean5.getSubjectId();
                            } else {
                                str3 = null;
                            }
                            MusicLikedDbBean musicLikedDbBean6 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean6 != null) {
                                str8 = musicLikedDbBean6.getPath();
                            }
                            aVar.a(classTag + " --> onPlayAllClick() --> 有网络默认播放第一个 --> subjectId = " + str3 + " --> path = " + str8);
                            return;
                        } else if (musicLikedMultiItemEntity.isDownloaded()) {
                            MusicLikedDbBean musicLikedDbBean7 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean7 != null) {
                                str4 = musicLikedDbBean7.getSubjectId();
                            } else {
                                str4 = null;
                            }
                            MusicLikedDbBean musicLikedDbBean8 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean8 != null) {
                                str5 = musicLikedDbBean8.getPath();
                            } else {
                                str5 = null;
                            }
                            G0(str4, str5, false);
                            kx.a aVar2 = kx.a.f75619a;
                            String classTag2 = getClassTag();
                            MusicLikedDbBean musicLikedDbBean9 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean9 != null) {
                                str6 = musicLikedDbBean9.getSubjectId();
                            } else {
                                str6 = null;
                            }
                            MusicLikedDbBean musicLikedDbBean10 = musicLikedMultiItemEntity.getMusicLikedDbBean();
                            if (musicLikedDbBean10 != null) {
                                str8 = musicLikedDbBean10.getPath();
                            }
                            aVar2.a(classTag2 + " --> onPlayAllClick() --> 无网络情况默认播放第一个已下载的Music --> subjectId = " + str6 + " --> path = " + str8);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            u0().E(q11.getSubjectId(), new j0(this, q11));
            return;
        }
        kx.a.f75619a.a(getClassTag() + " --> onPlayAllClick() --> 若已在播放当前列表 --> 打开详情页");
        MusicLikedMultiItemEntity o02 = o0();
        if (o02 == null) {
            o02 = r0();
        }
        if (o02 == null || (musicLikedDbBean2 = o02.getMusicLikedDbBean()) == null) {
            str7 = null;
        } else {
            str7 = musicLikedDbBean2.getSubjectId();
        }
        if (!(o02 == null || (musicLikedDbBean = o02.getMusicLikedDbBean()) == null)) {
            str8 = musicLikedDbBean.getPath();
        }
        G0(str7, str8, false);
    }

    /* access modifiers changed from: private */
    public static final Unit e1(MusicTabLikedFragment musicTabLikedFragment, MediaItem mediaItem, String str) {
        Intrinsics.h(str, "path");
        kx.a aVar = kx.a.f75619a;
        String classTag = musicTabLikedFragment.getClassTag();
        String subjectId = mediaItem.getSubjectId();
        aVar.a(classTag + " --> onPlayAllClick() --> 继续播放 --> subjectId = " + subjectId + " --> path = " + str);
        musicTabLikedFragment.G0(mediaItem.getSubjectId(), str, false);
        return Unit.f74408a;
    }

    private final void f1(String str) {
        if (str != null) {
            u0().E(str, new k0(this, str));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit g1(MusicTabLikedFragment musicTabLikedFragment, String str, String str2) {
        Intrinsics.h(str2, "path");
        if (!TextUtils.isEmpty(str2)) {
            musicTabLikedFragment.h1(str);
        } else if (m.f34545a.e()) {
            MovieDetailViewModel.T(musicTabLikedFragment.X0(), 0, str, (Integer) null, 4, (Object) null);
            MovieDetailViewModel.E(musicTabLikedFragment.X0(), str, (Integer) null, false, 6, (Object) null);
        } else {
            kx.a aVar = kx.a.f75619a;
            String classTag = musicTabLikedFragment.getClassTag();
            aVar.b(classTag + " --> playNext() --> 当前无网络、无下载 --> 失败 / 继续切换下一首");
            musicTabLikedFragment.i1(str);
        }
        return Unit.f74408a;
    }

    private final void h1(String str) {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicTabLikedFragment$playDownloadMusic$1(this, str, (Continuation<? super MusicTabLikedFragment$playDownloadMusic$1>) null), 3, (Object) null);
    }

    private final void i1(String str) {
        String w02 = w0(str);
        if (w02 != null) {
            f1(w02);
            return;
        }
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        aVar.b(classTag + " --> onCompletion() --> 内存处理 --> 列表循环 --> 加载失败");
    }

    /* access modifiers changed from: private */
    public final void j1(DownloadBean downloadBean) {
        String str;
        String str2;
        String str3;
        String str4;
        p1((Subject) null);
        String subjectId = downloadBean.getSubjectId();
        if (subjectId == null) {
            str = "";
        } else {
            str = subjectId;
        }
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        String subjectName = downloadBean.getSubjectName();
        if (subjectName == null) {
            str2 = "";
        } else {
            str2 = subjectName;
        }
        String pageName = getPageName();
        List Y0 = Y0(downloadBean);
        String cover = downloadBean.getCover();
        if (cover == null) {
            str3 = "";
        } else {
            str3 = cover;
        }
        String thumbnail = downloadBean.getThumbnail();
        if (thumbnail == null) {
            str4 = "";
        } else {
            str4 = thumbnail;
        }
        int subjectType = downloadBean.getSubjectType();
        String ops = downloadBean.getOps();
        go.a aVar = new go.a(str, playMimeType, 0, 0, 0, str2, (String) null, "", pageName, Y0, str3, str4, "", 0, Integer.valueOf(subjectType), false, downloadBean.getTitleName(), ops, 32832, (DefaultConstructorMarker) null);
        aVar.A((Subject) null);
        kx.a aVar2 = kx.a.f75619a;
        String classTag = getClassTag();
        fo.a aVar3 = this.f69882f;
        aVar2.a(classTag + " --> playOfflineMusic() --> 播放本地文件 --> addDataSource = " + aVar + "  --> playerControl = " + aVar3);
        fo.a aVar4 = this.f69882f;
        if (aVar4 != null) {
            aVar4.setDataSource(aVar);
        }
    }

    private final void k1(Subject subject) {
        String str;
        int i11 = 0;
        Integer durationSeconds = subject.getDurationSeconds();
        if (durationSeconds != null) {
            i11 = durationSeconds.intValue();
        }
        Integer valueOf = Integer.valueOf(i11);
        ResourceDetectors resourceDetector = subject.getResourceDetector();
        if (resourceDetector != null) {
            str = resourceDetector.getDownloadUrl();
        } else {
            str = null;
        }
        PreVideoAddress preVideoAddress = new PreVideoAddress((Integer) null, (String) null, valueOf, (Integer) null, (Integer) null, 0L, (Integer) null, str, "", 0);
        Cover stills = subject.getStills();
        if (stills == null) {
            stills = subject.getCover();
        }
        Trailer trailer = new Trailer(SubjectType.MUSIC.getValue(), preVideoAddress, stills, (String) null, (String) null, 24, (DefaultConstructorMarker) null);
        trailer.setSubjectId(subject.getSubjectId());
        trailer.setMusicName(subject.getTitle());
        l1(subject, trailer);
    }

    private final void l1(Subject subject, Trailer trailer) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i11;
        int i12;
        String averageHueLight;
        String thumbnail;
        String url;
        String subjectId = subject.getSubjectId();
        if (subjectId == null) {
            str = "";
        } else {
            str = subjectId;
        }
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        String title = subject.getTitle();
        if (title == null) {
            str2 = "";
        } else {
            str2 = title;
        }
        String pageName = getPageName();
        List Z0 = Z0(trailer);
        Cover cover = trailer.getCover();
        if (cover == null || (url = cover.getUrl()) == null) {
            str3 = "";
        } else {
            str3 = url;
        }
        Cover cover2 = trailer.getCover();
        if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
            str4 = "";
        } else {
            str4 = thumbnail;
        }
        Cover cover3 = subject.getCover();
        if (cover3 == null || (averageHueLight = cover3.getAverageHueLight()) == null) {
            str5 = "";
        } else {
            str5 = averageHueLight;
        }
        Integer durationSeconds = subject.getDurationSeconds();
        if (durationSeconds != null) {
            i11 = durationSeconds.intValue();
        } else {
            i11 = 0;
        }
        int i13 = i11;
        Integer subjectType = subject.getSubjectType();
        if (subjectType != null) {
            i12 = subjectType.intValue();
        } else {
            i12 = 1;
        }
        String ops = subject.getOps();
        go.a aVar = new go.a(str, playMimeType, 0, 0, 0, str2, (String) null, "", pageName, Z0, str3, str4, str5, i13, Integer.valueOf(i12), false, subject.getTitle(), ops, 32832, (DefaultConstructorMarker) null);
        aVar.A(subject);
        kx.a aVar2 = kx.a.f75619a;
        String classTag = getClassTag();
        fo.a aVar3 = this.f69882f;
        aVar2.a(classTag + " --> playTrailer() --> 当前有网络，没有下载资源 --> 播放流媒体数据 --> addDataSource = " + aVar + " -->  playerControl = " + aVar3);
        fo.a aVar4 = this.f69882f;
        if (aVar4 != null) {
            aVar4.setDataSource(aVar);
        }
    }

    private final void n1(Subject subject) {
        u0().E(subject.getSubjectId(), new l0(this, subject));
    }

    /* access modifiers changed from: private */
    public static final Unit o1(MusicTabLikedFragment musicTabLikedFragment, Subject subject, String str) {
        Intrinsics.h(str, "path");
        if (TextUtils.isEmpty(str)) {
            musicTabLikedFragment.k1(subject);
        } else {
            musicTabLikedFragment.h1(subject.getSubjectId());
        }
        return Unit.f74408a;
    }

    private final void p1(Subject subject) {
        Context context;
        int i11;
        LongVodPageType longVodPageType;
        String str;
        Integer subjectType;
        if (this.f69882f == null && (context = getContext()) != null) {
            if (subject == null || (subjectType = subject.getSubjectType()) == null) {
                i11 = SubjectType.MOVIE.getValue();
            } else {
                i11 = subjectType.intValue();
            }
            if (i11 == SubjectType.MUSIC.getValue()) {
                longVodPageType = LongVodPageType.MUSIC;
            } else {
                longVodPageType = LongVodPageType.MUSIC;
            }
            LongVodPageType longVodPageType2 = longVodPageType;
            if (((e) getMViewBinding()) != null) {
                LongVodPlayerView longVodPlayerView = new LongVodPlayerView(context);
                String pageName = getPageName();
                String name = longVodPageType2.name();
                if (subject != null) {
                    str = subject.getSubjectId();
                } else {
                    str = null;
                }
                a.C0706a.a(longVodPlayerView, pageName, longVodPageType2, name + str, (FrameLayout) null, (ViewGroup) null, (List) null, (LongVodContentType) null, 96, (Object) null);
                longVodPlayerView.setFeedBackVisible(true);
                longVodPlayerView.setMusicLikedFragment(true);
                this.f69882f = longVodPlayerView;
            }
        }
    }

    public void F0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void G0(String str, String str2, boolean z10) {
        K0(getPageName(), z10);
        if (TextUtils.isEmpty(str)) {
            uh.b.f35468a.d(R$string.error_load_failed);
        } else if (m.f34545a.e() || !TextUtils.isEmpty(str2)) {
            Navigator.x(TheRouter.c("/playvideo/music_detail").K("id", str).z("is_music_liked_fragment", true), getContext(), (bg.c) null, 2, (Object) null);
        } else {
            uh.b.f35468a.d(com.transsion.videodetail.R$string.music_no_network);
            MusicFloatManager.f52649h.b().n();
        }
    }

    public String getPageName() {
        return "music_tab_liked_fragment";
    }

    public void initListener() {
        AppCompatTextView appCompatTextView;
        MusicLikedListEmptyView musicLikedListEmptyView;
        View exploreNowView;
        super.initListener();
        e eVar = (e) getMViewBinding();
        if (!(eVar == null || (musicLikedListEmptyView = eVar.f74278b) == null || (exploreNowView = musicLikedListEmptyView.getExploreNowView()) == null)) {
            exploreNowView.setOnClickListener(new h0(this));
        }
        e eVar2 = (e) getMViewBinding();
        if (eVar2 != null && (appCompatTextView = eVar2.f74282f) != null) {
            lx.a aVar = lx.a.f75663a;
            String string = getResources().getString(com.transsion.videodetail.R$string.music_play_all);
            aVar.a(appCompatTextView, "  " + string, androidx.core.content.b.getDrawable(Utils.a(), R$drawable.music_pause));
            appCompatTextView.setOnClickListener(new i0(this));
        }
    }

    public void initViewData() {
        ViewGroup.LayoutParams layoutParams;
        View view;
        super.initViewData();
        e eVar = (e) getMViewBinding();
        if (eVar == null || (view = eVar.f74284h) == null) {
            layoutParams = null;
        } else {
            layoutParams = view.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.b) layoutParams).height = d.c() + a0.a(52.0f) + a0.a(30.0f);
    }

    public void initViewModel() {
        super.initViewModel();
        X0().F().j(this, new b(new f0(this)));
    }

    public final void m1(Function0 function0) {
        this.f69880d = function0;
    }

    public void onCompletion(ao.e eVar) {
        MediaItem i11;
        MediaItem i12;
        super.onCompletion(eVar);
        if (kx.b.f75620a.a()) {
            kx.a aVar = kx.a.f75619a;
            String classTag = getClassTag();
            aVar.b(classTag + " --> onCompletion() --> 详情页处理");
            return;
        }
        int i13 = a.f69884a[kx.c.f75622a.b().ordinal()];
        if (i13 != 1) {
            String str = null;
            if (i13 == 2) {
                kx.a aVar2 = kx.a.f75619a;
                String classTag2 = getClassTag();
                aVar2.a(classTag2 + " --> onCompletion() --> Tab 内存处理 --> MusicLoopEnum.LIST_LOOP --> 列表循环");
                if (!(eVar == null || (i11 = eVar.i()) == null)) {
                    str = i11.getSubjectId();
                }
                i1(str);
            } else if (i13 == 3) {
                kx.a aVar3 = kx.a.f75619a;
                String classTag3 = getClassTag();
                aVar3.a(classTag3 + " --> onCompletion() --> Tab 内存处理 --> MusicLoopEnum.SINGLE_LOOP --> 单曲循环");
                if (!(eVar == null || (i12 = eVar.i()) == null)) {
                    str = i12.getSubjectId();
                }
                f1(str);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            kx.a aVar4 = kx.a.f75619a;
            String classTag4 = getClassTag();
            aVar4.a(classTag4 + " --> onCompletion() --> Tab 内存处理 --> MusicLoopEnum.NORMAL --> 播放结束");
        }
    }

    public MusicLikedUITypeEnum x0() {
        return MusicLikedUITypeEnum.MUSIC_TAB;
    }

    public void E0() {
    }

    public void H0(ao.e eVar) {
    }
}
