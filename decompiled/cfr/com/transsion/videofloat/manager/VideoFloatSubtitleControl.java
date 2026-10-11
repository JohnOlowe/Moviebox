/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.app.Application;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle.helper.e;
import com.transsion.videofloat.manager.VideoFloatSubtitleControl$a;
import com.transsion.videofloat.manager.VideoFloatSubtitleControl$initSubtitle$2;
import com.transsion.videofloat.manager.j;
import com.transsion.videofloat.manager.k;
import i5.a;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.c;

public final class VideoFloatSubtitleControl {
    private final SimpleSubtitleView a;
    private final px.a b;
    private final String c;
    private boolean d;
    private long e;
    private float f;
    private final Lazy g;
    private final Lazy h;

    public VideoFloatSubtitleControl(SimpleSubtitleView object, px.a a9) {
        Intrinsics.h(object, "subtitleView");
        Intrinsics.h(a9, "floatBean");
        this.a = object;
        this.b = a9;
        this.c = "VideoFloatSubtitle";
        this.d = true;
        this.f = 1.0f;
        object = new j();
        this.g = object = LazyKt.b((Function0)object);
        object = new k();
        this.h = object = LazyKt.b((Function0)object);
        this.o();
    }

    public static /* synthetic */ c a() {
        return VideoFloatSubtitleControl.i();
    }

    public static /* synthetic */ VideoDetailPlayDao b() {
        return VideoFloatSubtitleControl.x();
    }

    public static final /* synthetic */ c c(VideoFloatSubtitleControl videoFloatSubtitleControl) {
        return videoFloatSubtitleControl.j();
    }

    public static final /* synthetic */ px.a d(VideoFloatSubtitleControl videoFloatSubtitleControl) {
        return videoFloatSubtitleControl.b;
    }

    public static final /* synthetic */ String e(VideoFloatSubtitleControl videoFloatSubtitleControl) {
        return videoFloatSubtitleControl.c;
    }

    public static final /* synthetic */ VideoDetailPlayDao f(VideoFloatSubtitleControl videoFloatSubtitleControl) {
        return videoFloatSubtitleControl.l();
    }

    public static final /* synthetic */ void g(VideoFloatSubtitleControl videoFloatSubtitleControl, String string2, List list2) {
        videoFloatSubtitleControl.n(string2, list2);
    }

    public static final /* synthetic */ void h(VideoFloatSubtitleControl videoFloatSubtitleControl, List list2) {
        videoFloatSubtitleControl.t(list2);
    }

