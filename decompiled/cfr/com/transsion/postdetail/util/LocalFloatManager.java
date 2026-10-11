/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.postdetail.util.LocalFloatManager$saveHistoryInner$1;
import com.transsion.postdetail.util.a;
import com.transsion.push.api.IPushProvider;
import com.transsion.videofloat.manager.b;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class LocalFloatManager
extends b {
    public static final LocalFloatManager b;

    static {
        LocalFloatManager localFloatManager;
        b = localFloatManager = new LocalFloatManager();
    }

    private LocalFloatManager() {
    }

    public static /* synthetic */ Unit b(px.a a9) {
        return LocalFloatManager.k(a9);
    }

    private final DownloadBean c(px.a object) {
        DownloadBean downloadBean;
        Object object2;
        Object object3;
        block5: {
            boolean bl;
            block4: {
                String string2;
                Object object4;
                boolean bl2;
                object3 = ((Iterable)this.a()).iterator();
                do {
                    bl = object3.hasNext();
                    downloadBean = null;
                    if (!bl) break block4;
                    object4 = object2 = object3.next();
                } while (!(bl2 = Intrinsics.c(object4 = ((DownloadBean)object2).getResourceId(), string2 = object != null ? ((px.a)object).p() : null)));
                break block5;
            }
            bl = false;
            object2 = null;
        }
        object2 = (DownloadBean)object2;
        if (object2 == null) {
            if (object != null && (object = ((px.a)object).p()) != null) {
                object3 = DownloadEsHelper.m.a();
                downloadBean = ((DownloadEsHelper)object3).q((String)object);
            }
        } else {
            downloadBean = (DownloadBean)object2;
        }
        return downloadBean;
    }

    private final StringBuilder d(DownloadBean downloadBean) {
        StringBuilder stringBuilder = new StringBuilder("oneroom://com.community.oneroom?type=");
        stringBuilder.append("/video/detail");
        String string2 = "&";
        stringBuilder.append(string2);
        stringBuilder.append("extra_resource_id");
        String string3 = "=";
        stringBuilder.append(string3);
        String string4 = downloadBean.getResourceId();
        stringBuilder.append(string4);
        stringBuilder.append(string2);
        stringBuilder.append("extra_local_path");
        stringBuilder.append(string3);
        string4 = downloadBean.getPath();
        stringBuilder.append(string4);
        stringBuilder.append(string2);
        stringBuilder.append("extra_url");
        stringBuilder.append(string3);
        string4 = downloadBean.getUrl();
        stringBuilder.append(string4);
        stringBuilder.append(string2);
        stringBuilder.append("channel=video_float&");
        stringBuilder.append("extra_page_from");
        stringBuilder.append(string3);
        stringBuilder.append("media_notification");
        stringBuilder.append(string2);
        stringBuilder.append("extra_completed");
        stringBuilder.append(string3);
        boolean bl = downloadBean.isCompleted();
        stringBuilder.append(bl);
        Intrinsics.g(stringBuilder, "append(...)");
        return stringBuilder;
    }

    private final MediaItem e(DownloadBean downloadBean) {
        String string2 = downloadBean.getTitleName();
        String string3 = downloadBean.getSubjectId();
        String string4 = downloadBean.getCover();
        String string5 = downloadBean.getResourceId();
        PendingIntent pendingIntent = this.f(downloadBean);
        Boolean bl = Boolean.FALSE;
        MediaItem mediaItem = new MediaItem(string2, "", string4, null, null, null, pendingIntent, null, string3, string5, bl, null, null, null, 14520, null);
        return mediaItem;
    }

    /*
     * Unable to fully structure code
     */
    private final PendingIntent f(DownloadBean var1_1) {
        var2_2 = new Object[]{};
        var3_3 = IPushProvider.class;
        var2_2 = (IPushProvider)TheRouter.d(var3_3, (Object[])var2_2);
        var1_1 = this.d((DownloadBean)var1_1);
        if (var2_2 == null) ** GOTO lbl-1000
        var3_3 = Utils.a();
        var4_4 = "getApp(...)";
        Intrinsics.g(var3_3, var4_4);
        var2_2 = var2_2.a((Context)var3_3);
        if (var2_2 != null) {
            var5_5 = 0x24000000;
            var2_2.addFlags(var5_5);
            var1_1 = Uri.parse(var1_1.toString());
            var2_2.setData((Uri)var1_1);
        } else lbl-1000:
        // 2 sources

        {
            var2_2 = null;
        }
        var1_1 = Utils.a();
        var5_5 = this.g();
        return PendingIntent.getActivity((Context)var1_1, 0, (Intent)var2_2, var5_5);
    }

    private final int g() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private static final Unit k(px.a object) {
        Object object2 = b;
        if ((object = ((LocalFloatManager)object2).c((px.a)object)) != null) {
            ((LocalFloatManager)object2).i();
            object = ((LocalFloatManager)object2).d((DownloadBean)object);
            Object object3 = lg.a.a;
            object2 = object2.getClass().getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" open page deeplink:");
            stringBuilder.append(object);
            object2 = stringBuilder.toString();
            boolean bl = true;
            String string2 = "VideoFloat";
            ((a$a)object3).i(string2, (String)object2, bl);
            object3 = "android.intent.action.VIEW";
            object2 = new Intent((String)object3);
            object = Uri.parse(((StringBuilder)object).toString());
            ((Intent)object2).setData((Uri)object);
            int n8 = 0x10000000;
            ((Intent)object2).setFlags(n8);
            object = Utils.a();
            ((Context)object).startActivity((Intent)object2);
        } else {
            a$a a$a = lg.a.a;
            object = object2.getClass().getSimpleName();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            object = " getCurPlayingBean null";
            ((StringBuilder)object2).append((String)object);
            String string3 = ((StringBuilder)object2).toString();
            int n9 = 4;
            String string4 = "video_float";
            a$a.l(a$a, string4, string3, false, n9, null);
        }
        return Unit.a;
    }

    private final void n(px.a a9, Function0 function0) {
        n0 n02 = o0.a(y0.b());
        LocalFloatManager$saveHistoryInner$1 localFloatManager$saveHistoryInner$1 = new LocalFloatManager$saveHistoryInner$1(a9, function0, null);
        i.d(n02, null, null, localFloatManager$saveHistoryInner$1, 3, null);
    }

    static /* synthetic */ void o(LocalFloatManager localFloatManager, px.a a9, Function0 function0, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function0 = null;
        }
        localFloatManager.n(a9, function0);
    }

    public final String h(String string2) {
        Intrinsics.h(string2, "tag");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LOCAL");
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public void i() {
        this.a().clear();
    }

    public void j(px.a a9) {
        Object object = lg.a.a;
        String string2 = LocalFloatManager.class.getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --- openDetail");
        string2 = stringBuilder.toString();
        ((a$a)object).c("VideoFloat", string2, true);
        object = new a(a9);
        this.n(a9, (Function0)object);
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean l(px.a object) {
        Object object2;
        DownloadBean downloadBean;
        Object object3;
        int n8;
        Object object4;
        Object object5;
        int n9;
        Object object6;
        int n10;
        Object object7;
        block9: {
            block8: {
                block7: {
                    int n11;
                    block6: {
                        object7 = this.a().iterator();
                        n10 = 0;
                        object6 = null;
                        n9 = 0;
                        object5 = null;
                        while ((n11 = object7.hasNext()) != 0) {
                            object4 = (DownloadBean)object7.next();
                            if (object == null || (n11 = ((DownloadBean)object4).getEp()) != (n8 = ((px.a)object).c())) {
                                ++n9;
                                continue;
                            }
                            break block6;
                        }
                        n9 = -1;
                    }
                    object7 = this.a();
                    int n12 = object7.size();
                    n11 = 0;
                    object4 = null;
                    while (true) {
                        boolean bl;
                        n8 = 0;
                        object3 = null;
                        if (n11 >= n12) return false;
                        downloadBean = (DownloadBean)this.a().get(n11);
                        if (n11 > n9 && (bl = downloadBean.getCanPlay()) && (!(bl = downloadBean.isCompleted()) || (bl = downloadBean.isFileExist()))) break;
                        ++n11;
                    }
                    if (downloadBean == null) {
                        return false;
                    }
                    n12 = downloadBean.isCompleted() ? 1 : 0;
                    object6 = "";
                    if (n12 == 0) break block7;
                    object7 = downloadBean.getPath();
                    if (object7 != null) break block8;
                    object2 = object6;
                    break block9;
                }
                object7 = p.a;
                object5 = Utils.a();
                object7 = ((p$a)object7).a((Context)object5).h(downloadBean);
            }
            object2 = object7;
        }
        object7 = lg.a.a;
        if (object != null) {
            n9 = ((px.a)object).c();
            object3 = n9;
        }
        n9 = downloadBean.getEp();
        object4 = new StringBuilder();
        Object object8 = "local----playNext , ep:";
        ((StringBuilder)object4).append((String)object8);
        ((StringBuilder)object4).append(object3);
        object3 = ", nextEp:";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(n9);
        object5 = ((StringBuilder)object4).toString();
        object4 = "VideoFloat";
        n8 = 1;
        ((a$a)object7).c((String)object4, (String)object5, n8 != 0);
        object5 = downloadBean.getPath();
        if (object5 != null) {
            object6 = object5;
        }
        n10 = ((String)object6).hashCode();
        String string2 = String.valueOf(n10);
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        MediaItem mediaItem = this.e(downloadBean);
        int n13 = 4;
        object8 = object7;
        object7 = new e(string2, (String)object2, 0, playMimeType, mediaItem, n13, null);
        if (object == null) return n8 != 0;
        n10 = downloadBean.getEp();
        ((px.a)object).z(n10);
        n10 = downloadBean.getSe();
        ((px.a)object).H(n10);
        object6 = downloadBean.getResourceId();
        ((px.a)object).G((String)object6);
        long l8 = 0L;
        ((px.a)object).F(l8);
        ((px.a)object).f().clearScreen();
        ((px.a)object).f().stop();
        ((px.a)object).f().reset();
        object6 = ((px.a)object).f();
        object6.setDataSource((e)object7);
        object7 = ((px.a)object).f();
        object7.prepare();
        object = ((px.a)object).f();
        object.play();
        return n8 != 0;
    }

    public void m(px.a a9) {
        LocalFloatManager.o(this, a9, null, 2, null);
    }

    public void p(List collection) {
        Intrinsics.h(collection, "list");
        this.a().clear();
        List list2 = this.a();
        collection = collection;
        list2.addAll(collection);
    }
}

