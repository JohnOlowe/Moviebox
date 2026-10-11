/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import ak.o;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadConfirmDialog$a;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog$a;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.popup.PopupManager$a;
import com.transsnet.downloader.popup.PopupManager$audioAddPlayList$1;
import com.transsnet.downloader.popup.PopupManager$b;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1;
import com.transsnet.downloader.popup.c;
import com.transsnet.downloader.popup.d;
import com.transsnet.downloader.popup.e;
import com.transsnet.downloader.popup.f;
import com.transsnet.downloader.popup.g;
import com.transsnet.downloader.popup.h;
import com.transsnet.downloader.popup.i;
import com.transsnet.downloader.popup.j;
import com.transsnet.downloader.popup.k;
import com.transsnet.downloader.popup.l;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.util.a0;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import my.b;
import uh.b$a;

public final class PopupManager {
    public static final PopupManager$a f;
    private final int a;
    private final DownloadBean b;
    private final Lazy c;
    private u0$b d;
    private Function0 e;

    static {
        PopupManager$a popupManager$a;
        f = popupManager$a = new PopupManager$a(null);
    }

    public PopupManager(int n8, DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadBean");
        this.a = n8;
        this.b = downloadBean;
        Object object = new e();
        this.c = object = LazyKt.b((Function0)object);
    }

    private final void A(Context context, b b9, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, Function2 function2) {
        n0 n02 = o0.a(y0.b());
        PopupManager$handleTransferFile$1 popupManager$handleTransferFile$1 = new PopupManager$handleTransferFile$1(this, bl, context, b9, downloadReDetectorSaveDialog, function2, null);
        kotlinx.coroutines.i.d(n02, null, null, popupManager$handleTransferFile$1, 3, null);
    }

    private final void D(Context context) {
        Object object;
        int n8 = 2;
        Object object2 = null;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.g(string2, "toString(...)");
        Object object3 = this.b;
        int n9 = ((DownloadBean)object3).getType();
        Object object4 = "delete";
        Object object5 = "feedback";
        int n10 = 1;
        if (n9 == n10) {
            Object object6 = Utils.a();
            int n11 = R$string.help;
            object6 = ((Context)object6).getString(n11);
            object3 = new Pair(object6, object5);
            object6 = Utils.a();
            n11 = R$string.download_dialog_audio_playlist;
            object6 = ((Context)object6).getString(n11);
            object5 = new Pair(object6, "audio_add");
            Object object7 = Utils.a();
            int n12 = R$string.delete;
            object7 = ((Context)object7).getString(n12);
            object6 = new Pair(object7, object4);
            int n13 = 3;
            object4 = new Pair[n13];
            object4[0] = object3;
            object4[n10] = object5;
            object4[n8] = object6;
            object = CollectionsKt.q((Object[])object4);
        } else {
            int n14;
            object3 = sm.f.c.a();
            Object object8 = null;
            String string3 = "sb_show_save_to";
            if ((object3 = sm.f.d((sm.f)object3, string3, false, n8, null)) != null && (object3 = ((ConfigBean)object3).getValue()) != null) {
                object3 = StringsKt.m1((String)object3);
            }
            object8 = Utils.a();
            int n15 = R$string.help;
            object8 = ((Context)object8).getString(n15);
            object3 = new Pair(object8, object5);
            object8 = Utils.a();
            n15 = R$string.delete;
            object8 = ((Context)object8).getString(n15);
            object5 = new Pair(object8, object4);
            object = new Pair[n8];
            object[0] = object3;
            object[n10] = object5;
            object = CollectionsKt.q((Object[])object);
            object3 = o.a;
            n9 = ((o)object3).i() ? 1 : 0;
            if (n9 == 0) {
                object4 = Utils.a();
                n14 = R$string.download_transfer_tips;
                object4 = ((Context)object4).getString(n14);
                object5 = "transfer_file_2_mb";
                object3 = new Pair(object4, object5);
                object.add(n10, object3);
            }
            object4 = Utils.a();
            n14 = R$string.download_save_to_my_phone;
            object4 = ((Context)object4).getString(n14);
            object3 = new Pair(object4, "transfer_file");
            object.add(0, object3);
            object3 = com.transsion.baselib.helper.f.a;
            object4 = DownloadPageType.DOWNLOAD.getPageName();
            object2 = this.b;
            object8 = ((DownloadBean)object2).getSubjectId();
            n15 = 2;
            object5 = "save_local/more_dialog";
            ((com.transsion.baselib.helper.f)object3).h((String)object4, (String)object5, string2, (String)object8, n15);
        }
        object = DownloadMoreDialog.h.a((List)object);
        object2 = new c(this, context, string2);
        ((DownloadMoreDialog)object).t0((Function3)object2);
        ((BaseDialog)object).k0(context, "more_Dialog");
    }

