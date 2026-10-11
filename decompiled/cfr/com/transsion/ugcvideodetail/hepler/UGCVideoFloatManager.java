/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.push.api.IPushProvider;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$getPlayInfo$1;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$saveHistoryInner$2;
import com.transsion.ugcvideodetail.hepler.i;
import com.transsion.ugcvideodetail.hepler.j;
import com.transsion.ugcvideodetail.hepler.k;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import pv.b;
import px.a;
import zg.c;

public final class UGCVideoFloatManager
extends com.transsion.videofloat.manager.b {
    public static final UGCVideoFloatManager b;
    private static Map c;
    private static final Lazy d;
    private static final Lazy e;

    static {
        Object object = new UGCVideoFloatManager();
        b = object;
        object = new LinkedHashMap();
        c = object;
        object = new i();
        d = LazyKt.b((Function0)object);
        object = new j();
        e = LazyKt.b((Function0)object);
    }

    private UGCVideoFloatManager() {
    }

    public static /* synthetic */ UGCVideoDetailPlayDao b() {
        return UGCVideoFloatManager.w();
    }

    public static /* synthetic */ rv.a c() {
        return UGCVideoFloatManager.v();
    }

    public static /* synthetic */ Unit d(go.a a9, a a10, go.a a11, UGCVideoPlayInfo uGCVideoPlayInfo) {
        return UGCVideoFloatManager.r(a9, a10, a11, uGCVideoPlayInfo);
    }

    public static final /* synthetic */ rv.a e(UGCVideoFloatManager uGCVideoFloatManager) {
        return uGCVideoFloatManager.l();
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao f(UGCVideoFloatManager uGCVideoFloatManager) {
        return uGCVideoFloatManager.m();
    }

    private final MediaItem g(go.a a9, UGCVideoPlayInfo uGCVideoPlayInfo) {
        String string2;
        Object object = null;
        String string3 = a9 != null ? (string2 = a9.t()) : null;
        String string4 = a9 != null ? (string2 = a9.o()) : null;
        if (a9 != null) {
            object = a9.c();
        }
        String string5 = object;
        String string6 = uGCVideoPlayInfo.getUgcVideoId();
        PendingIntent pendingIntent = this.h(a9, uGCVideoPlayInfo);
        object = new MediaItem(string3, "", string5, null, null, null, pendingIntent, null, string4, string6, null, null, null, null, 15544, null);
        return object;
    }

    private final PendingIntent h(go.a object, UGCVideoPlayInfo object2) {
        Object object3;
        Object object4 = new Object[]{};
        object4 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])object4);
        StringBuilder stringBuilder = new StringBuilder("oneroom://com.community.oneroom?type=");
        stringBuilder.append("/ugc_video/detail");
        String string2 = "&";
        stringBuilder.append(string2);
        stringBuilder.append("extra_resource_id");
        String string3 = "=";
        stringBuilder.append(string3);
        object2 = ((UGCVideoPlayInfo)object2).getUgcVideoId();
        stringBuilder.append((String)object2);
        stringBuilder.append(string2);
        stringBuilder.append("ugc_video_type");
        stringBuilder.append(string3);
        int n8 = 0;
        object2 = null;
        object3 = object != null && (object3 = ((go.a)object).u()) != null ? ((UGCVideo)object3).getCategory() : null;
        stringBuilder.append((String)object3);
        stringBuilder.append(string2);
        stringBuilder.append(string2);
        object3 = "id";
        stringBuilder.append((String)object3);
        stringBuilder.append(string3);
        object3 = object != null && (object3 = ((go.a)object).u()) != null ? ((UGCVideo)object3).getUgcVideoId() : null;
        stringBuilder.append((String)object3);
        stringBuilder.append(string2);
        stringBuilder.append(string2);
        object3 = "ops";
        stringBuilder.append((String)object3);
        stringBuilder.append(string3);
        object = object != null ? ((go.a)object).q() : null;
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        stringBuilder.append("extra_page_from");
        stringBuilder.append(string3);
        object = "media_notification";
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        if (object4 != null) {
            object = Utils.a();
            string2 = "getApp(...)";
            Intrinsics.g(object, string2);
            object = object4.a((Context)object);
            if (object != null) {
                n8 = 0x24000000;
                ((Intent)object).addFlags(n8);
                object2 = Uri.parse(stringBuilder.toString());
                ((Intent)object).setData((Uri)object2);
                object2 = object;
            }
        }
        object = Utils.a();
        int n9 = this.j();
        return PendingIntent.getActivity((Context)object, 0, (Intent)object2, n9);
    }

    private final int j() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private final void k(String string2, Function1 function1) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            n0 n02 = o0.a(y0.b());
            UGCVideoFloatManager$getPlayInfo$1 uGCVideoFloatManager$getPlayInfo$1 = new UGCVideoFloatManager$getPlayInfo$1(string2, function1, null);
            kotlinx.coroutines.i.d(n02, null, null, uGCVideoFloatManager$getPlayInfo$1, 3, null);
            return;
        }
        function1.invoke(null);
    }

    private final rv.a l() {
        return (rv.a)e.getValue();
    }

    private final UGCVideoDetailPlayDao m() {
        return (UGCVideoDetailPlayDao)d.getValue();
    }

    private final void n(a a9, go.a a10, UGCVideoPlayInfo uGCVideoPlayInfo) {
        Object object;
        Object object2;
        UGCVideoFloatManager uGCVideoFloatManager = this;
        a a11 = a9;
        Object object3 = (UGCVideoPlayStream)CollectionsKt.k0(uGCVideoPlayInfo.getResources());
        if (object3 == null) {
            return;
        }
        Object object4 = ((UGCVideoPlayStream)object3).getSignCookie();
        int n8 = object4.length();
        if (n8 > 0) {
            object4 = new LinkedHashMap();
            object2 = "cookie";
            object = ((UGCVideoPlayStream)object3).getSignCookie();
            object4.put(object2, object);
        } else {
            n8 = 0;
            object4 = null;
        }
        object2 = lg.a.a;
        object = uGCVideoPlayInfo.getUgcVideoId();
        Serializable serializable = new StringBuilder();
        serializable.append("stream-----getPlayInfoSuccess,\u5f00\u59cb\u64ad\u653e, se:");
        serializable.append((String)object);
        object = serializable.toString();
        boolean bl = true;
        String string2 = "VideoFloat";
        ((a$a)object2).c(string2, (String)object, bl);
        int n9 = ((UGCVideoPlayStream)object3).getUrl().hashCode();
        String string3 = String.valueOf(n9);
        String string4 = ((UGCVideoPlayStream)object3).getUrl();
        object = ((UGCVideoPlayStream)object3).getFormat();
        PlayMimeType playMimeType = uGCVideoFloatManager.i((String)object);
        object = a10;
        serializable = uGCVideoPlayInfo;
        MediaItem mediaItem = uGCVideoFloatManager.g(a10, uGCVideoPlayInfo);
        int n10 = 4;
        object2 = new e(string3, string4, 0, playMimeType, mediaItem, n10, null);
        ((e)object2).q((Map)object4);
        object4 = a9.v();
        if (object4 != null) {
            object = uGCVideoPlayInfo.getUgcVideoId();
            ((UGCVideo)object4).setUgcVideoId((String)object);
        }
        object3 = ((UGCVideoPlayStream)object3).getIdType();
        a11.K((String)object3);
        a11.F(0L);
        a9.f().reset();
        a9.f().setDataSource((e)object2);
        a9.f().prepare();
        a9.f().play();
    }

    private static final Unit r(go.a object, a object2, go.a a9, UGCVideoPlayInfo serializable) {
        if (serializable == null) {
            object2 = lg.a.a;
            int n8 = ((go.a)object).l();
            int n9 = ((go.a)object).e();
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("ugc-----playNext,nextSe:");
            ((StringBuilder)serializable).append(n8);
            ((StringBuilder)serializable).append(",nextEp:");
            ((StringBuilder)serializable).append(n9);
            ((StringBuilder)serializable).append(" \u4e0b\u4e00\u96c6\u6570\u636e\u4e3a\u7a7a\uff0c\u65e0\u6cd5\u64ad\u653e");
            object = ((StringBuilder)serializable).toString();
            ((a$a)object2).c("VideoFloat", (String)object, true);
            return Unit.a;
        }
        b.n((a)object2, a9, (UGCVideoPlayInfo)serializable);
        return Unit.a;
    }

    private final void t(a a9) {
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
        serializable = new UGCVideoFloatManager$saveHistoryInner$2(a9, null);
        kotlinx.coroutines.i.d((n0)object, null, null, (Function2)((Object)serializable), 3, null);
    }

    private static final rv.a v() {
        return (rv.a)zg.c.e.a().h(rv.a.class);
    }

    private static final UGCVideoDetailPlayDao w() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public final PlayMimeType i(String object) {
        boolean bl;
        Intrinsics.h(object, "format");
        Object object2 = Locale.ROOT;
        object = object.toUpperCase((Locale)object2);
        Intrinsics.g(object, "toUpperCase(...)");
        object2 = "DASH";
        boolean bl2 = Intrinsics.c(object, object2);
        object = bl2 ? PlayMimeType.DASH : ((bl = Intrinsics.c(object, object2 = "HLS")) ? PlayMimeType.HLS : PlayMimeType.DEFAULT);
        return object;
    }

    public void o() {
        this.a().clear();
    }

    public void p(a object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "VideoFloat";
        String string3 = "openDetail--1";
        a$a.f(a$a, string2, string3, false, n8, null);
        this.t((a)object);
        if (object != null && (object = ((a)object).v()) != null) {
            int n9 = 1;
            string2 = null;
            pv.b.b((UGCVideo)object, null, n9, null);
        }
    }

    public boolean q(a a9) {
        String string2;
        Object object;
        int n8;
        Object object2;
        go.a a10;
        int n9;
        Object object3;
        block8: {
            int n10;
            block7: {
                int n11;
                int n12;
                Iterator<Object> iterator;
                block6: {
                    iterator = this.a().iterator();
                    object3 = null;
                    n9 = 0;
                    a10 = null;
                    while ((n10 = iterator.hasNext()) != 0) {
                        object2 = (go.a)iterator.next();
                        if (a9 == null || (n10 = ((go.a)object2).e()) != (n12 = a9.c())) {
                            ++n9;
                            continue;
                        }
                        break block6;
                    }
                    n9 = -1;
                }
                iterator = ((Iterable)this.a()).iterator();
                do {
                    n10 = iterator.hasNext() ? 1 : 0;
                    n12 = 0;
                    string2 = null;
                    if (n10 == 0) break block7;
                    object = object2 = iterator.next();
                    object = (go.a)object2;
                } while (a9 == null || (n8 = ((go.a)object).e()) != (n11 = a9.c()));
                break block8;
            }
            n10 = 0;
            object2 = null;
        }
        object2 = (go.a)object2;
        int n13 = 1;
        object = this.a();
        n8 = object.size();
        if ((n9 += n13) < n8) {
            a10 = (go.a)this.a().get(n9);
            object = lg.a.a;
            String string3 = a10.p();
            int n14 = a10.l();
            int n15 = a10.e();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "ugc-----playNext, name:";
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            stringBuilder.append(",nextSe:");
            stringBuilder.append(n14);
            stringBuilder.append(",nextEp:");
            stringBuilder.append(n15);
            string3 = stringBuilder.toString();
            String string5 = "VideoFloat";
            ((a$a)object).c(string5, string3, n13 != 0);
            if (a9 == null) {
                return false;
            }
            object3 = a9.v();
            if (object3 != null) {
                string2 = ((UGCVideo)object3).getUgcVideoId();
            }
            object3 = new k(a10, a9, (go.a)object2);
            this.k(string2, (Function1)object3);
            return n13 != 0;
        }
        return false;
    }

    public void s(a a9) {
        this.t(a9);
    }

    public void u(List collection) {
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

