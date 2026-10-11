package com.transsion.postdetail.control;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.report.l;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.ui.adapter.e;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsion.postdetail.util.u;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsnet.downloader.manager.DownloadEsHelper;
import ej.f;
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
public abstract class VideoPagerChangeControl extends cs.a implements r, l.a {

    /* renamed from: o  reason: collision with root package name */
    public static final a f57711o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f57712a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f57713b;

    /* renamed from: c  reason: collision with root package name */
    private final e f57714c;

    /* renamed from: d  reason: collision with root package name */
    private final g f57715d;

    /* renamed from: e  reason: collision with root package name */
    private final ORPlayerView f57716e;

    /* renamed from: f  reason: collision with root package name */
    private PagerLayoutManager f57717f;

    /* renamed from: g  reason: collision with root package name */
    private String f57718g;

    /* renamed from: h  reason: collision with root package name */
    private final int f57719h = 3;

    /* renamed from: i  reason: collision with root package name */
    private final long f57720i = 3000;

    /* renamed from: j  reason: collision with root package name */
    private int f57721j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f57722k = true;

    /* renamed from: l  reason: collision with root package name */
    private boolean f57723l;

    /* renamed from: m  reason: collision with root package name */
    private View f57724m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f57725n;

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
        public static final /* synthetic */ int[] f57726a;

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
                f57726a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.control.VideoPagerChangeControl.b.<clinit>():void");
        }
    }

    public VideoPagerChangeControl(Fragment fragment, boolean z10, e eVar, g gVar, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager, String str) {
        Intrinsics.h(fragment, "fragment");
        this.f57712a = fragment;
        this.f57713b = z10;
        this.f57714c = eVar;
        this.f57715d = gVar;
        this.f57716e = oRPlayerView;
        this.f57717f = pagerLayoutManager;
        this.f57718g = str;
        fragment.getLifecycle().a(this);
        i();
    }

    private final void g() {
        LoadMoreStatus loadMoreStatus;
        f h02;
        e eVar = this.f57714c;
        if (eVar == null || (h02 = eVar.h0()) == null) {
            loadMoreStatus = null;
        } else {
            loadMoreStatus = h02.i();
        }
        if (loadMoreStatus == LoadMoreStatus.Fail && m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, "ImmVideoPlayer", "current is fail, try load more", false, 4, (Object) null);
            this.f57714c.h0().w();
        }
    }

    private final void i() {
        l.f1671a.g(this);
    }

    private final void j(int i11) {
        PostSubjectItem postSubjectItem;
        List<Video> list;
        e eVar = this.f57714c;
        if (eVar != null && (postSubjectItem = (PostSubjectItem) eVar.f0(i11 + this.f57719h)) != null) {
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                list = media.getVideo();
            } else {
                list = null;
            }
            Video a11 = u.a(list);
            if (a11 != null) {
                p(postSubjectItem, a11);
            }
        }
    }

    private final void m(int i11, View view) {
        int i12;
        PostSubjectItem postSubjectItem;
        ORPlayerView oRPlayerView;
        this.f57724m = view;
        a.C0299a.f(lg.a.f27369a, "ImmVideoPlayer", "on page select position = " + i11, false, 4, (Object) null);
        g gVar = this.f57715d;
        if (gVar != null) {
            gVar.reset();
        }
        if (i11 >= 0) {
            e eVar = this.f57714c;
            if (eVar != null) {
                i12 = eVar.getItemCount();
            } else {
                i12 = 0;
            }
            if (i12 > i11 && (view instanceof ImmVideoItemView)) {
                ImmVideoItemView immVideoItemView = (ImmVideoItemView) view;
                immVideoItemView.setPosition(Integer.valueOf(i11));
                g gVar2 = this.f57715d;
                if (!(gVar2 == null || (oRPlayerView = this.f57716e) == null)) {
                    immVideoItemView.setPlayer(gVar2, oRPlayerView);
                }
                PagerLayoutManager pagerLayoutManager = this.f57717f;
                if (pagerLayoutManager != null) {
                    immVideoItemView.setPagerLayoutManager(pagerLayoutManager);
                }
                g gVar3 = this.f57715d;
                if (gVar3 != null) {
                    gVar3.setPlayerListener((com.transsion.player.orplayer.f) view);
                }
                e eVar2 = this.f57714c;
                ViewParent viewParent = null;
                if (eVar2 != null) {
                    postSubjectItem = (PostSubjectItem) eVar2.getItem(i11);
                } else {
                    postSubjectItem = null;
                }
                ORPlayerView oRPlayerView2 = this.f57716e;
                if (oRPlayerView2 != null) {
                    viewParent = oRPlayerView2.getParent();
                }
                if (viewParent instanceof FrameLayout) {
                    ((FrameLayout) viewParent).removeView(this.f57716e);
                }
                immVideoItemView.getPlayerContainer().addView(this.f57716e, new FrameLayout.LayoutParams(-1, -1));
                if (this.f57713b) {
                    this.f57713b = false;
                    immVideoItemView.showCommentDialog();
                }
                immVideoItemView.videoStartPrepare(this.f57718g);
                q(immVideoItemView, postSubjectItem);
                o(i11);
            }
        }
    }

    private final void o(int i11) {
        List<Video> list;
        int i12 = this.f57719h;
        if (i12 > 0 && this.f57714c != null) {
            boolean z10 = false;
            if (1 <= i12) {
                int i13 = 1;
                while (true) {
                    int i14 = i11 + i13;
                    if (i14 < 0 || this.f57714c.getItemCount() <= i14) {
                        break;
                    }
                    PostSubjectItem postSubjectItem = (PostSubjectItem) this.f57714c.f0(i14);
                    if (postSubjectItem != null && !postSubjectItem.getBuiltIn()) {
                        Media media = postSubjectItem.getMedia();
                        if (media != null) {
                            list = media.getVideo();
                        } else {
                            list = null;
                        }
                        Video a11 = u.a(list);
                        if (a11 != null) {
                            a.C0299a.v(lg.a.f27369a, "ImmVideoPlayer", "try preload position = " + i14 + ", duration = " + a11.getDuration() + ", url = " + a11.getUrl(), false, 4, (Object) null);
                            p(postSubjectItem, a11);
                        } else if (i14 == (this.f57719h + i11) - 1) {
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
                j(i11);
            }
        }
    }

    private final void p(PostSubjectItem postSubjectItem, Video video) {
        FirstFrame firstFrame;
        String url;
        String url2 = video.getUrl();
        if (url2 != null) {
            ORPlayerPreloadManager.f57298i.a().j(url2, this.f57720i);
        }
        Media media = postSubjectItem.getMedia();
        if (media != null && (firstFrame = media.getFirstFrame()) != null && (url = firstFrame.getUrl()) != null) {
            f.a aVar = ej.f.f61182a;
            b.a aVar2 = jn.b.f62260e;
            f.a aVar3 = aVar;
            String str = url;
            f.a.j(aVar3, f.a.e(aVar3, url, aVar2.a(), false, true, 4, (Object) null), str, aVar2.a(), (Function1) null, 8, (Object) null);
        }
    }

    public void d(View view) {
        PagerLayoutManager pagerLayoutManager = this.f57717f;
        if (pagerLayoutManager != null) {
            int findFirstVisibleItemPosition = pagerLayoutManager.findFirstVisibleItemPosition();
            a.C0299a aVar = lg.a.f27369a;
            int i11 = this.f57721j;
            a.C0299a.v(aVar, "ImmVideoPlayer", "onInitComplete, position = " + findFirstVisibleItemPosition + ", ----- currentPosition = " + i11, false, 4, (Object) null);
            if (this.f57721j != findFirstVisibleItemPosition) {
                if (findFirstVisibleItemPosition != -1) {
                    this.f57721j = findFirstVisibleItemPosition;
                }
                m(this.f57721j, view);
            }
        }
    }

    public void e(boolean z10, int i11, View view) {
        ViewParent viewParent;
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f57721j;
        a.C0299a.v(aVar, "ImmVideoPlayer", "onPageRelease, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        if (i11 == this.f57721j) {
            g gVar = this.f57715d;
            if (gVar != null) {
                gVar.stop();
            }
            g gVar2 = this.f57715d;
            if (gVar2 != null) {
                gVar2.reset();
            }
            ORPlayerView oRPlayerView = this.f57716e;
            if (oRPlayerView != null) {
                viewParent = oRPlayerView.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof FrameLayout) {
                ((FrameLayout) viewParent).removeView(this.f57716e);
            }
        }
    }

    public void f(int i11, boolean z10, View view) {
        g();
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f57721j;
        a.C0299a.f(aVar, "ImmVideoPlayer", "onPageSelected, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        if (this.f57721j != i11 || this.f57723l) {
            this.f57723l = false;
            this.f57721j = i11;
            ImmVideoHelper.a aVar2 = ImmVideoHelper.f57729h;
            if (aVar2.a().n()) {
                aVar2.a().t();
            }
            m(i11, view);
        }
    }

    public final int h() {
        return this.f57721j;
    }

    public final void k() {
        if (this.f57722k) {
            this.f57722k = false;
            o(this.f57721j);
        }
    }

    public final void l(boolean z10) {
        ImmVideoItemView immVideoItemView;
        this.f57725n = z10;
        if (z10) {
            View view = this.f57724m;
            if (view instanceof ImmVideoItemView) {
                immVideoItemView = (ImmVideoItemView) view;
            } else {
                immVideoItemView = null;
            }
            if (immVideoItemView != null) {
                immVideoItemView.app2Background();
            }
        }
    }

    public final void n() {
        this.f57723l = true;
    }

    public void onBackgroundStatusChange(boolean z10) {
        ImmVideoItemView immVideoItemView;
        if (z10 && !this.f57725n) {
            View view = this.f57724m;
            if (view instanceof ImmVideoItemView) {
                immVideoItemView = (ImmVideoItemView) view;
            } else {
                immVideoItemView = null;
            }
            if (immVideoItemView != null) {
                immVideoItemView.app2Background();
            }
        }
    }

    public void onStateChanged(androidx.lifecycle.u uVar, Lifecycle.Event event) {
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        int i11 = b.f57726a[event.ordinal()];
        if (i11 == 1) {
            ORPlayerPreloadManager.f57298i.a().h();
        } else if (i11 == 2) {
            ORPlayerPreloadManager.f57298i.a().k();
        } else if (i11 == 3) {
            l.f1671a.u(this);
            this.f57724m = null;
            this.f57712a.getLifecycle().d(this);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new VideoPagerChangeControl$onStateChanged$1((Continuation<? super VideoPagerChangeControl$onStateChanged$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public final void q(ImmVideoItemView immVideoItemView, PostSubjectItem postSubjectItem) {
        List<Video> list;
        String str;
        Integer num;
        Integer num2;
        Integer num3;
        Boolean bool;
        String url;
        String url2;
        String str2;
        boolean z10;
        Subject subject;
        Media media;
        ImmVideoItemView immVideoItemView2 = immVideoItemView;
        Intrinsics.h(immVideoItemView2, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        String str3 = null;
        if (postSubjectItem == null || (media = postSubjectItem.getMedia()) == null) {
            list = null;
        } else {
            list = media.getVideo();
        }
        Video a11 = u.a(list);
        a.C0299a aVar = lg.a.f27369a;
        if (a11 != null) {
            str = a11.getUrl();
        } else {
            str = null;
        }
        if (a11 != null) {
            num = a11.getWidth();
        } else {
            num = null;
        }
        if (a11 != null) {
            num2 = a11.getHeight();
        } else {
            num2 = null;
        }
        if (a11 != null) {
            num3 = a11.getDuration();
        } else {
            num3 = null;
        }
        if (postSubjectItem != null) {
            bool = Boolean.valueOf(postSubjectItem.getBuiltIn());
        } else {
            bool = null;
        }
        a.C0299a.f(aVar, "ImmVideoPlayer", "play url=" + str + "  width:" + num + ",height:" + num2 + ", duration: " + num3 + ", builtIn = " + bool, false, 4, (Object) null);
        g gVar = this.f57715d;
        if (gVar != null) {
            if (!(postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null)) {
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
        if (postSubjectItem == null || !postSubjectItem.getBuiltIn()) {
            if (a11 != null && (url = a11.getUrl()) != null) {
                g gVar2 = this.f57715d;
                if (gVar2 != null) {
                    gVar2.setDataSource(new ao.e(url, url, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
                }
                g gVar3 = this.f57715d;
                if (gVar3 != null) {
                    gVar3.prepare();
                }
                immVideoItemView2.setVideoUrl(url);
                ORPlayerPreloadManager.f57298i.a().g(url);
            }
        } else if (a11 != null && (url2 = a11.getUrl()) != null) {
            if (StringsKt.W(url2, "main/", false, 2, (Object) null)) {
                String absolutePath = DownloadEsHelper.f2194m.a().g().getAbsolutePath();
                String title = postSubjectItem.getTitle();
                if (title == null) {
                    Subject subject2 = postSubjectItem.getSubject();
                    if (subject2 != null) {
                        str3 = subject2.getTitle();
                    }
                    if (str3 == null) {
                        title = "";
                    } else {
                        title = str3;
                    }
                }
                String str4 = absolutePath + "/" + (title + ".mp4");
                a11.setUrl(str4);
                str2 = str4;
            } else {
                str2 = url2;
            }
            a.C0299a.f(aVar, "ImmVideoPlayer", "play url= " + str2, false, 4, (Object) null);
            g gVar4 = this.f57715d;
            if (gVar4 != null) {
                gVar4.setDataSource(new ao.e(str2, str2, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
            }
            g gVar5 = this.f57715d;
            if (gVar5 != null) {
                gVar5.prepare();
            }
            immVideoItemView2.setVideoUrl(url2);
        }
    }
}