    private static final Unit E(PopupManager object, Context object2, String string2, int n8, String string3, String string4) {
        String string5 = "<unused var>";
        Intrinsics.h(string3, string5);
        if (string4 != null) {
            n8 = string4.hashCode();
            switch (n8) {
                default: {
                    break;
                }
                case 1086195281: {
                    object2 = "transfer_file_2_mb";
                    boolean bl = string4.equals(object2);
                    if (!bl) break;
                    ((PopupManager)object).Q();
                    break;
                }
                case 188508344: {
                    object2 = "audio_add";
                    boolean bl = string4.equals(object2);
                    if (!bl) break;
                    ((PopupManager)object).n();
                    break;
                }
                case -191501435: {
                    object2 = "feedback";
                    boolean bl = string4.equals(object2);
                    if (!bl) break;
                    ((PopupManager)object).K();
                    break;
                }
                case -1335458389: {
                    string2 = "delete";
                    boolean bl = string4.equals(string2);
                    if (!bl) break;
                    ((PopupManager)object).v((Context)object2);
                    break;
                }
                case -2014367408: {
                    string5 = "transfer_file";
                    n8 = string4.equals(string5) ? 1 : 0;
                    if (n8 == 0) break;
                    ((PopupManager)object).z((Context)object2, string2);
                    com.transsion.baselib.helper.f f9 = com.transsion.baselib.helper.f.a;
                    object2 = DownloadPageType.DOWNLOAD;
                    String string6 = ((DownloadPageType)((Object)object2)).getPageName();
                    object = ((PopupManager)object).b;
                    String string7 = ((DownloadBean)object).getSubjectId();
                    int n9 = 2;
                    String string8 = "save_local/more_dialog";
                    f9.f(string6, string8, string2, string7, n9);
                }
            }
        }
        return Unit.a;
    }

    private final void F(Context context) {
        Object object = DownloadMoreDialog.h;
        Object object2 = Utils.a();
        int n8 = R$string.help;
        object2 = ((Context)object2).getString(n8);
        Object object3 = new Pair(object2, "feedback");
        Object[] objectArray = Utils.a();
        int n9 = R$string.delete;
        objectArray = objectArray.getString(n9);
        object2 = new Pair(objectArray, "delete");
        objectArray = new Pair[]{object3, object2};
        object3 = CollectionsKt.q(objectArray);
        object = ((DownloadMoreDialog$a)object).a((List)object3);
        object3 = new f(this, context);
        ((DownloadMoreDialog)object).t0((Function3)object3);
        ((BaseDialog)object).k0(context, "more_Dialog");
    }

    private static final Unit G(PopupManager popupManager, Context context, int n8, String string2, String string3) {
        string3 = "<unused var>";
        Intrinsics.h(string2, string3);
        if (n8 != 0) {
            int n9 = 1;
            if (n8 == n9) {
                popupManager.v(context);
            }
        } else {
            popupManager.K();
        }
        return Unit.a;
    }

    private final void H(String string2, Function1 function1) {
        DocumentsUtils documentsUtils = DocumentsUtils.a;
        i i8 = new i(string2, function1);
        try {
            documentsUtils.k(string2, i8);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private static final Unit I(String object, Function1 function1, Uri uri) {
        if (uri != null) {
            Object object2 = lg.a.a;
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("onStoragePermissionGranted------- uri = ");
            ((StringBuilder)object3).append(uri);
            String string2 = ((StringBuilder)object3).toString();
            int n8 = 4;
            a$a.f((a$a)object2, "SaveVideo", string2, false, n8, null);
            object2 = DocumentsUtils.a;
            object3 = Utils.a();
            ((DocumentsUtils)object2).m((Context)object3, (String)object, uri);
            object = Boolean.TRUE;
            function1.invoke(object);
        } else {
            object = Boolean.FALSE;
            function1.invoke(object);
        }
        return Unit.a;
    }

    private final void K() {
        Navigator navigator = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DOWNLOAD");
        String string2 = this.b.getSubjectId();
        ak.k.p(navigator.K("subject_id", string2));
    }

    public static /* synthetic */ void M(PopupManager popupManager, Context context, boolean bl, Function2 function2, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 4) != 0) {
            function2 = null;
        }
        popupManager.L(context, bl, function2);
    }

