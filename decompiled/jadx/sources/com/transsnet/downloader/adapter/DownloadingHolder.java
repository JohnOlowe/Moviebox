package com.transsnet.downloader.adapter;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.w;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.danikula.videocache.q;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.c;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import n6.a;
import nh.m;
import uh.b;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b%\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0017R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010,R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u00100R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8BX\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0013R\u0014\u0010O\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0013R\u0014\u0010Q\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bP\u0010\u0013R\u0014\u0010S\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0013R\u0014\u0010U\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010\u0013R\u001d\u0010Z\u001a\u0004\u0018\u00010V8BX\u0002¢\u0006\f\n\u0004\bW\u0010H\u001a\u0004\bX\u0010YR\u001d\u0010_\u001a\u0004\u0018\u00010[8BX\u0002¢\u0006\f\n\u0004\b\\\u0010H\u001a\u0004\b]\u0010^R\u001b\u0010c\u001a\u00020`8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010H\u001a\u0004\ba\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010\u0015R\u0016\u0010i\u001a\u00020g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010\u0015¨\u0006j"}, d2 = {"Lcom/transsnet/downloader/adapter/DownloadingHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsnet/downloader/adapter/u0;", "Landroid/view/View;", "view", "", "pageFrom", "", "stateTextSizeDP", "<init>", "(Landroid/view/View;Ljava/lang/String;F)V", "", "position", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "", "L", "(ILandroid/view/View;Lcom/transsion/baselib/db/download/DownloadBean;)V", "item", "I", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "J", "", "F", "(Lcom/transsion/baselib/db/download/DownloadBean;)Z", "status", "K", "(IILcom/transsion/baselib/db/download/DownloadBean;)V", "u", "(Lcom/transsion/baselib/db/download/DownloadBean;)Ljava/lang/String;", "Ln6/a;", "c", "(ILn6/a;)V", "Lcom/transsnet/downloader/adapter/u0$b;", "listener", "a", "(Lcom/transsnet/downloader/adapter/u0$b;)V", "b", "Ljava/lang/String;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clRoot", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "ivType", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "tvProgress", "Landroid/widget/ProgressBar;", "f", "Landroid/widget/ProgressBar;", "pbDownload", "g", "tvName", "Lcom/google/android/material/imageview/ShapeableImageView;", "h", "Lcom/google/android/material/imageview/ShapeableImageView;", "shapeableImageView", "i", "ivStateBg", "Lcom/tn/lib/widget/TnTextView;", "j", "Lcom/tn/lib/widget/TnTextView;", "tvState", "k", "tvSeriesEp", "l", "Landroid/view/View;", "Lcom/transsnet/downloader/manager/g;", "m", "Lkotlin/Lazy;", "x", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "n", "strLeft", "o", "strWaiting", "p", "strPaused", "q", "strFailed", "r", "strNoNet", "Lcom/transsion/room/api/IAudioApi;", "s", "y", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "t", "z", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "Ljj/a;", "w", "()Ljj/a;", "audioDao", "v", "Lcom/transsnet/downloader/adapter/u0$b;", "onItemChangeListener", "", "preProgress", "preTimeStamp", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class DownloadingHolder extends BaseViewHolder implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f70550a;

    /* renamed from: b  reason: collision with root package name */
    private final float f70551b;

    /* renamed from: c  reason: collision with root package name */
    private final ConstraintLayout f70552c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f70553d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f70554e;

    /* renamed from: f  reason: collision with root package name */
    private ProgressBar f70555f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f70556g;

    /* renamed from: h  reason: collision with root package name */
    private ShapeableImageView f70557h;

    /* renamed from: i  reason: collision with root package name */
    private ImageView f70558i;

    /* renamed from: j  reason: collision with root package name */
    private TnTextView f70559j;

    /* renamed from: k  reason: collision with root package name */
    private TextView f70560k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public View f70561l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f70562m = LazyKt.b(new k0());

    /* renamed from: n  reason: collision with root package name */
    private final int f70563n = R$string.downloading_time_left;

    /* renamed from: o  reason: collision with root package name */
    private final int f70564o = R$string.download_status_waiting;

    /* renamed from: p  reason: collision with root package name */
    private final int f70565p = R$string.download_status_paused;

    /* renamed from: q  reason: collision with root package name */
    private final int f70566q = R$string.download_status_failed;

    /* renamed from: r  reason: collision with root package name */
    private final int f70567r = R$string.download_status_no_net;

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f70568s = LazyKt.b(new l0());

    /* renamed from: t  reason: collision with root package name */
    private final Lazy f70569t = LazyKt.b(new m0());

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f70570u = LazyKt.b(new n0());

    /* renamed from: v  reason: collision with root package name */
    private u0.b f70571v;

    /* renamed from: w  reason: collision with root package name */
    private long f70572w;

    /* renamed from: x  reason: collision with root package name */
    private long f70573x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadingHolder(View view, String str, float f11) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "pageFrom");
        this.f70550a = str;
        this.f70551b = f11;
        this.f70561l = view;
        this.f70552c = (ConstraintLayout) getView(R$id.cl_root);
        this.f70557h = (ShapeableImageView) getView(R$id.iv_cover);
        this.f70556g = (TextView) getView(R$id.tv_name);
        this.f70553d = (ImageView) getView(R$id.iv_type);
        this.f70560k = (TextView) getView(R$id.tv_ep);
        this.f70555f = (ProgressBar) getView(R$id.pb_download);
        this.f70554e = (TextView) getView(R$id.tv_state_progress);
        this.f70558i = (ImageView) getView(R$id.iv_state_bg);
    }

    /* access modifiers changed from: private */
    public static final void A(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int i11, View view) {
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        DownloadBean downloadBean2 = (DownloadBean) aVar;
        String resourceId = downloadBean2.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean2.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        Intrinsics.e(view);
        downloadingHolder.L(i11, view, downloadBean);
    }

    /* access modifiers changed from: private */
    public static final boolean B(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int i11, View view) {
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        DownloadBean downloadBean2 = (DownloadBean) aVar;
        String resourceId = downloadBean2.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean2.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        Intrinsics.e(view);
        downloadingHolder.L(i11, view, downloadBean);
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean C(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int i11, View view) {
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        DownloadBean downloadBean2 = (DownloadBean) aVar;
        String resourceId = downloadBean2.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean2.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        Intrinsics.e(view);
        downloadingHolder.L(i11, view, downloadBean);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void D(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, View view) {
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        DownloadBean downloadBean2 = (DownloadBean) aVar;
        String resourceId = downloadBean2.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean2.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        if (!c.f52699a.a(view.getId(), 1000)) {
            int status = downloadBean.getStatus();
            if (status == 1 || status == 2 || status == 3) {
                downloadingHolder.x().G(downloadBean);
            } else if (!downloadingHolder.F(downloadBean)) {
                g.a.a(downloadingHolder.x(), downloadBean, false, 2, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void E(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, View view) {
        if (!c.f52699a.a(view.getId(), 1000)) {
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            DownloadBean downloadBean2 = (DownloadBean) aVar;
            String resourceId = downloadBean2.getResourceId();
            if (resourceId == null) {
                resourceId = downloadBean2.getUrl();
            }
            DownloadBean q11 = a11.q(resourceId);
            if (q11 != null) {
                downloadBean = q11;
            }
            if (downloadBean.isVideo()) {
                downloadingHolder.J(downloadBean);
            } else {
                downloadingHolder.I(downloadBean);
            }
        }
    }

    private final boolean F(DownloadBean downloadBean) {
        long j11;
        long j12;
        String rootPath = downloadBean.getRootPath();
        if (rootPath == null || rootPath.length() <= 0) {
            j11 = w.a();
        } else {
            try {
                j11 = n.j(downloadBean.getRootPath());
            } catch (Throwable unused) {
                return false;
            }
        }
        Long size = downloadBean.getSize();
        if (size != null) {
            j12 = size.longValue();
        } else {
            j12 = 0;
        }
        if (j12 - downloadBean.getProgress() < j11) {
            return false;
        }
        b.f35468a.d(com.transsion.baseui.R$string.insufficient_storage_available);
        return true;
    }

    /* access modifiers changed from: private */
    public static final IAudioApi G() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi H() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    private final void I(DownloadBean downloadBean) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadingHolder$openAudio$1(this, downloadBean, (Continuation<? super DownloadingHolder$openAudio$1>) null), 3, (Object) null);
    }

    private final void J(DownloadBean downloadBean) {
        Context context;
        AppCompatActivity appCompatActivity;
        View view = this.f70561l;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            if (downloadBean.isShotTV()) {
                Navigator.x(TheRouter.c(ls.a.f75642a.b()).K("id", downloadBean.getSubjectId()).F("ep", downloadBean.getEp()).K("ops", downloadBean.getOps()).G("ms", downloadBean.getReadProgress()), appCompatActivity, (bg.c) null, 2, (Object) null);
                return;
            }
            x().k(downloadBean);
            String h11 = x().h(downloadBean);
            q.a("proxyUrl = " + h11);
            Navigator.x(TheRouter.c("/video/detail").K("extra_local_path", downloadBean.getPath()).K("extra_url", downloadBean.getUrl()).K("extra_proxy_url", h11).K("extra_resource_id", downloadBean.getResourceId()).K("extra_subject_id", downloadBean.getSubjectId()).K("extra_name", downloadBean.getName()).K("extra_post_id", downloadBean.getPostId()).z("extra_completed", false).z("extra_is_series", downloadBean.isSeries()).K("extra_page_from", this.f70550a).F("extra_height", downloadBean.getVideoHeight()).F("extra_width", downloadBean.getVideoWidth()), appCompatActivity, (bg.c) null, 2, (Object) null);
        }
    }

    private final void K(int i11, int i12, DownloadBean downloadBean) {
        Object obj;
        TnTextView tnTextView;
        Integer valueOf;
        long j11;
        long j12;
        int i13;
        long j13;
        long j14;
        long j15;
        int i14;
        int i15 = i11;
        int i16 = i12;
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 == null) {
            q11 = downloadBean;
        }
        int i17 = R$color.text_03;
        int i18 = 0;
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            long progress = q11.getProgress();
            if (progress < 0) {
                progress = 0;
            }
            Long size = q11.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 1;
            }
            if (j11 <= 0) {
                j12 = 1;
            } else {
                j12 = j11;
            }
            int i19 = (int) (((((float) progress) * 1.0f) / ((float) j12)) * ((float) 100));
            ProgressBar progressBar = this.f70555f;
            if (progressBar != null) {
                progressBar.setSecondaryProgress(0);
            }
            ProgressBar progressBar2 = this.f70555f;
            if (progressBar2 != null) {
                progressBar2.setProgress(i19);
            }
            if (this.f70551b == 12.0f) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            StringBuilder sb2 = new StringBuilder(oh.b.a(progress, i13));
            sb2.append("/");
            if (this.f70551b == 12.0f) {
                i18 = 1;
            }
            sb2.append(oh.b.a(j12, i18));
            TextView textView = this.f70554e;
            if (textView != null) {
                textView.setText(sb2.toString());
            }
        } else if (i16 == 4 || i16 == 6) {
            q11.setCurrentDownloadSpeed(0);
            long progress2 = q11.getProgress();
            if (progress2 < 0) {
                j13 = 0;
            } else {
                j13 = progress2;
            }
            Long size2 = q11.getSize();
            if (size2 != null) {
                j14 = size2.longValue();
            } else {
                j14 = 1;
            }
            if (j14 <= 0) {
                j15 = 1;
            } else {
                j15 = j14;
            }
            int i20 = (int) (((((float) j13) * 1.0f) / ((float) j15)) * ((float) 100));
            ProgressBar progressBar3 = this.f70555f;
            if (progressBar3 != null) {
                progressBar3.setProgress(0);
            }
            ProgressBar progressBar4 = this.f70555f;
            if (progressBar4 != null) {
                progressBar4.setSecondaryProgress(i20);
            }
            if (this.f70551b == 12.0f) {
                i14 = 1;
            } else {
                i14 = 0;
            }
            StringBuilder sb3 = new StringBuilder(oh.b.a(j13, i14));
            sb3.append("/");
            if (this.f70551b == 12.0f) {
                i18 = 1;
            }
            sb3.append(oh.b.a(j15, i18));
            TextView textView2 = this.f70554e;
            if (textView2 != null) {
                textView2.setText(sb3.toString());
            }
        }
        if (i16 == 1 || i16 == 2) {
            if (q11.isPreDownload()) {
                obj = Integer.valueOf(this.f70564o);
            } else {
                i17 = R$color.text_01;
                obj = u(q11);
            }
        } else if (i16 == 3) {
            obj = Integer.valueOf(this.f70564o);
        } else if (i16 == 4) {
            obj = Integer.valueOf(this.f70565p);
            i17 = R$color.error_50;
        } else if (i16 != 6) {
            obj = null;
        } else {
            if (q11.isNoNetError() || !m.f34545a.e()) {
                valueOf = Integer.valueOf(this.f70567r);
            } else {
                valueOf = Integer.valueOf(this.f70566q);
            }
            obj = valueOf;
            i17 = R$color.error_50;
        }
        if (obj instanceof Integer) {
            TnTextView tnTextView2 = this.f70559j;
            if (tnTextView2 != null) {
                tnTextView2.setTextById(((Number) obj).intValue());
            }
        } else if ((obj instanceof String) && (tnTextView = this.f70559j) != null) {
            tnTextView.setTextWithString((CharSequence) obj);
        }
        TnTextView tnTextView3 = this.f70559j;
        if (tnTextView3 != null) {
            tnTextView3.setTextColor(androidx.core.content.b.getColor(this.itemView.getContext(), i17));
        }
        switch (i16) {
            case 1:
            case 2:
            case 3:
                ImageView imageView = this.f70558i;
                if (imageView != null) {
                    imageView.setImageResource(R$mipmap.ic_download_pause);
                    return;
                }
                return;
            case 4:
                ImageView imageView2 = this.f70558i;
                if (imageView2 != null) {
                    imageView2.setImageResource(R$mipmap.ic_download_downloading);
                    return;
                }
                return;
            case 5:
                lg.a.f27369a.i("download", "DownloadingHolder refresh complete position=" + i15 + ",bean=" + q11.getName() + " subjectId=" + q11.getSubjectId() + ",resourceId=" + q11.getResourceId(), true);
                u0.b bVar = this.f70571v;
                if (bVar != null) {
                    bVar.a(i15, 5);
                    return;
                }
                return;
            case 6:
                ImageView imageView3 = this.f70558i;
                if (imageView3 != null) {
                    imageView3.setImageResource(R$mipmap.ic_download_downloading);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void L(int i11, View view, DownloadBean downloadBean) {
        PopupManager popupManager = new PopupManager(i11, downloadBean);
        popupManager.J(view, 2);
        u0.b bVar = this.f70571v;
        if (bVar != null) {
            popupManager.B(bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final jj.a t() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    private final String u(DownloadBean downloadBean) {
        long j11;
        long currentTimeMillis = System.currentTimeMillis();
        long j12 = this.f70573x;
        long j13 = (currentTimeMillis - j12) / ((long) 1000);
        int i11 = 1;
        if (j12 <= 0 || j13 >= 2 || downloadBean.getCurrentDownloadSpeed() <= 0) {
            this.f70573x = currentTimeMillis;
            if (j13 <= 0) {
                j11 = 0;
            } else {
                j11 = (downloadBean.getProgress() - this.f70572w) / j13;
            }
            this.f70572w = downloadBean.getProgress();
            if (j11 <= 0 && downloadBean.getCurrentDownloadSpeed() > 0) {
                j11 = downloadBean.getCurrentDownloadSpeed();
            }
            if (j11 <= 0) {
                return "0KB/s";
            }
            downloadBean.setCurrentDownloadSpeed(j11);
            if (this.f70551b != 12.0f) {
                i11 = 0;
            }
            return oh.b.b(j11, i11, 0) + "/s";
        }
        long currentDownloadSpeed = downloadBean.getCurrentDownloadSpeed();
        if (this.f70551b != 12.0f) {
            i11 = 0;
        }
        return oh.b.b(currentDownloadSpeed, i11, 0) + "/s";
    }

    /* access modifiers changed from: private */
    public static final g v() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final jj.a w() {
        return (jj.a) this.f70570u.getValue();
    }

    /* access modifiers changed from: private */
    public final g x() {
        return (g) this.f70562m.getValue();
    }

    /* access modifiers changed from: private */
    public final IAudioApi y() {
        return (IAudioApi) this.f70568s.getValue();
    }

    /* access modifiers changed from: private */
    public final IFloatingApi z() {
        return (IFloatingApi) this.f70569t.getValue();
    }

    public void a(u0.b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70571v = bVar;
    }

    public void b(int i11, a aVar) {
        if (aVar instanceof DownloadBean) {
            DownloadBean downloadBean = (DownloadBean) aVar;
            K(i11, downloadBean.getStatus(), downloadBean);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(int r8, n6.a r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.transsion.baselib.db.download.DownloadBean
            if (r0 == 0) goto L_0x00fa
            android.widget.TextView r0 = r7.f70554e
            r1 = 1094713344(0x41400000, float:12.0)
            r2 = 0
            r3 = 2
            if (r0 == 0) goto L_0x0016
            float r4 = r7.f70551b
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L_0x0013
            r4 = r1
        L_0x0013:
            r0.setTextSize(r3, r4)
        L_0x0016:
            com.tn.lib.widget.TnTextView r0 = r7.f70559j
            if (r0 == 0) goto L_0x0025
            float r4 = r7.f70551b
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = r4
        L_0x0022:
            r0.setTextSize(r3, r1)
        L_0x0025:
            com.transsnet.downloader.manager.DownloadEsHelper$a r0 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r0 = r0.a()
            r1 = r9
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r2 = r1.getResourceId()
            if (r2 != 0) goto L_0x0038
            java.lang.String r2 = r1.getUrl()
        L_0x0038:
            com.transsion.baselib.db.download.DownloadBean r0 = r0.q(r2)
            if (r0 != 0) goto L_0x003f
            r0 = r1
        L_0x003f:
            java.lang.String r2 = r0.getCover()
            com.google.android.material.imageview.ShapeableImageView r4 = r7.f70557h
            if (r4 == 0) goto L_0x005b
            if (r2 == 0) goto L_0x005b
            android.view.View r5 = r7.itemView
            android.content.Context r5 = r5.getContext()
            java.lang.String r6 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            java.lang.String r6 = r1.getThumbnail()
            com.transsnet.downloader.adapter.DownloadedHolderKt.a(r5, r4, r2, r6)
        L_0x005b:
            int r2 = r0.getType()
            if (r2 == r3) goto L_0x0083
            r3 = 3
            if (r2 == r3) goto L_0x0072
            r3 = 5
            if (r2 == r3) goto L_0x0083
            r3 = 6
            if (r2 == r3) goto L_0x0083
            android.widget.ImageView r2 = r7.f70553d
            int r3 = com.transsion.baseui.R$mipmap.home_ic_audio_white
            r2.setImageResource(r3)
            goto L_0x008a
        L_0x0072:
            android.widget.ImageView r2 = r7.f70553d
            boolean r3 = r1.isShotTV()
            if (r3 == 0) goto L_0x007d
            int r3 = com.transsion.baseui.R$mipmap.home_ic_short_tv_white
            goto L_0x007f
        L_0x007d:
            int r3 = com.transsion.baseui.R$mipmap.home_ic_tv_white
        L_0x007f:
            r2.setImageResource(r3)
            goto L_0x008a
        L_0x0083:
            android.widget.ImageView r2 = r7.f70553d
            int r3 = com.transsion.baseui.R$mipmap.home_ic_movie_white
            r2.setImageResource(r3)
        L_0x008a:
            android.widget.TextView r2 = r7.f70556g
            if (r2 == 0) goto L_0x0095
            java.lang.String r3 = r1.getTitleNameAppendResolution()
            r2.setText(r3)
        L_0x0095:
            java.lang.String r2 = r1.getEpName()
            int r2 = r2.length()
            if (r2 <= 0) goto L_0x00ae
            android.widget.TextView r2 = r7.f70560k
            jg.c.k(r2)
            android.widget.TextView r2 = r7.f70560k
            java.lang.String r1 = r1.getEpName()
            r2.setText(r1)
            goto L_0x00b3
        L_0x00ae:
            android.widget.TextView r1 = r7.f70560k
            jg.c.g(r1)
        L_0x00b3:
            android.widget.TextView r1 = r7.f70556g
            if (r1 == 0) goto L_0x00be
            java.lang.String r2 = r0.getResourceId()
            r1.setTag(r2)
        L_0x00be:
            int r1 = com.transsnet.downloader.R$id.iv_more
            android.view.View r1 = r7.getView(r1)
            com.transsnet.downloader.adapter.o0 r2 = new com.transsnet.downloader.adapter.o0
            r2.<init>(r9, r0, r7, r8)
            r1.setOnClickListener(r2)
            android.view.View r1 = r7.itemView
            com.transsnet.downloader.adapter.p0 r2 = new com.transsnet.downloader.adapter.p0
            r2.<init>(r9, r0, r7, r8)
            r1.setOnLongClickListener(r2)
            com.google.android.material.imageview.ShapeableImageView r1 = r7.f70557h
            if (r1 == 0) goto L_0x00e2
            com.transsnet.downloader.adapter.q0 r2 = new com.transsnet.downloader.adapter.q0
            r2.<init>(r9, r0, r7, r8)
            r1.setOnLongClickListener(r2)
        L_0x00e2:
            android.view.View r8 = r7.f70561l
            if (r8 == 0) goto L_0x00ee
            com.transsnet.downloader.adapter.r0 r1 = new com.transsnet.downloader.adapter.r0
            r1.<init>(r9, r0, r7)
            r8.setOnClickListener(r1)
        L_0x00ee:
            com.google.android.material.imageview.ShapeableImageView r8 = r7.f70557h
            if (r8 == 0) goto L_0x00fa
            com.transsnet.downloader.adapter.s0 r1 = new com.transsnet.downloader.adapter.s0
            r1.<init>(r9, r0, r7)
            r8.setOnClickListener(r1)
        L_0x00fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.DownloadingHolder.c(int, n6.a):void");
    }
}
