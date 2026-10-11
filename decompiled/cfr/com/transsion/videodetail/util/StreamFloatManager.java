/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.util;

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
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.push.api.IPushProvider;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.util.StreamFloatManager$getPlayInfo$1;
import com.transsion.videodetail.util.StreamFloatManager$saveHistoryInner$2;
import com.transsion.videodetail.util.a;
import com.transsion.videodetail.util.b;
import com.transsion.videodetail.util.c;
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
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class StreamFloatManager
extends com.transsion.videofloat.manager.b {
    public static final StreamFloatManager b;
    private static Map c;
    private static final Lazy d;
    private static final Lazy e;

    static {
        Object object = new StreamFloatManager();
        b = object;
        object = new LinkedHashMap();
        c = object;
        object = new a();
        d = LazyKt.b((Function0)object);
        object = new b();
        e = LazyKt.b((Function0)object);
    }

    private StreamFloatManager() {
    }

    public static /* synthetic */ com.transsion.videodetail.b b() {
        return StreamFloatManager.w();
    }

    public static /* synthetic */ VideoDetailPlayDao c() {
        return StreamFloatManager.x();
    }

    public static /* synthetic */ Unit d(go.a a9, px.a a10, go.a a11, VideoDetailStreamList videoDetailStreamList) {
        return StreamFloatManager.s(a9, a10, a11, videoDetailStreamList);
    }

    public static final /* synthetic */ com.transsion.videodetail.b e(StreamFloatManager streamFloatManager) {
        return streamFloatManager.m();
    }

    public static final /* synthetic */ VideoDetailPlayDao f(StreamFloatManager streamFloatManager) {
        return streamFloatManager.n();
    }

    private final MediaItem h(go.a a9, VideoDetailStream videoDetailStream, int n8, int n9) {
        String string2;
        String string3;
        Object object;
        Object object2 = a9;
        String string4 = null;
        if (a9 != null) {
            object = a9.t();
            string3 = object;
        } else {
            string3 = null;
        }
        if (object2 != null) {
            object = a9.o();
            string2 = object;
        } else {
            string2 = null;
        }
        if (object2 != null) {
            string4 = a9.c();
        }
        String string5 = string4;
        String string6 = videoDetailStream.getId();
        string4 = videoDetailStream.getId();
        object = this;
        PendingIntent pendingIntent = this.i((go.a)object2, string4, n8, n9);
        object2 = new MediaItem(string3, "", string5, null, null, null, pendingIntent, null, string2, string6, null, null, null, null, 15544, null);
        return object2;
    }

    private final PendingIntent i(go.a object, String object2, int n8, int n9) {
        Object object3 = new Object[]{};
        object3 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])object3);
        StringBuilder stringBuilder = new StringBuilder("oneroom://com.community.oneroom?type=");
        stringBuilder.append("/playvideo/detail");
        String string2 = "&";
        stringBuilder.append(string2);
        stringBuilder.append("extra_resource_id");
        String string3 = "=";
        stringBuilder.append(string3);
        stringBuilder.append((String)object2);
        stringBuilder.append(string2);
        stringBuilder.append("subject_type");
        stringBuilder.append(string3);
        int n10 = 0;
        object2 = null;
        Object object4 = object != null ? ((go.a)object).r() : null;
        stringBuilder.append(object4);
        stringBuilder.append(string2);
        stringBuilder.append(string2);
        object4 = "season";
        stringBuilder.append((String)object4);
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append(string2);
        stringBuilder.append(string2);
        stringBuilder.append("episode");
        stringBuilder.append(string3);
        stringBuilder.append(n9);
        stringBuilder.append(string2);
        stringBuilder.append(string2);
        String string4 = "id";
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        if (object != null) {
            string4 = ((go.a)object).o();
        } else {
            n8 = 0;
            string4 = null;
        }
        stringBuilder.append(string4);
        stringBuilder.append(string2);
        stringBuilder.append(string2);
        string4 = "ops";
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        object = object != null ? ((go.a)object).q() : null;
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        stringBuilder.append("extra_page_from");
        stringBuilder.append(string3);
        object = "media_notification";
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        if (object3 != null) {
            object = Utils.a();
            string4 = "getApp(...)";
            Intrinsics.g(object, string4);
            object = object3.a((Context)object);
            if (object != null) {
                n10 = 0x24000000;
                ((Intent)object).addFlags(n10);
                object2 = Uri.parse(stringBuilder.toString());
                ((Intent)object).setData((Uri)object2);
                object2 = object;
            }
        }
        object = Utils.a();
        n8 = this.k();
        return PendingIntent.getActivity((Context)object, 0, (Intent)object2, n8);
    }

    private final PlayMimeType j(String object) {
        boolean bl;
        Object object2 = Locale.ROOT;
        object = object.toUpperCase((Locale)object2);
        Intrinsics.g(object, "toUpperCase(...)");
        object2 = "DASH";
        boolean bl2 = Intrinsics.c(object, object2);
        object = bl2 ? PlayMimeType.DASH : ((bl = Intrinsics.c(object, object2 = "HLS")) ? PlayMimeType.HLS : PlayMimeType.DEFAULT);
        return object;
    }

    private final int k() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private final void l(String string2, int n8, int n9, Function1 function1) {
        n0 n02 = o0.a(y0.b());
        StreamFloatManager$getPlayInfo$1 streamFloatManager$getPlayInfo$1 = new StreamFloatManager$getPlayInfo$1(string2, n8, n9, function1, null);
        i.d(n02, null, null, streamFloatManager$getPlayInfo$1, 3, null);
    }

    private final com.transsion.videodetail.b m() {
        return (com.transsion.videodetail.b)e.getValue();
    }

    private final VideoDetailPlayDao n() {
        return (VideoDetailPlayDao)d.getValue();
    }

    private final void o(px.a a9, go.a a10, int n8, int n9, VideoDetailStreamList videoDetailStreamList) {
        Object object;
        Object object2;
        StreamFloatManager streamFloatManager = this;
        px.a a11 = a9;
        int n10 = n8;
        int n11 = n9;
        Object object3 = (VideoDetailStream)CollectionsKt.k0(videoDetailStreamList.getStreams());
        if (object3 == null) {
            return;
        }
        Object object4 = ((VideoDetailStream)object3).getFormat();
        boolean bl = Intrinsics.c(object4, "DEFAULT");
        LinkedHashMap<Object, Object> linkedHashMap = null;
        boolean bl2 = true;
        if (bl || (bl = Intrinsics.c(object4 = ((VideoDetailStream)object3).getFormat(), object2 = "HLS")) && (bl = (object4 = videoDetailStreamList.getStreams()).size()) > bl2) {
            block5: {
                boolean bl3;
                object4 = ((Iterable)videoDetailStreamList.getStreams()).iterator();
                while (bl3 = object4.hasNext()) {
                    object2 = object4.next();
                    String string2 = object2;
                    string2 = ((VideoDetailStream)object2).getResolutions();
                    boolean bl4 = Intrinsics.c(string2, object = a9.o());
                    if (!bl4) continue;
                    break block5;
                }
                bl3 = false;
                object2 = null;
            }
            object2 = (VideoDetailStream)object2;
            if (object2 != null) {
                object3 = object2;
            }
        }
        if ((bl = (object4 = ((VideoDetailStream)object3).getSignCookie()).length()) > false) {
            linkedHashMap = new LinkedHashMap<Object, Object>();
            object4 = "cookie";
            object2 = ((VideoDetailStream)object3).getSignCookie();
            linkedHashMap.put(object4, object2);
        }
        object4 = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("stream-----getPlayInfoSuccess,\u5f00\u59cb\u64ad\u653e, se:");
        ((StringBuilder)object2).append(n10);
        ((StringBuilder)object2).append(",ep:");
        ((StringBuilder)object2).append(n11);
        object2 = ((StringBuilder)object2).toString();
        ((a$a)object4).c("VideoFloat", (String)object2, bl2);
        String string3 = String.valueOf(((VideoDetailStream)object3).getUrl().hashCode());
        String string4 = ((VideoDetailStream)object3).getUrl();
        Object object5 = ((VideoDetailStream)object3).getFormat();
        PlayMimeType playMimeType = streamFloatManager.j((String)object5);
        object5 = a10;
        MediaItem mediaItem = streamFloatManager.h(a10, (VideoDetailStream)object3, n10, n11);
        object = object4;
        object4 = new e(string3, string4, 0, playMimeType, mediaItem, 4, null);
        ((e)object4).q(linkedHashMap);
        a11.z(n11);
        a11.H(n10);
        a11.F(0L);
        a9.f().reset();
        a9.f().setDataSource((e)object4);
        a9.f().prepare();
        a9.f().play();
    }

    private static final Unit s(go.a object, px.a object2, go.a a9, VideoDetailStreamList serializable) {
        if (serializable == null) {
            object2 = lg.a.a;
            int n8 = ((go.a)object).l();
            int n9 = ((go.a)object).e();
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("stream-----playNext,nextSe:");
            ((StringBuilder)serializable).append(n8);
            ((StringBuilder)serializable).append(",nextEp:");
            ((StringBuilder)serializable).append(n9);
            ((StringBuilder)serializable).append(" \u4e0b\u4e00\u96c6\u6570\u636e\u4e3a\u7a7a\uff0c\u65e0\u6cd5\u64ad\u653e");
            object = ((StringBuilder)serializable).toString();
            ((a$a)object2).c("VideoFloat", (String)object, true);
            return Unit.a;
        }
        StreamFloatManager streamFloatManager = b;
        int n10 = ((go.a)object).l();
        int n11 = ((go.a)object).e();
        streamFloatManager.o((px.a)object2, a9, n10, n11, (VideoDetailStreamList)serializable);
        return Unit.a;
    }

    private final void u(px.a a9) {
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
        serializable = new StreamFloatManager$saveHistoryInner$2(a9, null);
        i.d((n0)object, null, null, (Function2)((Object)serializable), 3, null);
    }

    private static final com.transsion.videodetail.b w() {
        return (com.transsion.videodetail.b)zg.c.e.a().h(com.transsion.videodetail.b.class);
    }

    private static final VideoDetailPlayDao x() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public final Long g(String string2) {
        Intrinsics.h(string2, "key");
        return (Long)c.remove(string2);
    }

    public void p() {
        this.a().clear();
    }

    public void q(px.a object) {
        int n8;
        a$a a$a = lg.a.a;
        int n9 = 4;
        String string2 = "openDetail--1";
        int n10 = 0;
        String string3 = null;
        Object object2 = a$a;
        a$a.f(a$a, "VideoFloat", string2, false, n9, null);
        this.u((px.a)object);
        StringBuilder stringBuilder = new StringBuilder("oneroom://com.community.oneroom?type=/playvideo/detail");
        object2 = "&";
        stringBuilder.append((String)object2);
        stringBuilder.append("id");
        String string4 = "=";
        stringBuilder.append(string4);
        if (object != null) {
            string2 = ((px.a)object).r();
        } else {
            n8 = 0;
            string2 = null;
        }
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        stringBuilder.append("season");
        stringBuilder.append(string4);
        n8 = 0;
        string2 = null;
        if (object != null) {
            n10 = ((px.a)object).q();
        } else {
            n10 = 0;
            string3 = null;
        }
        stringBuilder.append(n10);
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object2);
        string3 = "episode";
        stringBuilder.append(string3);
        stringBuilder.append(string4);
        if (object != null) {
            n8 = ((px.a)object).c();
        }
        stringBuilder.append(n8);
        stringBuilder.append((String)object2);
        object2 = a$a;
        a$a.f(a$a, "VideoFloat", "openDetail--end", false, 4, null);
        object = new Intent("android.intent.action.VIEW");
        object2 = Uri.parse(stringBuilder.toString());
        ((Intent)object).setData((Uri)object2);
        ((Intent)object).setFlags(0x10000000);
        ((Context)Utils.a()).startActivity((Intent)object);
    }

    public boolean r(px.a a9) {
        int n8;
        Object object;
        int n9;
        Object object2;
        go.a a10;
        int n10;
        String string2;
        block6: {
            int n11;
            Iterator<Object> iterator;
            block5: {
                iterator = this.a().iterator();
                string2 = null;
                n10 = 0;
                a10 = null;
                while ((n11 = iterator.hasNext()) != 0) {
                    object2 = (go.a)iterator.next();
                    if (a9 == null || (n11 = ((go.a)object2).e()) != (n9 = a9.c())) {
                        ++n10;
                        continue;
                    }
                    break block5;
                }
                n10 = -1;
            }
            iterator = ((Iterable)this.a()).iterator();
            while ((n11 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = object2 = iterator.next();
                object = (go.a)object2;
                if (a9 == null || (n9 = ((go.a)object).e()) != (n8 = a9.c())) continue;
                break block6;
            }
            n11 = 0;
            object2 = null;
        }
        object2 = (go.a)object2;
        int n12 = 1;
        object = this.a();
        n9 = object.size();
        if ((n10 += n12) < n9) {
            a10 = (go.a)this.a().get(n10);
            object = lg.a.a;
            String string3 = a10.p();
            int n13 = a10.l();
            int n14 = a10.e();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "stream-----playNext, name:";
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            stringBuilder.append(",nextSe:");
            stringBuilder.append(n13);
            stringBuilder.append(",nextEp:");
            stringBuilder.append(n14);
            string3 = stringBuilder.toString();
            Object object3 = "VideoFloat";
            ((a$a)object).c((String)object3, string3, n12 != 0);
            if (a9 == null) {
                return false;
            }
            string2 = a9.r();
            n9 = a10.l();
            n8 = a10.e();
            object3 = new c(a10, a9, (go.a)object2);
            this.l(string2, n9, n8, (Function1)object3);
            return n12 != 0;
        }
        return false;
    }

    public void t(px.a a9) {
        this.u(a9);
    }

    public void v(List collection) {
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