    private final void N(Context context, boolean bl, Function2 function2) {
        Object object = this.b;
        boolean bl2 = ((DownloadBean)object).isTransferFailed();
        if (bl2) {
            object = lj.b.a.e();
        } else {
            object = this.b.getRootPath();
            if (object == null) {
                object = lj.b.a.e();
            }
        }
        object = DownloadReDetectorSaveDialog.t.a((String)object, bl);
        g g9 = new g(this, context, (DownloadReDetectorSaveDialog)object, bl, function2);
        ((DownloadReDetectorSaveDialog)object).I0(g9);
        h h9 = new h();
        ((DownloadReDetectorSaveDialog)object).H0(h9);
        ((BaseDialog)object).k0(context, "save_loading_Dialog");
    }

    private static final Unit O(PopupManager popupManager, Context context, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, Function2 function2, b b9) {
        Intrinsics.h(b9, "pathInfo");
        com.transsion.baselib.helper.f.a.c("downloadpage", "save_local");
        popupManager.A(context, b9, downloadReDetectorSaveDialog, bl, function2);
        return Unit.a;
    }

    private static final Unit P() {
        return Unit.a;
    }

    private final void Q() {
        Function0 function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static /* synthetic */ Unit a(PopupManager popupManager, Context context, boolean bl, Function2 function2, boolean bl2) {
        return PopupManager.r(popupManager, context, bl, function2, bl2);
    }

    public static /* synthetic */ Unit b(PopupManager popupManager, Context context, String string2, int n8, String string3, String string4) {
        return PopupManager.E(popupManager, context, string2, n8, string3, string4);
    }

    public static /* synthetic */ Unit c(String string2, Function1 function1, Uri uri) {
        return PopupManager.I(string2, function1, uri);
    }

    public static /* synthetic */ Unit d(PopupManager popupManager, boolean bl) {
        return PopupManager.w(popupManager, bl);
    }

    public static /* synthetic */ Unit e(PopupManager popupManager, Context context, int n8, String string2, String string3) {
        return PopupManager.G(popupManager, context, n8, string2, string3);
    }

    public static /* synthetic */ Unit f() {
        return PopupManager.P();
    }

    public static /* synthetic */ Unit g(PopupManager popupManager, boolean bl) {
        return PopupManager.t(popupManager, bl);
    }

    public static /* synthetic */ IAudioApi h() {
        return PopupManager.o();
    }

    public static /* synthetic */ Unit i(PopupManager popupManager, boolean bl) {
        return PopupManager.u(popupManager, bl);
    }

    public static /* synthetic */ Unit j(PopupManager popupManager, Context context, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, Function2 function2, b b9) {
        return PopupManager.O(popupManager, context, downloadReDetectorSaveDialog, bl, function2, b9);
    }

    public static final /* synthetic */ void k(PopupManager popupManager, Context context, boolean bl, Function2 function2) {
        popupManager.q(context, bl, function2);
    }

    public static final /* synthetic */ DownloadBean l(PopupManager popupManager) {
        return popupManager.b;
    }

    public static final /* synthetic */ String m(PopupManager popupManager, boolean bl) {
        return popupManager.y(bl);
    }

    private final void n() {
        PopupManager popupManager = this;
        Object object = this.b.getPostId();
        if (object == null) {
            object = this.b.getUrl();
        }
        Object object2 = object;
        String string2 = popupManager.b.getCover();
        Long l8 = popupManager.b.getDuration();
        Serializable serializable = popupManager.b.getSize();
        String string3 = popupManager.b.getUrl();
        String string4 = popupManager.b.getName();
        String string5 = popupManager.b.getSubjectId();
        String string6 = popupManager.b.getSubjectName();
        int n8 = popupManager.b.getEp();
        int n9 = popupManager.b.getSe();
        String string7 = popupManager.b.getPostId();
        String string8 = popupManager.b.getGroupId();
        object = new AudioBean((String)object2, string2, l8, (Long)serializable, string3, string4, "", null, null, null, null, null, null, string7, string5, string8, 0, string6, n9, n8, 73600, null);
        object2 = o0.a(y0.c());
        serializable = new PopupManager$audioAddPlayList$1((AudioBean)object, null);
        kotlinx.coroutines.i.d((n0)object2, null, null, (Function2)((Object)serializable), 3, null);
    }

    private static final IAudioApi o() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private final Pair p() {
        Object object;
        Object object2;
        int bl = Build.VERSION.SDK_INT;
        int bl2 = 28;
        String string2 = "";
        if (bl <= bl2) {
            Object object3;
            int n8;
            object2 = DownloadSDCardUtil.a.b().iterator();
            object = string2;
            String string3 = string2;
            while ((n8 = object2.hasNext()) != 0) {
                object3 = (my.f)object2.next();
                boolean bl3 = ((my.f)object3).c();
                if (!bl3) continue;
                string3 = ((my.f)object3).b();
                object = string3;
            }
            object2 = lg.a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("onStoragePermissionGranted\uff0c1  sdRootPath = ");
            ((StringBuilder)object3).append((String)object);
            String string4 = ((StringBuilder)object3).toString();
            int n9 = 4;
            Object object4 = "SaveVideo";
            object3 = object2;
            a$a.f((a$a)object2, (String)object4, string4, false, n9, null);
            n8 = object.length();
            if (n8 > 0) {
                object3 = DocumentsUtils.a;
                object4 = Utils.a();
                Intrinsics.g(object4, "getApp(...)");
                boolean bl4 = ((DocumentsUtils)object3).d((Context)object4, (String)object);
                object3 = new StringBuilder();
                ((StringBuilder)object3).append(" check other permission, showOpenDocumentTree = ");
                ((StringBuilder)object3).append(bl4);
                string4 = ((StringBuilder)object3).toString();
                n9 = 4;
                object4 = "SaveVideo";
                object3 = object2;
                a$a.f((a$a)object2, (String)object4, string4, false, n9, null);
                if (bl4) {
                    object = Boolean.FALSE;
                    object2 = new Pair(object, string3);
                    return object2;
                }
            }
        }
        object = Boolean.FALSE;
        object2 = new Pair(object, string2);
        return object2;
    }

    private final void q(Context context, boolean bl, Function2 function2) {
        Object object = this.p();
        Object object2 = (Boolean)((Pair)object).getFirst();
        boolean bl2 = (Boolean)object2;
        if (bl2) {
            object = (String)((Pair)object).getSecond();
            object2 = new d(this, context, bl, function2);
            this.H((String)object, (Function1)object2);
        } else {
            this.N(context, bl, function2);
        }
    }

    private static final Unit r(PopupManager popupManager, Context context, boolean bl, Function2 function2, boolean bl2) {
        if (bl2) {
            popupManager.N(context, bl, function2);
        }
        return Unit.a;
    }

    private final void s() {
        block7: {
            int n8;
            Class<IFloatingApi> clazz;
            Object object;
            block8: {
                block5: {
                    List list2;
                    block6: {
                        int n9;
                        object = p.a;
                        clazz = Utils.a();
                        object = ((p$a)object).a((Context)((Object)clazz));
                        clazz = this.b;
                        n8 = ((DownloadBean)((Object)clazz)).getStatus();
                        if (n8 != (n9 = 10)) break block5;
                        list2 = ((DownloadBean)((Object)clazz)).getSeriesList();
                        n8 = list2.isEmpty() ? 1 : 0;
                        if (n8 == 0) break block6;
                        object = uh.b.a;
                        clazz = Utils.a();
                        n8 = R$string.download_delete_success;
                        clazz = ((Context)((Object)clazz)).getString(n8);
                        ((b$a)object).e((CharSequence)((Object)clazz));
                        object = this.d;
                        if (object != null) {
                            int n10 = this.a;
                            n8 = 4;
                            object.a(n10, n8);
                        }
                        if ((object = this.b.getResourceId()) != null) {
                            clazz = l0.a;
                            ((l0)((Object)clazz)).y((String)object);
                        }
                        break block7;
                    }
                    list2 = ((DownloadBean)((Object)clazz)).getSeriesList();
                    k k8 = new k(this);
                    object.z(list2, k8);
                    break block8;
                }
                l l8 = new l(this);
                object.l((DownloadBean)((Object)clazz), l8);
            }
            int n11 = ((DownloadBean)((Object)clazz)).getType();
            n8 = 1;
            if (n11 == n8 && (object = this.x()) != null && (n11 = (int)(object.a((String)((Object)(clazz = ((DownloadBean)((Object)clazz)).getUrl()))) ? 1 : 0)) == n8) {
                n11 = 0;
                object = new Object[]{};
                clazz = IFloatingApi.class;
                if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
                    object.hide();
                }
                if ((object = this.x()) != null) {
                    object.stop();
                }
            }
        }
    }

