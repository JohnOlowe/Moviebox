package com.transsnet.downloader.popup;

import ak.k;
import ak.o;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.util.a0;
import java.util.List;
import java.util.UUID;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import sm.f;

/* compiled from: source */
public final class PopupManager {

    /* renamed from: f  reason: collision with root package name */
    public static final a f71514f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f71515a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final DownloadBean f71516b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f71517c = LazyKt.b(new e());

    /* renamed from: d  reason: collision with root package name */
    private u0.b f71518d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f71519e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PopupManager f71520a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f71521b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f71522c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function2 f71523d;

        b(PopupManager popupManager, Context context, boolean z10, Function2 function2) {
            this.f71520a = popupManager;
            this.f71521b = context;
            this.f71522c = z10;
            this.f71523d = function2;
        }

        public void onDenied() {
            this.f71520a.q(this.f71521b, this.f71522c, this.f71523d);
        }

        public void onGranted() {
            this.f71520a.q(this.f71521b, this.f71522c, this.f71523d);
        }
    }

    public PopupManager(int i11, DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadBean");
        this.f71515a = i11;
        this.f71516b = downloadBean;
    }

    private final void A(Context context, my.b bVar, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean z10, Function2 function2) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PopupManager$handleTransferFile$1(this, z10, context, bVar, downloadReDetectorSaveDialog, function2, (Continuation<? super PopupManager$handleTransferFile$1>) null), 3, (Object) null);
    }

    private final void D(Context context) {
        List list;
        String value;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        if (this.f71516b.getType() == 1) {
            list = CollectionsKt.q(new Pair(Utils.a().getString(R$string.help), TmcConstants.MENU_KEY_FEEDBACK), new Pair(Utils.a().getString(R$string.download_dialog_audio_playlist), "audio_add"), new Pair(Utils.a().getString(R$string.delete), RequestParameters.SUBRESOURCE_DELETE));
        } else {
            ConfigBean d11 = f.d(f.f2508c.a(), "sb_show_save_to", false, 2, (Object) null);
            if (!(d11 == null || (value = d11.getValue()) == null)) {
                Boolean m12 = StringsKt.m1(value);
            }
            list = CollectionsKt.q(new Pair(Utils.a().getString(R$string.help), TmcConstants.MENU_KEY_FEEDBACK), new Pair(Utils.a().getString(R$string.delete), RequestParameters.SUBRESOURCE_DELETE));
            if (!o.f50104a.i()) {
                list.add(1, new Pair(Utils.a().getString(R$string.download_transfer_tips), "transfer_file_2_mb"));
            }
            list.add(0, new Pair(Utils.a().getString(R$string.download_save_to_my_phone), "transfer_file"));
            com.transsion.baselib.helper.f.f52521a.h(DownloadPageType.DOWNLOAD.getPageName(), "save_local/more_dialog", uuid, this.f71516b.getSubjectId(), 2);
        }
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(list);
        a11.t0(new c(this, context, uuid));
        a11.k0(context, "more_Dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit E(PopupManager popupManager, Context context, String str, int i11, String str2, String str3) {
        Intrinsics.h(str2, "<unused var>");
        if (str3 != null) {
            switch (str3.hashCode()) {
                case -2014367408:
                    if (str3.equals("transfer_file")) {
                        popupManager.z(context, str);
                        com.transsion.baselib.helper.f.f52521a.f(DownloadPageType.DOWNLOAD.getPageName(), "save_local/more_dialog", str, popupManager.f71516b.getSubjectId(), 2);
                        break;
                    }
                    break;
                case -1335458389:
                    if (str3.equals(RequestParameters.SUBRESOURCE_DELETE)) {
                        popupManager.v(context);
                        break;
                    }
                    break;
                case -191501435:
                    if (str3.equals(TmcConstants.MENU_KEY_FEEDBACK)) {
                        popupManager.K();
                        break;
                    }
                    break;
                case 188508344:
                    if (str3.equals("audio_add")) {
                        popupManager.n();
                        break;
                    }
                    break;
                case 1086195281:
                    if (str3.equals("transfer_file_2_mb")) {
                        popupManager.Q();
                        break;
                    }
                    break;
            }
        }
        return Unit.f74408a;
    }

    private final void F(Context context) {
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(CollectionsKt.q(new Pair(Utils.a().getString(R$string.help), TmcConstants.MENU_KEY_FEEDBACK), new Pair(Utils.a().getString(R$string.delete), RequestParameters.SUBRESOURCE_DELETE)));
        a11.t0(new f(this, context));
        a11.k0(context, "more_Dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit G(PopupManager popupManager, Context context, int i11, String str, String str2) {
        Intrinsics.h(str, "<unused var>");
        if (i11 == 0) {
            popupManager.K();
        } else if (i11 == 1) {
            popupManager.v(context);
        }
        return Unit.f74408a;
    }

    private final void H(String str, Function1 function1) {
        try {
            DocumentsUtils.f71871a.k(str, new i(str, function1));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit I(String str, Function1 function1, Uri uri) {
        if (uri != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "SaveVideo", "onStoragePermissionGranted------- uri = " + uri, false, 4, (Object) null);
            DocumentsUtils.f71871a.m(Utils.a(), str, uri);
            function1.invoke(Boolean.TRUE);
        } else {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.f74408a;
    }

    private final void K() {
        k.p(TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DOWNLOAD").K("subject_id", this.f71516b.getSubjectId()));
    }

    public static /* synthetic */ void M(PopupManager popupManager, Context context, boolean z10, Function2 function2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            function2 = null;
        }
        popupManager.L(context, z10, function2);
    }

    private final void N(Context context, boolean z10, Function2 function2) {
        String str;
        if (this.f71516b.isTransferFailed()) {
            str = lj.b.f62524a.e();
        } else {
            str = this.f71516b.getRootPath();
            if (str == null) {
                str = lj.b.f62524a.e();
            }
        }
        DownloadReDetectorSaveDialog a11 = DownloadReDetectorSaveDialog.f70750t.a(str, z10);
        a11.I0(new g(this, context, a11, z10, function2));
        a11.H0(new h());
        a11.k0(context, "save_loading_Dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit O(PopupManager popupManager, Context context, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean z10, Function2 function2, my.b bVar) {
        Intrinsics.h(bVar, "pathInfo");
        com.transsion.baselib.helper.f.f52521a.c("downloadpage", "save_local");
        popupManager.A(context, bVar, downloadReDetectorSaveDialog, z10, function2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P() {
        return Unit.f74408a;
    }

    private final void Q() {
        Function0 function0 = this.f71519e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void n() {
        String postId = this.f71516b.getPostId();
        if (postId == null) {
            postId = this.f71516b.getUrl();
        }
        String cover = this.f71516b.getCover();
        Long duration = this.f71516b.getDuration();
        Long size = this.f71516b.getSize();
        String url = this.f71516b.getUrl();
        String name = this.f71516b.getName();
        String subjectId = this.f71516b.getSubjectId();
        String subjectName = this.f71516b.getSubjectName();
        int ep2 = this.f71516b.getEp();
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new PopupManager$audioAddPlayList$1(new AudioBean(postId, cover, duration, size, url, name, "", (Integer) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, this.f71516b.getPostId(), subjectId, this.f71516b.getGroupId(), 0, subjectName, this.f71516b.getSe(), ep2, 73600, (DefaultConstructorMarker) null), (Continuation<? super PopupManager$audioAddPlayList$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final IAudioApi o() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    private final Pair p() {
        if (Build.VERSION.SDK_INT <= 28) {
            String str = "";
            String str2 = str;
            for (my.f fVar : DownloadSDCardUtil.f2278a.b()) {
                if (fVar.c()) {
                    str2 = fVar.b();
                    str = str2;
                }
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "SaveVideo", "onStoragePermissionGranted，1  sdRootPath = " + str, false, 4, (Object) null);
            if (str.length() > 0) {
                DocumentsUtils documentsUtils = DocumentsUtils.f71871a;
                Application a11 = Utils.a();
                Intrinsics.g(a11, "getApp(...)");
                boolean d11 = documentsUtils.d(a11, str);
                a.C0299a.f(aVar, "SaveVideo", " check other permission, showOpenDocumentTree = " + d11, false, 4, (Object) null);
                if (d11) {
                    return new Pair(Boolean.FALSE, str2);
                }
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    /* access modifiers changed from: private */
    public final void q(Context context, boolean z10, Function2 function2) {
        Pair p11 = p();
        if (((Boolean) p11.getFirst()).booleanValue()) {
            H((String) p11.getSecond(), new d(this, context, z10, function2));
        } else {
            N(context, z10, function2);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r(PopupManager popupManager, Context context, boolean z10, Function2 function2, boolean z11) {
        if (z11) {
            popupManager.N(context, z10, function2);
        }
        return Unit.f74408a;
    }

    private final void s() {
        IAudioApi x10;
        g a11 = p.f71502a.a(Utils.a());
        DownloadBean downloadBean = this.f71516b;
        if (downloadBean.getStatus() != 10) {
            a11.l(downloadBean, new l(this));
        } else if (downloadBean.getSeriesList().isEmpty()) {
            uh.b.f35468a.e(Utils.a().getString(R$string.download_delete_success));
            u0.b bVar = this.f71518d;
            if (bVar != null) {
                bVar.a(this.f71515a, 4);
            }
            String resourceId = this.f71516b.getResourceId();
            if (resourceId != null) {
                l0.f2391a.y(resourceId);
                return;
            }
            return;
        } else {
            a11.z(downloadBean.getSeriesList(), new k(this));
        }
        if (downloadBean.getType() == 1 && (x10 = x()) != null && x10.a(downloadBean.getUrl())) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.hide();
            }
            IAudioApi x11 = x();
            if (x11 != null) {
                x11.stop();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t(PopupManager popupManager, boolean z10) {
        uh.b.f35468a.e(Utils.a().getString(R$string.download_delete_success));
        u0.b bVar = popupManager.f71518d;
        if (bVar != null) {
            bVar.a(popupManager.f71515a, 4);
        }
        String resourceId = popupManager.f71516b.getResourceId();
        if (resourceId != null) {
            l0.f2391a.y(resourceId);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u(PopupManager popupManager, boolean z10) {
        uh.b.f35468a.e(Utils.a().getString(R$string.download_delete_success));
        u0.b bVar = popupManager.f71518d;
        if (bVar != null) {
            bVar.a(popupManager.f71515a, 4);
        }
        String resourceId = popupManager.f71516b.getResourceId();
        if (resourceId != null) {
            l0.f2391a.y(resourceId);
        }
        return Unit.f74408a;
    }

    private final void v(Context context) {
        String str;
        int rootPathType = this.f71516b.getRootPathType();
        if (rootPathType == 2) {
            str = context.getString(R$string.sdcard_name);
        } else if (rootPathType != 3) {
            str = context.getString(com.transsion.lib.push.R$string.app_name);
        } else {
            str = context.getString(R$string.str_download_dialog_path_albums);
        }
        Intrinsics.e(str);
        DownloadConfirmDialog a11 = DownloadConfirmDialog.f70732i.a(context.getString(R$string.cancel), context.getString(R$string.delete), context.getString(R$string.download_delete_tips, new Object[]{str}), (String) null);
        a11.s0(new j(this));
        a11.k0(context, "confirm_Dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit w(PopupManager popupManager, boolean z10) {
        if (z10) {
            popupManager.s();
        }
        return Unit.f74408a;
    }

    private final IAudioApi x() {
        return (IAudioApi) this.f71517c.getValue();
    }

    /* access modifiers changed from: private */
    public final String y(boolean z10) {
        if (z10) {
            String string = Utils.a().getString(R$string.download_move_successful);
            String string2 = Utils.a().getString(R$string.download_save_subtitle_tips);
            return string + "\n" + string2;
        }
        String string3 = Utils.a().getString(R$string.download_save_successful);
        String string4 = Utils.a().getString(R$string.download_save_subtitle_tips);
        return string3 + "\n" + string4;
    }

    private final void z(Context context, String str) {
        a0.f71888a.a(context, this, "save_local/more_dialog", str);
    }

    public final void B(u0.b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f71518d = bVar;
    }

    public final void C(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f71519e = function0;
    }

    public final void J(View view, int i11) {
        Intrinsics.h(view, "anchorView");
        if (i11 == 1) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            D(context);
            return;
        }
        Context context2 = view.getContext();
        Intrinsics.g(context2, "getContext(...)");
        F(context2);
    }

    public final void L(Context context, boolean z10, Function2 function2) {
        Intrinsics.h(context, "context");
        if (Build.VERSION.SDK_INT > 29) {
            N(context, z10, function2);
        } else if (!PermissionUtils.s("android.permission.WRITE_EXTERNAL_STORAGE")) {
            PermissionUtils.x("android.permission.WRITE_EXTERNAL_STORAGE").m(new b(this, context, z10, function2)).y();
        } else {
            q(context, z10, function2);
        }
    }
}
