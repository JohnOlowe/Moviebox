package com.transsnet.downloader.view;

import ak.k;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import py.r;
import tp.e;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 I2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u00108\u001a\u0004\u0018\u0001048BX\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001d\u0010=\u001a\u0004\u0018\u0001098BX\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0002¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/transsnet/downloader/view/DownloadingTipsDialogFragment;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "H0", "()I", "", "Q0", "P0", "M0", "L0", "K0", "J0", "", "play", "N0", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "O0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "onDestroy", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "c", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nativeManager", "Lpy/r;", "d", "Lpy/r;", "mViewBinding", "Lcom/transsnet/downloader/manager/g;", "e", "Lkotlin/Lazy;", "G0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lcom/transsion/room/api/IAudioApi;", "f", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "g", "getMFloatApi", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "Ljj/a;", "h", "F0", "()Ljj/a;", "audioDao", "i", "Ljava/lang/Integer;", "mTitle", "j", "Lcom/transsion/baselib/db/download/DownloadBean;", "data", "k", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadingTipsDialogFragment extends BaseDialog {

    /* renamed from: k  reason: collision with root package name */
    public static final a f71952k = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingNativeManager f71953c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public r f71954d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f71955e = LazyKt.b(new f());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f71956f = LazyKt.b(new g());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f71957g = LazyKt.b(new h());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f71958h = LazyKt.b(new i());

    /* renamed from: i  reason: collision with root package name */
    private Integer f71959i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public DownloadBean f71960j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadingTipsDialogFragment a(int i11) {
            DownloadingTipsDialogFragment downloadingTipsDialogFragment = new DownloadingTipsDialogFragment();
            downloadingTipsDialogFragment.setArguments(d.b(TuplesKt.a("arguments_file_size", Integer.valueOf(i11))));
            return downloadingTipsDialogFragment;
        }

        private a() {
        }
    }

    public DownloadingTipsDialogFragment() {
        super(R$layout.downloading_tips_dialog_fragment_layout);
    }

    /* access modifiers changed from: private */
    public static final jj.a D0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    /* access modifiers changed from: private */
    public static final g E0() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final jj.a F0() {
        return (jj.a) this.f71958h.getValue();
    }

    /* access modifiers changed from: private */
    public final g G0() {
        return (g) this.f71955e.getValue();
    }

    private final int H0() {
        return y.c() / 2;
    }

    /* access modifiers changed from: private */
    public static final void I0() {
        Activity b11 = com.blankj.utilcode.util.a.b();
        if (b11 != null && !b11.isFinishing() && !b11.isDestroyed() && (b11 instanceof FragmentActivity) && !e.f63736a.f((FragmentActivity) b11, NoticePermissionFrom.DOWNLOAD_RES)) {
            com.transsnet.downloader.util.d.f71896a.i("download");
        }
    }

    private final void J0() {
        DownloadBean downloadBean = this.f71960j;
        if (downloadBean == null) {
            return;
        }
        if (downloadBean == null || !downloadBean.isUGCVideo()) {
            Navigator.x(TheRouter.c(ls.a.f75642a.b()).K("id", downloadBean.getSubjectId()).F("ep", downloadBean.getEp()).K("ops", downloadBean.getOps()).G("ms", downloadBean.getReadProgress()).F("ep", downloadBean.getEp()), getContext(), (c) null, 2, (Object) null);
        } else {
            Navigator.x(TheRouter.c("/ugc_video/detail").K("id", downloadBean.getUgcVideoId()).K("collection_id", downloadBean.getUgcVideoCollectionId()).K("ops", downloadBean.getOps()).z("ugc_without_history", true).K("videoStyle", UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue()), getActivity(), (c) null, 2, (Object) null);
        }
    }

    private final void K0() {
        boolean z10;
        String str;
        String str2;
        String str3;
        int i11;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        DownloadBean downloadBean = this.f71960j;
        String str15 = null;
        if (downloadBean == null || !downloadBean.isUGCVideo()) {
            DownloadBean downloadBean2 = this.f71960j;
            boolean z11 = false;
            if (downloadBean2 != null) {
                z10 = downloadBean2.isCompleted();
            } else {
                z10 = false;
            }
            g G0 = G0();
            DownloadBean downloadBean3 = this.f71960j;
            Intrinsics.e(downloadBean3);
            G0.k(downloadBean3);
            if (z10) {
                str = null;
            } else {
                g a11 = p.f71502a.a(Utils.a());
                DownloadBean downloadBean4 = this.f71960j;
                Intrinsics.e(downloadBean4);
                str = a11.h(downloadBean4);
            }
            Navigator c11 = TheRouter.c("/video/detail");
            DownloadBean downloadBean5 = this.f71960j;
            if (downloadBean5 != null) {
                str2 = downloadBean5.getPath();
            } else {
                str2 = null;
            }
            Navigator K = c11.K("extra_local_path", str2);
            DownloadBean downloadBean6 = this.f71960j;
            if (downloadBean6 != null) {
                str3 = downloadBean6.getUrl();
            } else {
                str3 = null;
            }
            Navigator K2 = K.K("extra_url", str3);
            DownloadBean downloadBean7 = this.f71960j;
            if (downloadBean7 != null) {
                i11 = downloadBean7.getType();
            } else {
                i11 = 2;
            }
            Navigator F = K2.F("subject_type", i11);
            DownloadBean downloadBean8 = this.f71960j;
            if (downloadBean8 != null) {
                str4 = downloadBean8.getSubjectId();
            } else {
                str4 = null;
            }
            Navigator K3 = F.K("id", str4).K("extra_proxy_url", str);
            DownloadBean downloadBean9 = this.f71960j;
            if (downloadBean9 != null) {
                str5 = downloadBean9.getResourceId();
            } else {
                str5 = null;
            }
            Navigator K4 = K3.K("extra_resource_id", str5);
            DownloadBean downloadBean10 = this.f71960j;
            if (downloadBean10 != null) {
                str6 = downloadBean10.getSubjectId();
            } else {
                str6 = null;
            }
            Navigator K5 = K4.K("extra_subject_id", str6);
            DownloadBean downloadBean11 = this.f71960j;
            if (downloadBean11 != null) {
                str7 = downloadBean11.getName();
            } else {
                str7 = null;
            }
            Navigator K6 = K5.K("extra_name", str7);
            DownloadBean downloadBean12 = this.f71960j;
            if (downloadBean12 != null) {
                str8 = downloadBean12.getPostId();
            } else {
                str8 = null;
            }
            Navigator z12 = K6.K("extra_post_id", str8).z("extra_completed", z10);
            DownloadBean downloadBean13 = this.f71960j;
            if (downloadBean13 != null) {
                z11 = downloadBean13.isSeries();
            }
            Navigator z13 = z12.z("extra_is_series", z11);
            DownloadBean downloadBean14 = this.f71960j;
            if (downloadBean14 != null) {
                str9 = downloadBean14.getPageFrom();
            } else {
                str9 = null;
            }
            Navigator.x(z13.K("extra_page_from", str9), getContext(), (c) null, 2, (Object) null);
            return;
        }
        DownloadBean downloadBean15 = this.f71960j;
        if (downloadBean15 == null || !downloadBean15.getUgcVideoIsVertical()) {
            Navigator c12 = TheRouter.c("/ugc_video/local_detail");
            DownloadBean downloadBean16 = this.f71960j;
            if (downloadBean16 != null) {
                str10 = downloadBean16.getUgcVideoId();
            } else {
                str10 = null;
            }
            Navigator K7 = c12.K("id", str10);
            DownloadBean downloadBean17 = this.f71960j;
            if (downloadBean17 != null) {
                str11 = downloadBean17.getResourceId();
            } else {
                str11 = null;
            }
            Navigator K8 = K7.K("resource_id", str11);
            DownloadBean downloadBean18 = this.f71960j;
            if (downloadBean18 != null) {
                str12 = downloadBean18.getUgcVideoType();
            } else {
                str12 = null;
            }
            Navigator K9 = K8.K("ugcCategory", str12);
            DownloadBean downloadBean19 = this.f71960j;
            if (downloadBean19 != null) {
                str15 = downloadBean19.getOps();
            }
            k.p(K9.K("ops", str15));
            return;
        }
        Navigator c13 = TheRouter.c("/ugc_video/detail");
        DownloadBean downloadBean20 = this.f71960j;
        if (downloadBean20 != null) {
            str13 = downloadBean20.getUgcVideoId();
        } else {
            str13 = null;
        }
        Navigator K10 = c13.K("id", str13);
        DownloadBean downloadBean21 = this.f71960j;
        if (downloadBean21 != null) {
            str14 = downloadBean21.getUgcVideoCollectionId();
        } else {
            str14 = null;
        }
        Navigator K11 = K10.K("collection_id", str14);
        DownloadBean downloadBean22 = this.f71960j;
        if (downloadBean22 != null) {
            str15 = downloadBean22.getOps();
        }
        k.p(K11.K("ops", str15).z("ugc_without_history", true).K("videoStyle", UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue()));
    }

    private final void L0() {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadingTipsDialogFragment$opnAudio$1(this, (Continuation<? super DownloadingTipsDialogFragment$opnAudio$1>) null), 3, (Object) null);
    }

    private final void M0() {
        DownloadBean downloadBean = this.f71960j;
        if (downloadBean != null) {
            if (downloadBean == null || !downloadBean.isVideo()) {
                L0();
                return;
            }
            DownloadBean downloadBean2 = this.f71960j;
            if (downloadBean2 == null || !downloadBean2.isShotTV()) {
                Activity b11 = com.blankj.utilcode.util.a.b();
                String simpleName = b11.getClass().getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                if (StringsKt.c0(simpleName, "VideoDetailActivity", false, 2, (Object) null)) {
                    b11.finish();
                }
                K0();
                return;
            }
            J0();
        }
    }

    private final void N0(boolean z10) {
        String pageFrom;
        String str;
        DownloadBean downloadBean = this.f71960j;
        if (downloadBean != null && (pageFrom = downloadBean.getPageFrom()) != null) {
            i iVar = i.f61672a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("dialog_name", "download_tips");
            if (z10) {
                str = MediaItem.MUSIC_FLOAT_STATE_PLAY;
            } else {
                str = MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW;
            }
            linkedHashMap.put(EventConstants.KEY_ACTION, str);
            Unit unit = Unit.f74408a;
            iVar.p(pageFrom, linkedHashMap);
        }
    }

    private final void P0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadingTipsDialogFragment$showAd$1(this, (Continuation<? super DownloadingTipsDialogFragment$showAd$1>) null), 3, (Object) null);
    }

    private final void Q0() {
        AppCompatTextView appCompatTextView;
        r rVar = this.f71954d;
        if (rVar != null) {
            rVar.f76610d.setOnClickListener(new b(this));
            rVar.f76612f.setOnClickListener(new c(this));
            rVar.f76613g.setOnClickListener(new d(this));
        }
        r rVar2 = this.f71954d;
        if (rVar2 != null && (appCompatTextView = rVar2.f76615i) != null) {
            appCompatTextView.setText(" " + String.valueOf(this.f71959i) + " ");
        }
    }

    /* access modifiers changed from: private */
    public static final void R0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        downloadingTipsDialogFragment.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void S0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        downloadingTipsDialogFragment.N0(false);
        DownloadBean downloadBean = downloadingTipsDialogFragment.f71960j;
        if (downloadBean == null || !downloadBean.isUGCVideo()) {
            Navigator.x(TheRouter.c("/download/panel_activity").F("extra_page_index", 0), downloadingTipsDialogFragment.getContext(), (c) null, 2, (Object) null);
        } else {
            Navigator.x(TheRouter.c("/download/ugc_my_downloads").F("main_tab_index", 0), downloadingTipsDialogFragment.getContext(), (c) null, 2, (Object) null);
        }
        downloadingTipsDialogFragment.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void T0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        downloadingTipsDialogFragment.N0(true);
        downloadingTipsDialogFragment.M0();
        downloadingTipsDialogFragment.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public final IAudioApi getMAudioApi() {
        return (IAudioApi) this.f71956f.getValue();
    }

    /* access modifiers changed from: private */
    public final IFloatingApi getMFloatApi() {
        return (IFloatingApi) this.f71957g.getValue();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$1() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi mFloatApi_delegate$lambda$2() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    public final void O0(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadBean");
        this.f71960j = downloadBean;
        if (downloadBean == null || !downloadBean.isShotTV()) {
            DownloadManagerApi.f2153j.a().T(downloadBean.getSubjectId(), downloadBean.getResourceId(), downloadBean.isSeries(), downloadBean.getTotalEpisode(), true, downloadBean.isMultiresolution());
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71959i = Integer.valueOf(arguments.getInt("arguments_file_size"));
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = H0();
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingNativeManager biddingNativeManager = this.f71953c;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f71953c = null;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        new Handler(Looper.getMainLooper()).postDelayed(new e(), 1000);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f71954d = r.a(view);
        Q0();
        P0();
    }
}