    private static final Unit t(PopupManager object, boolean bl) {
        Object object2 = uh.b.a;
        Object object3 = Utils.a();
        int n8 = R$string.download_delete_success;
        object3 = ((Context)object3).getString(n8);
        ((b$a)object2).e((CharSequence)object3);
        object2 = ((PopupManager)object).d;
        if (object2 != null) {
            int n9 = ((PopupManager)object).a;
            n8 = 4;
            object2.a(n9, n8);
        }
        if ((object = ((PopupManager)object).b.getResourceId()) != null) {
            object2 = l0.a;
            ((l0)object2).y((String)object);
        }
        return Unit.a;
    }

    private static final Unit u(PopupManager object, boolean bl) {
        Object object2 = uh.b.a;
        Object object3 = Utils.a();
        int n8 = R$string.download_delete_success;
        object3 = ((Context)object3).getString(n8);
        ((b$a)object2).e((CharSequence)object3);
        object2 = ((PopupManager)object).d;
        if (object2 != null) {
            int n9 = ((PopupManager)object).a;
            n8 = 4;
            object2.a(n9, n8);
        }
        if ((object = ((PopupManager)object).b.getResourceId()) != null) {
            object2 = l0.a;
            ((l0)object2).y((String)object);
        }
        return Unit.a;
    }

