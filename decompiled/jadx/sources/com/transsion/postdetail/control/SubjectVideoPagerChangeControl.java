package com.transsion.postdetail.control;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.report.l;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.manager.DownloadEsHelper;
import ej.f;
import hj.i;
import in.d;
import java.util.List;
import jn.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import r6.f;

/* compiled from: source */
public class SubjectVideoPagerChangeControl extends cs.a implements r, l.a {

    /* renamed from: n  reason: collision with root package name */
    public static final a f57696n = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f57697a;

    /* renamed from: b  reason: collision with root package name */
    private final com.transsion.postdetail.ui.adapter.l f57698b;

    /* renamed from: c  reason: collision with root package name */
    private final g f57699c;

    /* renamed from: d  reason: collision with root package name */
    private final ORPlayerView f57700d;

    /* renamed from: e  reason: collision with root package name */
    private PagerLayoutManager f57701e;

    /* renamed from: f  reason: collision with root package name */
    private final int f57702f = 3;

    /* renamed from: g  reason: collision with root package name */
    private final long f57703g = 3000;

    /* renamed from: h  reason: collision with root package name */
    private int f57704h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f57705i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f57706j;

    /* renamed from: k  reason: collision with root package name */
    private View f57707k;

    /* renamed from: l  reason: collision with root package name */
    private final String f57708l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f57709m;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57710a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_STOP     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_START     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f57710a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.control.SubjectVideoPagerChangeControl.b.<clinit>():void");
        }
    }

    public SubjectVideoPagerChangeControl(Fragment fragment, com.transsion.postdetail.ui.adapter.l lVar, g gVar, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(fragment, "fragment");
        this.f57697a = fragment;
        this.f57698b = lVar;
        this.f57699c = gVar;
        this.f57700d = oRPlayerView;
        this.f57701e = pagerLayoutManager;
        fragment.getLifecycle().a(this);
        m();
        this.f57708l = i.f61672a.i();
    }

    private final void h() {
        LoadMoreStatus loadMoreStatus;
        f h02;
        com.transsion.postdetail.ui.adapter.l lVar = this.f57698b;
        if (lVar == null || (h02 = lVar.h0()) == null) {
            loadMoreStatus = null;
        } else {
            loadMoreStatus = h02.i();
        }
        if (loadMoreStatus == LoadMoreStatus.Fail && m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, "ShortTvImmVideoPlayer", "current is fail, try load more", false, 4, (Object) null);
            this.f57698b.h0().w();
        }
    }

    private final Video l(Subject subject) {
        PreVideoAddress preVideoAddress;
        Media video;
        PreVideoAddress videoAddress;
        if (subject == null) {
            return null;
        }
        Trailer trailer = subject.getTrailer();
        if (trailer != null) {
            preVideoAddress = trailer.getVideoAddress();
        } else {
            preVideoAddress = null;
        }
        if (preVideoAddress != null) {
            Trailer trailer2 = subject.getTrailer();
            if (trailer2 == null || (videoAddress = trailer2.getVideoAddress()) == null) {
                return null;
            }
            return d.a(videoAddress);
        }
        ShortTVItem shortTVFirstEp = subject.getShortTVFirstEp();
        if (shortTVFirstEp == null || (video = shortTVFirstEp.getVideo()) == null) {
            return null;
        }
        return video.getVideoAddress();
    }

    private final void m() {
        l.f1671a.g(this);
    }

    public void d(View view) {
        PagerLayoutManager pagerLayoutManager = this.f57701e;
        if (pagerLayoutManager != null) {
            int findFirstVisibleItemPosition = pagerLayoutManager.findFirstVisibleItemPosition();
            a.C0299a aVar = lg.a.f27369a;
            int i11 = this.f57704h;
            a.C0299a.v(aVar, "ShortTvImmVideoPlayer", "onInitComplete, position = " + findFirstVisibleItemPosition + ", ----- currentPosition = " + i11, false, 4, (Object) null);
            if (this.f57704h != findFirstVisibleItemPosition) {
                if (findFirstVisibleItemPosition != -1) {
                    this.f57704h = findFirstVisibleItemPosition;
                }
                q(this.f57704h, view);
            }
        }
    }

    public void e(boolean z10, int i11, View view) {
        ViewParent viewParent;
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f57704h;
        a.C0299a.v(aVar, "ShortTvImmVideoPlayer", "onPageRelease, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        if (i11 == this.f57704h) {
            w();
            ORPlayerView oRPlayerView = this.f57700d;
            if (oRPlayerView != null) {
                viewParent = oRPlayerView.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof FrameLayout) {
                ((FrameLayout) viewParent).removeView(this.f57700d);
            }
        }
    }

    public void f(int i11, boolean z10, View view) {
        h();
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f57704h;
        a.C0299a.f(aVar, "ShortTvImmVideoPlayer", "onPageSelected, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        if (this.f57704h != i11 || this.f57706j) {
            this.f57706j = false;
            this.f57704h = i11;
            ImmVideoHelper.a aVar2 = ImmVideoHelper.f57729h;
            if (aVar2.a().n()) {
                aVar2.a().t();
            }
            q(i11, view);
        }
    }

    public void g(List list) {
        Intrinsics.h(list, "data");
        com.transsion.postdetail.ui.adapter.l lVar = this.f57698b;
        if (lVar != null) {
            lVar.q(list);
        }
    }

    public final int i() {
        return this.f57704h;
    }

    /* access modifiers changed from: protected */
    public final Fragment j() {
        return this.f57697a;
    }

    /* access modifiers changed from: protected */
    public final g k() {
        return this.f57699c;
    }

    public void n(int i11) {
        Subject subject;
        Video l11;
        com.transsion.postdetail.ui.adapter.l lVar = this.f57698b;
        if (lVar != null && (subject = (Subject) lVar.f0(i11 + this.f57702f)) != null && (l11 = l(subject)) != null) {
            t(subject, l11);
        }
    }

    public final void o() {
        if (this.f57705i) {
            this.f57705i = false;
            s(this.f57704h);
        }
    }

    public void onBackgroundStatusChange(boolean z10) {
        ShortTvImmVideoItemView shortTvImmVideoItemView;
        if (z10 && !this.f57709m) {
            View view = this.f57707k;
            if (view instanceof ShortTvImmVideoItemView) {
                shortTvImmVideoItemView = (ShortTvImmVideoItemView) view;
            } else {
                shortTvImmVideoItemView = null;
            }
            if (shortTvImmVideoItemView != null) {
                shortTvImmVideoItemView.app2Background();
            }
        }
    }

    public void onStateChanged(u uVar, Lifecycle.Event event) {
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        int i11 = b.f57710a[event.ordinal()];
        if (i11 == 1) {
            ORPlayerPreloadManager.f57298i.a().h();
        } else if (i11 == 2) {
            ORPlayerPreloadManager.f57298i.a().k();
        } else if (i11 == 3) {
            l.f1671a.u(this);
            this.f57707k = null;
            this.f57697a.getLifecycle().d(this);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubjectVideoPagerChangeControl$onStateChanged$1((Continuation<? super SubjectVideoPagerChangeControl$onStateChanged$1>) null), 3, (Object) null);
        }
    }

    public final void p(boolean z10) {
        ShortTvImmVideoItemView shortTvImmVideoItemView;
        this.f57709m = z10;
        if (z10) {
            View view = this.f57707k;
            if (view instanceof ShortTvImmVideoItemView) {
                shortTvImmVideoItemView = (ShortTvImmVideoItemView) view;
            } else {
                shortTvImmVideoItemView = null;
            }
            if (shortTvImmVideoItemView != null) {
                shortTvImmVideoItemView.app2Background();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void q(int i11, View view) {
        int i12;
        Subject subject;
        RecyclerView recyclerView;
        ORPlayerView oRPlayerView;
        this.f57707k = view;
        a.C0299a.f(lg.a.f27369a, "ImmVideoPlayer", "on page select position = " + i11, false, 4, (Object) null);
        u();
        if (i11 >= 0) {
            com.transsion.postdetail.ui.adapter.l lVar = this.f57698b;
            int i13 = 0;
            if (lVar != null) {
                i12 = lVar.getItemCount();
            } else {
                i12 = 0;
            }
            if (i12 > i11 && (view instanceof ShortTvImmVideoItemView)) {
                ShortTvImmVideoItemView shortTvImmVideoItemView = (ShortTvImmVideoItemView) view;
                shortTvImmVideoItemView.setPosition(Integer.valueOf(i11));
                g gVar = this.f57699c;
                if (!(gVar == null || (oRPlayerView = this.f57700d) == null)) {
                    shortTvImmVideoItemView.setPlayer(gVar, oRPlayerView);
                }
                PagerLayoutManager pagerLayoutManager = this.f57701e;
                if (pagerLayoutManager != null) {
                    shortTvImmVideoItemView.setPagerLayoutManager(pagerLayoutManager);
                }
                g gVar2 = this.f57699c;
                if (gVar2 != null) {
                    gVar2.setPlayerListener((com.transsion.player.orplayer.f) view);
                }
                com.transsion.postdetail.ui.adapter.l lVar2 = this.f57698b;
                ViewParent viewParent = null;
                if (lVar2 != null) {
                    subject = (Subject) lVar2.getItem(i11);
                } else {
                    subject = null;
                }
                ORPlayerView oRPlayerView2 = this.f57700d;
                if (oRPlayerView2 != null) {
                    viewParent = oRPlayerView2.getParent();
                }
                if (viewParent instanceof FrameLayout) {
                    ((FrameLayout) viewParent).removeView(this.f57700d);
                }
                ORPlayerView oRPlayerView3 = this.f57700d;
                Video l11 = l(subject);
                com.transsion.postdetail.ui.adapter.l lVar3 = this.f57698b;
                if (!(lVar3 == null || (recyclerView = lVar3.getRecyclerView()) == null)) {
                    i13 = recyclerView.getHeight();
                }
                shortTvImmVideoItemView.addVideoView(oRPlayerView3, l11, i13);
                shortTvImmVideoItemView.videoStartPrepare(this.f57708l);
                x(shortTvImmVideoItemView, subject);
                s(i11);
            }
        }
    }

    public final void r() {
        this.f57706j = true;
    }

    public void s(int i11) {
        int i12 = this.f57702f;
        if (i12 > 0 && this.f57698b != null) {
            boolean z10 = false;
            if (1 <= i12) {
                int i13 = 1;
                while (true) {
                    int i14 = i11 + i13;
                    if (i14 < 0 || this.f57698b.getItemCount() <= i14) {
                        break;
                    }
                    Subject subject = (Subject) this.f57698b.f0(i14);
                    if (subject != null && !subject.getBuiltIn()) {
                        Video l11 = l(subject);
                        if (l11 != null) {
                            a.C0299a.v(lg.a.f27369a, "ShortTvImmVideoPlayer", "try preload position = " + i14 + ", duration = " + l11.getDuration() + ", url = " + l11.getUrl(), false, 4, (Object) null);
                            t(subject, l11);
                        } else if (i14 == (this.f57702f + i11) - 1) {
                            z10 = true;
                        }
                    }
                    if (i13 == i12) {
                        break;
                    }
                    i13++;
                }
            }
            if (z10) {
                n(i11);
            }
        }
    }

    public void t(Subject subject, Video video) {
        Media video2;
        Cover cover;
        String url;
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        Intrinsics.h(video, "video");
        String url2 = video.getUrl();
        if (url2 != null) {
            ORPlayerPreloadManager.f57298i.a().j(url2, this.f57703g);
        }
        ShortTVItem shortTVFirstEp = subject.getShortTVFirstEp();
        if (shortTVFirstEp != null && (video2 = shortTVFirstEp.getVideo()) != null && (cover = video2.getCover()) != null && (url = cover.getUrl()) != null) {
            f.a aVar = ej.f.f61182a;
            b.a aVar2 = jn.b.f62260e;
            f.a aVar3 = aVar;
            String str = url;
            f.a.j(aVar3, f.a.e(aVar3, url, aVar2.a(), false, true, 4, (Object) null), str, aVar2.a(), (Function1) null, 8, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public void u() {
        g gVar = this.f57699c;
        if (gVar != null) {
            gVar.reset();
        }
    }

    /* access modifiers changed from: protected */
    public final void v(View view) {
        this.f57707k = view;
    }

    /* access modifiers changed from: protected */
    public void w() {
        g gVar = this.f57699c;
        if (gVar != null) {
            gVar.stop();
        }
        g gVar2 = this.f57699c;
        if (gVar2 != null) {
            gVar2.reset();
        }
    }

    /* access modifiers changed from: protected */
    public void x(ShortTvImmVideoItemView shortTvImmVideoItemView, Subject subject) {
        String str;
        Integer num;
        Integer num2;
        Integer num3;
        Boolean bool;
        String url;
        String url2;
        String str2;
        boolean z10;
        ShortTvImmVideoItemView shortTvImmVideoItemView2 = shortTvImmVideoItemView;
        Subject subject2 = subject;
        Intrinsics.h(shortTvImmVideoItemView2, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Video l11 = l(subject2);
        a.C0299a aVar = lg.a.f27369a;
        if (l11 != null) {
            str = l11.getUrl();
        } else {
            str = null;
        }
        if (l11 != null) {
            num = l11.getWidth();
        } else {
            num = null;
        }
        if (l11 != null) {
            num2 = l11.getHeight();
        } else {
            num2 = null;
        }
        if (l11 != null) {
            num3 = l11.getDuration();
        } else {
            num3 = null;
        }
        if (subject2 != null) {
            bool = Boolean.valueOf(subject.getBuiltIn());
        } else {
            bool = null;
        }
        a.C0299a.f(aVar, "ImmVideoPlayer", "play url=" + str + "  width:" + num + ",height:" + num2 + ", duration: " + num3 + ", builtIn = " + bool, false, 4, (Object) null);
        g gVar = this.f57699c;
        if (gVar != null) {
            if (subject2 != null) {
                Integer subjectType = subject.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    z10 = true;
                    gVar.setLooping(!z10);
                }
            }
            z10 = false;
            gVar.setLooping(!z10);
        }
        if (subject2 == null || !subject.getBuiltIn()) {
            if (l11 != null && (url = l11.getUrl()) != null) {
                g gVar2 = this.f57699c;
                if (gVar2 != null) {
                    gVar2.setDataSource(new e(url, url, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
                }
                g gVar3 = this.f57699c;
                if (gVar3 != null) {
                    gVar3.prepare();
                }
                shortTvImmVideoItemView2.setVideoUrl(url);
                ORPlayerPreloadManager.f57298i.a().g(url);
            }
        } else if (l11 != null && (url2 = l11.getUrl()) != null) {
            if (StringsKt.W(url2, "main/", false, 2, (Object) null)) {
                String absolutePath = DownloadEsHelper.f2194m.a().g().getAbsolutePath();
                String title = subject.getTitle();
                if (title == null) {
                    title = "";
                }
                String str3 = absolutePath + "/" + (title + ".mp4");
                l11.setUrl(str3);
                str2 = str3;
            } else {
                str2 = url2;
            }
            a.C0299a.f(aVar, "ImmVideoPlayer", "play url= " + str2, false, 4, (Object) null);
            g gVar4 = this.f57699c;
            if (gVar4 != null) {
                gVar4.setDataSource(new e(str2, str2, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
            }
            g gVar5 = this.f57699c;
            if (gVar5 != null) {
                gVar5.prepare();
            }
            shortTvImmVideoItemView2.setVideoUrl(url2);
        }
    }
}
