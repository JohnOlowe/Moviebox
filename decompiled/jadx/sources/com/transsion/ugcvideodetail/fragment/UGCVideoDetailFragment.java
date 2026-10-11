package com.transsion.ugcvideodetail.fragment;

import ak.o;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.google.android.material.appbar.AppBarLayout;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.hepler.e;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCLocalVideoDetailInfoView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailAboutCourseView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import fo.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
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
import kotlin.text.StringsKt;
import lg.a;
import lj.i1;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import ox.e;
import qv.i;
import sx.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 t2\u00020\u0001:\u0001uB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u0019J%\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0006H\u0014¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0006H\u0014¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u001aH\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0003J\u000f\u00102\u001a\u00020\u0006H\u0014¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0003J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002042\u0006\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b:\u00106J\u0017\u0010=\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0014¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0003R\u001b\u0010I\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010KR\u0018\u0010R\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010KR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010XR\u0018\u0010`\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010KR\u001a\u0010c\u001a\u00020\u000f8\u0016XD¢\u0006\f\n\u0004\ba\u0010K\u001a\u0004\bb\u0010.R\u001a\u0010f\u001a\u00020\u000f8\u0016XD¢\u0006\f\n\u0004\bd\u0010K\u001a\u0004\be\u0010.R\u001c\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0g8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001c\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040g8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010jR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160g8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010jR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006v"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailFragment;", "Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailBaseFragment;", "<init>", "()V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "", "E1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "previousVideo", "w1", "detail", "D1", "C1", "loadData", "", "errorMsg", "x1", "(Ljava/lang/String;)V", "r1", "A1", "l1", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;", "playInfo", "p1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;)V", "", "i1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;)Z", "B1", "j1", "v1", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayStream;", "videoDetailStream", "", "Lgo/c;", "o1", "(Ljava/util/List;)Ljava/util/List;", "receiveArguments", "initViewData", "F0", "H0", "isAudioShowNoNetworkLayout", "()Z", "w0", "()Ljava/lang/String;", "B0", "initViewModel", "onStart", "q0", "retryLoadData", "Landroid/view/View;", "getNoNetworkView", "()Landroid/view/View;", "isShowTitleLayout", "getEmptyView", "(Z)Landroid/view/View;", "getLoadingView", "Lcom/transsion/videofloat/bean/FloatActionType;", "actionType", "V0", "(Lcom/transsion/videofloat/bean/FloatActionType;)Z", "Lpx/a;", "u0", "()Lpx/a;", "logResume", "logPause", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "n", "Lkotlin/Lazy;", "m1", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "detailViewModel", "o", "Ljava/lang/String;", "ops", "p", "collectionId", "q", "subjectId", "r", "fromOptId", "", "s", "I", "bottomFragmentSelected", "t", "Z", "withoutHistory", "u", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ugcVideo", "v", "showNetErr", "w", "previousUgcVideoId", "x", "x0", "PAGE_NAME", "y", "getTAG", "TAG", "Landroidx/lifecycle/c0;", "Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "z", "Landroidx/lifecycle/c0;", "historyObserver", "A", "detailObserver", "B", "playInfoObserver", "", "C", "J", "resumeTimeStamp", "D", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCVideoDetailFragment extends UGCVideoDetailBaseFragment {
    public static final a D = new a((DefaultConstructorMarker) null);
    private final c0 A = new x0(this);
    private final c0 B = new y0(this);
    private long C;

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f68288n = FragmentViewModelLazyKt.a(this, Reflection.b(UGCVideoDetailViewModel.class), new UGCVideoDetailFragment$special$$inlined$activityViewModels$default$1(this), new UGCVideoDetailFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: o  reason: collision with root package name */
    private String f68289o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public String f68290p;

    /* renamed from: q  reason: collision with root package name */
    private String f68291q;

    /* renamed from: r  reason: collision with root package name */
    private String f68292r;

    /* renamed from: s  reason: collision with root package name */
    private int f68293s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f68294t;

    /* renamed from: u  reason: collision with root package name */
    private UGCVideo f68295u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f68296v;

    /* renamed from: w  reason: collision with root package name */
    private String f68297w;

    /* renamed from: x  reason: collision with root package name */
    private final String f68298x = "/ugc_video/detail";

    /* renamed from: y  reason: collision with root package name */
    private final String f68299y = "UGCVideoDetail";

    /* renamed from: z  reason: collision with root package name */
    private final c0 f68300z = new w0(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCVideoDetailFragment a() {
            return new UGCVideoDetailFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68301a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68301a = function1;
        }

        public final Function a() {
            return this.f68301a;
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
            this.f68301a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class c implements sx.a {
        c() {
        }

        public boolean a(px.a aVar) {
            return UGCVideoFloatManager.f68425b.q(aVar);
        }

        public void b(px.a aVar) {
            a.C0846a.a(this, aVar);
            UGCVideoFloatManager.f68425b.p(aVar);
        }

        public void c(px.a aVar) {
            UGCVideoFloatManager uGCVideoFloatManager = UGCVideoFloatManager.f68425b;
            uGCVideoFloatManager.o();
            uGCVideoFloatManager.s(aVar);
        }
    }

    /* compiled from: source */
    public static final class d implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCVideoDetailFragment f68302a;

        d(UGCVideoDetailFragment uGCVideoDetailFragment) {
            this.f68302a = uGCVideoDetailFragment;
        }

        public void a() {
            this.f68302a.j1();
        }

        public boolean b() {
            String D0;
            if (this.f68302a.f68296v && m.f34545a.e() && (D0 = this.f68302a.D0()) != null) {
                UGCVideoDetailFragment uGCVideoDetailFragment = this.f68302a;
                uGCVideoDetailFragment.m1().c0(D0, uGCVideoDetailFragment.f68290p);
            }
            return this.f68302a.f68296v;
        }

        public boolean c(FloatActionType floatActionType) {
            Intrinsics.h(floatActionType, "actionType");
            return this.f68302a.V0(floatActionType);
        }

        public void d(LongVodUiType longVodUiType) {
            boolean z10;
            UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
            Intrinsics.h(longVodUiType, "uiType");
            this.f68302a.O0(longVodUiType);
            if (longVodUiType != LongVodUiType.MIDDLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            e s02 = this.f68302a.s0();
            if (s02 != null) {
                s02.s(z10);
            }
            this.f68302a.m0();
            i iVar = (i) this.f68302a.getMViewBinding();
            if (iVar != null && (uGCVideoDetailPlayListView = iVar.f76848n) != null) {
                uGCVideoDetailPlayListView.pauseAnimatedImageSpans(z10);
            }
        }

        public View e() {
            return null;
        }

        public void f(go.a aVar) {
            UGCVideoDetailBaseFragment.p0(this.f68302a, (go.a) null, 1, (Object) null);
        }

        public void g(boolean z10) {
            AppCompatImageView appCompatImageView;
            int i11;
            i iVar = (i) this.f68302a.getMViewBinding();
            if (iVar != null && (appCompatImageView = iVar.f76843i) != null) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                appCompatImageView.setVisibility(i11);
            }
        }

        public void h(String str) {
            a.b.C0707a.a(this, str);
        }

        public void onCompletion() {
            this.f68302a.j1();
        }
    }

    private final void A1() {
        fo.a y02 = y0();
        if (y02 != null) {
            y02.showNoNetError();
        }
        this.f68296v = true;
    }

    private final void B1() {
        Context context;
        String str;
        LongVodPageType longVodPageType;
        String str2;
        List<UGCVideoHashTag> hashTags;
        UGCVideoHashTag uGCVideoHashTag;
        if (y0() == null && (context = getContext()) != null) {
            UGCVideo uGCVideo = this.f68295u;
            if (uGCVideo == null || (str = uGCVideo.getCategory()) == null) {
                str = UGCVideoType.MOVIE.getValue();
            }
            if (Intrinsics.c(str, UGCVideoType.MUSIC.getValue())) {
                longVodPageType = LongVodPageType.MUSIC;
            } else {
                longVodPageType = LongVodPageType.STREAM;
            }
            LongVodPageType longVodPageType2 = longVodPageType;
            i iVar = (i) getMViewBinding();
            if (iVar != null) {
                LongVodPlayerView longVodPlayerView = new LongVodPlayerView(context);
                String x02 = x0();
                String name = longVodPageType2.name();
                UGCVideo uGCVideo2 = this.f68295u;
                String str3 = null;
                if (uGCVideo2 != null) {
                    str2 = uGCVideo2.getUgcVideoId();
                } else {
                    str2 = null;
                }
                longVodPlayerView.init(x02, longVodPageType2, name + str2, (FrameLayout) null, (ViewGroup) null, CollectionsKt.l(), LongVodContentType.UGC_VIDEO_ONLINE);
                UGCVideo uGCVideo3 = this.f68295u;
                if (!(uGCVideo3 == null || (hashTags = uGCVideo3.getHashTags()) == null || (uGCVideoHashTag = (UGCVideoHashTag) CollectionsKt.k0(hashTags)) == null)) {
                    str3 = uGCVideoHashTag.getTitle();
                }
                longVodPlayerView.initAdHelper(str3);
                longVodPlayerView.setFeedBackVisible(true);
                iVar.f76841g.addView(longVodPlayerView);
                P0(longVodPlayerView);
            }
            fo.a y02 = y0();
            if (y02 != null) {
                y02.setCallback(new d(this));
            }
        }
    }

    private final void C1() {
        LinearLayout linearLayout;
        int i11;
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
        boolean i12 = o.f50104a.i();
        i iVar = (i) getMViewBinding();
        boolean z10 = false;
        if (!(iVar == null || (uGCVideoDetailPlayListView = iVar.f76848n) == null || uGCVideoDetailPlayListView.getVisibility() != 0)) {
            z10 = true;
        }
        i iVar2 = (i) getMViewBinding();
        if (iVar2 != null && (linearLayout = iVar2.f76844j) != null) {
            if (!i12 || z10) {
                i11 = dk.a.b(20);
            } else {
                i11 = dk.a.b(8);
            }
            if (linearLayout.getPaddingBottom() != i11) {
                linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), i11);
            }
        }
    }

    private final void D1(UGCVideo uGCVideo) {
        UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView;
        UGCVideoDetailInfoView uGCVideoDetailInfoView;
        uGCVideo.setOps(this.f68289o);
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (uGCVideoDetailInfoView = iVar.f76839e) == null)) {
            uGCVideoDetailInfoView.setData(uGCVideo);
        }
        i iVar2 = (i) getMViewBinding();
        if (!(iVar2 == null || (uGCVideoDetailAboutCourseView = iVar2.f76836b) == null)) {
            uGCVideoDetailAboutCourseView.setData(uGCVideo);
        }
        C1();
    }

    private final void E1(UGCVideo uGCVideo) {
        hj.b logViewConfig;
        HashMap g11;
        HashMap g12;
        hj.b logViewConfig2;
        HashMap g13;
        hj.b logViewConfig3;
        HashMap g14;
        HashMap g15;
        HashMap g16;
        HashMap g17;
        String str;
        HashMap g18;
        hj.b logViewConfig4 = getLogViewConfig();
        if (logViewConfig4 != null) {
            String ops = uGCVideo.getOps();
            if (ops == null) {
                ops = this.f68289o;
            }
            logViewConfig4.n(ops);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        String str2 = "";
        if (!(logViewConfig5 == null || (g18 = logViewConfig5.g()) == null)) {
            String ugcVideoId = uGCVideo.getUgcVideoId();
            if (ugcVideoId == null) {
                ugcVideoId = str2;
            }
            String str3 = (String) g18.put("content_id", ugcVideoId);
        }
        hj.b logViewConfig6 = getLogViewConfig();
        if (!(logViewConfig6 == null || (g17 = logViewConfig6.g()) == null)) {
            UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
            if ((belongToCollection == null || (str = belongToCollection.getCollectionId()) == null) && (str = this.f68290p) == null) {
                str = str2;
            }
            String str4 = (String) g17.put("belong_to_collection_id", str);
        }
        hj.b logViewConfig7 = getLogViewConfig();
        if (!(logViewConfig7 == null || (g16 = logViewConfig7.g()) == null)) {
            String subjectId = uGCVideo.getSubjectId();
            if (!(subjectId == null && (subjectId = this.f68291q) == null)) {
                str2 = subjectId;
            }
            String str5 = (String) g16.put("refer_subject_id", str2);
        }
        hj.b logViewConfig8 = getLogViewConfig();
        if (!(logViewConfig8 == null || (g15 = logViewConfig8.g()) == null)) {
            String str6 = (String) g15.put("content_type", "ugc_video");
        }
        String str7 = this.f68292r;
        if (!(str7 == null || (logViewConfig3 = getLogViewConfig()) == null || (g14 = logViewConfig3.g()) == null)) {
            String str8 = (String) g14.put("from_opt_id", str7);
        }
        String z02 = z0();
        if (!(z02 == null || (logViewConfig2 = getLogViewConfig()) == null || (g13 = logViewConfig2.g()) == null)) {
            String str9 = (String) g13.put("parent_content_id", z02);
        }
        hj.b logViewConfig9 = getLogViewConfig();
        if (!(logViewConfig9 == null || (g12 = logViewConfig9.g()) == null)) {
            String str10 = (String) g12.put("track_id", C0());
        }
        String A0 = A0();
        if (!(A0 == null || (logViewConfig = getLogViewConfig()) == null || (g11 = logViewConfig.g()) == null)) {
            String str11 = (String) g11.put("parent_track_id", A0);
        }
        hj.b logViewConfig10 = getLogViewConfig();
        if (logViewConfig10 != null) {
            logViewConfig10.k(true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean i1(com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r11) {
        /*
            r10 = this;
            g4.a r0 = r10.getMViewBinding()
            qv.i r0 = (qv.i) r0
            r1 = 0
            if (r0 == 0) goto L_0x0038
            com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView r0 = r0.f76848n
            if (r0 == 0) goto L_0x0038
            java.util.List r0 = r0.getPlayListData()
            if (r0 == 0) goto L_0x0038
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x001e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0039
            java.lang.Object r3 = r0.next()
            lj.i1 r3 = (lj.i1) r3
            boolean r4 = r3 instanceof com.transsion.ugcvideodetail.api.bean.UGCVideo
            if (r4 == 0) goto L_0x0031
            com.transsion.ugcvideodetail.api.bean.UGCVideo r3 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r3
            goto L_0x0032
        L_0x0031:
            r3 = r1
        L_0x0032:
            if (r3 == 0) goto L_0x001e
            r2.add(r3)
            goto L_0x001e
        L_0x0038:
            r2 = r1
        L_0x0039:
            r0 = 0
            if (r2 == 0) goto L_0x00a6
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x0043
            goto L_0x00a6
        L_0x0043:
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r5 = r10.getTAG()
            r8 = 4
            r9 = 0
            java.lang.String r6 = "checkHasNext 是剧集，判断下一集还是完成 "
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            java.util.Iterator r3 = r2.iterator()
        L_0x0055:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0071
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            java.lang.String r5 = r5.getUgcVideoId()
            java.lang.String r6 = r11.getUgcVideoId()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 == 0) goto L_0x0055
            goto L_0x0072
        L_0x0071:
            r4 = r1
        L_0x0072:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r4 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r4
            if (r4 == 0) goto L_0x00a6
            int r3 = r4.videoUGCPosition()
            int r3 = r3 + 1
            java.util.Iterator r2 = r2.iterator()
        L_0x0080:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0094
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            int r5 = r5.videoUGCPosition()
            if (r5 != r3) goto L_0x0080
            r1 = r4
        L_0x0094:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r1
            if (r1 == 0) goto L_0x00a6
            java.lang.String r0 = r1.getUgcVideoId()
            java.lang.String r11 = r11.getUgcVideoId()
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r0, r11)
            r0 = r11 ^ 1
        L_0x00a6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment.i1(com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j1() {
        /*
            r12 = this;
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r0 = r12.m1()
            androidx.lifecycle.LiveData r0 = r0.L()
            java.lang.Object r0 = r0.f()
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r0
            r1 = 0
            if (r0 == 0) goto L_0x0016
            boolean r2 = r12.i1(r0)
            goto L_0x0017
        L_0x0016:
            r2 = r1
        L_0x0017:
            if (r2 == 0) goto L_0x00db
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r12.getTAG()
            r7 = 4
            r8 = 0
            java.lang.String r5 = "checkPlayNextOrReplay 是剧集，判断下一集还是完成 "
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            g4.a r2 = r12.getMViewBinding()
            qv.i r2 = (qv.i) r2
            r3 = 0
            if (r2 == 0) goto L_0x005f
            com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView r2 = r2.f76848n
            if (r2 == 0) goto L_0x005f
            java.util.List r2 = r2.getPlayListData()
            if (r2 == 0) goto L_0x005f
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0045:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0060
            java.lang.Object r5 = r2.next()
            lj.i1 r5 = (lj.i1) r5
            boolean r6 = r5 instanceof com.transsion.ugcvideodetail.api.bean.UGCVideo
            if (r6 == 0) goto L_0x0058
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            goto L_0x0059
        L_0x0058:
            r5 = r3
        L_0x0059:
            if (r5 == 0) goto L_0x0045
            r4.add(r5)
            goto L_0x0045
        L_0x005f:
            r4 = r3
        L_0x0060:
            r2 = 1
            if (r4 == 0) goto L_0x006c
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r5 = r1
            goto L_0x006d
        L_0x006c:
            r5 = r2
        L_0x006d:
            if (r5 != 0) goto L_0x00f2
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r12.getTAG()
            r10 = 4
            r11 = 0
            java.lang.String r8 = "checkHasNext 是剧集，判断下一集还是完成 "
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            java.util.Iterator r5 = r4.iterator()
        L_0x0081:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00a0
            java.lang.Object r6 = r5.next()
            r7 = r6
            com.transsion.ugcvideodetail.api.bean.UGCVideo r7 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r7
            java.lang.String r7 = r7.getUgcVideoId()
            kotlin.jvm.internal.Intrinsics.e(r0)
            java.lang.String r8 = r0.getUgcVideoId()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
            if (r7 == 0) goto L_0x0081
            goto L_0x00a1
        L_0x00a0:
            r6 = r3
        L_0x00a1:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r6 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r6
            if (r6 == 0) goto L_0x00f2
            int r0 = r6.videoUGCPosition()
            int r0 = r0 + r2
            java.util.Iterator r4 = r4.iterator()
        L_0x00ae:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00c7
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.transsion.ugcvideodetail.api.bean.UGCVideo r6 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r6
            int r6 = r6.videoUGCPosition()
            if (r6 != r0) goto L_0x00c3
            r6 = r2
            goto L_0x00c4
        L_0x00c3:
            r6 = r1
        L_0x00c4:
            if (r6 == 0) goto L_0x00ae
            r3 = r5
        L_0x00c7:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r3 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r3
            if (r3 == 0) goto L_0x00f2
            java.lang.String r0 = r3.getUgcVideoId()
            if (r0 == 0) goto L_0x00f2
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r1 = r12.m1()
            java.lang.String r2 = r12.f68290p
            r1.c0(r0, r2)
            goto L_0x00f2
        L_0x00db:
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r12.getTAG()
            r7 = 4
            r8 = 0
            java.lang.String r5 = "checkPlayInfo 没有下一集"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            fo.a r0 = r12.y0()
            if (r0 == 0) goto L_0x00f2
            r0.showReplay()
        L_0x00f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment.j1():void");
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [androidx.fragment.app.FragmentActivity] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void k1(com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment r6, com.transsion.ugcvideodetail.api.bean.UGCVideo r7) {
        /*
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r6.getTAG()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "detailObserver: "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            if (r7 == 0) goto L_0x00c0
            java.lang.String r0 = r7.getUgcVideoId()
            java.lang.String r1 = r6.f68297w
            if (r1 == 0) goto L_0x0031
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r0)
            if (r1 != 0) goto L_0x0031
            if (r0 == 0) goto L_0x0031
            r1 = 1
            goto L_0x0032
        L_0x0031:
            r1 = 0
        L_0x0032:
            if (r1 == 0) goto L_0x003b
            com.transsion.ugcvideodetail.api.bean.UGCVideo r2 = r6.f68295u
            if (r2 == 0) goto L_0x003b
            r6.w1(r2)
        L_0x003b:
            r6.l0()
            r6.f68295u = r7
            r6.T0(r0)
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r2 = r6.m1()
            androidx.lifecycle.b0 r2 = r2.D()
            java.lang.String r3 = r6.D0()
            r2.q(r3)
            java.lang.String r2 = r6.f68290p
            r3 = 0
            if (r2 == 0) goto L_0x005d
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0078
        L_0x005d:
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r2 = r7.getBelongToCollection()
            if (r2 == 0) goto L_0x0068
            java.lang.String r2 = r2.getCollectionId()
            goto L_0x0069
        L_0x0068:
            r2 = r3
        L_0x0069:
            r6.f68290p = r2
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r2 = r6.m1()
            androidx.lifecycle.b0 r2 = r2.B()
            java.lang.String r4 = r6.f68290p
            r2.q(r4)
        L_0x0078:
            java.lang.String r2 = r7.getCategory()
            r6.K0(r2)
            r6.r1()
            r6.D1(r7)
            r6.showContentView()
            if (r1 == 0) goto L_0x00a6
            java.lang.String r1 = r6.f68297w
            r6.Q0(r1)
            java.lang.String r1 = r6.C0()
            r6.R0(r1)
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            r6.S0(r1)
        L_0x00a6:
            r6.E1(r7)
            androidx.fragment.app.FragmentActivity r1 = r6.getActivity()
            boolean r2 = r1 instanceof com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity
            if (r2 == 0) goto L_0x00b4
            r3 = r1
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r3 = (com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity) r3
        L_0x00b4:
            if (r3 == 0) goto L_0x00bd
            java.lang.String r7 = r7.getCategory()
            r3.O0(r7)
        L_0x00bd:
            r6.f68297w = r0
            goto L_0x00c5
        L_0x00c0:
            java.lang.String r7 = "视频信息为空"
            r6.x1(r7)
        L_0x00c5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment.k1(com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment, com.transsion.ugcvideodetail.api.bean.UGCVideo):void");
    }

    private final void l1() {
        fo.a y02 = y0();
        if (y02 != null) {
            y02.removeNoNetError();
        }
        this.f68296v = false;
    }

    private final void loadData() {
        String D0 = D0();
        String str = null;
        if (D0 != null) {
            if (StringsKt.q0(D0)) {
                D0 = null;
            }
            if (D0 != null) {
                m1().c0(D0, this.f68290p);
                return;
            }
        }
        String str2 = this.f68291q;
        if (str2 != null) {
            if (!StringsKt.q0(str2)) {
                str = str2;
            }
            if (str != null) {
                m1().d0(str);
                return;
            }
        }
        x1("视频ID不能为空");
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailViewModel m1() {
        return (UGCVideoDetailViewModel) this.f68288n.getValue();
    }

    /* access modifiers changed from: private */
    public static final void n1(UGCVideoDetailFragment uGCVideoDetailFragment, View view) {
        uGCVideoDetailFragment.requireActivity().finish();
    }

    private final List o1(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                UGCVideoPlayStream uGCVideoPlayStream = (UGCVideoPlayStream) it.next();
                go.c cVar = new go.c(UGCVideoFloatManager.f68425b.i(uGCVideoPlayStream.getFormat()), uGCVideoPlayStream.getId(), uGCVideoPlayStream.getUrl(), uGCVideoPlayStream.getResolutions(), uGCVideoPlayStream.getSize(), uGCVideoPlayStream.getDuration(), uGCVideoPlayStream.getSignCookie(), (String) null, 128, (DefaultConstructorMarker) null);
                cVar.l(uGCVideoPlayStream.getIdType());
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private final void p1(UGCVideoPlayInfo uGCVideoPlayInfo) {
        if (this.f68295u == null) {
            a.C0299a.f(lg.a.f27369a, getTAG(), "handlePlayInfo, ugcVideo is null", false, 4, (Object) null);
            return;
        }
        fo.a y02 = y0();
        if (y02 != null) {
            y02.hasNextEpisode(i1(uGCVideoPlayInfo));
        }
        v1(uGCVideoPlayInfo);
    }

    /* access modifiers changed from: private */
    public static final void q1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        a.C0299a aVar = lg.a.f27369a;
        String tag = uGCVideoDetailFragment.getTAG();
        boolean z10 = uGCVideoDetailFragment.f68294t;
        a.C0299a.f(aVar, tag, "historyObserver: " + uGCVideoDetailPlayBean + ", withoutHistory=" + z10, false, 4, (Object) null);
        if (uGCVideoDetailPlayBean != null && !uGCVideoDetailFragment.f68294t) {
            uGCVideoDetailFragment.T0(uGCVideoDetailPlayBean.getUgcVideoId());
            uGCVideoDetailFragment.m1().D().q(uGCVideoDetailFragment.D0());
        }
        uGCVideoDetailFragment.loadData();
    }

    private final void r1() {
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        AppBarLayout appBarLayout;
        UGCVideoDetailViewModel m12 = m1();
        UGCVideo uGCVideo = this.f68295u;
        i iVar = (i) getMViewBinding();
        if (iVar != null) {
            magicIndicator = iVar.f76846l;
        } else {
            magicIndicator = null;
        }
        i iVar2 = (i) getMViewBinding();
        if (iVar2 != null) {
            viewPager2 = iVar2.f76853s;
        } else {
            viewPager2 = null;
        }
        String x02 = x0();
        UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO;
        String str = this.f68292r;
        int i11 = this.f68293s;
        i iVar3 = (i) getMViewBinding();
        if (iVar3 != null) {
            appBarLayout = iVar3.f76837c;
        } else {
            appBarLayout = null;
        }
        N0(new e(this, m12, uGCVideo, (DownloadBean) null, magicIndicator, viewPager2, x02, uGCVideoPlayFrom, str, i11, appBarLayout));
    }

    /* access modifiers changed from: private */
    public static final Unit s1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoDetailViewModel.b bVar) {
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
        List<i1> list;
        if (bVar != null) {
            String a11 = bVar.a();
            List b11 = bVar.b();
            i iVar = (i) uGCVideoDetailFragment.getMViewBinding();
            if (iVar != null) {
                uGCVideoDetailPlayListView = iVar.f76848n;
            } else {
                uGCVideoDetailPlayListView = null;
            }
            if (uGCVideoDetailPlayListView == null || (list = uGCVideoDetailPlayListView.getPlayListData()) == null) {
                list = CollectionsKt.l();
            }
            Iterable<i1> iterable = list;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (i1 videoUGCId : iterable) {
                    if (Intrinsics.c(videoUGCId.videoUGCId(), a11)) {
                        a.C0299a aVar = lg.a.f27369a;
                        String tag = uGCVideoDetailFragment.getTAG();
                        a.C0299a.f(aVar, tag, "replacePlayListDataLiveData: Video " + a11 + " already exists in detail play list, skipping replace", false, 4, (Object) null);
                        return Unit.f74408a;
                    }
                }
            }
            a.C0299a aVar2 = lg.a.f27369a;
            String tag2 = uGCVideoDetailFragment.getTAG();
            int size = b11.size();
            a.C0299a.f(aVar2, tag2, "replacePlayListDataLiveData: Received " + size + " items to replace play list for video " + a11, false, 4, (Object) null);
            if (uGCVideoDetailPlayListView != null) {
                uGCVideoDetailPlayListView.replacePlayListData(b11);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoList uGCVideoList) {
        uGCVideoDetailFragment.C1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void u1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoPlayInfo uGCVideoPlayInfo) {
        a.C0299a aVar = lg.a.f27369a;
        String tag = uGCVideoDetailFragment.getTAG();
        a.C0299a.f(aVar, tag, "playInfoObserver: " + uGCVideoPlayInfo, false, 4, (Object) null);
        if (uGCVideoPlayInfo != null) {
            uGCVideoDetailFragment.p1(uGCVideoPlayInfo);
        }
        if (uGCVideoPlayInfo != null || m.f34545a.e()) {
            uGCVideoDetailFragment.l1();
        } else {
            uGCVideoDetailFragment.A1();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void v1(com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r32) {
        /*
            r31 = this;
            r0 = r31
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r0.f68295u
            r2 = 1
            if (r1 == 0) goto L_0x000e
            boolean r1 = r1.isFamilyModeIntercept()
            if (r1 != r2) goto L_0x000e
            return
        L_0x000e:
            if (r32 == 0) goto L_0x0154
            java.util.List r1 = r32.getResources()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x001c
            goto L_0x0154
        L_0x001c:
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r1 = r31.m1()
            androidx.lifecycle.LiveData r1 = r1.J()
            java.lang.Object r1 = r1.f()
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r1 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r1
            boolean r3 = r0.f68294t
            r4 = 0
            r5 = 0
            if (r3 != 0) goto L_0x004b
            if (r1 == 0) goto L_0x0038
            java.lang.String r3 = r1.getUgcVideoId()
            goto L_0x0039
        L_0x0038:
            r3 = r4
        L_0x0039:
            java.lang.String r7 = r32.getUgcVideoId()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r7)
            if (r3 == 0) goto L_0x004b
            if (r1 == 0) goto L_0x004b
            long r7 = r1.getProgress()
            r12 = r7
            goto L_0x004c
        L_0x004b:
            r12 = r5
        L_0x004c:
            com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager r1 = com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager.f68425b
            java.util.List r3 = r32.getResources()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.k0(r3)
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream r3 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream) r3
            java.lang.String r7 = ""
            if (r3 == 0) goto L_0x0062
            java.lang.String r3 = r3.getFormat()
            if (r3 != 0) goto L_0x0063
        L_0x0062:
            r3 = r7
        L_0x0063:
            com.transsion.player.enum.PlayMimeType r11 = r1.i(r3)
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r3 = r31.getTAG()
            java.lang.String r8 = r32.getUgcVideoId()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r9 = r0.f68295u
            if (r9 == 0) goto L_0x0079
            java.lang.String r4 = r9.getUgcVideoId()
        L_0x0079:
            boolean r9 = r0.f68294t
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r14 = "playVideo  playInfo:"
            r10.append(r14)
            r10.append(r8)
            java.lang.String r8 = "  ugcVideo:"
            r10.append(r8)
            r10.append(r4)
            java.lang.String r4 = ", historyProgress:"
            r10.append(r4)
            r10.append(r12)
            java.lang.String r4 = ", withoutHistory:"
            r10.append(r4)
            r10.append(r9)
            java.lang.String r4 = r10.toString()
            r1.c(r3, r4, r2)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r0.f68295u
            if (r1 == 0) goto L_0x0153
            java.lang.String r2 = r1.getTitle()
            if (r2 != 0) goto L_0x00b4
            r16 = r7
            goto L_0x00b6
        L_0x00b4:
            r16 = r2
        L_0x00b6:
            java.lang.String r17 = r1.getTitle()
            java.lang.String r2 = r31.v0()
            if (r2 != 0) goto L_0x00c3
            r18 = r7
            goto L_0x00c5
        L_0x00c3:
            r18 = r2
        L_0x00c5:
            java.lang.String r19 = r31.x0()
            java.util.List r2 = r32.getResources()
            java.util.List r20 = r0.o1(r2)
            com.transsion.moviedetailapi.bean.Cover r2 = r1.getCover()
            if (r2 == 0) goto L_0x00e1
            java.lang.String r2 = r2.getUrl()
            if (r2 != 0) goto L_0x00de
            goto L_0x00e1
        L_0x00de:
            r21 = r2
            goto L_0x00e3
        L_0x00e1:
            r21 = r7
        L_0x00e3:
            com.transsion.moviedetailapi.bean.Cover r2 = r1.getCover()
            if (r2 == 0) goto L_0x00f3
            java.lang.String r2 = r2.getThumbnail()
            if (r2 != 0) goto L_0x00f0
            goto L_0x00f3
        L_0x00f0:
            r22 = r2
            goto L_0x00f5
        L_0x00f3:
            r22 = r7
        L_0x00f5:
            com.transsion.moviedetailapi.bean.Cover r2 = r1.getCover()
            if (r2 == 0) goto L_0x0105
            java.lang.String r2 = r2.getAverageHueLight()
            if (r2 != 0) goto L_0x0102
            goto L_0x0105
        L_0x0102:
            r23 = r2
            goto L_0x0107
        L_0x0105:
            r23 = r7
        L_0x0107:
            java.lang.Long r2 = r1.getDuration()
            if (r2 == 0) goto L_0x0111
            long r5 = r2.longValue()
        L_0x0111:
            int r2 = (int) r5
            r24 = r2
            java.lang.String r28 = r1.getOps()
            java.lang.String r27 = r1.getTitle()
            go.a r2 = new go.a
            r9 = r2
            r29 = 49152(0xc000, float:6.8877E-41)
            r30 = 0
            java.lang.String r10 = ""
            r14 = 0
            r15 = 0
            r25 = 0
            r26 = 0
            r9.<init>(r10, r11, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r2.B(r1)
            r31.B1()
            fo.a r1 = r31.y0()
            if (r1 == 0) goto L_0x014a
            java.lang.String r3 = r31.z0()
            java.lang.String r4 = r31.C0()
            java.lang.String r5 = r31.A0()
            r1.updateReportId(r3, r4, r5)
        L_0x014a:
            fo.a r1 = r31.y0()
            if (r1 == 0) goto L_0x0153
            r1.setDataSource(r2)
        L_0x0153:
            return
        L_0x0154:
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r31.getTAG()
            r7 = 4
            r8 = 0
            java.lang.String r5 = "空返回"
            r6 = 0
            lg.a.C0299a.l(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment.v1(com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo):void");
    }

    private final void w1(UGCVideo uGCVideo) {
        if (uGCVideo != null) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            String ugcVideoId = uGCVideo.getUgcVideoId();
            a.C0299a.f(aVar, tag, "reportVideoSwitch: previousVideo=" + ugcVideoId, false, 4, (Object) null);
            logPause();
            logResume();
        }
    }

    private final void x1(String str) {
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        a.C0299a.l(aVar, tag, "showErrorView: " + str, false, 4, (Object) null);
        if (!m.f34545a.e()) {
            PageStatusFragment.showNoNetworkView$default(this, false, 1, (Object) null);
        } else {
            PageStatusFragment.showEmptyView$default(this, false, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void y1(FragmentActivity fragmentActivity, px.a aVar, FloatActionType floatActionType, UGCVideoDetailFragment uGCVideoDetailFragment) {
        boolean z10;
        ox.e b11 = ox.e.f76209a.b();
        if (uGCVideoDetailFragment.t0() == LongVodUiType.LAND) {
            z10 = true;
        } else {
            z10 = false;
        }
        b11.k(fragmentActivity, aVar, floatActionType, z10);
    }

    /* access modifiers changed from: private */
    public static final Unit z1(UGCVideoDetailFragment uGCVideoDetailFragment, FragmentActivity fragmentActivity, boolean z10) {
        fo.a y02;
        if (z10 && (y02 = uGCVideoDetailFragment.y0()) != null) {
            y02.exitFullScreen();
        }
        fo.a y03 = uGCVideoDetailFragment.y0();
        if (y03 != null) {
            y03.setFloatIsShow(z10);
        }
        if (z10) {
            fragmentActivity.finish();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    public String B0() {
        return this.f68291q;
    }

    /* access modifiers changed from: protected */
    public void F0() {
        UGCVideoDetailInfoView uGCVideoDetailInfoView;
        UGCVideoDetailInfoView uGCVideoDetailInfoView2;
        UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView;
        UGCVideoDetailInfoView uGCVideoDetailInfoView3;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (uGCVideoDetailInfoView3 = iVar.f76839e) == null)) {
            jg.c.k(uGCVideoDetailInfoView3);
        }
        i iVar2 = (i) getMViewBinding();
        if (!(iVar2 == null || (uGCLocalVideoDetailInfoView = iVar2.f76845k) == null)) {
            jg.c.g(uGCLocalVideoDetailInfoView);
        }
        i iVar3 = (i) getMViewBinding();
        if (!(iVar3 == null || (uGCVideoDetailInfoView2 = iVar3.f76839e) == null)) {
            uGCVideoDetailInfoView2.setParentFragment(this);
        }
        i iVar4 = (i) getMViewBinding();
        if (iVar4 != null && (uGCVideoDetailInfoView = iVar4.f76839e) != null) {
            uGCVideoDetailInfoView.setPageName(x0());
        }
    }

    /* access modifiers changed from: protected */
    public void H0() {
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (uGCVideoDetailPlayListView = iVar.f76848n) != null) {
            uGCVideoDetailPlayListView.setParentFragment(this, UGCVideoPlayFrom.ON_LINE_VIDEO);
        }
    }

    /* access modifiers changed from: protected */
    public boolean V0(FloatActionType floatActionType) {
        String str;
        boolean z10;
        boolean z11;
        ConstraintLayout b11;
        FloatActionType floatActionType2 = floatActionType;
        Intrinsics.h(floatActionType2, "actionType");
        UGCVideo uGCVideo = this.f68295u;
        if (uGCVideo == null || (str = uGCVideo.getCategory()) == null) {
            str = UGCVideoType.MOVIE.getValue();
        }
        boolean z12 = false;
        if (Intrinsics.c(str, UGCVideoType.MUSIC.getValue())) {
            a.C0299a.f(lg.a.f27369a, "VideoFloat", "showFloat2Window----music return", false, 4, (Object) null);
            return false;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            FloatActionType floatActionType3 = FloatActionType.ICON;
            if (floatActionType2 == floatActionType3 || com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
                px.a u02 = u0();
                if (u02 != null) {
                    if (floatActionType2 == floatActionType3 || u02.f().isPlaying()) {
                        e.a aVar = ox.e.f76209a;
                        if (aVar.b().c()) {
                            fo.a y02 = y0();
                            if (y02 != null) {
                                y02.hideBottomController(true);
                            }
                            lg.a.f27369a.c("VideoFloat-pip", "stream 当前可用画中画，使用画中画播放", true);
                            if (Build.VERSION.SDK_INT < 31 || floatActionType2 != FloatActionType.HOME) {
                                ox.e b12 = aVar.b();
                                if (t0() == LongVodUiType.LAND) {
                                    z12 = true;
                                }
                                b12.k(activity, u02, floatActionType2, z12);
                            } else {
                                i iVar = (i) getMViewBinding();
                                if (!(iVar == null || (b11 = iVar.getRoot()) == null)) {
                                    b11.postDelayed(new u0(activity, u02, floatActionType2, this), 1000);
                                }
                            }
                            return true;
                        }
                        a.C0299a.f(lg.a.f27369a, "VideoFloat", "checkShowFloatView----actionType:" + floatActionType2, false, 4, (Object) null);
                        ox.b c11 = ox.b.f76203a.c();
                        if (floatActionType2 == floatActionType3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (t0() == LongVodUiType.LAND) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c11.g(activity, u02, z10, z11, new v0(this, activity), new c());
                    } else {
                        lg.a.f27369a.c("VideoFloat-pip", "stream 视频暂停，无需触发画中画", true);
                        return false;
                    }
                }
            } else {
                lg.a.f27369a.c("VideoFloat", "设置页pip开关被关闭了", true);
                return false;
            }
        }
        return false;
    }

    public View getEmptyView(boolean z10) {
        View emptyView = super.getEmptyView(z10);
        yr.b.a(emptyView);
        return emptyView;
    }

    public View getLoadingView() {
        View inflate = LayoutInflater.from(requireContext()).inflate(R$layout.layout_ugc_video_detail_default_skeleton, getFlStateView(), false);
        ((AppCompatImageView) inflate.findViewById(R$id.ivBack)).setOnClickListener(new r0(this));
        return inflate;
    }

    public View getNoNetworkView() {
        View noNetworkView = super.getNoNetworkView();
        yr.b.a(noNetworkView);
        return noNetworkView;
    }

    public String getTAG() {
        return this.f68299y;
    }

    public void initViewData() {
        super.initViewData();
        showLoadingView();
    }

    public void initViewModel() {
        m1().D().q(D0());
        m1().B().q(this.f68290p);
        m1().J().j(this, this.f68300z);
        m1().G().j(this, this.A);
        m1().L().j(this, this.B);
        m1().Q().j(this, new b(new s0(this)));
        m1().M().j(this, new b(new t0(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return true;
    }

    public void logPause() {
        super.logPause();
        if (this.C != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.C;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "Report", new String[]{"UGCNormalVideoDetailFragment fb log duration:" + elapsedRealtime}, false, 4, (Object) null);
            com.transsion.baselib.report.e.f1667a.n("UGCNormalVideoDetailFragment", Long.valueOf(elapsedRealtime), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.C = SystemClock.elapsedRealtime();
    }

    public void onStart() {
        UGCVideoDetailInfoView uGCVideoDetailInfoView;
        UGCVideoDetailInfoView uGCVideoDetailInfoView2;
        super.onStart();
        i iVar = (i) getMViewBinding();
        if (iVar != null && (uGCVideoDetailInfoView = iVar.f76839e) != null && uGCVideoDetailInfoView.isAutoPlayShowing() && com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_UGC_VIDEO_AUTO_PLAY", false)) {
            i iVar2 = (i) getMViewBinding();
            if (!(iVar2 == null || (uGCVideoDetailInfoView2 = iVar2.f76839e) == null)) {
                uGCVideoDetailInfoView2.removeAutoPlay();
            }
            fo.a y02 = y0();
            if (y02 != null) {
                y02.ugcAutoPause2PlayVideo();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void q0() {
        String D0 = D0();
        String str = null;
        if (D0 != null) {
            if (StringsKt.q0(D0)) {
                D0 = null;
            }
            if (D0 != null) {
                m1().b0(D0);
                return;
            }
        }
        String str2 = this.f68291q;
        if (str2 != null) {
            if (!StringsKt.q0(str2)) {
                str = str2;
            }
            if (str != null) {
                m1().d0(str);
                return;
            }
        }
        x1("--视频ID不能为空");
    }

    public void receiveArguments() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i11;
        super.receiveArguments();
        Bundle arguments = getArguments();
        String str7 = null;
        if (arguments != null) {
            str = arguments.getString("id");
        } else {
            str = null;
        }
        T0(str);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("collection_id");
        } else {
            str2 = null;
        }
        this.f68290p = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("subject_id");
        } else {
            str3 = null;
        }
        this.f68291q = str3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str4 = arguments4.getString("ugcCategory");
        } else {
            str4 = null;
        }
        U0(str4);
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str5 = arguments5.getString("ops");
        } else {
            str5 = null;
        }
        this.f68289o = str5;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            str6 = arguments6.getString("from_opt_id");
        } else {
            str6 = null;
        }
        this.f68292r = str6;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            str7 = arguments7.getString("parent_video_id");
        }
        Q0(str7);
        Bundle arguments8 = getArguments();
        boolean z10 = false;
        if (arguments8 != null) {
            i11 = arguments8.getInt("ugc_bottom_fragment_selected", 0);
        } else {
            i11 = 0;
        }
        this.f68293s = i11;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            z10 = arguments9.getBoolean("ugc_without_history", false);
        }
        this.f68294t = z10;
        super.Q0(z0());
        lg.a.f27369a.c(getTAG(), "receiveArguments: ugcVideoId=" + D0() + ", collectionId:" + this.f68290p + " subjectId:" + this.f68291q + ", ops=" + this.f68289o + ", fromOptId=" + this.f68292r + ", previousPageVideoId=" + z0() + ", bottomFragmentSelected=" + this.f68293s + ", withoutHistory=" + this.f68294t, true);
    }

    public void retryLoadData() {
        showLoadingView();
        loadData();
    }

    /* access modifiers changed from: protected */
    public px.a u0() {
        ArrayList<UGCVideo> arrayList;
        g gVar;
        ORPlayerView oRPlayerView;
        SimpleSubtitleView simpleSubtitleView;
        ViewGroup viewGroup;
        String str;
        ArrayList arrayList2;
        String str2;
        String str3;
        go.c cVar;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        long j11;
        String averageHueLight;
        String thumbnail;
        String url;
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
        List<i1> playListData;
        UGCVideo uGCVideo;
        UGCVideoPlayInfo uGCVideoPlayInfo = (UGCVideoPlayInfo) m1().L().f();
        if (uGCVideoPlayInfo == null) {
            return null;
        }
        i iVar = (i) getMViewBinding();
        if (iVar == null || (uGCVideoDetailPlayListView = iVar.f76848n) == null || (playListData = uGCVideoDetailPlayListView.getPlayListData()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList<>();
            for (i1 i1Var : playListData) {
                if (i1Var instanceof UGCVideo) {
                    uGCVideo = (UGCVideo) i1Var;
                } else {
                    uGCVideo = null;
                }
                if (uGCVideo != null) {
                    arrayList.add(uGCVideo);
                }
            }
        }
        fo.a y02 = y0();
        if (y02 != null) {
            gVar = y02.getPlayer();
        } else {
            gVar = null;
        }
        fo.a y03 = y0();
        if (y03 != null) {
            oRPlayerView = y03.getPlayerView();
        } else {
            oRPlayerView = null;
        }
        fo.a y04 = y0();
        if (y04 != null) {
            simpleSubtitleView = y04.getSubtitleView();
        } else {
            simpleSubtitleView = null;
        }
        fo.a y05 = y0();
        if (y05 != null) {
            viewGroup = y05.getSubtitleViewGroup();
        } else {
            viewGroup = null;
        }
        if (oRPlayerView == null || gVar == null || this.f68295u == null || simpleSubtitleView == null) {
            return null;
        }
        UGCVideoFloatManager uGCVideoFloatManager = UGCVideoFloatManager.f68425b;
        UGCVideoPlayStream uGCVideoPlayStream = (UGCVideoPlayStream) CollectionsKt.k0(uGCVideoPlayInfo.getResources());
        if (uGCVideoPlayStream == null || (str = uGCVideoPlayStream.getFormat()) == null) {
            str = "";
        }
        PlayMimeType i11 = uGCVideoFloatManager.i(str);
        UGCVideo uGCVideo2 = this.f68295u;
        if (uGCVideo2 == null) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null) {
            String str11 = "";
            for (UGCVideo uGCVideo3 : arrayList) {
                String title = uGCVideo2.getTitle();
                if (title == null) {
                    str6 = "";
                } else {
                    str6 = title;
                }
                String v02 = v0();
                if (v02 == null) {
                    str7 = "";
                } else {
                    str7 = v02;
                }
                String x02 = x0();
                Cover cover = uGCVideo2.getCover();
                if (cover == null || (url = cover.getUrl()) == null) {
                    str8 = "";
                } else {
                    str8 = url;
                }
                Cover cover2 = uGCVideo2.getCover();
                if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
                    str9 = "";
                } else {
                    str9 = thumbnail;
                }
                Cover cover3 = uGCVideo2.getCover();
                if (cover3 == null || (averageHueLight = cover3.getAverageHueLight()) == null) {
                    str10 = "";
                } else {
                    str10 = averageHueLight;
                }
                Long duration = uGCVideo2.getDuration();
                if (duration != null) {
                    j11 = duration.longValue();
                } else {
                    j11 = 0;
                }
                go.a aVar = r9;
                ArrayList arrayList4 = arrayList3;
                go.a aVar2 = new go.a("", i11, 0, 0, 0, str6, (String) null, str7, x02, (List) null, str8, str9, str10, (int) j11, (Integer) null, false, uGCVideo2.getTitle(), uGCVideo2.getOps(), 49728, (DefaultConstructorMarker) null);
                str11 = io.a.f62019a.a(aVar);
                aVar.B(uGCVideo2);
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(aVar);
                arrayList3 = arrayList5;
            }
            arrayList2 = arrayList3;
            str2 = str11;
        } else {
            arrayList2 = arrayList3;
            str2 = "";
        }
        a.C0299a aVar3 = lg.a.f27369a;
        UGCVideo uGCVideo4 = this.f68295u;
        if (uGCVideo4 != null) {
            str3 = uGCVideo4.getTitle();
        } else {
            str3 = null;
        }
        aVar3.c("VideoFloat", "stream-----showFloat, title:" + str3, true);
        UGCVideoFloatManager.f68425b.u(arrayList2);
        fo.a y06 = y0();
        if (y06 != null) {
            cVar = y06.getPlayingStream();
        } else {
            cVar = null;
        }
        FloatPlayType floatPlayType = FloatPlayType.STREAM;
        if (cVar != null) {
            str4 = cVar.e();
        } else {
            str4 = null;
        }
        px.a aVar4 = new px.a(oRPlayerView, gVar, viewGroup, floatPlayType, "", 0, 0, str4, x0());
        aVar4.I(i11);
        aVar4.C(str2);
        String str12 = this.f68289o;
        if (str12 == null) {
            UGCVideo uGCVideo5 = this.f68295u;
            if (uGCVideo5 != null) {
                str5 = uGCVideo5.getOps();
            } else {
                str5 = null;
            }
        } else {
            str5 = str12;
        }
        aVar4.A(str5);
        aVar4.L(this.f68295u);
        aVar4.B(v0());
        return aVar4;
    }

    public String w0() {
        return this.f68289o;
    }

    public String x0() {
        return this.f68298x;
    }
}
