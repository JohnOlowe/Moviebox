/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.d;
import com.transsion.ugcvideodetail.R$string;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$a;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$checkSubtitle$1;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$downloadListener$1;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$selectSubtitle$6;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.hepler.subtitle.b;
import com.transsion.ugcvideodetail.hepler.subtitle.c;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b$a;
import hu.c$a;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;

public final class UGCImmVideoSubtitleControlImp
implements b,
hu.c {
    private final FragmentActivity a;
    private final String b;
    private final ViewGroup c;
    private final SimpleSubtitleView d;
    private final a e;
    private final UGCImmVideo f;
    private final UGCVideoPlayStream g;
    private final String h;
    private Function1 i;
    private Function1 j;
    private boolean k;
    private long l;
    private float m;
    private final String n;
    private final UGCImmVideoSubtitleControlImp$downloadListener$1 o;

    public UGCImmVideoSubtitleControlImp(FragmentActivity object, String object2, ViewGroup object3, SimpleSubtitleView simpleSubtitleView, a a9, UGCImmVideo uGCImmVideo, UGCVideoPlayStream uGCVideoPlayStream) {
        Intrinsics.h(object, "activity");
        Intrinsics.h(object2, "pageName");
        Intrinsics.h(object3, "subtitleLayout");
        String string2 = "subtitleView";
        Intrinsics.h(simpleSubtitleView, string2);
        this.a = object;
        this.b = object2;
        this.c = object3;
        this.d = simpleSubtitleView;
        this.e = a9;
        this.f = uGCImmVideo;
        this.g = uGCVideoPlayStream;
        this.h = "UGCVideoSubtitleCtr";
        this.k = true;
        this.m = 1.0f;
        object = null;
        object2 = uGCImmVideo != null && (object2 = uGCImmVideo.getUgcVideo()) != null ? ((UGCVideo)object2).getUgcVideoId() : null;
        if (uGCVideoPlayStream != null) {
            object = uGCVideoPlayStream.getIdType();
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        object2 = "_";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append((String)object);
        this.n = object = ((StringBuilder)object3).toString();
        this.o = object = new UGCImmVideoSubtitleControlImp$downloadListener$1(this);
        if (a9 != null) {
            a9.b();
        }
        object2 = com.transsion.ugcvideodetail.hepler.subtitle.manager.b.a;
        ((b$a)object2).b().b((com.transsion.subtitle_download.a)object);
        ((b$a)object2).b().d(this);
        this.w(simpleSubtitleView);
    }

    private final void A() {
        this.d.turnOff(false);
        jg.c.k(this.c);
    }

    public static /* synthetic */ void h(boolean bl) {
        UGCImmVideoSubtitleControlImp.z(bl);
    }

    public static final /* synthetic */ FragmentActivity i(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.a;
    }

    public static final /* synthetic */ Function1 j(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.i;
    }

    public static final /* synthetic */ boolean k(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.k;
    }

    public static final /* synthetic */ long l(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.l;
    }

    public static final /* synthetic */ float m(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.m;
    }

    public static final /* synthetic */ String n(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.b;
    }

    public static final /* synthetic */ UGCVideoPlayStream o(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.g;
    }

    public static final /* synthetic */ SimpleSubtitleView p(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.d;
    }

    public static final /* synthetic */ String q(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.h;
    }

    public static final /* synthetic */ UGCImmVideo r(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.f;
    }

    public static final /* synthetic */ a s(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        return uGCImmVideoSubtitleControlImp.e;
    }

    public static final /* synthetic */ void t(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, List list2, String string2) {
        uGCImmVideoSubtitleControlImp.v(list2, string2);
    }

    /*
     * Unable to fully structure code
     */
    private final void v(List var1_1, String var2_2) {
        var3_3 = this;
        var4_4 = var2_2;
        var5_5 = com.transsion.subtitle.helper.e.a();
        var6_6 = lg.a.a;
        var7_7 = this.h;
        var8_8 = var5_5.getLanguage();
        var9_9 = var5_5.getCountry();
        var10_10 = new StringBuilder();
        var11_11 = " initDefaultSubtitle() --> cur language = ";
        var10_10.append(var11_11);
        var10_10.append((String)var8_8);
        var10_10.append(" -- country = ");
        var10_10.append((String)var9_9);
        var9_9 = var10_10.toString();
        var12_12 = 4;
        var13_13 = null;
        var8_8 = var6_6;
        a$a.f(var6_6, (String)var7_7, (String)var9_9, false, var12_12, null);
        var8_8 = com.transsion.baselib.report.launch.b.a.b();
        var14_14 = "";
        var15_15 = var8_8.getString("k_subtitle_language", var14_14);
        var7_7 = this.h;
        var16_16 = var1_1.size();
        var9_9 = new StringBuilder();
        var9_9.append(" initDefaultSubtitle() --> savedDiffId = ");
        var9_9.append(var2_2);
        var9_9.append(" -- savedLan = ");
        var9_9.append(var15_15);
        var9_9.append(", subListSize:");
        var9_9.append(var16_16);
        var9_9 = var9_9.toString();
        var17_17 = false;
        var10_10 = null;
        var8_8 = var6_6;
        a$a.f(var6_6, (String)var7_7, (String)var9_9, false, var12_12, null);
        var8_8 = var1_1.iterator();
        var7_7 = null;
        var9_9 = null;
        block0: while (var17_17 = var8_8.hasNext()) {
            block14: {
                var10_10 = (eu.a)var8_8.next();
                var12_12 = (int)var10_10.d();
                if (var12_12 == 0) continue;
                var11_11 = var10_10.b().getLan();
                var12_12 = (int)Intrinsics.c(var11_11, var13_13 = "en");
                if (var12_12 != 0) {
                    var7_7 = var10_10;
                }
                if ((var4_4 == null || (var12_12 = var2_2.length()) == 0) && (var12_12 = (int)Intrinsics.c(var11_11 = var10_10.b().getLanName(), var15_15)) != 0) {
                    var14_14 = var10_10.b().getId();
                    var18_18 = lg.a.a;
                    var19_19 = var3_3.h;
                    var9_9 = new StringBuilder();
                    var11_11 = " initDefaultSubtitle() --> \u4f7f\u7528\u4e4b\u524d\u9009\u62e9\u7684\u8bed\u8a00 local set savedLan = ";
                    var9_9.append(var11_11);
                    var9_9.append(var15_15);
                    var20_20 = var9_9.toString();
                    var21_21 = 4;
                    a$a.f(var18_18, var19_19, var20_20, false, var21_21, null);
lbl70:
                    // 3 sources

                    while (true) {
                        var9_9 = var10_10;
                        continue block0;
                        break;
                    }
                }
                if (var4_4 != null && (var12_12 = var2_2.length()) != 0 || (var12_12 = (int)Intrinsics.c(var11_11 = var10_10.b().getLanAbbr(), var13_13 = var5_5.getLanguage())) == 0) break block14;
                var14_14 = var10_10.b().getId();
                var18_18 = lg.a.a;
                var19_19 = var3_3.h;
                var9_9 = new StringBuilder();
                var11_11 = " initDefaultSubtitle() --> \u6ca1\u6709\u81ea\u5df1\u9009\u62e9\u7684\u9ed8\u8ba4\u8bed\u8a00\uff0c\u4f7f\u7528\u624b\u673a\u8bed\u8a00 -- phone set def language = ";
                var9_9.append(var11_11);
                var9_9.append(var14_14);
                var20_20 = var9_9.toString();
                var21_21 = 4;
                a$a.f(var18_18, var19_19, var20_20, false, var21_21, null);
                ** GOTO lbl70
            }
            var11_11 = var10_10.b().getId();
            var12_12 = (int)Intrinsics.c(var11_11, var4_4);
            if (var12_12 == 0) continue;
            var14_14 = var10_10.b().getId();
            var18_18 = lg.a.a;
            var19_19 = var3_3.h;
            var9_9 = new StringBuilder();
            var11_11 = " initDefaultSubtitle() --> \u4f7f\u7528\u4e4b\u524d\u9009\u62e9\u7684\u5b57\u5e55 saved flag = ";
            var9_9.append(var11_11);
            var9_9.append(var14_14);
            var20_20 = var9_9.toString();
            var21_21 = 4;
            a$a.f(var18_18, var19_19, var20_20, false, var21_21, null);
            ** continue;
        }
        var22_22 = var14_14.length();
        if (var22_22 != 0) ** GOTO lbl-1000
        if (var7_7 != null && (var22_22 = (int)var7_7.d()) != 0) {
            var4_4 = var7_7.b().getId();
            var9_9 = lg.a.a;
            var10_10 = var3_3.h;
            var5_5 = new StringBuilder();
            var8_8 = " initDefaultSubtitle() --> \u6ca1\u6709\u8bbe\u7f6e\u9ed8\u8ba4\u8bed\u8a00 --> english set def language = ";
            var5_5.append((String)var8_8);
            var5_5.append((String)var4_4);
            var11_11 = var5_5.toString();
            var23_23 = 4;
            var14_14 = null;
            var13_13 = null;
            a$a.f((a$a)var9_9, (String)var10_10, var11_11, false, var23_23, null);
        } else {
            var4_4 = var1_1;
            var4_4 = var1_1;
            var22_22 = (int)var4_4.isEmpty();
            if (var22_22 == 0) {
                block13: {
                    var4_4 = var1_1.iterator();
                    while (var24_24 = var4_4.hasNext()) {
                        var5_5 = (eu.a)var4_4.next();
                        var16_16 = (int)var5_5.d();
                        if (var16_16 == 0) continue;
                        var4_4 = var5_5.b();
                        var14_14 = var4_4.getId();
                        var7_7 = var5_5;
                        break block13;
                    }
                    var7_7 = var9_9;
                }
                var22_22 = var14_14.length();
                if (var22_22 == 0) {
                    var9_9 = lg.a.a;
                    var10_10 = var3_3.h;
                    a$a.f((a$a)var9_9, (String)var10_10, " initDefaultSubtitle() --> \u53ef\u80fd\u5916\u90e8\u53ea\u8bfb\u53d6\u5230\u4e86\u6570\u636e\u5e93\u524d\u9762\u6ca1\u4e0b\u8f7d\u7684\u5b57\u5e55 --> \u6ca1\u6709\u5bf9\u5e94\u7684\u8bed\u8a00\uff0c\u4e0d\u8bbe\u7f6e\uff0c\u9700\u8981\u7528\u6237\u624b\u52a8\u8bbe\u7f6e\u6216\u5f53\u524d\u4e0b\u8f7d\u540e\u81ea\u52a8\u8bbe\u7f6e\u4e0a", false, 4, null);
                    return;
                }
            } else lbl-1000:
            // 2 sources

            {
                var7_7 = var9_9;
            }
        }
        var4_4 = var1_1;
        var4_4 = ((Iterable)var1_1).iterator();
        while (var24_24 = var4_4.hasNext()) {
            var5_5 = (eu.a)var4_4.next();
            var8_8 = var3_3.d;
            var9_9 = var5_5.b().getPath();
            var5_5 = com.transsion.subtitle.helper.e.b((eu.a)var5_5);
            var8_8.setSubtitlePath((String)var9_9, (String)var5_5);
        }
        var3_3.f((eu.a)var7_7);
        if (var7_7 != null) {
            var22_22 = 1;
            var7_7.l((boolean)var22_22);
        }
        if ((var4_4 = var3_3.e) != null && (var4_4 = var4_4.f()) != null) {
            var5_5 = Boolean.FALSE;
            var4_4.q(var5_5);
        }
    }

    private final void w(SimpleSubtitleView simpleSubtitleView) {
        int n8;
        int n9;
        Object object;
        if (simpleSubtitleView != null) {
            object = ((Context)Utils.a()).getResources();
            n9 = R$color.black_80;
            n8 = ((Resources)object).getColor(n9);
            simpleSubtitleView.setBgColor(n8);
        }
        if (simpleSubtitleView != null) {
            n8 = dk.a.b(8);
            simpleSubtitleView.setBgdRadius(n8);
        }
        if (simpleSubtitleView != null) {
            object = new UGCImmVideoSubtitleControlImp$a(this);
            n9 = 0;
            simpleSubtitleView.initSubtitle((i5.a)object, false);
        } else {
            a$a a$a = lg.a.a;
            String string2 = this.h;
            int n10 = 4;
            String string3 = " vdSubtitle --> initSubtitle() --> null";
            a$a.f(a$a, string2, string3, false, n10, null);
        }
    }

    private final void x(eu.a a9) {
    }

    private final void y() {
        Object object = this.e;
        a$a a$a = null;
        if (object != null && (object = ((a)object).d()) != null) {
            ((b0)object).q(null);
        }
        if ((object = this.e) != null && (object = ((a)object).e()) != null) {
            ((b0)object).q(null);
        }
        this.d.reset();
        a$a = lg.a.a;
        String string2 = this.h;
        a$a.f(a$a, string2, " reset() --> \u91cd\u7f6e\u8d44\u6e90", false, 4, null);
    }

    private static final void z(boolean bl) {
    }

    public void J(boolean bl, DownloadBean object) {
        Intrinsics.h(object, "bean");
        a$a a$a = lg.a.a;
        String string2 = this.h;
        object = new StringBuilder();
        String string3 = " checkResult --> ";
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(bl);
        String string4 = ((StringBuilder)object).toString();
        int n8 = 4;
        a$a.f(a$a, string2, string4, false, n8, null);
        object = this.i;
        if (object != null) {
            Boolean bl2 = bl;
            object.invoke(bl2);
        }
    }

    public void a(Function1 function1) {
        this.i = function1;
    }

    public void b(Function1 function1) {
        this.j = function1;
    }

    public void c(boolean bl) {
        this.k = bl;
        if (bl) {
            SimpleSubtitleView simpleSubtitleView = this.d;
            simpleSubtitleView.resume();
        } else {
            SimpleSubtitleView simpleSubtitleView = this.d;
            simpleSubtitleView.pause();
        }
    }

    public void d(long l8) {
        this.l = l8;
    }

    public void e() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.a);
        UGCImmVideoSubtitleControlImp$checkSubtitle$1 uGCImmVideoSubtitleControlImp$checkSubtitle$1 = new UGCImmVideoSubtitleControlImp$checkSubtitle$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, uGCImmVideoSubtitleControlImp$checkSubtitle$1, 3, null);
    }

    public void f(eu.a a9) {
        boolean bl;
        Serializable serializable;
        boolean bl2;
        int n8;
        Object object;
        Object object2;
        Object object3;
        boolean bl3;
        int n9 = 1;
        Object object4 = this.e;
        if (object4 != null && (object4 = ((a)object4).d()) != null && (object4 = (List)((LiveData)object4).f()) != null) {
            object4 = ((Iterable)object4).iterator();
            while (bl3 = object4.hasNext()) {
                object3 = (eu.a)object4.next();
                object2 = ((eu.a)object3).b().getId();
                if (a9 != null && (object = a9.b()) != null) {
                    object = ((SubtitleDownloadTable)object).getId();
                } else {
                    n8 = 0;
                    object = null;
                }
                bl2 = Intrinsics.c(object2, object);
                ((eu.a)object3).l(bl2);
            }
        }
        if ((object4 = this.j) != null) {
            object4.invoke(a9);
        }
        if ((object4 = this.e) != null && (object4 = ((a)object4).c()) != null) {
            ((b0)object4).q(a9);
        }
        if (a9 != null && (object4 = a9.b()) != null && (object4 = ((SubtitleDownloadTable)object4).getPath()) != null) {
            this.A();
            object3 = this.d;
            object2 = com.transsion.subtitle.helper.e.b(a9);
            object = new c();
            ((SimpleSubtitleView)object3).selectSubtitle((String)object4, (String)object2, (i5.b)object);
        }
        object4 = lg.a.a;
        object3 = this.h;
        if (a9 != null && (object2 = a9.b()) != null) {
            object2 = ((SubtitleDownloadTable)object2).getDelay();
        } else {
            bl2 = false;
            object2 = null;
        }
        if (a9 != null && (object = a9.b()) != null) {
            object = ((SubtitleDownloadTable)object).getLanName();
        } else {
            n8 = 0;
            object = null;
        }
        if (a9 != null && (serializable = a9.b()) != null) {
            bl = serializable.isAutoDownload();
            serializable = Boolean.valueOf(bl);
        } else {
            bl = false;
            serializable = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "selectSubtitle delayDuration:";
        stringBuilder.append(string2);
        stringBuilder.append(object2);
        stringBuilder.append(", name:");
        stringBuilder.append((String)object);
        stringBuilder.append(", isAutoDownload:");
        stringBuilder.append(serializable);
        object2 = stringBuilder.toString();
        ((a$a)object4).c((String)object3, (String)object2, n9 != 0);
        if (a9 != null && (object4 = a9.b()) != null && (object4 = ((SubtitleDownloadTable)object4).getDelay()) != null) {
            long l8 = ((Number)object4).longValue();
            object4 = this.d;
            ((SimpleSubtitleView)object4).subtitleDelay(l8);
        }
        if (a9 != null && (object4 = a9.b()) != null) {
            bl3 = ((SubtitleDownloadTable)object4).isAutoDownload();
            if (!bl3) {
                object3 = com.transsion.baselib.report.launch.b.a.b();
                object = ((SubtitleDownloadTable)object4).getLanName();
                ((MMKV)object3).putString("k_subtitle_language", (String)object);
                object3 = com.transsion.subtitle_download.utils.d.a.b();
                object2 = "k_subtitle_select_lan";
                object = ((SubtitleDownloadTable)object4).getLan();
                ((MMKV)object3).putString((String)object2, (String)object);
            }
            object3 = uh.b.a;
            object2 = Utils.a();
            n8 = R$string.ugc_imm_video_enable_toast;
            object4 = ((SubtitleDownloadTable)object4).getName();
            Object object5 = new Object[n9];
            bl = false;
            serializable = null;
            object5[0] = object4;
            object5 = ((Context)object2).getString(n8, object5);
            ((uh.b$a)object3).e((CharSequence)object5);
        }
        if (a9 != null) {
            this.x(a9);
        }
        object3 = v.a(this.a);
        serializable = new UGCImmVideoSubtitleControlImp$selectSubtitle$6(a9, this, null);
        kotlinx.coroutines.i.d((n0)object3, null, null, (Function2)((Object)serializable), 3, null);
    }

    public void g(eu.a a9) {
        c$a.b(this, a9);
    }

    public void onDestroy() {
        this.y();
        jg.c.g(this.c);
        this.d.stop();
        this.d.destroy();
        Object object = com.transsion.ugcvideodetail.hepler.subtitle.manager.b.a;
        ((b$a)object).b().f(this);
        object = ((b$a)object).b();
        UGCImmVideoSubtitleControlImp$downloadListener$1 uGCImmVideoSubtitleControlImp$downloadListener$1 = this.o;
        object.c(uGCImmVideoSubtitleControlImp$downloadListener$1);
        a$a a$a = lg.a.a;
        String string2 = this.h;
        a$a.f(a$a, string2, " onDestroy()", false, 4, null);
    }

    public final String u() {
        return this.n;
    }
}

