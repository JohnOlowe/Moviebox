package com.transsnet.downloader.adapter;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import aq.e;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.q;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$color;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.a0;
import java.io.File;
import java.lang.ref.SoftReference;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012w\u0010\u0014\u001as\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\t¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001e\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010%J1\u0010-\u001a\u00020\u00132\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010.JO\u00103\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010?R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010@R\u0001\u0010\u0014\u001as\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010AR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001d\u0010M\u001a\u0004\u0018\u00010H8BX\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001d\u0010R\u001a\u0004\u0018\u00010N8BX\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u001d\u0010W\u001a\u0004\u0018\u00010S8BX\u0002¢\u0006\f\n\u0004\bT\u0010J\u001a\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b`\u0010^R\u0014\u0010c\u001a\u00020\\8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010^R\u0014\u0010e\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010CR\u0014\u0010i\u001a\u00020f8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010k\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\bj\u0010CR\u0014\u0010m\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010CR\u0016\u0010o\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010ZR\u0016\u0010q\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010ZR\u0018\u0010t\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010s¨\u0006u"}, d2 = {"Lcom/transsnet/downloader/adapter/DownloadedHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsnet/downloader/adapter/u0;", "Landroid/view/View;", "view", "", "pageFrom", "", "stateTextSizeDP", "Lkotlin/Function5;", "", "Lkotlin/ParameterName;", "name", "position", "Lcom/transsion/baselib/db/download/DownloadBean;", "bean", "type", "Lcom/transsnet/downloader/adapter/u0$b;", "listener", "", "popSaveListener", "<init>", "(Landroid/view/View;Ljava/lang/String;FLkotlin/jvm/functions/Function5;)V", "item", "L", "(ILandroid/view/View;Lcom/transsion/baselib/db/download/DownloadBean;)V", "", "readProgress", "duration", "status", "P", "(Ljava/lang/Long;Ljava/lang/Long;II)V", "M", "(Lcom/transsion/baselib/db/download/DownloadBean;I)V", "Landroid/content/Context;", "context", "U", "(Landroid/content/Context;)V", "z", "Ljava/lang/ref/SoftReference;", "", "userTag", "Lcom/transsion/baselib/db/audio/AudioBean;", "audioBean", "resourceId", "X", "(Ljava/lang/ref/SoftReference;Lcom/transsion/baselib/db/audio/AudioBean;Ljava/lang/String;)V", "path", "url", "postId", "subjectId", "N", "(Lcom/transsion/baselib/db/download/DownloadBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "O", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "T", "(Lcom/transsion/baselib/db/download/DownloadBean;Lcom/transsion/baselib/db/audio/AudioBean;)V", "Ln6/a;", "c", "(ILn6/a;)V", "b", "a", "(Lcom/transsnet/downloader/adapter/u0$b;)V", "Ljava/lang/String;", "F", "Lkotlin/jvm/functions/Function5;", "d", "Landroid/view/View;", "D", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "Lcom/transsion/room/api/IAudioApi;", "e", "Lkotlin/Lazy;", "B", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "f", "C", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "Ljj/a;", "g", "A", "()Ljj/a;", "audioDao", "Landroid/widget/TextView;", "h", "Landroid/widget/TextView;", "tvName", "Lcom/tn/lib/widget/TnTextView;", "i", "Lcom/tn/lib/widget/TnTextView;", "tvPercent", "j", "tvFileSize", "k", "tvSaveFileName", "l", "vNoFile", "Landroid/widget/ProgressBar;", "m", "Landroid/widget/ProgressBar;", "progressBar", "n", "seriesBg1", "o", "seriesBg2", "p", "tvSaveTo", "q", "tvEp", "r", "Lcom/transsnet/downloader/adapter/u0$b;", "onItemChangeListener", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
@Deprecated
/* compiled from: source */
public final class DownloadedHolder extends BaseViewHolder implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f70528a;

    /* renamed from: b  reason: collision with root package name */
    private final float f70529b;

    /* renamed from: c  reason: collision with root package name */
    private final Function5 f70530c;

    /* renamed from: d  reason: collision with root package name */
    private View f70531d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f70532e = LazyKt.b(new g0());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f70533f = LazyKt.b(new h0());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f70534g = LazyKt.b(new w());

    /* renamed from: h  reason: collision with root package name */
    private final TextView f70535h;

    /* renamed from: i  reason: collision with root package name */
    private final TnTextView f70536i;

    /* renamed from: j  reason: collision with root package name */
    private final TnTextView f70537j;

    /* renamed from: k  reason: collision with root package name */
    private final TnTextView f70538k;

    /* renamed from: l  reason: collision with root package name */
    private final View f70539l;

    /* renamed from: m  reason: collision with root package name */
    private final ProgressBar f70540m;

    /* renamed from: n  reason: collision with root package name */
    private final View f70541n;

    /* renamed from: o  reason: collision with root package name */
    private final View f70542o;

    /* renamed from: p  reason: collision with root package name */
    private TextView f70543p;

    /* renamed from: q  reason: collision with root package name */
    private TextView f70544q;

    /* renamed from: r  reason: collision with root package name */
    private u0.b f70545r;

    /* compiled from: source */
    public static final class b extends e {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AudioBean f70547b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ DownloadBean f70548c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DownloadedHolder f70549d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(AudioBean audioBean, DownloadBean downloadBean, DownloadedHolder downloadedHolder, SoftReference softReference) {
            super(softReference);
            this.f70547b = audioBean;
            this.f70548c = downloadBean;
            this.f70549d = downloadedHolder;
        }

        public void onCompletion(ao.e eVar) {
            this.f70547b.setStatus(6);
            this.f70548c.setAudioStatus(6);
            DownloadedHolder downloadedHolder = this.f70549d;
            SoftReference a11 = a();
            AudioBean audioBean = this.f70547b;
            String resourceId = this.f70548c.getResourceId();
            if (resourceId == null) {
                resourceId = this.f70548c.getUrl();
            }
            downloadedHolder.X(a11, audioBean, resourceId);
        }

        public void onProgress(long j11, ao.e eVar) {
            this.f70547b.setReadProcess(Long.valueOf(j11));
            DownloadedHolder downloadedHolder = this.f70549d;
            SoftReference a11 = a();
            AudioBean audioBean = this.f70547b;
            String resourceId = this.f70548c.getResourceId();
            if (resourceId == null) {
                resourceId = this.f70548c.getUrl();
            }
            downloadedHolder.X(a11, audioBean, resourceId);
        }

        public void onVideoPause(ao.e eVar) {
            this.f70547b.setStatus(4);
            this.f70548c.setAudioStatus(4);
            DownloadedHolder downloadedHolder = this.f70549d;
            SoftReference a11 = a();
            AudioBean audioBean = this.f70547b;
            String resourceId = this.f70548c.getResourceId();
            if (resourceId == null) {
                resourceId = this.f70548c.getUrl();
            }
            downloadedHolder.X(a11, audioBean, resourceId);
        }

        public void onVideoStart(ao.e eVar) {
            Long l11;
            this.f70547b.setStatus(3);
            this.f70548c.setAudioStatus(3);
            Long duration = this.f70547b.getDuration();
            if (duration != null && duration.longValue() == 0) {
                AudioBean audioBean = this.f70547b;
                IAudioApi t11 = this.f70549d.B();
                if (t11 != null) {
                    l11 = Long.valueOf(t11.e());
                } else {
                    l11 = null;
                }
                audioBean.setDuration(l11);
            }
            DownloadedHolder downloadedHolder = this.f70549d;
            SoftReference a11 = a();
            AudioBean audioBean2 = this.f70547b;
            String resourceId = this.f70548c.getResourceId();
            if (resourceId == null) {
                resourceId = this.f70548c.getUrl();
            }
            downloadedHolder.X(a11, audioBean2, resourceId);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadedHolder(View view, String str, float f11, Function5 function5) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "pageFrom");
        Intrinsics.h(function5, "popSaveListener");
        this.f70528a = str;
        this.f70529b = f11;
        this.f70530c = function5;
        this.f70531d = view;
        this.f70535h = (TextView) getView(R$id.tv_name);
        this.f70536i = (TnTextView) getView(R$id.tv_process);
        this.f70539l = getView(R$id.layout_no_file_tips);
        this.f70540m = (ProgressBar) getView(R$id.progress_bar);
        this.f70541n = getView(R$id.v_series_top_bg);
        this.f70542o = getView(R$id.v_series_top_bg_2);
        this.f70537j = (TnTextView) getView(R$id.tv_file_size);
        this.f70538k = (TnTextView) getView(R$id.tv_save_file_name);
        this.f70543p = (TextView) getView(R$id.tv_save_to);
        this.f70544q = (TextView) getView(R$id.tv_ep);
    }

    /* access modifiers changed from: private */
    public final jj.a A() {
        return (jj.a) this.f70534g.getValue();
    }

    /* access modifiers changed from: private */
    public final IAudioApi B() {
        return (IAudioApi) this.f70532e.getValue();
    }

    /* access modifiers changed from: private */
    public final IFloatingApi C() {
        return (IFloatingApi) this.f70533f.getValue();
    }

    /* access modifiers changed from: private */
    public static final CharSequence E(DownloadedHolder downloadedHolder, n6.a aVar, String str) {
        String string = downloadedHolder.itemView.getContext().getString(R$string.download_files, new Object[]{Integer.valueOf(((DownloadBean) aVar).getCount())});
        return string + " · " + str;
    }

    /* access modifiers changed from: private */
    public static final void G(DownloadedHolder downloadedHolder, int i11, n6.a aVar, View view) {
        Intrinsics.e(view);
        downloadedHolder.L(i11, view, (DownloadBean) aVar);
    }

    /* access modifiers changed from: private */
    public static final boolean H(DownloadedHolder downloadedHolder, int i11, n6.a aVar, View view) {
        Intrinsics.e(view);
        downloadedHolder.L(i11, view, (DownloadBean) aVar);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void I(n6.a aVar, DownloadedHolder downloadedHolder, int i11, View view) {
        if (!c.f52699a.a(view.getId(), 1000)) {
            DownloadBean downloadBean = (DownloadBean) aVar;
            if (downloadBean.getStatus() == 10) {
                downloadedHolder.O(downloadBean);
            } else {
                downloadedHolder.M(downloadBean, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final IAudioApi J() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi K() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    private final void L(int i11, View view, DownloadBean downloadBean) {
        if (!downloadBean.isAllFileExist()) {
            LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.f71876a;
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            localVideoNotExistUtil.v(context, downloadBean, i11);
            return;
        }
        this.f70530c.invoke(Integer.valueOf(i11), view, downloadBean, 1, this.f70545r);
    }

    private final void M(DownloadBean downloadBean, int i11) {
        String str;
        String str2;
        String str3;
        String name;
        String subjectName;
        if (downloadBean.getType() != 1) {
            String path = downloadBean.getPath();
            if (!(path == null || path.length() == 0)) {
                File file = new File(path);
                boolean exists = file.exists();
                boolean canRead = file.canRead();
                Log.e("yy", "exists:" + exists + "  canRead" + canRead + "    " + path);
                boolean s11 = PermissionUtils.s("android.permission.WRITE_EXTERNAL_STORAGE");
                if (file.exists() && !file.canRead() && !s11) {
                    Context context = this.itemView.getContext();
                    Intrinsics.e(context);
                    U(context);
                    return;
                }
            }
            String path2 = downloadBean.getPath();
            if (path2 == null) {
                str = "";
            } else {
                str = path2;
            }
            String resourceId = downloadBean.getResourceId();
            if (resourceId == null) {
                resourceId = downloadBean.getUrl();
            }
            String str4 = resourceId;
            String url = downloadBean.getUrl();
            if (!downloadBean.isSeries() || (subjectName = downloadBean.getSubjectName()) == null || subjectName.length() <= 0 ? (name = downloadBean.getName()) != null : (name = downloadBean.getSubjectName()) != null) {
                str2 = name;
            } else {
                str2 = "";
            }
            String postId = downloadBean.getPostId();
            if (postId == null) {
                postId = downloadBean.getUrl();
            }
            String str5 = postId;
            String subjectId = downloadBean.getSubjectId();
            if (subjectId == null) {
                str3 = "";
            } else {
                str3 = subjectId;
            }
            N(downloadBean, str, str4, url, str2, str5, str3, i11);
        } else if (!downloadBean.isFileExist()) {
            LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.f71876a;
            View view = this.f70531d;
            Intrinsics.e(view);
            Context context2 = view.getContext();
            Intrinsics.g(context2, "getContext(...)");
            localVideoNotExistUtil.v(context2, downloadBean, i11);
        } else {
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadedHolder$openMedia$1(this, downloadBean, (Continuation<? super DownloadedHolder$openMedia$1>) null), 3, (Object) null);
        }
    }

    private final void N(DownloadBean downloadBean, String str, String str2, String str3, String str4, String str5, String str6, int i11) {
        Context context;
        AppCompatActivity appCompatActivity;
        Context context2;
        if (downloadBean.isShotTV()) {
            View view = this.f70531d;
            if (view != null && (context2 = view.getContext()) != null) {
                Navigator.x(TheRouter.c(ls.a.f75642a.b()).K("id", downloadBean.getSubjectId()).F("ep", downloadBean.getEp()).G("ms", downloadBean.getReadProgress()), context2, (bg.c) null, 2, (Object) null);
                return;
            }
            return;
        }
        View view2 = this.f70531d;
        if (view2 != null) {
            context = view2.getContext();
        } else {
            context = null;
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            Navigator F = TheRouter.c("/video/detail").F("subject_type", downloadBean.getSubjectType()).K("id", str6).K("extra_local_path", str).K("extra_url", str3).K("extra_resource_id", str2).K("extra_subject_id", str6).K("extra_name", str4).K("extra_post_id", str5).z("extra_completed", true).z("extra_is_series", downloadBean.isSeries()).K("extra_page_from", this.f70528a).F("extra_height", downloadBean.getVideoHeight()).F("extra_width", downloadBean.getVideoWidth());
            if (!downloadBean.isSeries()) {
                i11 = -1;
            }
            Navigator.x(F.F("extra_series_position", i11), appCompatActivity, (bg.c) null, 2, (Object) null);
        }
    }

    private final void O(DownloadBean downloadBean) {
        Context context;
        AppCompatActivity appCompatActivity;
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        aVar.a().K().q((Object) null);
        aVar.a().K().q(downloadBean);
        View view = this.f70531d;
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
            Navigator c11 = TheRouter.c("/download/series_list");
            String subjectName = downloadBean.getSubjectName();
            if (subjectName == null) {
                subjectName = "Series";
            }
            Navigator.x(c11.K("extra_name", subjectName), appCompatActivity, (bg.c) null, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void P(Long l11, Long l12, int i11, int i12) {
        long j11;
        long j12;
        if (l11 != null) {
            j11 = l11.longValue();
        } else {
            j11 = 0;
        }
        long j13 = 1;
        if (l12 != null) {
            j12 = l12.longValue();
        } else {
            j12 = 1;
        }
        if (j12 > 0) {
            j13 = j12;
        }
        int i13 = (int) (((((float) j11) * 1.0f) / ((float) j13)) * ((float) 100));
        if (i13 >= 0 && i13 < 101) {
            this.f70536i.setTextAction(new v(i13, j11, i12, this));
            this.f70540m.setProgress(i13);
        }
        if (i11 == 1) {
            this.f70536i.setTextAction(new z(this));
        } else if (i11 == 6) {
            this.f70536i.setTextAction(new a0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final CharSequence Q(int i11, long j11, int i12, DownloadedHolder downloadedHolder) {
        if (i11 != 0) {
            if (i11 == 100) {
                return downloadedHolder.itemView.getContext().getString(R$string.download_finished);
            }
            if (i12 == 1) {
                return downloadedHolder.itemView.getContext().getString(R$string.download_listened, new Object[]{Integer.valueOf(i11)});
            }
            return downloadedHolder.itemView.getContext().getString(R$string.download_watched, new Object[]{Integer.valueOf(i11)});
        } else if (j11 <= 0) {
            return downloadedHolder.itemView.getContext().getString(R$string.download_not_open);
        } else {
            if (i12 == 1) {
                return downloadedHolder.itemView.getContext().getString(R$string.download_listened, new Object[]{1});
            }
            return downloadedHolder.itemView.getContext().getString(R$string.download_watched, new Object[]{1});
        }
    }

    /* access modifiers changed from: private */
    public static final CharSequence R(DownloadedHolder downloadedHolder) {
        return downloadedHolder.itemView.getContext().getString(R$string.download_not_open);
    }

    /* access modifiers changed from: private */
    public static final CharSequence S(DownloadedHolder downloadedHolder) {
        return downloadedHolder.itemView.getContext().getString(R$string.download_finished);
    }

    /* access modifiers changed from: private */
    public final void T(DownloadBean downloadBean, AudioBean audioBean) {
        downloadBean.setAudioListener(new b(audioBean, downloadBean, this, new SoftReference(this)));
    }

    private final void U(Context context) {
        Snackbar p02 = Snackbar.m0(this.itemView, R$string.download_open_file_no_permission, -1).p0(com.transsion.transfer.R$string.wifi_setting, new x(this, context));
        int color = androidx.core.content.b.getColor(context, R$color.download_snackbar_bg);
        int color2 = androidx.core.content.b.getColor(context, R$color.download_snackbar_action);
        p02.r0(color);
        View H = p02.H();
        Intrinsics.g(H, "getView(...)");
        q.c(H, (float) i.e(8.0f));
        Button button = (Button) p02.H().findViewById(com.google.android.material.R$id.snackbar_action);
        if (button != null) {
            TextView textView = new TextView(context);
            textView.setAllCaps(false);
            textView.setTextColor(color);
            textView.setTextSize(14.0f);
            textView.setGravity(17);
            textView.setBackgroundColor(color2);
            q.c(textView, (float) i.e(8.0f));
            textView.setTypeface(jg.a.c(context));
            textView.setText(button.getText());
            textView.setOnClickListener(new y(button));
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            layoutParams.width = i.e(68.0f);
            layoutParams.height = i.e(32.0f);
            ViewGroup viewGroup = (ViewGroup) button.getParent();
            if (viewGroup != null) {
                viewGroup.addView(textView, layoutParams);
            }
            jg.c.g(button);
        }
        TextView textView2 = (TextView) p02.H().findViewById(com.google.android.material.R$id.snackbar_text);
        if (textView2 != null) {
            textView2.setAllCaps(false);
            textView2.setTextSize(14.0f);
            textView2.setTypeface(jg.a.c(context));
            textView2.setTextColor(color2);
        }
        p02.X();
    }

    /* access modifiers changed from: private */
    public static final void V(DownloadedHolder downloadedHolder, Context context, View view) {
        downloadedHolder.z(context);
    }

    /* access modifiers changed from: private */
    public static final void W(Button button, View view) {
        button.performClick();
    }

    /* access modifiers changed from: private */
    public final void X(SoftReference softReference, AudioBean audioBean, String str) {
        Object obj;
        if (softReference != null) {
            obj = softReference.get();
        } else {
            obj = null;
        }
        if (obj != null) {
            Object obj2 = softReference.get();
            Intrinsics.f(obj2, "null cannot be cast to non-null type com.transsnet.downloader.adapter.DownloadedHolder");
            DownloadedHolder downloadedHolder = (DownloadedHolder) obj2;
            if (audioBean != null) {
                downloadedHolder.P(audioBean.getReadProcess(), audioBean.getDuration(), audioBean.getStatus(), 1);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final jj.a y() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    private final void z(Context context) {
        PermissionUtils.x("android.permission.WRITE_EXTERNAL_STORAGE").m(new a(System.currentTimeMillis())).y();
    }

    public final View D() {
        return this.f70531d;
    }

    public void a(u0.b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70545r = bVar;
    }

    public void b(int i11, n6.a aVar) {
        if (aVar instanceof DownloadBean) {
            DownloadBean downloadBean = (DownloadBean) aVar;
            P(Long.valueOf(downloadBean.getReadProgress()), downloadBean.getDuration(), downloadBean.getStatus(), downloadBean.getType());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0036, code lost:
        if (r4 == null) goto L_0x0038;
     */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0195  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(int r18, n6.a r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            com.tn.lib.widget.TnTextView r3 = r0.f70536i
            float r4 = r0.f70529b
            r5 = 0
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r6 = 1094713344(0x41400000, float:12.0)
            if (r5 != 0) goto L_0x0012
            r4 = r6
        L_0x0012:
            r5 = 2
            r3.setTextSize(r5, r4)
            boolean r3 = r2 instanceof com.transsion.baselib.db.download.DownloadBean
            if (r3 == 0) goto L_0x01ac
            r3 = r2
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            java.lang.Long r4 = r3.getSize()
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L_0x0038
            long r9 = r4.longValue()
            float r4 = r0.f70529b
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x0031
            r4 = r7
            goto L_0x0032
        L_0x0031:
            r4 = r8
        L_0x0032:
            java.lang.String r4 = oh.b.a(r9, r4)
            if (r4 != 0) goto L_0x003a
        L_0x0038:
            java.lang.String r4 = ""
        L_0x003a:
            boolean r6 = r3.isTransferFailed()
            if (r6 == 0) goto L_0x0044
            boolean r6 = r3.isClosedTransferFailed()
        L_0x0044:
            int r6 = r3.getStatus()
            r9 = 10
            if (r6 != r9) goto L_0x0072
            android.view.View r6 = r0.f70541n
            jg.c.k(r6)
            android.view.View r6 = r0.f70542o
            jg.c.k(r6)
            com.tn.lib.widget.TnTextView r6 = r0.f70537j
            com.transsnet.downloader.adapter.b0 r10 = new com.transsnet.downloader.adapter.b0
            r10.<init>(r0, r2, r4)
            r6.setTextAction(r10)
            com.tn.lib.widget.TnTextView r4 = r0.f70537j
            int r6 = com.transsnet.downloader.R$mipmap.ic_download_series
            r4.setCompoundDrawablesRelativeWithIntrinsicBounds((int) r6, (int) r8, (int) r8, (int) r8)
            com.tn.lib.widget.TnTextView r4 = r0.f70538k
            jg.c.g(r4)
            android.view.View r4 = r0.f70539l
            jg.c.g(r4)
            goto L_0x009e
        L_0x0072:
            android.view.View r6 = r0.f70541n
            jg.c.g(r6)
            android.view.View r6 = r0.f70542o
            jg.c.g(r6)
            com.tn.lib.widget.TnTextView r6 = r0.f70538k
            jg.c.g(r6)
            com.tn.lib.widget.TnTextView r6 = r0.f70537j
            com.transsnet.downloader.adapter.c0 r10 = new com.transsnet.downloader.adapter.c0
            r10.<init>(r4)
            r6.setTextAction(r10)
            com.tn.lib.widget.TnTextView r4 = r0.f70537j
            r4.setCompoundDrawablesRelativeWithIntrinsicBounds((int) r8, (int) r8, (int) r8, (int) r8)
            android.view.View r4 = r0.f70539l
            boolean r6 = r3.isFileExist()
            if (r6 != 0) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            r8 = 8
        L_0x009b:
            r4.setVisibility(r8)
        L_0x009e:
            int r4 = com.transsnet.downloader.R$id.iv_cover
            android.view.View r4 = r0.getView(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            java.lang.String r6 = r3.getCover()
            if (r6 == 0) goto L_0x00cb
            java.lang.Object r8 = r4.getTag()
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r6)
            if (r8 != 0) goto L_0x00cb
            r4.setTag(r6)
            android.view.View r8 = r0.itemView
            android.content.Context r8 = r8.getContext()
            java.lang.String r10 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r10)
            java.lang.String r10 = r3.getThumbnail()
            com.transsnet.downloader.adapter.DownloadedHolderKt.a(r8, r4, r6, r10)
        L_0x00cb:
            int r4 = com.transsnet.downloader.R$id.iv_type
            android.view.View r4 = r0.getView(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            int r6 = r3.getType()
            if (r6 == r5) goto L_0x00f7
            r5 = 3
            if (r6 == r5) goto L_0x00e8
            r5 = 5
            if (r6 == r5) goto L_0x00f7
            r5 = 6
            if (r6 == r5) goto L_0x00f7
            int r5 = com.transsion.baseui.R$mipmap.home_ic_audio_white
            r4.setImageResource(r5)
            goto L_0x00fc
        L_0x00e8:
            boolean r5 = r3.isShotTV()
            if (r5 == 0) goto L_0x00f1
            int r5 = com.transsion.baseui.R$mipmap.home_ic_short_tv_white
            goto L_0x00f3
        L_0x00f1:
            int r5 = com.transsion.baseui.R$mipmap.home_ic_tv_white
        L_0x00f3:
            r4.setImageResource(r5)
            goto L_0x00fc
        L_0x00f7:
            int r5 = com.transsion.baseui.R$mipmap.home_ic_movie_white
            r4.setImageResource(r5)
        L_0x00fc:
            android.widget.TextView r4 = r0.f70535h
            java.lang.String r5 = r3.getTitleNameAppendResolution()
            r4.setText(r5)
            java.lang.String r4 = r3.getEpName()
            int r4 = r4.length()
            if (r4 <= 0) goto L_0x011e
            android.widget.TextView r4 = r0.f70544q
            jg.c.k(r4)
            android.widget.TextView r4 = r0.f70544q
            java.lang.String r5 = r3.getEpName()
            r4.setText(r5)
            goto L_0x0123
        L_0x011e:
            android.widget.TextView r4 = r0.f70544q
            jg.c.g(r4)
        L_0x0123:
            int r4 = com.transsnet.downloader.R$id.iv_more
            android.view.View r4 = r0.getView(r4)
            com.transsnet.downloader.adapter.d0 r5 = new com.transsnet.downloader.adapter.d0
            r5.<init>(r0, r1, r2)
            r4.setOnClickListener(r5)
            android.view.View r4 = r0.itemView
            com.transsnet.downloader.adapter.e0 r5 = new com.transsnet.downloader.adapter.e0
            r5.<init>(r0, r1, r2)
            r4.setOnLongClickListener(r5)
            android.view.View r4 = r0.f70531d
            if (r4 == 0) goto L_0x0147
            com.transsnet.downloader.adapter.f0 r5 = new com.transsnet.downloader.adapter.f0
            r5.<init>(r2, r0, r1)
            r4.setOnClickListener(r5)
        L_0x0147:
            int r4 = r3.getType()
            if (r4 != r7) goto L_0x0195
            int r4 = r3.getStatus()
            if (r4 == r9) goto L_0x0195
            kotlinx.coroutines.a2 r4 = kotlinx.coroutines.y0.c()
            kotlinx.coroutines.n0 r5 = kotlinx.coroutines.o0.a(r4)
            com.transsnet.downloader.adapter.DownloadedHolder$initData$7 r8 = new com.transsnet.downloader.adapter.DownloadedHolder$initData$7
            r4 = 0
            r8.<init>(r2, r0, r1, r4)
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r5, r6, r7, r8, r9, r10)
            lg.a$a r11 = lg.a.f27369a
            java.lang.String r1 = r3.getName()
            int r2 = r3.getAudioStatus()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "------------------refrehs, name = "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = ", audioStatus = "
            r3.append(r1)
            r3.append(r2)
            java.lang.String r13 = r3.toString()
            r15 = 4
            r16 = 0
            java.lang.String r12 = "audioPlay"
            r14 = 0
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            goto L_0x01ac
        L_0x0195:
            long r1 = r3.getReadProgress()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Long r2 = r3.getDuration()
            int r4 = r3.getStatus()
            int r3 = r3.getType()
            r0.P(r1, r2, r4, r3)
        L_0x01ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.DownloadedHolder.c(int, n6.a):void");
    }

    /* compiled from: source */
    public static final class a implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f70546a;

        a(long j11) {
            this.f70546a = j11;
        }

        public void onDenied() {
            if (System.currentTimeMillis() - this.f70546a < 500) {
                a0.f72043a.x();
            }
        }

        public void onGranted() {
        }
    }

    /* access modifiers changed from: private */
    public static final CharSequence F(String str) {
        return str;
    }
}