    private final void v(Context context) {
        int n8;
        Object object = this.b;
        int n9 = ((DownloadBean)object).getRootPathType();
        if (n9 != (n8 = 2)) {
            n8 = 3;
            if (n9 != n8) {
                n9 = com.transsion.lib.push.R$string.app_name;
                object = context.getString(n9);
            } else {
                n9 = R$string.str_download_dialog_path_albums;
                object = context.getString(n9);
            }
        } else {
            n9 = R$string.sdcard_name;
            object = context.getString(n9);
        }
        Intrinsics.e(object);
        Object object2 = DownloadConfirmDialog.i;
        int n10 = R$string.cancel;
        String string2 = context.getString(n10);
        int n11 = R$string.delete;
        String string3 = context.getString(n11);
        int n12 = R$string.download_delete_tips;
        Object[] objectArray = new Object[]{object};
        object = context.getString(n12, objectArray);
        object = ((DownloadConfirmDialog$a)object2).a(string2, string3, (String)object, null);
        object2 = new j(this);
        ((DownloadConfirmDialog)object).s0((Function1)object2);
        ((BaseDialog)object).k0(context, "confirm_Dialog");
    }

    private static final Unit w(PopupManager popupManager, boolean bl) {
        if (bl) {
            popupManager.s();
        }
        return Unit.a;
    }

    private final IAudioApi x() {
        return (IAudioApi)this.c.getValue();
    }

    private final String y(boolean bl) {
        Object object;
        String string2 = "\n";
        if (bl) {
            object = Utils.a();
            int n8 = R$string.download_move_successful;
            object = ((Context)object).getString(n8);
            Object object2 = Utils.a();
            int n9 = R$string.download_save_subtitle_tips;
            object2 = ((Context)object2).getString(n9);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(string2);
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
        } else {
            object = Utils.a();
            int n10 = R$string.download_save_successful;
            object = ((Context)object).getString(n10);
            Object object3 = Utils.a();
            int n11 = R$string.download_save_subtitle_tips;
            object3 = ((Context)object3).getString(n11);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(string2);
            stringBuilder.append((String)object3);
            object = stringBuilder.toString();
        }
        return object;
    }

    private final void z(Context context, String string2) {
        a0.a.a(context, this, "save_local/more_dialog", string2);
    }

    public final void B(u0$b u0$b) {
        Intrinsics.h(u0$b, "listener");
        this.d = u0$b;
    }

    public final void C(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.e = function0;
    }

    public final void J(View object, int n8) {
        String string2 = "anchorView";
        Intrinsics.h(object, string2);
        int n9 = 1;
        String string3 = "getContext(...)";
        if (n8 == n9) {
            object = ((View)object).getContext();
            Intrinsics.g(object, string3);
            this.D((Context)object);
        } else {
            object = ((View)object).getContext();
            Intrinsics.g(object, string3);
            this.F((Context)object);
        }
    }

    public final void L(Context object, boolean bl, Function2 function2) {
        Object object2 = "context";
        Intrinsics.h(object, (String)object2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 > n9) {
            this.N((Context)object, bl, function2);
        } else {
            object2 = "android.permission.WRITE_EXTERNAL_STORAGE";
            Object object3 = new String[]{object2};
            n9 = PermissionUtils.s(object3) ? 1 : 0;
            if (n9 == 0) {
                object2 = PermissionUtils.x(new String[]{object2});
                object3 = new PopupManager$b(this, (Context)object, bl, function2);
                object = ((PermissionUtils)object2).m((PermissionUtils$b)object3);
                ((PermissionUtils)object).y();
            } else {
                this.q((Context)object, bl, function2);
            }
        }
    }
}