    private static final c i() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).p1();
    }

    private final c j() {
        return (c)this.h.getValue();
    }

    private final VideoDetailPlayDao l() {
        return (VideoDetailPlayDao)this.g.getValue();
    }

    /*
     * Unable to fully structure code
     */
    private final void n(String var1_1, List var2_2) {
        var3_3 = com.transsion.subtitle.helper.e.a();
        var4_4 = lg.a.a;
        var5_5 = this.c;
        var6_6 = var3_3.getLanguage();
        var7_7 = var3_3.getCountry();
        var8_8 = new StringBuilder();
        var8_8.append("------------------cur  language = ");
        var8_8.append((String)var6_6);
        var8_8.append("\uff0c country = ");
        var8_8.append((String)var7_7);
        var6_6 = var8_8.toString();
        var9_9 = true;
        var4_4.u((String)var5_5, (String)var6_6, var9_9);
        var5_5 = com.transsion.baselib.report.launch.b.a.b();
        var10_10 = "";
        var11_11 = var5_5.getString("k_subtitle_language", var10_10);
        var5_5 = this.c;
        var6_6 = new StringBuilder();
        var6_6.append("initDefaultSubtitle savedDiffId = ");
        var6_6.append((String)var1_1);
        var6_6.append("\uff0c savedLan = ");
        var6_6.append(var11_11);
        var6_6 = var6_6.toString();
        var12_12 = 4;
        var13_13 = 0;
        var14_14 = null;
        a$a.f((a$a)var4_4, (String)var5_5, (String)var6_6, false, var12_12, null);
        var4_4 = var2_2.iterator();
        var5_5 = null;
        var6_6 = null;
        var7_7 = null;
        block0: while ((var12_12 = (int)var4_4.hasNext()) != 0) {
            block16: {
                var8_8 = (eu.a)var4_4.next();
                var13_13 = var8_8.d();
                if (var13_13 == 0) continue;
                var14_14 = var8_8.b().getLan();
                var13_13 = Intrinsics.c(var14_14, var15_15 = "en");
                if (var13_13 != 0) {
                    var6_6 = var8_8;
                }
                if ((var1_1 == null || (var13_13 = var1_1.length()) == 0) && (var13_13 = (int)Intrinsics.c(var14_14 = var8_8.b().getLanAbbr(), var15_15 = var3_3.getLanguage())) != 0) {
                    var10_10 = var8_8.b().getId();
                    var7_7 = lg.a.a;
                    var14_14 = this.c;
                    var15_15 = new StringBuilder();
                    var16_16 = "111 phone set def language = ";
                    var15_15.append(var16_16);
                    var15_15.append(var10_10);
                    var15_15 = var15_15.toString();
                    var7_7.c(var14_14, (String)var15_15, var9_9);
lbl60:
                    // 3 sources

                    while (true) {
                        var7_7 = var8_8;
                        continue block0;
                        break;
                    }
                }
                var14_14 = var8_8.b().getId();
                var13_13 = (int)Intrinsics.c(var14_14, var1_1);
                if (var13_13 == 0) break block16;
                var10_10 = var8_8.b().getId();
                var7_7 = lg.a.a;
                var14_14 = this.c;
                var15_15 = new StringBuilder();
                var16_16 = "222 saved flag = ";
                var15_15.append(var16_16);
                var15_15.append(var10_10);
                var15_15 = var15_15.toString();
                var7_7.c(var14_14, (String)var15_15, var9_9);
                ** GOTO lbl60
            }
            if (var1_1 != null && (var13_13 = var1_1.length()) != 0 || (var13_13 = (int)Intrinsics.c(var14_14 = var8_8.b().getLanName(), var11_11)) == 0) continue;
            var10_10 = var8_8.b().getId();
            var7_7 = lg.a.a;
            var14_14 = this.c;
            var15_15 = new StringBuilder();
            var16_16 = "555 local set savedLan = ";
            var15_15.append(var16_16);
            var15_15.append(var11_11);
            var15_15 = var15_15.toString();
            var7_7.c(var14_14, (String)var15_15, var9_9);
            ** continue;
        }
        var17_17 = var10_10.length();
        if (var17_17 != 0) ** GOTO lbl-1000
        if (var6_6 != null && (var17_17 = (int)var6_6.d()) != 0) {
            var10_10 = var6_6.b().getId();
            var1_1 = lg.a.a;
            var2_2 = this.c;
            var3_3 = new StringBuilder();
            var4_4 = "333 english set def language = ";
            var3_3.append((String)var4_4);
            var3_3.append(var10_10);
            var3_3 = var3_3.toString();
            var1_1.c((String)var2_2, (String)var3_3, var9_9);
        } else {
            var1_1 = var2_2;
            var1_1 = (Collection)var2_2;
            var17_17 = (int)var1_1.isEmpty();
            if (var17_17 == 0) {
                block15: {
                    var1_1 = var2_2.iterator();
                    while (var18_18 = var1_1.hasNext()) {
                        var2_2 = (eu.a)var1_1.next();
                        var19_19 = var2_2.d();
                        if (!var19_19) continue;
                        var1_1 = var2_2.b();
                        var10_10 = var1_1.getId();
                        var6_6 = var2_2;
                        break block15;
                    }
                    var6_6 = var7_7;
                }
                var17_17 = var10_10.length();
                if (var17_17 == 0) {
                    var1_1 = lg.a.a;
                    var2_2 = this.c;
                    var1_1.c((String)var2_2, "\u6ca1\u6709\u5bf9\u5e94\u7684\u8bed\u8a00\uff0c\u4e0d\u8bbe\u7f6e\uff0c\u9700\u8981\u7528\u6237\u624b\u52a8\u8bbe\u7f6e\u6216\u5f53\u524d\u4e0b\u8f7d\u540e\u81ea\u52a8\u8bbe\u7f6e\u4e0a", var9_9);
                    return;
                }
            } else lbl-1000:
            // 2 sources

            {
                var6_6 = var7_7;
            }
        }
        if (var6_6 != null && (var1_1 = var6_6.b()) != null && (var1_1 = var1_1.getPath()) != null) {
            var2_2 = this.a;
            var2_2.setDefaultSubtitle((String)var1_1);
        }
        if (var6_6 != null && (var1_1 = var6_6.b()) != null && (var1_1 = var1_1.getDelay()) != null) {
            var20_20 = var1_1.longValue();
            var3_3 = lg.a.a;
            var4_4 = this.c;
            var7_7 = new StringBuilder();
            var8_8 = "default delayDuration = ";
            var7_7.append((String)var8_8);
            var7_7.append(var20_20);
            var7_7 = var7_7.toString();
            var3_3.c((String)var4_4, (String)var7_7, var9_9);
            var3_3 = this.a;
            var3_3.subtitleDelay(var20_20);
        }
        var1_1 = lg.a.a;
        var2_2 = this.c;
        if (var6_6 != null && (var3_3 = var6_6.b()) != null) {
            var3_3 = var3_3.getName();
        } else {
            var19_19 = false;
            var3_3 = null;
        }
        if (var6_6 != null && (var4_4 = var6_6.b()) != null) {
            var5_5 = var4_4.getPath();
        }
        var4_4 = new StringBuilder();
        var4_4.append("default select subtitle defDiffId = ");
        var4_4.append(var10_10);
        var4_4.append(", name= ");
        var4_4.append((String)var3_3);
        var4_4.append("\uff0cpath:");
        var4_4.append((String)var5_5);
        var3_3 = var4_4.toString();
        var1_1.c((String)var2_2, (String)var3_3, var9_9);
    }

    private final void o() {
        Object object = this.b;
        boolean bl = ((px.a)object).x();
        if (!bl) {
            object = lg.a.a;
            String string2 = this.c;
            Object object2 = this.b.i();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("float subtitle----intercept\uff0c ");
            stringBuilder.append(object2);
            object2 = stringBuilder.toString();
            ((a$a)object).c(string2, (String)object2, true);
            return;
        }
        object = this.a;
        Object object3 = new VideoFloatSubtitleControl$a(this);
        ((SimpleSubtitleView)object).initSubtitle((a)object3, false);
        object3 = o0.a(y0.b());
        VideoFloatSubtitleControl$initSubtitle$2 videoFloatSubtitleControl$initSubtitle$2 = new VideoFloatSubtitleControl$initSubtitle$2(this, null);
        i.d((n0)object3, null, null, videoFloatSubtitleControl$initSubtitle$2, 3, null);
    }

    private final void t(List object) {
        boolean bl;
        object = object.iterator();
        while (bl = object.hasNext()) {
            String string2;
            Object object2 = (eu.a)object.next();
            boolean bl2 = ((eu.a)object2).d();
            if (!bl2 || (string2 = ((eu.a)object2).b().getPath()) == null) continue;
            SimpleSubtitleView simpleSubtitleView = this.a;
            object2 = com.transsion.subtitle.helper.e.b((eu.a)object2);
            simpleSubtitleView.setSubtitlePath(string2, (String)object2);
        }
    }

    private static final VideoDetailPlayDao x() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public final long k() {
        return this.e;
    }

    public final float m() {
        return this.f;
    }

    public final boolean p() {
        return this.d;
    }

    public final void q() {
        px.a a9 = this.b;
        boolean bl = a9.x();
        if (!bl) {
            return;
        }
        this.a.pause();
    }

    public final void r() {
        px.a a9 = this.b;
        boolean bl = a9.x();
        if (!bl) {
            return;
        }
        this.a.stop();
        this.a.destroy();
    }

    public final void s() {
        px.a a9 = this.b;
        boolean bl = a9.x();
        if (!bl) {
            return;
        }
        this.a.resume();
    }

    public final void u(long l8) {
        this.e = l8;
    }

    public final void v(boolean bl) {
        this.d = bl;
    }

    public final void w(float f9) {
        this.f = f9;
    }
}

