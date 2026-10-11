/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import ak.k;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.push.api.IPushProvider;
import com.transsion.ugcvideodetail.hepler.UGCLocalVideoFloatManager$saveHistoryInner$2;
import com.transsion.ugcvideodetail.hepler.c;
import com.transsion.videofloat.manager.b;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import px.a;

public final class UGCLocalVideoFloatManager
extends b {
    public static final UGCLocalVideoFloatManager b;
    private static Map c;
    private static final Lazy d;

    static {
        Object object = new UGCLocalVideoFloatManager();
        b = object;
        object = new LinkedHashMap();
        c = object;
        object = new c();
        d = LazyKt.b((Function0)object);
    }

    private UGCLocalVideoFloatManager() {
    }

    public static /* synthetic */ UGCVideoDetailPlayDao b() {
        return UGCLocalVideoFloatManager.o();
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao c(UGCLocalVideoFloatManager uGCLocalVideoFloatManager) {
        return uGCLocalVideoFloatManager.g();
    }

    private final MediaItem d(DownloadBean downloadBean) {
        Object object = downloadBean.getUgcVideoName();
        if (object == null) {
            object = downloadBean.getTitleName();
        }
        String string2 = object;
        object = downloadBean.getSubjectId();
        if (object == null) {
            object = "";
        }
        String string3 = object;
        String string4 = downloadBean.getCover();
        object = downloadBean.getUgcVideoId();
        if (object == null) {
            object = downloadBean.getResourceId();
        }
        String string5 = object;
        PendingIntent pendingIntent = this.e(downloadBean);
        object = new MediaItem(string2, "", string4, null, null, null, pendingIntent, null, string3, string5, null, null, null, null, 15544, null);
        return object;
    }

    /*
     * Unable to fully structure code
     */
    private final PendingIntent e(DownloadBean var1_1) {
        var2_2 = new Object[]{};
        var2_2 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])var2_2);
        var3_3 = new StringBuilder("oneroom://com.community.oneroom?type=");
        var3_3.append("/ugc_video/local_detail");
        var4_4 = "&";
        var3_3.append(var4_4);
        var3_3.append("id");
        var5_5 = "=";
        var3_3.append(var5_5);
        var6_6 = var1_1.getUgcVideoId();
        var3_3.append(var6_6);
        var3_3.append(var4_4);
        var3_3.append("resource_id");
        var3_3.append(var5_5);
        var6_6 = var1_1.getResourceId();
        var3_3.append(var6_6);
        var3_3.append(var4_4);
        var3_3.append("ugcCategory");
        var3_3.append(var5_5);
        var6_6 = var1_1.getUgcVideoType();
        var3_3.append(var6_6);
        var3_3.append(var4_4);
        var6_6 = "ops";
        var3_3.append(var6_6);
        var3_3.append(var5_5);
        var1_1 = var1_1.getOps();
        var3_3.append((String)var1_1);
        var3_3.append(var4_4);
        var3_3.append("extra_page_from");
        var3_3.append(var5_5);
        var1_1 = "media_notification";
        var3_3.append((String)var1_1);
        if (var2_2 == null) ** GOTO lbl-1000
        var1_1 = Utils.a();
        var4_4 = "getApp(...)";
        Intrinsics.g(var1_1, var4_4);
        var1_1 = var2_2.a((Context)var1_1);
        if (var1_1 != null) {
            var7_7 = 0x24000000;
            var1_1.addFlags(var7_7);
            var2_2 = Uri.parse(var3_3.toString());
            var1_1.setData((Uri)var2_2);
        } else lbl-1000:
        // 2 sources

        {
            var1_1 = null;
        }
        var2_2 = Utils.a();
        var8_8 = this.f();
        return PendingIntent.getActivity((Context)var2_2, 0, (Intent)var1_1, var8_8);
    }

    private final int f() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private final UGCVideoDetailPlayDao g() {
        return (UGCVideoDetailPlayDao)d.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void k(a a9, DownloadBean object) {
        Object object2;
        Object object3;
        int n8 = ((DownloadBean)object).isCompleted();
        if (n8 != 0 && (object3 = ((DownloadBean)object).getPath()) != null && (n8 = object3.length()) != 0) {
            object3 = ((DownloadBean)object).getPath();
            Intrinsics.e(object3);
        } else {
            object3 = p.a;
            object2 = Utils.a();
            object3 = ((p$a)object3).a((Context)object2).h((DownloadBean)object);
        }
        Object object4 = object3;
        object3 = lg.a.a;
        object2 = new StringBuilder();
        String string2 = "local-----playNextWithLocalData, \u5f00\u59cb\u64ad\u653e, url:";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append((String)object4);
        object2 = ((StringBuilder)object2).toString();
        boolean bl = true;
        String string3 = "VideoFloat";
        ((a$a)object3).c(string3, (String)object2, bl);
        object2 = ((DownloadBean)object).getPath();
        if (object2 == null) {
            object2 = object4;
        }
        string2 = String.valueOf(((String)object2).hashCode());
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        MediaItem mediaItem = this.d((DownloadBean)object);
        object2 = object3;
        object3 = new e(string2, (String)object4, 0, playMimeType, mediaItem, 4, null);
        a9.y((DownloadBean)object);
        int n9 = ((DownloadBean)object).getEp();
        a9.z(n9);
        n9 = ((DownloadBean)object).getSe();
        a9.H(n9);
        object = ((DownloadBean)object).getResourceId();
        a9.G((String)object);
        a9.F(0L);
        a9.f().reset();
        a9.f().setDataSource((e)object3);
        a9.f().prepare();
        a9.f().play();
    }

    private final void m(a a9) {
        Serializable serializable;
        Object object;
        if (a9 != null) {
            String string2 = a9.r();
            int n8 = a9.q();
            int n9 = a9.c();
            CharSequence charSequence = new StringBuilder();
            charSequence.append(string2);
            string2 = "+";
            charSequence.append(string2);
            charSequence.append(n8);
            charSequence.append(string2);
            charSequence.append(n9);
            string2 = charSequence.toString();
            object = lg.a.a;
            long l8 = a9.n();
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("saveHistory--key:");
            ((StringBuilder)serializable).append(string2);
            String string3 = ", value:";
            ((StringBuilder)serializable).append(string3);
            ((StringBuilder)serializable).append(l8);
            charSequence = ((StringBuilder)serializable).toString();
            int n10 = 4;
            serializable = null;
            a$a.f((a$a)object, "VideoFloat", (String)charSequence, false, n10, null);
            object = c;
            l8 = a9.n();
            Long l9 = l8;
            object.put(string2, l9);
        }
        object = o0.a(y0.b());
        serializable = new UGCLocalVideoFloatManager$saveHistoryInner$2(a9, null);
        i.d((n0)object, null, null, (Function2)((Object)serializable), 3, null);
    }

    private static final UGCVideoDetailPlayDao o() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public void h() {
        this.a().clear();
    }

    public void i(a object) {
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "VideoFloat";
        String string3 = "openDetail--1";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        this.m((a)object);
        if (object != null && (object = ((a)object).b()) != null) {
            object2 = TheRouter.c("/ugc_video/local_detail");
            string3 = ((DownloadBean)object).getUgcVideoId();
            object2 = ((Navigator)object2).K("id", string3);
            string3 = ((DownloadBean)object).getResourceId();
            object2 = ((Navigator)object2).K("resource_id", string3);
            string3 = ((DownloadBean)object).getUgcVideoType();
            object2 = ((Navigator)object2).K("ugcCategory", string3);
            string2 = "ops";
            object = ((DownloadBean)object).getOps();
            object = ((Navigator)object2).K(string2, (String)object);
            k.p((Navigator)object);
        }
    }

    public boolean j(a object) {
        a$a a$a = null;
        if (object == null) {
            return false;
        }
        Object object2 = ((a)object).b();
        if (object2 != null && (object2 = ((DownloadBean)object2).getSeriesList()) != null) {
            CharSequence charSequence;
            int n8;
            String string2;
            int n9;
            Object object3;
            block9: {
                boolean bl = object2.isEmpty();
                if (bl) {
                    return false;
                }
                object3 = ((a)object).b();
                Iterator iterator = object2.iterator();
                n9 = 0;
                string2 = null;
                while ((n8 = iterator.hasNext()) != 0) {
                    Object object4 = (DownloadBean)iterator.next();
                    charSequence = ((DownloadBean)object4).getUgcVideoId();
                    String string3 = null;
                    String string4 = object3 != null ? ((DownloadBean)object3).getUgcVideoId() : null;
                    boolean bl2 = Intrinsics.c(charSequence, string4);
                    if (!bl2) {
                        object4 = ((DownloadBean)object4).getResourceId();
                        if (object3 != null) {
                            string3 = ((DownloadBean)object3).getResourceId();
                        }
                        if ((n8 = (int)(Intrinsics.c(object4, string3) ? 1 : 0)) == 0) {
                            ++n9;
                            continue;
                        }
                    }
                    break block9;
                }
                n9 = -1;
            }
            object3 = "VideoFloat";
            int n10 = 1;
            if (n9 >= 0 && (n9 += n10) < (n8 = object2.size())) {
                if ((n9 = (int)(((DownloadBean)(object2 = (DownloadBean)object2.get(n9))).isCompleted() ? 1 : 0)) != 0 && ((string2 = ((DownloadBean)object2).getPath()) == null || (n9 = string2.length()) == 0)) {
                    lg.a.a.c((String)object3, "local-----playNext, \u4e0b\u4e00\u96c6\u6587\u4ef6\u4e0d\u5b58\u5728\uff0c\u65e0\u6cd5\u64ad\u653e", n10 != 0);
                    return false;
                }
                a$a = lg.a.a;
                string2 = ((DownloadBean)object2).getUgcVideoName();
                n8 = ((DownloadBean)object2).getEp();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("local-----playNext, name:");
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append(",nextEp:");
                ((StringBuilder)charSequence).append(n8);
                string2 = ((StringBuilder)charSequence).toString();
                a$a.c((String)object3, string2, n10 != 0);
                this.k((a)object, (DownloadBean)object2);
                return n10 != 0;
            }
            object = lg.a.a;
            object2 = "local-----playNext, \u6ca1\u6709\u4e0b\u4e00\u96c6";
            ((a$a)object).c((String)object3, (String)object2, n10 != 0);
        }
        return false;
    }

    public void l(a a9) {
        this.m(a9);
    }

    public void n(List collection) {
        Intrinsics.h(collection, "list");
        a$a a$a = lg.a.a;
        int n8 = collection.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("stream-----setPlayList:");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "VideoFloat", string2, false, 4, null);
        this.a().clear();
        List list2 = this.a();
        collection = collection;
        list2.addAll(collection);
    }
}

