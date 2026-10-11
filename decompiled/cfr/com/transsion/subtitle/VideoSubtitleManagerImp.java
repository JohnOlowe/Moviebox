/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle.VideoSubtitleManagerImp$a;
import com.transsion.subtitle.VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1;
import com.transsion.subtitle.VideoSubtitleManagerImp$checkStreamSubtitle$1$1;
import com.transsion.subtitle.VideoSubtitleManagerImp$checkUGCVideoSubtitle$1$1;
import com.transsion.subtitle.VideoSubtitleManagerImp$getSubtitleList$1;
import com.transsion.subtitle.VideoSubtitleManagerImp$initOldSubtitleMoveDB$1;
import com.transsion.subtitle.VideoSubtitleManagerImp$resDownloadListener$1;
import com.transsion.subtitle.h;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle.i;
import com.transsion.subtitle.j;
import com.transsion.subtitle.k;
import com.transsion.subtitle.l;
import com.transsion.subtitle.m;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.bean.SubtitleAppType;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import hu.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.s0;
import lj.v0;

public final class VideoSubtitleManagerImp
implements h {
    public static final VideoSubtitleManagerImp$a g;
    private final Lazy b;
    private Set c;
    private final String d;
    private final n0 e;
    private final VideoSubtitleManagerImp$resDownloadListener$1 f;

    static {
        VideoSubtitleManagerImp$a videoSubtitleManagerImp$a;
        g = videoSubtitleManagerImp$a = new VideoSubtitleManagerImp$a(null);
    }

    public VideoSubtitleManagerImp() {
        Object object = new j();
        this.b = object = LazyKt.b((Function0)object);
        object = new CopyOnWriteArraySet();
        this.c = object;
        this.d = object = VideoSubtitleManagerImp.class.getSimpleName();
        this.e = object = o0.a(y0.c());
        this.f = object = new VideoSubtitleManagerImp$resDownloadListener$1(this);
    }

    private final v0 A() {
        return (v0)this.b.getValue();
    }

    private static final String B() {
        return com.transsion.baselib.report.launch.b.a.b().getString("k_language_short_name", null);
    }

    private final void C() {
        Object object = com.transsion.baselib.report.launch.b.a.b();
        Object object2 = "subtitle_old_db_move";
        String string2 = null;
        boolean bl = ((MMKV)object).getBoolean((String)object2, false);
        if (bl) {
            object = lg.a.a;
            object2 = com.transsion.baselib.report.a.a.a();
            string2 = this.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" \u8f6c\u79fb\u6570\u636e\u5e93, \u5df2\u8f6c\u79fb\u8fc7\uff0c\u4e0d\u518d\u5904\u7406");
            string2 = stringBuilder.toString();
            ((a$a)object).c((String)object2, string2, true);
            return;
        }
        object2 = o0.a(y0.b());
        VideoSubtitleManagerImp$initOldSubtitleMoveDB$1 videoSubtitleManagerImp$initOldSubtitleMoveDB$1 = new VideoSubtitleManagerImp$initOldSubtitleMoveDB$1(this, null);
        kotlinx.coroutines.i.d((n0)object2, null, null, videoSubtitleManagerImp$initOldSubtitleMoveDB$1, 3, null);
    }

    private static final v0 D() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).z1();
    }

    public static /* synthetic */ String k() {
        return VideoSubtitleManagerImp.B();
    }

    public static /* synthetic */ v0 l() {
        return VideoSubtitleManagerImp.D();
    }

    public static /* synthetic */ Unit m(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        return VideoSubtitleManagerImp.z(videoSubtitleManagerImp, function1, downloadBean, bl);
    }

    public static /* synthetic */ Unit n(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        return VideoSubtitleManagerImp.x(videoSubtitleManagerImp, function1, downloadBean, bl);
    }

    public static /* synthetic */ Unit o(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        return VideoSubtitleManagerImp.v(videoSubtitleManagerImp, function1, downloadBean, bl);
    }

    public static final /* synthetic */ String p(VideoSubtitleManagerImp videoSubtitleManagerImp) {
        return videoSubtitleManagerImp.d;
    }

    public static final /* synthetic */ v0 q(VideoSubtitleManagerImp videoSubtitleManagerImp) {
        return videoSubtitleManagerImp.A();
    }

    public static final /* synthetic */ Set r(VideoSubtitleManagerImp videoSubtitleManagerImp) {
        return videoSubtitleManagerImp.c;
    }

    private final void s(DownloadBean object, Function1 object2) {
        boolean bl = ((DownloadBean)object).isVideo();
        if (bl && !(bl = ((DownloadBean)object).isMusic())) {
            Object object3 = nh.m.a;
            bl = ((nh.m)object3).e();
            if (!bl) {
                object = lg.a.a;
                object2 = com.transsion.baselib.report.a.a.a();
                object3 = this.d;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object3);
                stringBuilder.append(" checkDownloadSubtitle ,\u65e0\u7f51\u7edc\u4e0d\u505a\u68c0\u6d4b");
                object3 = stringBuilder.toString();
                ((a$a)object).x((String)object2, (String)object3, true);
                return;
            }
            bl = ((DownloadBean)object).isUGCVideo();
            if (bl) {
                this.y((DownloadBean)object, (Function1)object2);
            } else {
                bl = ((DownloadBean)object).isStream();
                if (bl) {
                    this.w((DownloadBean)object, (Function1)object2);
                } else {
                    this.u((DownloadBean)object, (Function1)object2);
                }
            }
        }
    }

    static /* synthetic */ void t(VideoSubtitleManagerImp videoSubtitleManagerImp, DownloadBean downloadBean, Function1 function1, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function1 = null;
        }
        videoSubtitleManagerImp.s(downloadBean, function1);
    }

    private final void u(DownloadBean downloadBean, Function1 function1) {
        int n8;
        VideoSubtitleManagerImp videoSubtitleManagerImp = this;
        Function1 function12 = function1;
        Object object = downloadBean.getResourceId();
        if (object != null && (n8 = object.length()) != 0) {
            object = downloadBean.getResourceId();
            if (object != null) {
                object = StringsKt.x((String)object);
            } else {
                n8 = 0;
                object = null;
            }
            if (object == null) {
                a$a a$a = lg.a.a;
                String string2 = com.transsion.baselib.report.a.a.a();
                object = videoSubtitleManagerImp.d;
                CharSequence charSequence = new StringBuilder();
                charSequence.append((String)object);
                object = " checkDownloadSubtitleNormal ,resourceId is abnormal";
                charSequence.append((String)object);
                charSequence = charSequence.toString();
                int n9 = 4;
                Object var11_15 = null;
                Object var12_17 = null;
                a$a.z(a$a, string2, (String)charSequence, false, n9, null);
                if (function12 != null) {
                    object = Boolean.FALSE;
                    function12.invoke(object);
                }
                return;
            }
            object = lg.a.a;
            Object object2 = com.transsion.baselib.report.a.a.a();
            String string3 = videoSubtitleManagerImp.d;
            String string4 = downloadBean.getName();
            String string5 = downloadBean.getSubjectId();
            String string6 = downloadBean.getSubtitleResId();
            String string7 = downloadBean.getResourceId();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" checkDownloadSubtitleNormal, name = ");
            stringBuilder.append(string4);
            stringBuilder.append(" subjectId:");
            stringBuilder.append(string5);
            stringBuilder.append(" subtitleResId:");
            stringBuilder.append(string6);
            stringBuilder.append(" resourceId:");
            stringBuilder.append(string7);
            string3 = stringBuilder.toString();
            boolean bl = true;
            ((a$a)object).c((String)object2, string3, bl);
            n8 = downloadBean.isOutside() ? 1 : 0;
            if (n8 != 0) {
                downloadBean.getPostIdNotNull();
            } else {
                object = downloadBean.getPostId();
                if (object == null) {
                    downloadBean.getResourceId();
                }
            }
            object2 = SubtitleDownloadManager.a;
            string3 = downloadBean.getSubjectId();
            string4 = downloadBean.getSubtitleResId();
            string5 = downloadBean.getResourceId();
            string7 = downloadBean.getSubjectName();
            int n10 = downloadBean.getEpse();
            int n11 = downloadBean.getEp();
            int n12 = downloadBean.getSe();
            String string8 = downloadBean.getOps();
            object = downloadBean;
            l l8 = new l(videoSubtitleManagerImp, function12, downloadBean);
            ((SubtitleDownloadManager)object2).e(string3, string4, string5, null, string7, 1, n10, n11, n12, string8, l8);
            return;
        }
        a$a a$a = lg.a.a;
        String string9 = com.transsion.baselib.report.a.a.a();
        object = videoSubtitleManagerImp.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        object = " checkDownloadSubtitleNormal fail\uff0c has no resourceId";
        stringBuilder.append((String)object);
        String string10 = stringBuilder.toString();
        int n13 = 4;
        a$a.f(a$a, string9, string10, false, n13, null);
        if (function12 != null) {
            object = Boolean.FALSE;
            function12.invoke(object);
        }
    }

    private static final Unit v(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        n0 n02 = videoSubtitleManagerImp.e;
        VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1 videoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1 = new VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1(function1, bl, videoSubtitleManagerImp, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, videoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1, 3, null);
        return Unit.a;
    }

    private final void w(DownloadBean downloadBean, Function1 function1) {
        int n8;
        VideoSubtitleManagerImp videoSubtitleManagerImp = this;
        Function1 function12 = function1;
        Object object = downloadBean.getResourceId();
        if (object != null && (n8 = object.length()) != 0) {
            object = downloadBean.getResourceId();
            if (object != null) {
                object = StringsKt.x((String)object);
            } else {
                n8 = 0;
                object = null;
            }
            if (object == null) {
                a$a a$a = lg.a.a;
                String string2 = com.transsion.baselib.report.a.a.a();
                object = videoSubtitleManagerImp.d;
                CharSequence charSequence = new StringBuilder();
                charSequence.append((String)object);
                object = " checkStreamSubtitle ,resourceId is abnormal";
                charSequence.append((String)object);
                charSequence = charSequence.toString();
                int n9 = 4;
                Object var11_15 = null;
                Object var12_17 = null;
                a$a.z(a$a, string2, (String)charSequence, false, n9, null);
                if (function12 != null) {
                    object = Boolean.FALSE;
                    function12.invoke(object);
                }
                return;
            }
            object = lg.a.a;
            Object object2 = com.transsion.baselib.report.a.a.a();
            String string3 = videoSubtitleManagerImp.d;
            String string4 = downloadBean.getName();
            Object object3 = downloadBean.getSubjectId();
            String string5 = downloadBean.getSubtitleResId();
            String string6 = downloadBean.getResourceId();
            CharSequence charSequence = new StringBuilder();
            charSequence.append(string3);
            charSequence.append(" checkStreamSubtitle, name = ");
            charSequence.append(string4);
            charSequence.append(" subjectId:");
            charSequence.append((String)object3);
            charSequence.append(" subtitleResId:");
            charSequence.append(string5);
            charSequence.append(" resourceId:");
            charSequence.append(string6);
            string3 = charSequence.toString();
            ((a$a)object).c((String)object2, string3, true);
            object3 = SubtitleDownloadManager.a;
            string5 = downloadBean.getSubjectId();
            string6 = downloadBean.getSubtitleResId();
            charSequence = downloadBean.getResourceId();
            String string7 = downloadBean.getSubjectName();
            int n10 = downloadBean.getEpse();
            int n11 = downloadBean.getEp();
            int n12 = downloadBean.getSe();
            String string8 = downloadBean.getOps();
            object2 = downloadBean;
            Object object4 = object = new m(videoSubtitleManagerImp, function12, downloadBean);
            ((SubtitleDownloadManager)object3).e(string5, string6, (String)charSequence, null, string7, 2, n10, n11, n12, string8, (Function1)object);
            return;
        }
        a$a a$a = lg.a.a;
        String string9 = com.transsion.baselib.report.a.a.a();
        object = videoSubtitleManagerImp.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        object = " checkStreamSubtitle fail\uff0c has no resourceId";
        stringBuilder.append((String)object);
        String string10 = stringBuilder.toString();
        int n13 = 4;
        a$a.f(a$a, string9, string10, false, n13, null);
        if (function12 != null) {
            object = Boolean.FALSE;
            function12.invoke(object);
        }
    }

    private static final Unit x(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        n0 n02 = videoSubtitleManagerImp.e;
        VideoSubtitleManagerImp$checkStreamSubtitle$1$1 videoSubtitleManagerImp$checkStreamSubtitle$1$1 = new VideoSubtitleManagerImp$checkStreamSubtitle$1$1(function1, bl, videoSubtitleManagerImp, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, videoSubtitleManagerImp$checkStreamSubtitle$1$1, 3, null);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void y(DownloadBean downloadBean, Function1 function1) {
        int n8;
        VideoSubtitleManagerImp videoSubtitleManagerImp = this;
        Function1 function12 = function1;
        Object object = downloadBean.getUgcVideoId();
        if (object != null && (n8 = object.length()) != 0) {
            String string2 = downloadBean.getResourceId();
            if (string2 != null && (n8 = string2.length()) != 0) {
                object = downloadBean.getSubtitleIdType();
                if (object == null) {
                    n8 = downloadBean.isStream() ? 1 : 0;
                    object = n8 != 0 ? "StreamId" : "ResourceId";
                }
                String string3 = object;
                object = lg.a.a;
                Object object2 = com.transsion.baselib.report.a.a.a();
                String string4 = videoSubtitleManagerImp.d;
                String string5 = downloadBean.getName();
                String string6 = downloadBean.getUgcVideoId();
                String string7 = downloadBean.getUgcVideoCollectionId();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4);
                stringBuilder.append(" checkUGCVideoSubtitle, name = ");
                stringBuilder.append(string5);
                stringBuilder.append(" ugcVideoId:");
                stringBuilder.append(string6);
                stringBuilder.append(" collectionId:");
                stringBuilder.append(string7);
                stringBuilder.append(" videoResourceId:");
                stringBuilder.append(string2);
                stringBuilder.append(" idType:");
                stringBuilder.append(string3);
                string4 = stringBuilder.toString();
                ((a$a)object).c((String)object2, string4, true);
                object2 = SubtitleDownloadManager.a;
                string4 = downloadBean.getSubjectId();
                String string8 = downloadBean.getSubtitleResId();
                string6 = downloadBean.getUgcVideoId();
                string7 = downloadBean.getUgcVideoCollectionId();
                String string9 = downloadBean.getOps();
                object = downloadBean;
                k k8 = new k(videoSubtitleManagerImp, function12, downloadBean);
                ((SubtitleDownloadManager)object2).f(string4, string8, string2, string6, string7, string9, string3, k8);
                return;
            }
            a$a a$a = lg.a.a;
            String string10 = com.transsion.baselib.report.a.a.a();
            object = videoSubtitleManagerImp.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            object = " checkUGCVideoSubtitle fail\uff0cUGC\u89c6\u9891\u7f3a\u5c11resourceId\uff08videoResourceId\uff09";
            stringBuilder.append((String)object);
            String string11 = stringBuilder.toString();
            int n9 = 4;
            a$a.f(a$a, string10, string11, false, n9, null);
            if (function12 != null) {
                object = Boolean.FALSE;
                function12.invoke(object);
            }
            return;
        }
        a$a a$a = lg.a.a;
        String string12 = com.transsion.baselib.report.a.a.a();
        object = videoSubtitleManagerImp.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        object = " checkUGCVideoSubtitle fail\uff0cUGC\u89c6\u9891\u7f3a\u5c11ugcVideoId";
        stringBuilder.append((String)object);
        String string13 = stringBuilder.toString();
        int n10 = 4;
        Object var13_21 = null;
        Object var7_8 = null;
        a$a.f(a$a, string12, string13, false, n10, null);
        if (function12 != null) {
            object = Boolean.FALSE;
            function12.invoke(object);
        }
    }

    private static final Unit z(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        n0 n02 = videoSubtitleManagerImp.e;
        VideoSubtitleManagerImp$checkUGCVideoSubtitle$1$1 videoSubtitleManagerImp$checkUGCVideoSubtitle$1$1 = new VideoSubtitleManagerImp$checkUGCVideoSubtitle$1$1(function1, bl, videoSubtitleManagerImp, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, videoSubtitleManagerImp$checkUGCVideoSubtitle$1$1, 3, null);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public Object a(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof VideoSubtitleManagerImp$getSubtitleList$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (VideoSubtitleManagerImp$getSubtitleList$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new VideoSubtitleManagerImp$getSubtitleList$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (List)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = new ArrayList();
            var9_9 = SubtitleDownloadManager.a;
            var4_4.L$0 = var2_2;
            var4_4.label = var7_7;
            var1_1 = var9_9.j((String)var1_1, (Continuation)var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
            var10_10 = var2_2;
            var2_2 = var1_1;
            var1_1 = var10_10;
        }
        var2_2 = (List)var2_2;
        if (var2_2 != null) {
            var2_2 = ((Iterable)var2_2).iterator();
            while (var3_3 = var2_2.hasNext()) {
                var4_4 = (SubtitleDownloadTable)var2_2.next();
                var8_8 = new eu.a((SubtitleDownloadTable)var4_4);
                var1_1.add(var8_8);
            }
        }
        return var1_1;
    }

    public void b(a a9) {
        Intrinsics.h(a9, "listener");
        SubtitleDownloadManager.a.b(a9);
    }

    public void c(a a9) {
        Intrinsics.h(a9, "listener");
        SubtitleDownloadManager.a.s(a9);
    }

    public void d(c c9) {
        Intrinsics.h(c9, "listener");
        this.c.add(c9);
    }

    public void destroy() {
    }

    public void e(DownloadBean downloadBean, Function1 function1) {
        Intrinsics.h(downloadBean, "bean");
        this.s(downloadBean, function1);
    }

    public void f(c c9) {
        Intrinsics.h(c9, "listener");
        this.c.remove(c9);
    }

    public void g(eu.a a9) {
        boolean bl;
        Intrinsics.h(a9, "bean");
        Iterator iterator = ((Iterable)this.c).iterator();
        while (bl = iterator.hasNext()) {
            c c9 = (c)iterator.next();
            c9.g(a9);
        }
    }

    public void h(eu.a object) {
        Intrinsics.h(object, "bean");
        SubtitleDownloadManager subtitleDownloadManager = SubtitleDownloadManager.a;
        object = ((eu.a)object).b();
        subtitleDownloadManager.d((SubtitleDownloadTable)object);
    }

    public void i(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        a$a a$a = lg.a.a;
        String string2 = com.transsion.baselib.report.a.a.a();
        String string3 = this.d;
        String string4 = downloadBean.getSubjectId();
        String string5 = downloadBean.getSubtitleResId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" \u6253\u5f00\u5b57\u5e55\u5f39\u7a97\u68c0\u6d4b\u5b57\u5e55\uff0csubjectId:");
        stringBuilder.append(string4);
        stringBuilder.append(" subtitleResId:");
        stringBuilder.append(string5);
        string3 = stringBuilder.toString();
        a$a.c(string2, string3, true);
        VideoSubtitleManagerImp.t(this, downloadBean, null, 2, null);
    }

    public void init() {
        SubtitleSearchHelper.c.a().j();
        Object object = SubtitleDownloadManager.a;
        Object object2 = new i();
        ((SubtitleDownloadManager)object).l((Function0)object2);
        object2 = SubtitleAppType.MB;
        ((SubtitleDownloadManager)object).k((SubtitleAppType)((Object)object2));
        object = p.a;
        object2 = Utils.a();
        object = ((p$a)object).a((Context)object2);
        object2 = this.f;
        object.F((s0)object2);
        this.C();
    }

    public void j(eu.a object) {
        Intrinsics.h(object, "bean");
        SubtitleDownloadManager subtitleDownloadManager = SubtitleDownloadManager.a;
        object = ((eu.a)object).b();
        subtitleDownloadManager.d((SubtitleDownloadTable)object);
    }

    public void reset() {
    }
}

