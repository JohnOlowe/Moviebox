/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$a;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$b;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$checkSubtitle$1;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$downloadListener$1;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$selectSubtitle$6;
import com.transsion.shorttv.subtitle.a;
import com.transsion.shorttv.subtitle.b;
import com.transsion.shorttv.subtitle.c;
import com.transsion.shorttv.subtitle.manager.b$a;
import com.transsion.shorttv.utils.h;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.d;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import js.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import ms.k0;

public final class ShortTVSubtitleControlImp
implements a,
vs.a {
    private final FragmentActivity b;
    private final k0 c;
    private final ShortTvViewModel d;
    private final e e;
    private final String f;
    private final String g;
    private final ws.a h;
    private Function1 i;
    private Function1 j;
    private boolean k;
    private long l;
    private float m;
    private final ShortTVSubtitleControlImp$downloadListener$1 n;

    public ShortTVSubtitleControlImp(FragmentActivity object, k0 k02, ShortTvViewModel object2, e object3, String object4) {
        Intrinsics.h(object, "activity");
        Intrinsics.h(k02, "viewBinding");
        Intrinsics.h(object3, "epItem");
        this.b = object;
        this.c = k02;
        this.d = object2;
        this.e = object3;
        this.f = object4;
        this.g = "ShortTVSubtitleCtr";
        object2 = new v0((y0)object);
        this.h = object2 = (ws.a)((v0)object2).a(ws.a.class);
        this.k = true;
        this.m = 1.0f;
        this.n = object3 = new ShortTVSubtitleControlImp$downloadListener$1(this);
        ((ws.a)object2).b();
        object2 = ((ws.a)object2).e();
        object4 = new b(this);
        ShortTVSubtitleControlImp$b shortTVSubtitleControlImp$b = new ShortTVSubtitleControlImp$b((Function1)object4);
        ((LiveData)object2).j((u)object, shortTVSubtitleControlImp$b);
        object = com.transsion.shorttv.subtitle.manager.b.a;
        ((b$a)object).b().b((com.transsion.subtitle_download.a)object3);
        ((b$a)object).b().e(this);
        object = k02.K;
        this.z((SimpleSubtitleView)object);
    }

    private final void A(boolean bl) {
        Object object = lg.a.a;
        String string2 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onSubtitleSwitchClick() --> turnOn = ");
        stringBuilder.append(bl);
        stringBuilder.append(" --> \u5b57\u5e55\u5f00\u5173\u72b6\u6001\u53d8\u5316");
        string2 = stringBuilder.toString();
        int n8 = 2;
        a$a.g((a$a)object, string2, false, n8, null);
        if (bl) {
            this.E();
        } else {
            this.x();
        }
        object = this.h.f();
        Boolean bl2 = bl ^ true;
        ((b0)object).q(bl2);
    }

    private final void B(ts.b object) {
        int n8;
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = this.e.e();
        hashMap.put("subject_id", object2);
        object2 = this.e.d();
        Object object3 = "";
        if (object2 == null || (object2 = ((ShortTVItem)object2).getId()) == null) {
            object2 = object3;
        }
        String string2 = "mini_id";
        hashMap.put(string2, object2);
        object2 = this.e.d();
        if (object2 != null) {
            n8 = ((ShortTVItem)object2).getSe();
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        hashMap.put("se", object2);
        n8 = this.e.c();
        object2 = String.valueOf(n8);
        string2 = "ep";
        hashMap.put(string2, object2);
        object2 = this.e.d();
        if (object2 == null || (object2 = ((ShortTVItem)object2).getVideoId()) == null) {
            object2 = object3;
        }
        hashMap.put("video_id", object2);
        string2 = "subtitle_select";
        hashMap.put("opt_type", string2);
        object2 = ((ts.b)object).a().getOps();
        if (object2 != null) {
            string2 = "ops";
            hashMap.put(string2, object2);
        }
        object2 = ((ts.b)object).a().getName();
        string2 = "name";
        hashMap.put(string2, object2);
        object2 = ((ts.b)object).a().getLan();
        if (object2 == null) {
            object2 = object3;
        }
        string2 = "lan";
        hashMap.put(string2, object2);
        object = ((ts.b)object).a().getLanName();
        if (object != null) {
            object3 = object;
        }
        hashMap.put("lan_name", object3);
        hj.i.a.p("minitv_play", hashMap);
    }

    private final void C() {
        this.h.d().q(null);
        this.h.e().q(null);
        this.c.K.reset();
        a$a a$a = lg.a.a;
        String string2 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> reset() --> \u91cd\u7f6e\u8d44\u6e90");
        string2 = stringBuilder.toString();
        a$a.g(a$a, string2, false, 2, null);
    }

    private static final void D(boolean bl) {
    }

    private final void E() {
        this.c.K.turnOff(false);
        FrameLayout frameLayout = this.c.f;
        Intrinsics.g(frameLayout, "flSubtitle");
        yr.b.e(frameLayout);
    }

    public static /* synthetic */ void i(boolean bl) {
        ShortTVSubtitleControlImp.D(bl);
    }

    public static /* synthetic */ Unit j(ShortTVSubtitleControlImp shortTVSubtitleControlImp, ts.b b9) {
        return ShortTVSubtitleControlImp.k(shortTVSubtitleControlImp, b9);
    }

    private static final Unit k(ShortTVSubtitleControlImp shortTVSubtitleControlImp, ts.b b9) {
        if (b9 == null) {
            return Unit.a;
        }
        boolean bl = b9.c();
        if (bl) {
            fs.b$a b$a = fs.b.a;
            int n8 = R$string.short_tv_subtitle_turn_off_toast;
            b$a.d(n8);
        }
        bl = b9.c() ^ true;
        shortTVSubtitleControlImp.A(bl);
        bl = b9.c();
        if (!bl) {
            shortTVSubtitleControlImp.h(b9);
        }
        return Unit.a;
    }

    public static final /* synthetic */ FragmentActivity l(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.b;
    }

    public static final /* synthetic */ Function1 m(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.i;
    }

    public static final /* synthetic */ boolean n(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.k;
    }

    public static final /* synthetic */ long o(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.l;
    }

    public static final /* synthetic */ float p(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.m;
    }

    public static final /* synthetic */ e q(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.e;
    }

    public static final /* synthetic */ String r(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.g;
    }

    public static final /* synthetic */ String s(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.f;
    }

    public static final /* synthetic */ ShortTvViewModel t(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.d;
    }

    public static final /* synthetic */ k0 u(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.c;
    }

    public static final /* synthetic */ ws.a v(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        return shortTVSubtitleControlImp.h;
    }

    public static final /* synthetic */ void w(ShortTVSubtitleControlImp shortTVSubtitleControlImp, List list2, String string2) {
        shortTVSubtitleControlImp.y(list2, string2);
    }

    private final void x() {
        this.c.K.turnOff(true);
        FrameLayout frameLayout = this.c.f;
        Intrinsics.g(frameLayout, "flSubtitle");
        yr.b.b(frameLayout);
    }

    /*
     * Unable to fully structure code
     */
    private final void y(List var1_1, String var2_2) {
        var3_3 = this;
        var4_4 = var2_2;
        var5_5 = us.a.a();
        var6_6 = lg.a.a;
        var7_7 = this.g;
        var8_8 = var5_5.getLanguage();
        var9_9 = var5_5.getCountry();
        var10_10 = new StringBuilder();
        var10_10.append((String)var7_7);
        var10_10.append(" --> initDefaultSubtitle() --> cur language = ");
        var10_10.append((String)var8_8);
        var10_10.append(" -- country = ");
        var10_10.append(var9_9);
        var7_7 = var10_10.toString();
        var11_11 = false;
        var8_8 = null;
        var12_12 = 2;
        var10_10 = null;
        a$a.g((a$a)var6_6, (String)var7_7, false, var12_12, null);
        var7_7 = com.transsion.shorttv.utils.h.a.d();
        var13_13 = "";
        var7_7 = var7_7.getString("k_subtitle_language", var13_13);
        com.transsion.subtitle_download.utils.d.a.b().getString("k_subtitle_select_lan", var13_13);
        var14_14 = "off";
        var15_15 = Intrinsics.c(var7_7, var14_14);
        var16_16 = "OFF";
        if (var15_15) {
            var4_4 = this.i;
            if (var4_4 != null) {
                var5_5 = Boolean.TRUE;
                var4_4.invoke(var5_5);
            }
            var4_4 = var3_3.h.f();
            var5_5 = Boolean.TRUE;
            var4_4.q(var5_5);
            var3_3.h.g(var16_16);
            return;
        }
        var14_14 = this.g;
        var17_17 = var1_1.size();
        var18_18 = new StringBuilder();
        var18_18.append((String)var14_14);
        var18_18.append(" --> initDefaultSubtitle() --> savedDiffId = ");
        var18_18.append(var2_2);
        var18_18.append(" -- savedLan = ");
        var18_18.append((String)var7_7);
        var18_18.append(", subListSize:");
        var18_18.append(var17_17);
        var14_14 = var18_18.toString();
        a$a.g((a$a)var6_6, (String)var14_14, false, var12_12, null);
        var6_6 = var1_1.iterator();
        var15_15 = false;
        var14_14 = null;
        var17_17 = 0;
        var19_19 = null;
        var18_18 = null;
        var20_20 = null;
        block0: while (true) {
            var21_21 = var6_6.hasNext();
            var22_22 = "en";
            if (!var21_21) break;
            var23_23 = (ts.b)var6_6.next();
            if (var14_14 == null && var7_7 != null && (var24_24 = var7_7.length()) != 0 && (var11_11 = Intrinsics.c(var8_8 = (var25_25 = var23_23.a()).getLanName(), var7_7))) {
                var14_14 = var23_23;
            }
            if (var19_19 == null && (var11_11 = Intrinsics.c(var8_8 = var23_23.a().getLanAbbr(), var9_9 = var5_5.getLanguage()))) {
                var19_19 = var23_23;
            }
            if (!(var11_11 = var23_23.b())) {
                while (true) {
                    var11_11 = false;
                    var8_8 = null;
                    var12_12 = 2;
                    continue block0;
                    break;
                }
            }
            var8_8 = var23_23.a().getLan();
            var11_11 = Intrinsics.c(var8_8, var22_22);
            if (var11_11) {
                var18_18 = var23_23;
            }
            if (!(var11_11 = Intrinsics.c(var8_8 = var23_23.a().getId(), var4_4))) ** continue;
            var13_13 = var23_23.a().getId();
            var8_8 = lg.a.a;
            var9_9 = var3_3.g;
            var20_20 = new StringBuilder();
            var20_20.append(var9_9);
            var20_20.append(" --> initDefaultSubtitle() --> \u4f7f\u7528\u4e4b\u524d\u9009\u62e9\u7684\u5b57\u5e55 saved flag = ");
            var20_20.append(var13_13);
            var9_9 = var20_20.toString();
            var26_26 = 2;
            a$a.g((a$a)var8_8, var9_9, false, var26_26, null);
            var11_11 = false;
            var8_8 = null;
            var20_20 = var23_23;
            var12_12 = var26_26;
        }
        var27_27 = var13_13.length();
        if (var27_27 != 0) ** GOTO lbl-1000
        if (var14_14 != null) {
            var13_13 = var14_14.a().getId();
            var4_4 = lg.a.a;
            var5_5 = var3_3.g;
            var6_6 = new Iterator<T>();
            var6_6.append((String)var5_5);
            var6_6.append(" --> initDefaultSubtitle() --> \u4f7f\u7528\u4e4b\u524d\u9009\u62e9\u7684\u8bed\u8a00 local set savedLan = ");
            var6_6.append((String)var7_7);
            var5_5 = var6_6.toString();
            var28_28 = false;
            var6_6 = null;
            var29_29 = 2;
            a$a.g((a$a)var4_4, (String)var5_5, false, var29_29, null);
        } else if (var19_19 != null) {
            var13_13 = var19_19.a().getId();
            var4_4 = lg.a.a;
            var5_5 = var3_3.g;
            var6_6 = new Iterator<T>();
            var6_6.append((String)var5_5);
            var6_6.append(" --> initDefaultSubtitle() --> \u6ca1\u6709\u81ea\u5df1\u9009\u62e9\u7684\u9ed8\u8ba4\u8bed\u8a00\uff0c\u4f7f\u7528\u624b\u673a\u8bed\u8a00 -- phone set def language = ");
            var6_6.append(var13_13);
            var5_5 = var6_6.toString();
            var28_28 = false;
            var6_6 = null;
            var29_29 = 2;
            a$a.g((a$a)var4_4, (String)var5_5, false, var29_29, null);
            var14_14 = var19_19;
        } else lbl-1000:
        // 2 sources

        {
            var14_14 = var20_20;
        }
        var27_27 = var13_13.length();
        if (var27_27 != 0) ** GOTO lbl-1000
        if (var18_18 != null && (var27_27 = (int)var18_18.b()) != 0) {
            var4_4 = var18_18.a().getId();
            var5_5 = lg.a.a;
            var6_6 = var3_3.g;
            var7_7 = new StringBuilder();
            var7_7.append((String)var6_6);
            var7_7.append(" --> initDefaultSubtitle() --> \u6ca1\u6709\u8bbe\u7f6e\u9ed8\u8ba4\u8bed\u8a00 --> english set def language = ");
            var7_7.append((String)var4_4);
            var4_4 = var7_7.toString();
            var28_28 = false;
            var6_6 = null;
            var29_29 = 2;
            a$a.g((a$a)var5_5, (String)var4_4, false, var29_29, null);
        } else {
            var4_4 = var1_1;
            var4_4 = var1_1;
            var27_27 = (int)var4_4.isEmpty();
            if (var27_27 == 0) {
                block28: {
                    var4_4 = var1_1.iterator();
                    while (var30_30 = var4_4.hasNext()) {
                        var5_5 = (ts.b)var4_4.next();
                        var28_28 = var5_5.b();
                        if (!var28_28) continue;
                        var4_4 = var5_5.a();
                        var13_13 = var4_4.getId();
                        var18_18 = var5_5;
                        break block28;
                    }
                    var18_18 = var14_14;
                }
                var27_27 = var13_13.length();
                if (var27_27 == 0) {
                    var4_4 = lg.a.a;
                    var5_5 = var3_3.g;
                    var6_6 = new Iterator<T>();
                    var6_6.append((String)var5_5);
                    var6_6.append(" --> initDefaultSubtitle() --> \u53ef\u80fd\u5916\u90e8\u53ea\u8bfb\u53d6\u5230\u4e86\u6570\u636e\u5e93\u524d\u9762\u6ca1\u4e0b\u8f7d\u7684\u5b57\u5e55 --> \u6ca1\u6709\u5bf9\u5e94\u7684\u8bed\u8a00\uff0c\u4e0d\u8bbe\u7f6e\uff0c\u9700\u8981\u7528\u6237\u624b\u52a8\u8bbe\u7f6e\u6216\u5f53\u524d\u4e0b\u8f7d\u540e\u81ea\u52a8\u8bbe\u7f6e\u4e0a");
                    var5_5 = var6_6.toString();
                    a$a.g((a$a)var4_4, (String)var5_5, false, 2, null);
                    return;
                }
            } else lbl-1000:
            // 2 sources

            {
                var18_18 = var14_14;
            }
        }
        var4_4 = var1_1;
        var4_4 = var1_1;
        var5_5 = var4_4.iterator();
        while (var28_28 = var5_5.hasNext()) {
            var6_6 = (ts.b)var5_5.next();
            var7_7 = var3_3.c.K;
            var8_8 = var6_6.a().getPath();
            var6_6 = us.a.b((ts.b)var6_6);
            var7_7.setSubtitlePath((String)var8_8, (String)var6_6);
        }
        var30_30 = true;
        if (var18_18 != null && !(var28_28 = var18_18.b())) {
            block29: {
                var6_6 = var18_18.a();
                var29_29 = 0;
                var7_7 = null;
                var6_6.setAutoDownload(false);
                var18_18.a().setSetImmediately(var30_30);
                com.transsion.shorttv.subtitle.manager.b.a.b().d((ts.b)var18_18);
                var6_6 = var4_4.iterator();
                while ((var29_29 = (int)var6_6.hasNext()) != 0) {
                    var8_8 = var7_7 = var6_6.next();
                    var8_8 = (ts.b)var7_7;
                    var12_12 = (int)var8_8.b();
                    if (var12_12 == 0 || !(var11_11 = Intrinsics.c(var8_8 = var8_8.a().getLan(), var22_22))) continue;
                    break block29;
                }
                var29_29 = 0;
                var7_7 = null;
            }
            var7_7 = (ts.b)var7_7;
            if (var7_7 == null) {
                var4_4 = var4_4.iterator();
                while (var28_28 = var4_4.hasNext()) {
                    var6_6 = var4_4.next();
                    var7_7 = var6_6;
                    var7_7 = (ts.b)var6_6;
                    var29_29 = (int)var7_7.b();
                    if (var29_29 == 0) continue;
                    var10_10 = var6_6;
                    break;
                }
                var7_7 = var10_10;
                var7_7 = (ts.b)var10_10;
            }
            if (var7_7 != null) {
                var3_3.h((ts.b)var7_7);
                var7_7.f(var30_30);
                var4_4 = var3_3.h.f();
                var5_5 = Boolean.FALSE;
                var4_4.q(var5_5);
                var4_4 = var7_7.a().getId();
                var27_27 = var4_4.length();
                if (var27_27 > 0) {
                    var4_4 = var3_3.h;
                    var5_5 = var7_7.a().getId();
                    var4_4.g((String)var5_5);
                }
            }
            return;
        }
        var3_3.h((ts.b)var18_18);
        if (var18_18 != null) {
            var18_18.f(var30_30);
        }
        var4_4 = var3_3.h.f();
        var5_5 = Boolean.FALSE;
        var4_4.q(var5_5);
        if (var18_18 != null) {
            var4_4 = var3_3.h;
            var5_5 = var18_18.a().getId();
            var4_4.g((String)var5_5);
        } else {
            var4_4 = var3_3.h;
            var4_4.g(var16_16);
        }
    }

    private final void z(SimpleSubtitleView object) {
        int n8;
        Resources resources;
        if (object != null) {
            resources = ((Context)Utils.a()).getResources();
            int n9 = R$color.short_tv_black_80;
            n8 = resources.getColor(n9);
            ((SimpleSubtitleView)object).setBgColor(n8);
        }
        if (object != null) {
            n8 = yr.a.a(8);
            ((SimpleSubtitleView)object).setBgdRadius(n8);
        }
        n8 = 0;
        resources = null;
        if (object != null) {
            ShortTVSubtitleControlImp$a shortTVSubtitleControlImp$a = new ShortTVSubtitleControlImp$a(this);
            ((SimpleSubtitleView)object).initSubtitle(shortTVSubtitleControlImp$a, false);
        } else {
            object = lg.a.a;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> vdSubtitle --> initSubtitle() --> null");
            string2 = stringBuilder.toString();
            int n10 = 2;
            a$a.g((a$a)object, string2, false, n10, null);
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
            SimpleSubtitleView simpleSubtitleView = this.c.K;
            simpleSubtitleView.resume();
        } else {
            SimpleSubtitleView simpleSubtitleView = this.c.K;
            simpleSubtitleView.pause();
        }
    }

    public void d(long l8) {
        this.l = l8;
    }

    public void e() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.b);
        ShortTVSubtitleControlImp$checkSubtitle$1 shortTVSubtitleControlImp$checkSubtitle$1 = new ShortTVSubtitleControlImp$checkSubtitle$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, shortTVSubtitleControlImp$checkSubtitle$1, 3, null);
    }

    public void f() {
        String string2;
        int n8;
        Object object;
        this.x();
        Object object2 = (List)this.h.d().f();
        if (object2 != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                object = (ts.b)object2.next();
                n8 = 0;
                string2 = null;
                ((ts.b)object).f(false);
            }
        }
        object2 = this.h.f();
        object = Boolean.TRUE;
        ((b0)object2).q(object);
        object2 = com.transsion.shorttv.utils.h.a.d();
        string2 = "off";
        ((MMKV)object2).putString("k_subtitle_language", string2);
        object2 = com.transsion.subtitle_download.utils.d.a.b();
        object = "k_subtitle_select_lan";
        ((MMKV)object2).putString((String)object, string2);
        object2 = lr.a.a;
        boolean bl = ((lr.a)object2).c();
        if (!bl) {
            object2 = fs.b.a;
            object = Utils.a();
            n8 = R$string.short_tv_subtitles_off;
            object = ((Context)object).getString(n8);
            ((fs.b$a)object2).e((CharSequence)object);
        }
    }

    public void g(boolean bl) {
        Object object = lg.a.a;
        String string2 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> checkResult --> ");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        int n8 = 2;
        a$a.g((a$a)object, string2, false, n8, null);
        object = this.i;
        if (object != null) {
            Boolean bl2 = bl;
            object.invoke(bl2);
        }
    }

    public void h(ts.b b9) {
        boolean bl;
        Object object;
        Object object2;
        Object object3;
        boolean bl2;
        int n9 = 1;
        Object object4 = (List)this.h.d().f();
        if (object4 != null) {
            object4 = ((Iterable)object4).iterator();
            while (bl2 = object4.hasNext()) {
                object3 = (ts.b)object4.next();
                object2 = ((ts.b)object3).a().getId();
                if (b9 != null && (object = b9.a()) != null) {
                    object = ((SubtitleDownloadTable)object).getId();
                } else {
                    boolean n8 = false;
                    object = null;
                }
                bl = Intrinsics.c(object2, object);
                ((ts.b)object3).f(bl);
            }
        }
        if ((object4 = this.j) != null) {
            object4.invoke(b9);
        }
        if (b9 != null && (object4 = b9.a()) != null && (object4 = ((SubtitleDownloadTable)object4).getPath()) != null) {
            this.E();
            object3 = this.c.K;
            object2 = us.a.b(b9);
            object = new c();
            ((SimpleSubtitleView)object3).selectSubtitle((String)object4, (String)object2, (i5.b)object);
        }
        object4 = lg.a.a;
        if (b9 != null && (object3 = b9.a()) != null) {
            object3 = ((SubtitleDownloadTable)object3).getDelay();
        } else {
            bl2 = false;
            object3 = null;
        }
        if (b9 != null && (object2 = b9.a()) != null) {
            object2 = ((SubtitleDownloadTable)object2).getLanName();
        } else {
            bl = false;
            object2 = null;
        }
        if (b9 != null && (object = b9.a()) != null) {
            boolean bl3 = ((SubtitleDownloadTable)object).isAutoDownload();
            object = bl3;
        } else {
            boolean bl4 = false;
            object = null;
        }
        Serializable serializable = new StringBuilder();
        String string2 = "selectSubtitle delayDuration:";
        serializable.append(string2);
        serializable.append(object3);
        serializable.append(", name:");
        serializable.append((String)object2);
        serializable.append(", isAutoDownload:");
        serializable.append(object);
        object3 = serializable.toString();
        object2 = "short_tv_subtitle";
        ((a$a)object4).c((String)object2, (String)object3, n9 != 0);
        if (b9 != null && (object4 = b9.a()) != null && (object4 = ((SubtitleDownloadTable)object4).getDelay()) != null) {
            long l8 = ((Number)object4).longValue();
            object4 = this.c.K;
            ((SimpleSubtitleView)object4).subtitleDelay(l8);
        }
        if (b9 != null && (object4 = b9.a()) != null) {
            bl2 = ((SubtitleDownloadTable)object4).isAutoDownload();
            if (!bl2) {
                object3 = com.transsion.shorttv.utils.h.a.d();
                object = ((SubtitleDownloadTable)object4).getLanName();
                ((MMKV)object3).putString("k_subtitle_language", (String)object);
                object3 = com.transsion.subtitle_download.utils.d.a.b();
                object2 = "k_subtitle_select_lan";
                object = ((SubtitleDownloadTable)object4).getLan();
                ((MMKV)object3).putString((String)object2, (String)object);
            }
            if (!(bl2 = ((lr.a)(object3 = lr.a.a)).c())) {
                object3 = fs.b.a;
                object2 = Utils.a();
                int n8 = R$string.short_tv_subtitle_enable_toast;
                object4 = ((SubtitleDownloadTable)object4).getName();
                Object object5 = new Object[n9];
                serializable = null;
                object5[0] = object4;
                object5 = ((Context)object2).getString(n8, object5);
                ((fs.b$a)object3).e((CharSequence)object5);
            }
        }
        if (b9 != null) {
            this.B(b9);
        }
        object3 = v.a(this.b);
        serializable = new ShortTVSubtitleControlImp$selectSubtitle$6(b9, this, null);
        kotlinx.coroutines.i.d((n0)object3, null, null, (Function2)((Object)serializable), 3, null);
    }

    public void onDestroy() {
        this.C();
        Object object = this.c.f;
        Intrinsics.g(object, "flSubtitle");
        yr.b.b((View)object);
        this.c.K.stop();
        this.c.K.destroy();
        object = com.transsion.shorttv.subtitle.manager.b.a;
        ((b$a)object).b().f(this);
        object = ((b$a)object).b();
        Object object2 = this.n;
        object.c((com.transsion.subtitle_download.a)object2);
        object = lg.a.a;
        object2 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onDestroy()");
        object2 = stringBuilder.toString();
        a$a.g((a$a)object, (String)object2, false, 2, null);
    }
}

