package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.activity.UGCLocalVideoDetailActivity;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.hepler.UGCLocalVideoFloatManager;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.hepler.e;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCLocalVideoDetailInfoView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsnet.downloader.manager.p;
import fo.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import ox.e;
import qv.i;
import sx.a;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u0017\u0010#\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010\u001bJ\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u001a\u0010>\u001a\u00020\u000b8\u0016XD¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u0010\rR\u001a\u0010A\u001a\u00020\u000b8\u0016XD¢\u0006\f\n\u0004\b?\u00106\u001a\u0004\b@\u0010\rR\u001c\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180B8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006H"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCLocalVideoDetailFragment;", "Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailBaseFragment;", "<init>", "()V", "", "receiveArguments", "F0", "H0", "", "isAudioShowNoNetworkLayout", "()Z", "", "w0", "()Ljava/lang/String;", "q0", "initViewModel", "retryLoadData", "Lcom/transsion/videofloat/bean/FloatActionType;", "actionType", "V0", "(Lcom/transsion/videofloat/bean/FloatActionType;)Z", "Lpx/a;", "u0", "()Lpx/a;", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "o1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "previousDownloadBean", "j1", "detail", "n1", "g1", "playInfo", "f1", "a1", "(Lcom/transsion/baselib/db/download/DownloadBean;)Z", "m1", "b1", "i1", "bean", "", "Lgo/c;", "e1", "(Lcom/transsion/baselib/db/download/DownloadBean;)Ljava/util/List;", "d1", "(Lcom/transsion/baselib/db/download/DownloadBean;)Ljava/lang/String;", "Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "n", "Lkotlin/Lazy;", "c1", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "detailViewModel", "o", "Ljava/lang/String;", "resourceId", "p", "Lcom/transsion/baselib/db/download/DownloadBean;", "q", "previousUgcVideoId", "r", "x0", "PAGE_NAME", "s", "getTAG", "TAG", "Landroidx/lifecycle/c0;", "t", "Landroidx/lifecycle/c0;", "playInfoObserver", "u", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCLocalVideoDetailFragment extends UGCVideoDetailBaseFragment {

    /* renamed from: u  reason: collision with root package name */
    public static final a f68244u = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f68245n = FragmentViewModelLazyKt.a(this, Reflection.b(UGCLocalVideoDetailViewModel.class), new UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$1(this), new UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: o  reason: collision with root package name */
    private String f68246o;

    /* renamed from: p  reason: collision with root package name */
    private DownloadBean f68247p;

    /* renamed from: q  reason: collision with root package name */
    private String f68248q;

    /* renamed from: r  reason: collision with root package name */
    private final String f68249r = "/ugc_video/local_detail";

    /* renamed from: s  reason: collision with root package name */
    private final String f68250s = "UGCLocalVideoDetail";

    /* renamed from: t  reason: collision with root package name */
    private final c0 f68251t = new f0(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCLocalVideoDetailFragment a() {
            return new UGCLocalVideoDetailFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sx.a {
        b() {
        }

        public boolean a(px.a aVar) {
            return UGCLocalVideoFloatManager.f68422b.j(aVar);
        }

        public void b(px.a aVar) {
            a.C0846a.a(this, aVar);
            UGCLocalVideoFloatManager.f68422b.i(aVar);
        }

        public void c(px.a aVar) {
            UGCLocalVideoFloatManager uGCLocalVideoFloatManager = UGCLocalVideoFloatManager.f68422b;
            uGCLocalVideoFloatManager.h();
            uGCLocalVideoFloatManager.l(aVar);
        }
    }

    /* compiled from: source */
    public static final class c implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCLocalVideoDetailFragment f68252a;

        c(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment) {
            this.f68252a = uGCLocalVideoDetailFragment;
        }

        public void a() {
            this.f68252a.b1();
        }

        public boolean b() {
            return false;
        }

        public boolean c(FloatActionType floatActionType) {
            Intrinsics.h(floatActionType, "actionType");
            return this.f68252a.V0(floatActionType);
        }

        public void d(LongVodUiType longVodUiType) {
            boolean z10;
            UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
            Intrinsics.h(longVodUiType, "uiType");
            this.f68252a.O0(longVodUiType);
            if (longVodUiType != LongVodUiType.MIDDLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            e s02 = this.f68252a.s0();
            if (s02 != null) {
                s02.s(z10);
            }
            this.f68252a.m0();
            i iVar = (i) this.f68252a.getMViewBinding();
            if (iVar != null && (uGCVideoDetailPlayListView = iVar.f76848n) != null) {
                uGCVideoDetailPlayListView.pauseAnimatedImageSpans(z10);
            }
        }

        public View e() {
            return null;
        }

        public void f(go.a aVar) {
            this.f68252a.o0(aVar);
        }

        public void g(boolean z10) {
            AppCompatImageView appCompatImageView;
            int i11;
            i iVar = (i) this.f68252a.getMViewBinding();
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
            this.f68252a.b1();
        }
    }

    private final boolean a1(DownloadBean downloadBean) {
        String str;
        String str2;
        List list = (List) c1().k().f();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        a.C0299a.f(lg.a.f27369a, getTAG(), "checkHasNext 是剧集，判断下一集还是完成 ", false, 4, (Object) null);
        Iterator it = list.iterator();
        int i11 = 0;
        while (true) {
            str = null;
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            DownloadBean downloadBean2 = (DownloadBean) it.next();
            if (downloadBean2 != null) {
                str2 = downloadBean2.getUgcVideoId();
            } else {
                str2 = null;
            }
            if (Intrinsics.c(str2, downloadBean.getUgcVideoId())) {
                break;
            }
            i11++;
        }
        if (i11 < 0 || i11 >= list.size() - 1) {
            return false;
        }
        DownloadBean downloadBean3 = (DownloadBean) list.get(i11 + 1);
        if (downloadBean3 != null) {
            str = downloadBean3.getUgcVideoId();
        }
        if (!Intrinsics.c(str, downloadBean.getUgcVideoId())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void b1() {
        boolean z10;
        boolean z11;
        DownloadBean downloadBean;
        String str;
        DownloadBean downloadBean2 = (DownloadBean) c1().i().f();
        int i11 = 0;
        if (downloadBean2 != null) {
            z10 = a1(downloadBean2);
        } else {
            z10 = false;
        }
        if (z10) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, getTAG(), "checkPlayNextOrReplay 是剧集，判断下一集还是完成 ", false, 4, (Object) null);
            List list = (List) c1().k().f();
            Collection collection = list;
            if (collection == null || collection.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                a.C0299a.f(aVar, getTAG(), "checkHasNext 是剧集，判断下一集还是完成 ", false, 4, (Object) null);
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    DownloadBean downloadBean3 = (DownloadBean) it.next();
                    if (downloadBean3 != null) {
                        str = downloadBean3.getUgcVideoId();
                    } else {
                        str = null;
                    }
                    Intrinsics.e(downloadBean2);
                    if (Intrinsics.c(str, downloadBean2.getUgcVideoId())) {
                        break;
                    }
                    i11++;
                }
                if (i11 >= 0 && i11 < list.size() - 1 && (downloadBean = (DownloadBean) list.get(i11 + 1)) != null) {
                    c1().i().q(downloadBean);
                    return;
                }
                return;
            }
            return;
        }
        a.C0299a.f(lg.a.f27369a, getTAG(), "checkPlayInfo 没有下一集", false, 4, (Object) null);
        fo.a y02 = y0();
        if (y02 != null) {
            y02.showReplay();
        }
    }

    private final UGCLocalVideoDetailViewModel c1() {
        return (UGCLocalVideoDetailViewModel) this.f68245n.getValue();
    }

    private final String d1(DownloadBean downloadBean) {
        if (!downloadBean.isInnerRes()) {
            String path = downloadBean.getPath();
            if (path == null) {
                return "";
            }
            return path;
        } else if (!downloadBean.isCompleted()) {
            return p.f71502a.a(Utils.a()).h(downloadBean);
        } else {
            String path2 = downloadBean.getPath();
            if (path2 == null) {
                return "";
            }
            return path2;
        }
    }

    private final List e1(DownloadBean downloadBean) {
        ArrayList arrayList = new ArrayList();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        String ugcVideoId = downloadBean.getUgcVideoId();
        if (ugcVideoId == null) {
            ugcVideoId = "";
        }
        arrayList.add(new go.c(playMimeType, ugcVideoId, d1(downloadBean), String.valueOf(downloadBean.getResolution()), String.valueOf(downloadBean.getSize()), String.valueOf(downloadBean.getDuration()), "", (String) null, 128, (DefaultConstructorMarker) null));
        return arrayList;
    }

    private final void f1(DownloadBean downloadBean) {
        fo.a y02 = y0();
        if (y02 != null) {
            y02.hasNextEpisode(a1(downloadBean));
        }
        i1(downloadBean);
    }

    private final void g1() {
        MagicIndicator magicIndicator;
        MagicIndicator magicIndicator2;
        ViewPager2 viewPager2;
        AppBarLayout appBarLayout;
        View view;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (view = iVar.f76851q) == null)) {
            jg.c.g(view);
        }
        DownloadBean downloadBean = this.f68247p;
        if (downloadBean == null || !downloadBean.isInnerRes()) {
            i iVar2 = (i) getMViewBinding();
            if (iVar2 != null && (magicIndicator = iVar2.f76846l) != null) {
                jg.c.g(magicIndicator);
                return;
            }
            return;
        }
        DownloadBean downloadBean2 = this.f68247p;
        i iVar3 = (i) getMViewBinding();
        if (iVar3 != null) {
            magicIndicator2 = iVar3.f76846l;
        } else {
            magicIndicator2 = null;
        }
        i iVar4 = (i) getMViewBinding();
        if (iVar4 != null) {
            viewPager2 = iVar4.f76853s;
        } else {
            viewPager2 = null;
        }
        String x02 = x0();
        UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO;
        i iVar5 = (i) getMViewBinding();
        if (iVar5 != null) {
            appBarLayout = iVar5.f76837c;
        } else {
            appBarLayout = null;
        }
        N0(new e(this, (UGCVideoDetailViewModel) null, (UGCVideo) null, downloadBean2, magicIndicator2, viewPager2, x02, uGCVideoPlayFrom, (String) null, 0, appBarLayout));
    }

    /* access modifiers changed from: private */
    public static final void h1(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment, DownloadBean downloadBean) {
        boolean z10;
        UGCLocalVideoDetailActivity uGCLocalVideoDetailActivity;
        DownloadBean downloadBean2;
        a.C0299a aVar = lg.a.f27369a;
        String tag = uGCLocalVideoDetailFragment.getTAG();
        a.C0299a.f(aVar, tag, "playInfoObserver: " + downloadBean, false, 4, (Object) null);
        if (downloadBean != null) {
            String ugcVideoId = downloadBean.getUgcVideoId();
            String str = uGCLocalVideoDetailFragment.f68248q;
            if (str == null || Intrinsics.c(str, ugcVideoId) || ugcVideoId == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10 && (downloadBean2 = uGCLocalVideoDetailFragment.f68247p) != null) {
                uGCLocalVideoDetailFragment.j1(downloadBean2);
            }
            uGCLocalVideoDetailFragment.l0();
            uGCLocalVideoDetailFragment.f68247p = downloadBean;
            uGCLocalVideoDetailFragment.f68246o = downloadBean.getResourceId();
            uGCLocalVideoDetailFragment.T0(ugcVideoId);
            uGCLocalVideoDetailFragment.c1().f().q(uGCLocalVideoDetailFragment.D0());
            uGCLocalVideoDetailFragment.c1().e().q(downloadBean.getUgcVideoCollectionId());
            uGCLocalVideoDetailFragment.n1(downloadBean);
            uGCLocalVideoDetailFragment.g1();
            uGCLocalVideoDetailFragment.f1(downloadBean);
            if (z10) {
                uGCLocalVideoDetailFragment.Q0(uGCLocalVideoDetailFragment.f68248q);
                uGCLocalVideoDetailFragment.R0(uGCLocalVideoDetailFragment.C0());
                String uuid = UUID.randomUUID().toString();
                Intrinsics.g(uuid, "toString(...)");
                uGCLocalVideoDetailFragment.S0(uuid);
            }
            uGCLocalVideoDetailFragment.o1(downloadBean);
            FragmentActivity activity = uGCLocalVideoDetailFragment.getActivity();
            if (activity instanceof UGCLocalVideoDetailActivity) {
                uGCLocalVideoDetailActivity = (UGCLocalVideoDetailActivity) activity;
            } else {
                uGCLocalVideoDetailActivity = null;
            }
            if (uGCLocalVideoDetailActivity != null) {
                uGCLocalVideoDetailActivity.G0(downloadBean.getUgcVideoType());
            }
            uGCLocalVideoDetailFragment.f68248q = ugcVideoId;
        }
    }

    private final void i1(DownloadBean downloadBean) {
        String str;
        String str2;
        String str3;
        String str4;
        long j11;
        long readProgress = downloadBean.getReadProgress();
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        aVar.c(tag, "localVideo  playVideo， historyProgress:" + readProgress, true);
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        String ugcVideoCollectionName = downloadBean.getUgcVideoCollectionName();
        if (ugcVideoCollectionName == null) {
            str = "";
        } else {
            str = ugcVideoCollectionName;
        }
        String ugcVideoName = downloadBean.getUgcVideoName();
        String v02 = v0();
        if (v02 == null) {
            str2 = "";
        } else {
            str2 = v02;
        }
        String x02 = x0();
        List e12 = e1(downloadBean);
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
        Long duration = downloadBean.getDuration();
        if (duration != null) {
            j11 = duration.longValue();
        } else {
            j11 = 0;
        }
        go.a aVar2 = r0;
        String str5 = "";
        go.a aVar3 = new go.a("", playMimeType, readProgress, 0, 0, str, ugcVideoName, str2, x02, e12, str3, str4, str5, (int) j11, (Integer) null, false, downloadBean.getUgcVideoName(), downloadBean.getOps(), 49152, (DefaultConstructorMarker) null);
        go.a aVar4 = aVar2;
        aVar4.x(downloadBean);
        m1();
        fo.a y02 = y0();
        if (y02 != null) {
            y02.updateReportId(z0(), C0(), A0());
        }
        fo.a y03 = y0();
        if (y03 != null) {
            y03.setDataSource(aVar4);
        }
    }

    private final void j1(DownloadBean downloadBean) {
        if (downloadBean != null) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            String ugcVideoId = downloadBean.getUgcVideoId();
            a.C0299a.f(aVar, tag, "reportVideoSwitch: previousVideo=" + ugcVideoId, false, 4, (Object) null);
            logPause();
            logResume();
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(FragmentActivity fragmentActivity, px.a aVar, FloatActionType floatActionType, UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment) {
        boolean z10;
        ox.e b11 = ox.e.f76209a.b();
        if (uGCLocalVideoDetailFragment.t0() == LongVodUiType.LAND) {
            z10 = true;
        } else {
            z10 = false;
        }
        b11.k(fragmentActivity, aVar, floatActionType, z10);
    }

    /* access modifiers changed from: private */
    public static final Unit l1(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment, FragmentActivity fragmentActivity, boolean z10) {
        fo.a y02;
        if (z10 && (y02 = uGCLocalVideoDetailFragment.y0()) != null) {
            y02.exitFullScreen();
        }
        fo.a y03 = uGCLocalVideoDetailFragment.y0();
        if (y03 != null) {
            y03.setFloatIsShow(z10);
        }
        if (z10) {
            fragmentActivity.finish();
        }
        return Unit.f74408a;
    }

    private final void m1() {
        Context context;
        String str;
        int i11;
        LongVodPageType longVodPageType;
        String str2;
        String str3;
        if (y0() == null && (context = getContext()) != null) {
            DownloadBean downloadBean = (DownloadBean) c1().i().f();
            String str4 = null;
            if (downloadBean != null) {
                str = downloadBean.getUgcVideoId();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                if (downloadBean != null) {
                    i11 = downloadBean.getSubjectType();
                } else {
                    i11 = SubjectType.MOVIE.getValue();
                }
                if (i11 == SubjectType.MUSIC.getValue()) {
                    longVodPageType = LongVodPageType.MUSIC;
                } else {
                    longVodPageType = LongVodPageType.STREAM;
                }
            } else {
                if (downloadBean == null || (str3 = downloadBean.getUgcVideoType()) == null) {
                    str3 = UGCVideoType.MOVIE.getValue();
                }
                if (Intrinsics.c(str3, UGCVideoType.MUSIC.getValue())) {
                    longVodPageType = LongVodPageType.MUSIC;
                } else {
                    longVodPageType = LongVodPageType.STREAM;
                }
            }
            LongVodPageType longVodPageType2 = longVodPageType;
            i iVar = (i) getMViewBinding();
            if (iVar != null) {
                LongVodPlayerView longVodPlayerView = new LongVodPlayerView(context);
                String x02 = x0();
                String name = longVodPageType2.name();
                if (downloadBean != null) {
                    str2 = downloadBean.getUgcVideoId();
                } else {
                    str2 = null;
                }
                longVodPlayerView.init(x02, longVodPageType2, name + str2, (FrameLayout) null, (ViewGroup) null, CollectionsKt.l(), LongVodContentType.UGC_VIDEO_LOCAL);
                DownloadBean downloadBean2 = this.f68247p;
                if (downloadBean2 != null) {
                    str4 = downloadBean2.getGenre();
                }
                longVodPlayerView.initAdHelper(str4);
                longVodPlayerView.setFeedBackVisible(true);
                iVar.f76841g.addView(longVodPlayerView);
                P0(longVodPlayerView);
            }
            fo.a y02 = y0();
            if (y02 != null) {
                y02.setCallback(new c(this));
            }
        }
    }

    private final void n1(DownloadBean downloadBean) {
        UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (uGCLocalVideoDetailInfoView = iVar.f76845k) != null) {
            uGCLocalVideoDetailInfoView.setData(downloadBean);
        }
    }

    private final void o1(DownloadBean downloadBean) {
        hj.b logViewConfig;
        HashMap g11;
        HashMap g12;
        hj.b logViewConfig2;
        HashMap g13;
        HashMap g14;
        HashMap g15;
        HashMap g16;
        hj.b logViewConfig3 = getLogViewConfig();
        String str = "";
        if (logViewConfig3 != null) {
            String ops = downloadBean.getOps();
            if (ops == null) {
                ops = str;
            }
            logViewConfig3.n(ops);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g16 = logViewConfig4.g()) == null)) {
            String ugcVideoId = downloadBean.getUgcVideoId();
            if (ugcVideoId == null) {
                ugcVideoId = str;
            }
            String str2 = (String) g16.put("content_id", ugcVideoId);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (!(logViewConfig5 == null || (g15 = logViewConfig5.g()) == null)) {
            String ugcVideoCollectionId = downloadBean.getUgcVideoCollectionId();
            if (ugcVideoCollectionId != null) {
                str = ugcVideoCollectionId;
            }
            String str3 = (String) g15.put("belong_to_collection_id", str);
        }
        hj.b logViewConfig6 = getLogViewConfig();
        if (!(logViewConfig6 == null || (g14 = logViewConfig6.g()) == null)) {
            String str4 = (String) g14.put("content_type", "ugc_video");
        }
        String z02 = z0();
        if (!(z02 == null || (logViewConfig2 = getLogViewConfig()) == null || (g13 = logViewConfig2.g()) == null)) {
            String str5 = (String) g13.put("parent_content_id", z02);
        }
        hj.b logViewConfig7 = getLogViewConfig();
        if (!(logViewConfig7 == null || (g12 = logViewConfig7.g()) == null)) {
            String str6 = (String) g12.put("track_id", C0());
        }
        String A0 = A0();
        if (A0 != null && (logViewConfig = getLogViewConfig()) != null && (g11 = logViewConfig.g()) != null) {
            String str7 = (String) g11.put("parent_track_id", A0);
        }
    }

    /* access modifiers changed from: protected */
    public void F0() {
        UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView;
        UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView2;
        UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView3;
        UGCVideoDetailInfoView uGCVideoDetailInfoView;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (uGCVideoDetailInfoView = iVar.f76839e) == null)) {
            jg.c.g(uGCVideoDetailInfoView);
        }
        i iVar2 = (i) getMViewBinding();
        if (!(iVar2 == null || (uGCLocalVideoDetailInfoView3 = iVar2.f76845k) == null)) {
            jg.c.k(uGCLocalVideoDetailInfoView3);
        }
        i iVar3 = (i) getMViewBinding();
        if (!(iVar3 == null || (uGCLocalVideoDetailInfoView2 = iVar3.f76845k) == null)) {
            uGCLocalVideoDetailInfoView2.setPageName(x0());
        }
        i iVar4 = (i) getMViewBinding();
        if (iVar4 != null && (uGCLocalVideoDetailInfoView = iVar4.f76845k) != null) {
            uGCLocalVideoDetailInfoView.setParentFragment(this);
        }
    }

    /* access modifiers changed from: protected */
    public void H0() {
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (uGCVideoDetailPlayListView = iVar.f76848n) != null) {
            uGCVideoDetailPlayListView.setParentFragment(this, UGCVideoPlayFrom.LOCAL_VIDEO);
        }
    }

    /* access modifiers changed from: protected */
    public boolean V0(FloatActionType floatActionType) {
        FragmentActivity activity;
        boolean z10;
        boolean z11;
        ConstraintLayout b11;
        Intrinsics.h(floatActionType, "actionType");
        DownloadBean downloadBean = (DownloadBean) c1().i().f();
        boolean z12 = false;
        if (downloadBean == null) {
            return false;
        }
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("VideoFloat", "showFloat2Window， " + downloadBean.getUgcVideoType() + ", " + downloadBean.getUgcVideoId(), true);
        if (!downloadBean.isMusic() && (activity = getActivity()) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            FloatActionType floatActionType2 = FloatActionType.ICON;
            if (floatActionType == floatActionType2 || com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
                px.a u02 = u0();
                if (u02 != null) {
                    if (floatActionType == floatActionType2 || u02.f().isPlaying()) {
                        e.a aVar2 = ox.e.f76209a;
                        if (aVar2.b().c()) {
                            fo.a y02 = y0();
                            if (y02 != null) {
                                y02.hideBottomController(true);
                            }
                            aVar.c("VideoFloat-pip", "stream 当前可用画中画，使用画中画播放", true);
                            if (Build.VERSION.SDK_INT < 31 || floatActionType != FloatActionType.HOME) {
                                ox.e b12 = aVar2.b();
                                if (t0() == LongVodUiType.LAND) {
                                    z12 = true;
                                }
                                b12.k(activity, u02, floatActionType, z12);
                            } else {
                                i iVar = (i) getMViewBinding();
                                if (!(iVar == null || (b11 = iVar.getRoot()) == null)) {
                                    b11.postDelayed(new g0(activity, u02, floatActionType, this), 1000);
                                }
                            }
                            return true;
                        }
                        ox.b c11 = ox.b.f76203a.c();
                        if (floatActionType == floatActionType2) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (t0() == LongVodUiType.LAND) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c11.g(activity, u02, z10, z11, new h0(this, activity), new b());
                    } else {
                        aVar.c("VideoFloat-pip", "stream 视频暂停，无需触发画中画", true);
                        return false;
                    }
                }
            } else {
                aVar.c("VideoFloat", "设置页pip开关被关闭了", true);
                return false;
            }
        }
        return false;
    }

    public String getTAG() {
        return this.f68250s;
    }

    public void initViewModel() {
        c1().i().j(this, this.f68251t);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void q0() {
        String str = this.f68246o;
        if (str != null) {
            c1().h(str);
            c1().j(str);
        }
    }

    public void receiveArguments() {
        String str;
        String str2;
        String str3;
        super.receiveArguments();
        Bundle arguments = getArguments();
        String str4 = null;
        if (arguments != null) {
            str = arguments.getString("id");
        } else {
            str = null;
        }
        T0(str);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("resource_id");
        } else {
            str2 = null;
        }
        this.f68246o = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("ugcCategory");
        } else {
            str3 = null;
        }
        U0(str3);
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str4 = arguments4.getString("parent_video_id");
        }
        Q0(str4);
        super.Q0(z0());
        a.C0299a.f(lg.a.f27369a, getTAG(), "receiveArguments: resourceId:" + this.f68246o + ", ugcVideoId=" + D0() + ", previousPageVideoId=" + z0(), false, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public px.a u0() {
        g gVar;
        ORPlayerView oRPlayerView;
        SimpleSubtitleView simpleSubtitleView;
        ViewGroup viewGroup;
        String str;
        go.c cVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        DownloadBean downloadBean = (DownloadBean) c1().i().f();
        String str7 = null;
        if (downloadBean == null) {
            return null;
        }
        List<DownloadBean> list = (List) c1().k().f();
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
        if (oRPlayerView == null || gVar == null || simpleSubtitleView == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            String str8 = "";
            for (DownloadBean downloadBean2 : list) {
                PlayMimeType playMimeType = PlayMimeType.DEFAULT;
                String ugcVideoCollectionName = downloadBean.getUgcVideoCollectionName();
                if (ugcVideoCollectionName == null) {
                    str3 = "";
                } else {
                    str3 = ugcVideoCollectionName;
                }
                String v02 = v0();
                if (v02 == null) {
                    str4 = "";
                } else {
                    str4 = v02;
                }
                String x02 = x0();
                String cover = downloadBean.getCover();
                if (cover == null) {
                    str5 = "";
                } else {
                    str5 = cover;
                }
                String thumbnail = downloadBean.getThumbnail();
                if (thumbnail == null) {
                    str6 = "";
                } else {
                    str6 = thumbnail;
                }
                go.a aVar = new go.a("", playMimeType, 0, 0, 0, str3, (String) null, str4, x02, (List) null, str5, str6, "", 0, (Integer) null, false, downloadBean.getUgcVideoName(), downloadBean.getOps(), 49728, (DefaultConstructorMarker) null);
                String a11 = io.a.f62019a.a(aVar);
                aVar.x(downloadBean);
                arrayList.add(aVar);
                str8 = a11;
            }
            str = str8;
        } else {
            str = "";
        }
        lg.a.f27369a.c("VideoFloat", "stream-----showFloat, title:" + downloadBean.getUgcVideoName(), true);
        UGCLocalVideoFloatManager.f68422b.n(arrayList);
        fo.a y06 = y0();
        if (y06 != null) {
            cVar = y06.getPlayingStream();
        } else {
            cVar = null;
        }
        FloatPlayType floatPlayType = FloatPlayType.STREAM;
        if (cVar != null) {
            str2 = cVar.e();
        } else {
            str2 = null;
        }
        px.a aVar2 = new px.a(oRPlayerView, gVar, viewGroup, floatPlayType, "", 0, 0, str2, x0());
        aVar2.I(PlayMimeType.DEFAULT);
        aVar2.C(str);
        DownloadBean downloadBean3 = this.f68247p;
        if (downloadBean3 != null) {
            str7 = downloadBean3.getOps();
        }
        aVar2.A(str7);
        aVar2.y(this.f68247p);
        aVar2.B(v0());
        return aVar2;
    }

    public String w0() {
        DownloadBean downloadBean = this.f68247p;
        if (downloadBean != null) {
            return downloadBean.getOps();
        }
        return null;
    }

    public String x0() {
        return this.f68249r;
    }

    public void retryLoadData() {
    }
}
