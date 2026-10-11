package com.transsion.postdetail.control;

import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import ao.e;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.shorttv.preload.q;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.ui.adapter.l;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class a extends SubjectVideoPagerChangeControl {

    /* renamed from: o  reason: collision with root package name */
    public static final C0694a f57727o = new C0694a((DefaultConstructorMarker) null);

    /* renamed from: com.transsion.postdetail.control.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0694a {
        public /* synthetic */ C0694a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Subject subject) {
            Video video;
            String url;
            ShortTVItem shortTVFirstEp;
            Media video2;
            if (subject == null || (shortTVFirstEp = subject.getShortTVFirstEp()) == null || (video2 = shortTVFirstEp.getVideo()) == null) {
                video = null;
            } else {
                video = video2.getVideoAddress();
            }
            if (subject == null || !subject.getBuiltIn()) {
                if (video != null) {
                    return video.getUrl();
                }
                return null;
            } else if (video == null || (url = video.getUrl()) == null) {
                return null;
            } else {
                if (!StringsKt.W(url, "main/", false, 2, (Object) null)) {
                    return url;
                }
                String absolutePath = DownloadEsHelper.f2194m.a().g().getAbsolutePath();
                String title = subject.getTitle();
                if (title == null) {
                    title = "";
                }
                String str = absolutePath + "/" + (title + ".mp4");
                video.setUrl(str);
                return str;
            }
        }

        private C0694a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57728a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f57728a = iArr;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment, l lVar, g gVar, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        super(fragment, lVar, gVar, oRPlayerView, pagerLayoutManager);
        Intrinsics.h(fragment, "fragment");
    }

    public void e(boolean z10, int i11, View view) {
        super.e(z10, i11, view);
        if (view instanceof ShortTvImmVideoItemView) {
            ((ShortTvImmVideoItemView) view).onPlayerReset();
        }
    }

    public void g(List list) {
        g k11;
        Video video;
        String str;
        Integer num;
        Integer num2;
        Integer num3;
        g k12;
        Media video2;
        Intrinsics.h(list, "datas");
        super.g(list);
        Iterator it = list.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Subject subject = (Subject) it.next();
            ShortTVItem shortTVFirstEp = subject.getShortTVFirstEp();
            String str2 = null;
            if (shortTVFirstEp == null || (video2 = shortTVFirstEp.getVideo()) == null) {
                video = null;
            } else {
                video = video2.getVideoAddress();
            }
            a.C0299a aVar = lg.a.f27369a;
            if (video != null) {
                str = video.getUrl();
            } else {
                str = null;
            }
            if (video != null) {
                num = video.getWidth();
            } else {
                num = null;
            }
            if (video != null) {
                num2 = video.getHeight();
            } else {
                num2 = null;
            }
            if (video != null) {
                num3 = video.getDuration();
            } else {
                num3 = null;
            }
            a.C0299a.f(aVar, "ShortTvImmVideoPlayer", "play url=" + str + "  width:" + num + ",height:" + num2 + ", duration: " + num3 + ", builtIn = " + Boolean.valueOf(subject.getBuiltIn()), false, 4, (Object) null);
            String a11 = f57727o.a(subject);
            if (!(a11 == null || (k12 = k()) == null)) {
                ShortTVItem shortTVFirstEp2 = subject.getShortTVFirstEp();
                if (shortTVFirstEp2 != null) {
                    str2 = shortTVFirstEp2.getId();
                }
                boolean addDataSource = k12.addDataSource(new e(str2, a11, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
                if (!z10) {
                    z10 = addDataSource;
                }
            }
        }
        if (z10 && (k11 = k()) != null) {
            k11.prepare();
        }
    }

    public void onStateChanged(u uVar, Lifecycle.Event event) {
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        if (b.f57728a[event.ordinal()] == 1) {
            com.transsion.baselib.report.l.f1671a.u(this);
            v((View) null);
            j().getLifecycle().d(this);
            g k11 = k();
            if (k11 != null) {
                k11.release();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void q(int i11, View view) {
        super.q(i11, view);
    }

    public void t(Subject subject, Video video) {
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        Intrinsics.h(video, "video");
    }

    /* access modifiers changed from: protected */
    public void w() {
        g k11 = k();
        if (k11 != null) {
            k11.pause();
        }
    }

    /* access modifiers changed from: protected */
    public void x(ShortTvImmVideoItemView shortTvImmVideoItemView, Subject subject) {
        Video video;
        String str;
        Integer num;
        Integer num2;
        Integer num3;
        ShortTVItem shortTVFirstEp;
        Media video2;
        Intrinsics.h(shortTvImmVideoItemView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Boolean bool = null;
        if (subject == null || (shortTVFirstEp = subject.getShortTVFirstEp()) == null || (video2 = shortTVFirstEp.getVideo()) == null) {
            video = null;
        } else {
            video = video2.getVideoAddress();
        }
        a.C0299a aVar = lg.a.f27369a;
        if (video != null) {
            str = video.getUrl();
        } else {
            str = null;
        }
        if (video != null) {
            num = video.getWidth();
        } else {
            num = null;
        }
        if (video != null) {
            num2 = video.getHeight();
        } else {
            num2 = null;
        }
        if (video != null) {
            num3 = video.getDuration();
        } else {
            num3 = null;
        }
        if (subject != null) {
            bool = Boolean.valueOf(subject.getBuiltIn());
        }
        a.C0299a.f(aVar, "ShortTvImmVideoPlayer", "play url=" + str + "  width:" + num + ",height:" + num2 + ", duration: " + num3 + ", builtIn = " + bool, false, 4, (Object) null);
        String a11 = f57727o.a(subject);
        if (a11 != null) {
            g k11 = k();
            if (k11 != null) {
                k11.seekTo(q.f57428a.G(a11), 0);
            }
            g k12 = k();
            if (k12 != null) {
                k12.play();
            }
            shortTvImmVideoItemView.setVideoUrl(a11);
            return;
        }
        g k13 = k();
        if (k13 != null) {
            k13.pause();
        }
    }

    /* access modifiers changed from: protected */
    public void u() {
    }

    public void n(int i11) {
    }

    public void s(int i11) {
    }
}
