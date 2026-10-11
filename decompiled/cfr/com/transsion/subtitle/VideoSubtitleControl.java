/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.VideoSubtitleControl$a;
import com.transsion.subtitle.VideoSubtitleControl$b;
import com.transsion.subtitle.VideoSubtitleControl$c;
import com.transsion.subtitle.VideoSubtitleControl$downloadListener$1;
import com.transsion.subtitle.VideoSubtitleControl$saveSelectedFlag$1;
import com.transsion.subtitle.VideoSubtitleControl$setSubtitleDataList$$inlined$sortBy$1;
import com.transsion.subtitle.c;
import com.transsion.subtitle.d;
import com.transsion.subtitle.dialog.SubtitleMainDialog2;
import com.transsion.subtitle.dialog.SubtitleMainDialog2$a;
import com.transsion.subtitle.h;
import com.transsion.subtitle.h$a;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import hu.b;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;

public final class VideoSubtitleControl {
    private final Lazy A;
    private Map B;
    private final VideoSubtitleControl$b C;
    private final VideoSubtitleControl$downloadListener$1 D;
    private long E;
    private final Set F;
    private boolean G;
    private String H;
    private final VideoSubtitleControl$c I;
    private final FragmentActivity a;
    private final String b;
    private float c;
    private List d;
    private final Function1 e;
    private final Function2 f;
    private final Function3 g;
    private final Function1 h;
    private final Function1 i;
    private final Function1 j;
    private final Function2 k;
    private List l;
    private boolean m;
    private long n;
    private boolean o;
    private DownloadBean p;
    private f q;
    private LocalVideoUiType r;
    private final n0 s;
    private Map t;
    private ViewGroup u;
    private final Map v;
    private final Map w;
    private Function1 x;
    private Map y;
    private Map z;

    public VideoSubtitleControl(FragmentActivity object, String object2, float f9, List object3, Function1 object4, Function2 function2, Function3 function3, Function1 function1, Function1 function12, Function1 function13, Function2 function22) {
        VideoSubtitleControl$downloadListener$1 videoSubtitleControl$downloadListener$1;
        Intrinsics.h(object, "activity");
        Intrinsics.h(object3, "dubs");
        Intrinsics.h(object4, "loadingCallback");
        Intrinsics.h(function2, "controlCallback");
        Intrinsics.h(function3, "subtitleSelected");
        Intrinsics.h(function1, "audioSelected");
        Intrinsics.h(function12, "setSublistData");
        Intrinsics.h(function22, "subtitleSelectedBilingual");
        this.a = object;
        this.b = object2;
        this.c = f9;
        this.d = object3;
        this.e = object4;
        this.f = function2;
        this.g = function3;
        this.h = function1;
        this.i = function12;
        this.j = function13;
        this.k = function22;
        this.l = object2 = new Object();
        object2 = LocalVideoUiType.MIDDLE;
        this.r = object2;
        object2 = o0.a(y0.c());
        this.s = object2;
        this.t = object2;
        super();
        this.v = object2;
        super();
        this.w = object2;
        super();
        this.y = object2;
        super();
        this.z = object2;
        super();
        object2 = LazyKt.b(object2);
        this.A = object2;
        super();
        this.B = object2;
        super(this);
        this.C = object2;
        this.D = videoSubtitleControl$downloadListener$1 = new VideoSubtitleControl$downloadListener$1(this);
        this.q = object3 = new f((Context)object);
        object = com.transsion.subtitle.a.a;
        object3 = VideoSubtitleControl.class.getSimpleName();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(" --> init{} --> VideoSubtitleControl --> \u521b\u5efa\u4e86");
        object3 = ((StringBuilder)object4).toString();
        ((com.transsion.subtitle.a)object).a((String)object3);
        object = com.transsion.subtitle.h.a;
        ((h$a)object).b().b(videoSubtitleControl$downloadListener$1);
        ((h$a)object).b().d((hu.c)object2);
        object = new LinkedHashSet();
        this.F = object;
        this.H = "";
        this.I = object = new VideoSubtitleControl$c(this);
    }

    public /* synthetic */ VideoSubtitleControl(FragmentActivity fragmentActivity, String string2, float f9, List list2, Function1 function1, Function2 function2, Function3 function3, Function1 function12, Function1 function13, Function1 function14, Function2 function22, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Function1 function15;
        List list3;
        int n9 = n8;
        int n10 = n8 & 8;
        List list4 = n10 != 0 ? (list3 = CollectionsKt.l()) : list2;
        if ((n9 &= 0x200) != 0) {
            n9 = 0;
            function15 = null;
        } else {
            function15 = function14;
        }
        this(fragmentActivity, string2, f9, list4, function1, function2, function3, function12, function13, function15, function22);
    }

    public static final /* synthetic */ void A(VideoSubtitleControl videoSubtitleControl, eu.a a9, boolean bl) {
        videoSubtitleControl.X(a9, bl);
    }

    public static final /* synthetic */ void B(VideoSubtitleControl videoSubtitleControl, eu.a a9) {
        videoSubtitleControl.Y(a9);
    }

    public static final /* synthetic */ void C(VideoSubtitleControl videoSubtitleControl, eu.a a9) {
        videoSubtitleControl.a0(a9);
    }

    public static final /* synthetic */ void D(VideoSubtitleControl videoSubtitleControl, boolean bl) {
        videoSubtitleControl.G = bl;
    }

    public static final /* synthetic */ void E(VideoSubtitleControl videoSubtitleControl, eu.a a9, SimpleSubtitleView simpleSubtitleView, boolean bl) {
        videoSubtitleControl.f0(a9, simpleSubtitleView, bl);
    }

    private final VideoDetailPlayDao H() {
        return (VideoDetailPlayDao)this.A.getValue();
    }

    private final void I() {
        boolean bl;
        Iterator iterator = this.t.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView)entry.getValue();
            if (simpleSubtitleView != null) {
                boolean bl2 = true;
                simpleSubtitleView.turnOff(bl2);
            }
            if ((entry = (SimpleSubtitleView)entry.getValue()) == null) continue;
            int n8 = 8;
            ((View)((Object)entry)).setVisibility(n8);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void J() {
        var1_1 = com.transsion.subtitle.helper.e.a();
        var2_2 = com.transsion.subtitle.a.a;
        var3_3 = VideoSubtitleControl.class;
        var4_4 = var3_3.getSimpleName();
        var5_5 = var1_1.getLanguage();
        var6_6 = var1_1.getCountry();
        var7_7 = new StringBuilder();
        var7_7.append((String)var4_4);
        var7_7.append(" --> initDefaultSubtitle() --> cur language = ");
        var7_7.append((String)var5_5);
        var7_7.append(" -- country = ");
        var7_7.append((String)var6_6);
        var4_4 = var7_7.toString();
        var2_2.a((String)var4_4);
        var4_4 = com.transsion.baselib.report.launch.b.a.b();
        var6_6 = "";
        var4_4 = var4_4.getString("k_subtitle_language", (String)var6_6);
        var5_5 = this.p;
        var7_7 = null;
        if (var5_5 != null) {
            var5_5 = var5_5.getSubtitleSelectId();
        } else {
            var8_8 = false;
            var5_5 = null;
        }
        var9_9 = var3_3.getSimpleName();
        var10_10 = new StringBuilder();
        var10_10.append((String)var9_9);
        var10_10.append(" --> initDefaultSubtitle() --> savedDiffId = ");
        var10_10.append((String)var5_5);
        var10_10.append(" -- savedLan = ");
        var10_10.append((String)var4_4);
        var9_9 = var10_10.toString();
        var2_2.a((String)var9_9);
        var2_2 = this.l.iterator();
        var10_10 = var6_6;
        var9_9 = null;
        block0: while (var11_11 = var2_2.hasNext()) {
            block21: {
                var12_12 = (eu.a)var2_2.next();
                var13_13 = var12_12.d();
                if (var13_13 == 0) continue;
                var14_14 = var12_12.b().getLan();
                var13_13 = Intrinsics.c(var14_14, var15_15 = "en");
                if (var13_13 != 0) {
                    var7_7 = var12_12;
                }
                if ((var5_5 == null || (var13_13 = var5_5.length()) == 0) && (var13_13 = (int)Intrinsics.c(var14_14 = var12_12.b().getLanAbbr(), var15_15 = var1_1.getLanguage())) != 0) {
                    var10_10 = var12_12.b().getId();
                    var9_9 = com.transsion.subtitle.a.a;
                    var14_14 = var3_3.getSimpleName();
                    var15_15 = new StringBuilder();
                    var15_15.append(var14_14);
                    var15_15.append(" --> initDefaultSubtitle() --> \u6ca1\u6709\u81ea\u5df1\u9009\u62e9\u7684\u9ed8\u8ba4\u8bed\u8a00\uff0c\u4f7f\u7528\u624b\u673a\u8bed\u8a00 -- phone set def language = ");
                    var15_15.append((String)var10_10);
                    var14_14 = var15_15.toString();
                    var9_9.a(var14_14);
lbl68:
                    // 3 sources

                    while (true) {
                        var9_9 = var12_12;
                        continue block0;
                        break;
                    }
                }
                var14_14 = var12_12.b().getId();
                var13_13 = (int)Intrinsics.c(var14_14, var5_5);
                if (var13_13 == 0) break block21;
                var10_10 = var12_12.b().getId();
                var9_9 = com.transsion.subtitle.a.a;
                var14_14 = var3_3.getSimpleName();
                var15_15 = new StringBuilder();
                var15_15.append(var14_14);
                var15_15.append(" --> initDefaultSubtitle() --> \u4f7f\u7528\u4e4b\u524d\u9009\u62e9\u7684\u5b57\u5e55 saved flag = ");
                var15_15.append((String)var10_10);
                var14_14 = var15_15.toString();
                var9_9.a(var14_14);
                ** GOTO lbl68
            }
            if (var5_5 != null && (var13_13 = var5_5.length()) != 0 || (var13_13 = (int)Intrinsics.c(var14_14 = var12_12.b().getLanName(), var4_4)) == 0) continue;
            var10_10 = var12_12.b().getId();
            var9_9 = com.transsion.subtitle.a.a;
            var14_14 = var3_3.getSimpleName();
            var15_15 = new StringBuilder();
            var15_15.append(var14_14);
            var15_15.append(" --> initDefaultSubtitle() --> \u4f7f\u7528\u4e4b\u524d\u9009\u62e9\u7684\u8bed\u8a00 local set savedLan = ");
            var15_15.append((String)var4_4);
            var14_14 = var15_15.toString();
            var9_9.a(var14_14);
            ** continue;
        }
        var16_16 = var10_10.length();
        if (var16_16 != 0) ** GOTO lbl-1000
        if (var7_7 != null && (var16_16 = (int)var7_7.d()) != 0) {
            var10_10 = var7_7.b().getId();
            var1_1 = com.transsion.subtitle.a.a;
            var2_2 = var3_3.getSimpleName();
            var3_3 = new StringBuilder();
            var3_3.append((String)var2_2);
            var3_3.append(" --> initDefaultSubtitle() --> \u6ca1\u6709\u8bbe\u7f6e\u9ed8\u8ba4\u8bed\u8a00 --> english set def language = ");
            var3_3.append((String)var10_10);
            var2_2 = var3_3.toString();
            var1_1.a((String)var2_2);
        } else {
            var1_1 = this.l;
            var16_16 = (int)var1_1.isEmpty();
            if (var16_16 == 0) {
                block20: {
                    var1_1 = this.l.iterator();
                    while (var17_17 = var1_1.hasNext()) {
                        var2_2 = (eu.a)var1_1.next();
                        var18_18 = var2_2.d();
                        if (!var18_18) continue;
                        var1_1 = var2_2.b();
                        var10_10 = var1_1.getId();
                        var7_7 = var2_2;
                        break block20;
                    }
                    var7_7 = var9_9;
                }
                var16_16 = var10_10.length();
                if (var16_16 == 0) {
                    var1_1 = com.transsion.subtitle.a.a;
                    var2_2 = var3_3.getSimpleName();
                    var3_3 = new StringBuilder();
                    var3_3.append((String)var2_2);
                    var3_3.append(" --> initDefaultSubtitle() --> \u53ef\u80fd\u5916\u90e8\u53ea\u8bfb\u53d6\u5230\u4e86\u6570\u636e\u5e93\u524d\u9762\u6ca1\u4e0b\u8f7d\u7684\u5b57\u5e55 --> \u6ca1\u6709\u5bf9\u5e94\u7684\u8bed\u8a00\uff0c\u4e0d\u8bbe\u7f6e\uff0c\u9700\u8981\u7528\u6237\u624b\u52a8\u8bbe\u7f6e\u6216\u5f53\u524d\u4e0b\u8f7d\u540e\u81ea\u52a8\u8bbe\u7f6e\u4e0a");
                    var2_2 = var3_3.toString();
                    var1_1.a((String)var2_2);
                    return;
                }
            } else lbl-1000:
            // 2 sources

            {
                var7_7 = var9_9;
            }
        }
        this.H = var10_10;
        var1_1 = this.g;
        if (var7_7 == null || (var2_2 = var7_7.b()) == null || (var2_2 = var2_2.getLanName()) == null) {
            var2_2 = var6_6;
        }
        if (var7_7 != null && (var3_3 = var7_7.b()) != null && (var3_3 = var3_3.getLan()) != null) {
            var6_6 = var3_3;
        }
        var19_19 = true;
        var18_18 = var7_7 != null && (var4_4 = var7_7.b()) != null ? var4_4.getType() : var19_19;
        var4_4 = (int)var18_18;
        var1_1.invoke(var2_2, var6_6, var4_4);
        if (var7_7 != null && (var1_1 = var7_7.b()) != null && (var1_1 = var1_1.getPath()) != null) {
            var2_2 = this.t.entrySet().iterator();
            while (var18_18 = var2_2.hasNext()) {
                var4_4 = (SimpleSubtitleView)((Map.Entry)var2_2.next()).getValue();
                if (var4_4 == null) continue;
                var4_4.setDefaultSubtitle((String)var1_1);
            }
        }
        if (var7_7 != null) {
            var7_7.l(var19_19);
        }
        if (var7_7 != null && (var1_1 = var7_7.b()) != null && (var1_1 = var1_1.getDelay()) != null) {
            var20_20 = var1_1.longValue();
            var4_4 = lg.a.a;
            var5_5 = com.transsion.baselib.report.a.a.a();
            var6_6 = new StringBuilder();
            var9_9 = "default delayDuration = ";
            var6_6.append((String)var9_9);
            var6_6.append(var20_20);
            var6_6 = var6_6.toString();
            var4_4.c((String)var5_5, (String)var6_6, var19_19);
            var4_4 = this.t.entrySet().iterator();
            while (var8_8 = var4_4.hasNext()) {
                var5_5 = (SimpleSubtitleView)var4_4.next().getValue();
                if (var5_5 == null) continue;
                var5_5.subtitleDelay(var20_20);
            }
        }
        if (var7_7 != null) {
            var1_1 = this.F;
            var1_1.add(var7_7);
        }
        var1_1 = (SimpleSubtitleView)this.t.get("top");
        this.f0((eu.a)var7_7, (SimpleSubtitleView)var1_1, var19_19);
    }

    private final void K(SimpleSubtitleView object) {
        if (object != null) {
            VideoSubtitleControl$a videoSubtitleControl$a = new VideoSubtitleControl$a(this);
            Object var3_4 = null;
            ((SimpleSubtitleView)object).initSubtitle(videoSubtitleControl$a, false);
        } else {
            object = com.transsion.subtitle.a.a;
            String string2 = VideoSubtitleControl.class.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> vdSubtitle --> initSubtitle() --> null");
            string2 = stringBuilder.toString();
            ((com.transsion.subtitle.a)object).a(string2);
        }
    }

    private final boolean M() {
        boolean bl;
        Iterator iterator = ((Iterable)this.l).iterator();
        int n8 = 0;
        int n9 = 0;
        while (bl = iterator.hasNext()) {
            SubtitleDownloadTable subtitleDownloadTable = ((eu.a)iterator.next()).b();
            bl = subtitleDownloadTable.isInner();
            if (bl) continue;
            ++n9;
        }
        int n10 = 1;
        if (n9 > n10) {
            n8 = n10;
        }
        return n8;
    }

    private final void Q(boolean bl) {
        Object object = com.transsion.subtitle.a.a;
        Object object2 = VideoSubtitleControl.class.getSimpleName();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> onSubtitleSwitchClick() --> turnOn = ");
        ((StringBuilder)object3).append(bl);
        ((StringBuilder)object3).append(" --> \u5b57\u5e55\u5f00\u5173\u72b6\u6001\u53d8\u5316");
        object2 = ((StringBuilder)object3).toString();
        ((com.transsion.subtitle.a)object).a((String)object2);
        object = "Off";
        object2 = "";
        if (bl) {
            this.H = object2;
            this.n0();
        } else {
            this.H = object;
            this.I();
        }
        if (bl) {
            object = this.F;
            int n8 = object.isEmpty();
            if (n8 == 0) {
                String string2;
                object = (eu.a)CollectionsKt.h0(this.F);
                object3 = this.g;
                Object object4 = ((eu.a)object).b().getLanName();
                if (object4 == null) {
                    object4 = object2;
                }
                if ((string2 = ((eu.a)object).b().getLan()) != null) {
                    object2 = string2;
                }
                n8 = ((eu.a)object).b().getType();
                object = n8;
                object3.invoke(object4, object2, object);
            }
        } else {
            object2 = this.g;
            object3 = 0;
            object2.invoke(object, object, object3);
        }
        if (bl && (bl = this.M())) {
            this.o0();
        }
    }

    private final void V(boolean bl) {
        int n8;
        Object object = this.b;
        if (object != null && (n8 = object.length()) != 0) {
            object = new Object();
            Object object2 = String.valueOf(bl);
            object.put("bilingual", object2);
            object2 = hj.i.a;
            String string2 = this.b;
            ((hj.i)object2).p(string2, (Map)object);
        }
    }

    private final void W(eu.a object) {
        int n8;
        Object object2 = this.b;
        if (object2 != null && (n8 = object2.length()) != 0 && object != null) {
            object2 = new Object();
            Object object3 = this.p;
            Object object4 = "";
            if (object3 == null || (object3 = ((DownloadBean)object3).getSubjectId()) == null) {
                object3 = object4;
            }
            String string2 = "subject_id";
            object2.put(string2, object3);
            object3 = this.p;
            if (object3 == null || (object3 = ((DownloadBean)object3).getResourceId()) == null) {
                object3 = object4;
            }
            string2 = "resource_id";
            object2.put(string2, object3);
            object3 = ((eu.a)object).b();
            int n9 = ((SubtitleDownloadTable)object3).getEp();
            if (n9 > 0) {
                n9 = ((eu.a)object).b().getEp();
                object3 = String.valueOf(n9);
                string2 = "ep";
                object2.put(string2, object3);
            }
            if ((n9 = ((SubtitleDownloadTable)(object3 = ((eu.a)object).b())).getSe()) > 0) {
                n9 = ((eu.a)object).b().getSe();
                object3 = String.valueOf(n9);
                string2 = "se";
                object2.put(string2, object3);
            }
            if ((object3 = ((eu.a)object).b().getLan()) == null) {
                object3 = object4;
            }
            string2 = "lan";
            object2.put(string2, object3);
            object3 = ((eu.a)object).b().getLanName();
            if (object3 != null) {
                object4 = object3;
            }
            object2.put("lan_name", object4);
            object3 = ((eu.a)object).b().getId();
            object2.put("id", object3);
            int n10 = ((eu.a)object).b().getType();
            object = String.valueOf(n10);
            object2.put("type", object);
            object2.put("switch_type", "subtitle_select");
            object = hj.i.a;
            object3 = this.b;
            object4 = "subtitle_switch";
            ((hj.i)object).s((String)object3, (String)object4, (Map)object2);
        }
    }

    private final void X(eu.a object, boolean bl) {
        int n8;
        Object object2 = this.b;
        if (object2 != null && (n8 = object2.length()) != 0) {
            int n9;
            object2 = new Object();
            Object object3 = this.p;
            Object object4 = "";
            if (object3 == null || (object3 = ((DownloadBean)object3).getSubjectId()) == null) {
                object3 = object4;
            }
            Object object5 = "subject_id";
            object2.put(object5, object3);
            object3 = this.p;
            if (object3 == null || (object3 = ((DownloadBean)object3).getResourceId()) == null) {
                object3 = object4;
            }
            object5 = "resource_id";
            object2.put(object5, object3);
            int n10 = 0;
            object3 = null;
            if (object != null && (object5 = ((eu.a)object).b()) != null) {
                n9 = ((SubtitleDownloadTable)object5).getEp();
            } else {
                n9 = 0;
                object5 = null;
            }
            Integer n11 = null;
            if (n9 > 0) {
                if (object != null && (object5 = ((eu.a)object).b()) != null) {
                    n9 = ((SubtitleDownloadTable)object5).getEp();
                    object5 = n9;
                } else {
                    n9 = 0;
                    object5 = null;
                }
                object5 = String.valueOf(object5);
                String string2 = "ep";
                object2.put(string2, object5);
            }
            if (object != null && (object5 = ((eu.a)object).b()) != null) {
                n10 = ((SubtitleDownloadTable)object5).getSe();
            }
            if (n10 > 0) {
                if (object != null && (object3 = ((eu.a)object).b()) != null) {
                    n10 = ((SubtitleDownloadTable)object3).getSe();
                    object3 = n10;
                } else {
                    n10 = 0;
                    object3 = null;
                }
                object3 = String.valueOf(object3);
                object5 = "se";
                object2.put(object5, object3);
            }
            if (object == null || (object3 = ((eu.a)object).b()) == null || (object3 = ((SubtitleDownloadTable)object3).getLan()) == null) {
                object3 = object4;
            }
            object5 = "lan";
            object2.put(object5, object3);
            if (object == null || (object3 = ((eu.a)object).b()) == null || (object3 = ((SubtitleDownloadTable)object3).getLanName()) == null) {
                object3 = object4;
            }
            object5 = "lan_name";
            object2.put(object5, object3);
            if (object != null && (object3 = ((eu.a)object).b()) != null && (object3 = ((SubtitleDownloadTable)object3).getId()) != null) {
                object4 = object3;
            }
            object3 = "id";
            object2.put(object3, object4);
            if (object != null && (object = ((eu.a)object).b()) != null) {
                int n12 = ((SubtitleDownloadTable)object).getType();
                n11 = n12;
            }
            object = String.valueOf(n11);
            object3 = "type";
            object2.put(object3, object);
            object = bl ? "1" : "0";
            object2.put("result", object);
            object = hj.i.a;
            String string3 = this.b;
            object3 = "subtitle_switch";
            ((hj.i)object).s(string3, (String)object3, (Map)object2);
        }
    }

    private final void Y(eu.a object) {
        Object object2 = this.B;
        Object object3 = ((eu.a)object).b().getId();
        int n8 = object2.containsKey(object3);
        if (n8 != 0) {
            return;
        }
        object2 = this.b;
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = this.B;
            object3 = ((eu.a)object).b().getId();
            Object object4 = "";
            object2.put(object3, object4);
            object2 = new Object();
            object3 = this.p;
            if (object3 == null || (object3 = ((DownloadBean)object3).getSubjectId()) == null) {
                object3 = object4;
            }
            String string2 = "subject_id";
            object2.put(string2, object3);
            object3 = this.p;
            if (object3 == null || (object3 = ((DownloadBean)object3).getResourceId()) == null) {
                object3 = object4;
            }
            string2 = "resource_id";
            object2.put(string2, object3);
            object3 = ((eu.a)object).b();
            int n9 = ((SubtitleDownloadTable)object3).getEp();
            if (n9 > 0) {
                n9 = ((eu.a)object).b().getEp();
                object3 = String.valueOf(n9);
                string2 = "ep";
                object2.put(string2, object3);
            }
            if ((n9 = ((SubtitleDownloadTable)(object3 = ((eu.a)object).b())).getSe()) > 0) {
                n9 = ((eu.a)object).b().getSe();
                object3 = String.valueOf(n9);
                string2 = "se";
                object2.put(string2, object3);
            }
            if ((object3 = ((eu.a)object).b().getLan()) == null) {
                object3 = object4;
            }
            string2 = "lan";
            object2.put(string2, object3);
            object3 = ((eu.a)object).b().getLanName();
            if (object3 != null) {
                object4 = object3;
            }
            object2.put("lan_name", object4);
            object3 = ((eu.a)object).b().getId();
            object2.put("id", object3);
            int n10 = ((eu.a)object).b().getType();
            object = String.valueOf(n10);
            object2.put("type", object);
            object = hj.i.a;
            object3 = this.b;
            object4 = "subtitle_sync";
            ((hj.i)object).s((String)object3, (String)object4, (Map)object2);
        }
    }

    public static /* synthetic */ Unit a(VideoSubtitleControl videoSubtitleControl, eu.a a9) {
        return VideoSubtitleControl.p0(videoSubtitleControl, a9);
    }

    private final void a0(eu.a a9) {
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        boolean bl2;
        Object object4;
        if (a9 != null && (object4 = a9.b()) != null && (bl2 = ((SubtitleDownloadTable)object4).isInner()) == (bl = true)) {
            object4 = com.transsion.baselib.report.launch.b.a.b();
            object3 = a9.b().getLanName();
            object2 = "k_subtitle_language";
            ((MMKV)object4).putString((String)object2, (String)object3);
        }
        object4 = com.transsion.subtitle.a.a;
        object3 = VideoSubtitleControl.class.getSimpleName();
        object2 = this.p;
        object2 = object2 != null ? ((DownloadBean)object2).getSubjectId() : null;
        object = a9 != null && (object = a9.b()) != null ? ((SubtitleDownloadTable)object).getId() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> saveSelectedFlag() --> saveSelectId = ");
        stringBuilder.append((String)object2);
        stringBuilder.append(" -- id = ");
        stringBuilder.append((String)object);
        object3 = stringBuilder.toString();
        ((com.transsion.subtitle.a)object4).a((String)object3);
        object4 = this.p;
        if (object4 != null) {
            if (a9 != null && (object3 = a9.b()) != null) {
                object3 = ((SubtitleDownloadTable)object3).getId();
            } else {
                bl = false;
                object3 = null;
            }
            ((DownloadBean)object4).setSubtitleSelectId((String)object3);
        }
        if ((object4 = this.x) != null) {
            if (a9 != null && (object3 = a9.b()) != null) {
                object3 = ((SubtitleDownloadTable)object3).getId();
            } else {
                bl = false;
                object3 = null;
            }
            object4.invoke(object3);
        }
        object = o0.a(y0.b());
        VideoSubtitleControl$saveSelectedFlag$1 videoSubtitleControl$saveSelectedFlag$1 = new VideoSubtitleControl$saveSelectedFlag$1(this, a9, null);
        kotlinx.coroutines.i.d((n0)object, null, null, videoSubtitleControl$saveSelectedFlag$1, 3, null);
    }

    public static /* synthetic */ void b(VideoSubtitleControl videoSubtitleControl, View view) {
        VideoSubtitleControl.c0(videoSubtitleControl, view);
    }

    public static /* synthetic */ void c(VideoSubtitleControl videoSubtitleControl, SimpleSubtitleView simpleSubtitleView, eu.a a9, boolean bl, SimpleSubtitleView simpleSubtitleView2, boolean bl2) {
        VideoSubtitleControl.g0(videoSubtitleControl, simpleSubtitleView, a9, bl, simpleSubtitleView2, bl2);
    }

    private static final void c0(VideoSubtitleControl videoSubtitleControl, View view) {
        boolean bl;
        Iterator iterator = videoSubtitleControl.z.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            Function1 function1 = (Function1)iterator.next().getValue();
            Intrinsics.e(view);
            function1.invoke(view);
        }
        videoSubtitleControl.o0();
    }

    public static /* synthetic */ VideoDetailPlayDao d() {
        return VideoSubtitleControl.u0();
    }

    public static final /* synthetic */ FragmentActivity e(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.a;
    }

    public static final /* synthetic */ Function1 f(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.h;
    }

    private final void f0(eu.a object, SimpleSubtitleView object2, boolean bl) {
        Object object3;
        Object object4 = "";
        if (object == null || (object3 = ((eu.a)object).b()) == null || (object3 = ((SubtitleDownloadTable)object3).getId()) == null) {
            object3 = object4;
        }
        this.H = object3;
        int n8 = 0;
        object3 = null;
        Object object5 = VideoSubtitleControl.class;
        if (object == null) {
            if (object2 != null) {
                ((SimpleSubtitleView)object2).turnOff(true);
                int n9 = 8;
                ((View)object2).setVisibility(n9);
            }
            object = com.transsion.subtitle.a.a;
            object4 = ((Class)object5).getSimpleName();
            object5 = bl ? "topBean" : "bottomBean";
            if (object2 != null) {
                n8 = object2.hashCode();
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append(" --> setSubtitle() --> ");
            ((StringBuilder)object2).append((String)object5);
            object4 = " == null --> isTop = ";
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append(bl);
            String string2 = " --> view.hashCode = ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(n8);
            object2 = ((StringBuilder)object2).toString();
            ((com.transsion.subtitle.a)object).a((String)object2);
        } else if (object2 != null) {
            com.transsion.subtitle.e e9;
            ((View)object2).setVisibility(0);
            object3 = ((eu.a)object).b().getPath();
            if (object3 == null) {
                object3 = object4;
            }
            object5 = com.transsion.subtitle.helper.e.b((eu.a)object);
            ((SimpleSubtitleView)object2).setSubtitlePath((String)object3, (String)object5);
            object3 = ((eu.a)object).b().getPath();
            if (object3 != null) {
                object4 = object3;
            }
            object3 = com.transsion.subtitle.helper.e.b((eu.a)object);
            object5 = e9;
            e9 = new com.transsion.subtitle.e(this, (SimpleSubtitleView)object2, (eu.a)object, bl, (SimpleSubtitleView)object2);
            ((SimpleSubtitleView)object2).selectSubtitle((String)object4, (String)object3, e9);
            object2 = this.x;
            if (object2 != null) {
                object = ((eu.a)object).b().getId();
                object2.invoke(object);
            }
        } else {
            object = com.transsion.subtitle.a.a;
            object2 = ((Class)object5).getSimpleName();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(" --> setSubtitle() --> subtitleView ==null --> isTop = ");
            ((StringBuilder)object4).append(bl);
            object2 = ((StringBuilder)object4).toString();
            ((com.transsion.subtitle.a)object).b((String)object2);
        }
    }

    public static final /* synthetic */ long g(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.n;
    }

    private static final void g0(VideoSubtitleControl object, SimpleSubtitleView object2, eu.a object3, boolean bl, SimpleSubtitleView simpleSubtitleView, boolean bl2) {
        object = ((VideoSubtitleControl)object).e;
        Object object4 = Boolean.FALSE;
        object.invoke(object4);
        ((SimpleSubtitleView)object2).turnOff(false);
        ((SimpleSubtitleView)object2).refreshImmediately();
        com.transsion.subtitle.h.a.b().g((eu.a)object3);
        object = ((eu.a)object3).b().getDelay();
        if (object != null) {
            long l8 = ((Number)object).longValue();
            ((SimpleSubtitleView)object2).subtitleDelay(l8);
        }
        object = com.transsion.subtitle.a.a;
        object2 = VideoSubtitleControl.class.getSimpleName();
        object4 = ((eu.a)object3).b().getName();
        int n8 = simpleSubtitleView.hashCode();
        object3 = ((eu.a)object3).b().getPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> setSubtitle() --> refreshImmediately() --> \u5c55\u793a\u5b57\u5e55 --> bean.dbBean.name = ");
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> isTop = ");
        stringBuilder.append(bl);
        stringBuilder.append("  --> view.hashCode = ");
        stringBuilder.append(n8);
        stringBuilder.append(" -- path = ");
        stringBuilder.append((String)object3);
        object2 = stringBuilder.toString();
        ((com.transsion.subtitle.a)object).a((String)object2);
    }

    public static final /* synthetic */ String h(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.H;
    }

    public static final /* synthetic */ LocalVideoUiType i(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.r;
    }

    public static final /* synthetic */ DownloadBean j(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.p;
    }

    public static final /* synthetic */ n0 k(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.s;
    }

    public static final /* synthetic */ f l(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.q;
    }

    public static final /* synthetic */ Function1 m(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.i;
    }

    public static /* synthetic */ void m0(VideoSubtitleControl videoSubtitleControl, boolean bl, boolean bl2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        videoSubtitleControl.l0(bl, bl2);
    }

    public static final /* synthetic */ Function1 n(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.j;
    }

    private final void n0() {
        boolean bl;
        Iterator iterator = ((Iterable)this.F).iterator();
        boolean bl2 = false;
        Object object = null;
        while (bl = iterator.hasNext()) {
            Object object2 = iterator.next();
            boolean bl3 = bl2 + 1;
            if (bl2 < false) {
                CollectionsKt.u();
            }
            object2 = (eu.a)object2;
            boolean bl4 = true;
            if (bl2) {
                if (bl2 == bl4) {
                    object = this.t;
                    String string2 = "bottom";
                    object = (SimpleSubtitleView)object.get(string2);
                    this.f0((eu.a)object2, (SimpleSubtitleView)object, false);
                }
            } else {
                object = this.t;
                String string3 = "top";
                object = (SimpleSubtitleView)object.get(string3);
                this.f0((eu.a)object2, (SimpleSubtitleView)object, bl4);
            }
            bl2 = bl3;
        }
    }

    public static final /* synthetic */ float o(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.c;
    }

    private final void o0() {
        boolean bl;
        Object object = this.l;
        boolean bl2 = object.isEmpty();
        boolean bl3 = true;
        Object object2 = null;
        if (bl2) {
            this.l0(false, bl3);
            return;
        }
        object = this.a;
        SubtitleMainDialog2$a subtitleMainDialog2$a = SubtitleMainDialog2.x;
        LocalVideoUiType localVideoUiType = this.r;
        LocalVideoUiType localVideoUiType2 = LocalVideoUiType.LAND;
        if (localVideoUiType == localVideoUiType2) {
            bl = bl3;
        } else {
            bl = false;
            localVideoUiType = null;
        }
        Object object3 = this.H;
        object2 = "Off";
        boolean bl4 = Intrinsics.c(object3, object2);
        List list2 = this.l;
        List list3 = this.d;
        DownloadBean downloadBean = this.p;
        LocalVideoUiType localVideoUiType3 = this.r;
        object3 = this.q;
        bl3 = object3 != null ? ((f)object3).h(localVideoUiType3) : com.blankj.utilcode.util.y.c();
        Integer n8 = bl3 ? 1 : 0;
        String string2 = this.b;
        object3 = subtitleMainDialog2$a.b(bl, bl4, list2, list3, downloadBean, localVideoUiType3, n8, string2);
        object2 = this.I;
        ((SubtitleMainDialog2)object3).F0((b)object2);
        object2 = new d(this);
        ((SubtitleMainDialog2)object3).J0((Function1)object2);
        ((BaseDialog)object3).k0((Context)object, "fragment_subtitle_main_dialog");
    }

    public static final /* synthetic */ List p(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.l;
    }

    private static final Unit p0(VideoSubtitleControl videoSubtitleControl, eu.a a9) {
        Intrinsics.h(a9, "bean");
        videoSubtitleControl.q0(a9);
        return Unit.a;
    }

    public static final /* synthetic */ Set q(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.F;
    }

    private final void q0(eu.a object) {
        Object object2 = com.transsion.subtitle.a.a;
        Object object3 = VideoSubtitleControl.class;
        Object object4 = ((Class)object3).getSimpleName();
        boolean bl = this.G;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> subtitleSelectFromSearch() --> \u641c\u7d22\u5b57\u5e55\u9009\u4e2d --> \u76f4\u63a5\u8bbe\u7f6e\u4f7f\u7528 --> isOpenBilingual = ");
        stringBuilder.append(bl);
        object4 = stringBuilder.toString();
        ((com.transsion.subtitle.a)object2).a((String)object4);
        boolean bl2 = this.G;
        object4 = "";
        bl = false;
        Object object5 = null;
        boolean bl3 = true;
        if (bl2) {
            CharSequence charSequence;
            Object object6;
            String string2;
            boolean bl4;
            object2 = ((Iterable)this.l).iterator();
            while (true) {
                boolean bl5;
                bl4 = object2.hasNext();
                string2 = "1st";
                if (!bl4) break;
                object6 = (eu.a)object2.next();
                boolean bl6 = ((eu.a)object6).f();
                if (!bl6 || !(bl5 = TextUtils.equals(charSequence = ((eu.a)object6).a(), string2))) continue;
                ((eu.a)object6).l(false);
                ((eu.a)object6).g((String)object4);
                object6 = com.transsion.subtitle.a.a;
                string2 = ((Class)object3).getSimpleName();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append(" --> subtitleSelectFromSearch() --> \u8fd9\u91cc\u9ed8\u8ba4\u66ff\u6362 1st --> it.isSelect = false");
                string2 = ((StringBuilder)charSequence).toString();
                ((com.transsion.subtitle.a)object6).a(string2);
            }
            object2 = ((Iterable)this.l).iterator();
            while (bl = object2.hasNext()) {
                object5 = (eu.a)object2.next();
                object6 = ((eu.a)object5).b().getId();
                bl4 = Intrinsics.c(object6, charSequence = ((eu.a)object).b().getId());
                if (!bl4) continue;
                ((eu.a)object5).l(bl3);
                ((eu.a)object5).g(string2);
                object5 = com.transsion.subtitle.a.a;
                object6 = ((Class)object3).getSimpleName();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object6);
                ((StringBuilder)charSequence).append(" --> subtitleSelectFromSearch() --> \u8fd9\u91cc\u9ed8\u8ba4\u66ff\u6362 1st --> it.isSelect = true");
                object6 = ((StringBuilder)charSequence).toString();
                ((com.transsion.subtitle.a)object5).a((String)object6);
            }
        } else {
            Object object7;
            boolean bl7;
            object2 = ((Iterable)this.l).iterator();
            while (bl7 = object2.hasNext()) {
                object7 = (eu.a)object2.next();
                boolean bl8 = ((eu.a)object7).f();
                if (!bl8) continue;
                ((eu.a)object7).l(false);
            }
            object2 = com.transsion.subtitle.a.a;
            object5 = ((Class)object3).getSimpleName();
            object7 = new StringBuilder();
            ((StringBuilder)object7).append((String)object5);
            ((StringBuilder)object7).append(" --> subtitleSelectFromSearch() --> \u80fd\u4ece\u641c\u7d22\u9009\u4e2d\u56de\u8c03\uff0c\u4e00\u5b9a\u5728\u5b57\u5e55\u5217\u8868\u91cc\u9762\u4e86");
            object5 = ((StringBuilder)object7).toString();
            ((com.transsion.subtitle.a)object2).a((String)object5);
            object2 = ((Iterable)this.l).iterator();
            while (bl = object2.hasNext()) {
                String string3;
                object5 = (eu.a)object2.next();
                object7 = ((eu.a)object).b().getId();
                bl7 = Intrinsics.c(object7, string3 = ((eu.a)object5).b().getId());
                if (!bl7) continue;
                ((eu.a)object5).l(bl3);
            }
            object2 = com.transsion.subtitle.a.a;
            object5 = ((Class)object3).getSimpleName();
            object7 = new StringBuilder();
            ((StringBuilder)object7).append((String)object5);
            ((StringBuilder)object7).append(" --> subtitleSelectFromSearch() --> \u627e\u5230ID\u76f8\u540c\u7684\u54ea\u4e2a\u8bbe\u7f6e \u9009\u4e2d");
            object5 = ((StringBuilder)object7).toString();
            ((com.transsion.subtitle.a)object2).a((String)object5);
        }
        object2 = (SimpleSubtitleView)this.t.get("top");
        this.f0((eu.a)object, (SimpleSubtitleView)object2, bl3);
        object2 = com.transsion.subtitle.a.a;
        object3 = ((Class)object3).getSimpleName();
        object = ((eu.a)object).b().getId();
        object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object3);
        object3 = " --> subtitleSelectFromSearch() --> \u8bbe\u7f6e\u5b57\u5e55 --> bean.id = ";
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append((String)object);
        object = ((StringBuilder)object5).toString();
        ((com.transsion.subtitle.a)object2).a((String)object);
        object = this.j;
        if (object != null) {
            int n8;
            object2 = Utils.a();
            if (object2 != null && (object2 = ((Context)object2).getString(n8 = R$string.subtitle_switch_toast)) != null) {
                object4 = object2;
            }
            object.invoke(object4);
        }
    }

    public static final /* synthetic */ Function3 r(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.g;
    }

    public static final /* synthetic */ Function2 s(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.k;
    }

    public static final /* synthetic */ ViewGroup t(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.u;
    }

    public static final /* synthetic */ Map u(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.t;
    }

    private static final VideoDetailPlayDao u0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static final /* synthetic */ VideoDetailPlayDao v(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.H();
    }

    public static final /* synthetic */ boolean w(VideoSubtitleControl videoSubtitleControl) {
        return videoSubtitleControl.G;
    }

    public static final /* synthetic */ void x(VideoSubtitleControl videoSubtitleControl, boolean bl) {
        videoSubtitleControl.Q(bl);
    }

    public static final /* synthetic */ void y(VideoSubtitleControl videoSubtitleControl, boolean bl) {
        videoSubtitleControl.V(bl);
    }

    public static final /* synthetic */ void z(VideoSubtitleControl videoSubtitleControl, eu.a a9) {
        videoSubtitleControl.W(a9);
    }

    public final void F(LocalVideoUiType localVideoUiType, Function2 function2, Function1 function1) {
        Intrinsics.h((Object)localVideoUiType, "uitType");
        Intrinsics.h(function2, "switchCallback");
        Intrinsics.h(function1, "settingCallback");
        this.y.put(localVideoUiType, function2);
        this.z.put(localVideoUiType, function1);
    }

    public final Map G() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return linkedHashMap;
    }

    public final boolean L() {
        return this.o;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void N() {
        Object object;
        Object object2;
        Object object3;
        block8: {
            boolean bl;
            object3 = com.transsion.subtitle.a.a;
            object2 = VideoSubtitleControl.class.getSimpleName();
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(" --> onDestroy()");
            object2 = ((StringBuilder)object).toString();
            ((com.transsion.subtitle.a)object3).a((String)object2);
            object3 = this.t.entrySet().iterator();
            while (bl = object3.hasNext()) {
                object2 = (Map.Entry)object3.next();
                object = (SimpleSubtitleView)object2.getValue();
                if (object != null) {
                    ((SimpleSubtitleView)object).stop();
                }
                if ((object2 = (SimpleSubtitleView)object2.getValue()) == null) continue;
                ((SimpleSubtitleView)object2).destroy();
            }
            boolean bl2 = this.m;
            if (bl2) {
                Throwable throwable2;
                block7: {
                    try {
                        object3 = Result.Companion;
                        object3 = this.v;
                        object3 = object3.entrySet();
                        object3 = object3.iterator();
                        while (bl = object3.hasNext()) {
                            boolean bl3;
                            object2 = object3.next();
                            object2 = (Map.Entry)object2;
                            object2 = object2.getValue();
                            object2 = (Map)object2;
                            object2 = object2.entrySet();
                            object2 = object2.iterator();
                            while (bl3 = object2.hasNext()) {
                                object = object2.next();
                                object = (Map.Entry)object;
                                object = object.getValue();
                                if ((object = (SimpleSubtitleView)object) == null) continue;
                                ((SimpleSubtitleView)object).destroy();
                            }
                        }
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                    object3 = Unit.a;
                    Result.constructor-impl(object3);
                    break block8;
                }
                object2 = Result.Companion;
                object3 = ResultKt.a(throwable2);
                Result.constructor-impl(object3);
            }
        }
        this.t.clear();
        this.y.clear();
        this.z.clear();
        object3 = com.transsion.subtitle.h.a;
        object2 = ((h$a)object3).b();
        object = this.D;
        object2.c((a)object);
        object2 = ((h$a)object3).b();
        object = this.C;
        object2.f((hu.c)object);
        ((h$a)object3).b().reset();
    }

    public final void O(eu.a object) {
        Intrinsics.h(object, "bean");
        Object object2 = com.transsion.subtitle.a.a;
        Object object3 = VideoSubtitleControl.class;
        Object object4 = ((Class)object3).getSimpleName();
        String string2 = ((eu.a)object).b().getLan();
        String string3 = ((eu.a)object).b().getLanName();
        boolean bl = ((eu.a)object).d();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> onDetailPageSubtitleSelect--> ");
        stringBuilder.append(string2);
        object4 = ", ";
        stringBuilder.append((String)object4);
        stringBuilder.append(string3);
        stringBuilder.append((String)object4);
        stringBuilder.append(bl);
        object4 = stringBuilder.toString();
        ((com.transsion.subtitle.a)object2).a((String)object4);
        boolean n8 = ((eu.a)object).d();
        string2 = null;
        if (n8) {
            object2 = this.I;
            object3 = null;
            ((VideoSubtitleControl$c)object2).k((eu.a)object, null, false, (eu.a)object);
        } else {
            object4 = nh.m.a;
            boolean bl2 = ((m)object4).e();
            if (!bl2) {
                object = com.tn.lib.widget.toast.core.h.a;
                int n9 = com.transsion.baseui.R$string.base_network_fail;
                ((com.tn.lib.widget.toast.core.h)object).k(n9);
                return;
            }
            ((eu.a)object).b().setStatus(2);
            object4 = ((eu.a)object).b();
            boolean bl3 = true;
            ((SubtitleDownloadTable)object4).setSetImmediately(bl3);
            object3 = ((Class)object3).getSimpleName();
            object4 = this.p;
            if (object4 != null) {
                string2 = ((DownloadBean)object4).getTotalTitleName();
            }
            object4 = ((eu.a)object).b();
            int n10 = ((SubtitleDownloadTable)object4).getType();
            string3 = ((eu.a)object).b().getSubtitleName();
            String string4 = ((eu.a)object).b().getResourceId();
            stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(" --> DetailPage downloadSubtitle() --> \u5185\u7f6e\u5b57\u5e55\u5217\u8868\uff0c\u4e0b\u8f7d\u5b57\u5e55\uff0cname = ");
            stringBuilder.append(string2);
            stringBuilder.append(", subtype = ");
            stringBuilder.append(n10);
            stringBuilder.append(",\"  download subtitleName = ");
            stringBuilder.append(string3);
            stringBuilder.append(", subResourceId = ");
            stringBuilder.append(string4);
            stringBuilder.append("~");
            object3 = stringBuilder.toString();
            ((com.transsion.subtitle.a)object2).a((String)object3);
            object2 = com.transsion.subtitle.h.a.b();
            object2.h((eu.a)object);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void P(LocalVideoUiType var1_1) {
        block11: {
            var2_2 = "type";
            Intrinsics.h(var1_1, (String)var2_2);
            this.r = var1_1;
            var3_3 = this.m;
            var4_4 = "bottom";
            var5_5 = VideoSubtitleControl.class;
            var6_6 = "top";
            if (!var3_3) break block11;
            var2_2 = (Map)this.v.get(var1_1);
            if (var2_2 == null) {
                var2_2 = new Object();
            }
            this.t = var2_2;
            var2_2 = this.w;
            var7_7 = this.r;
            var2_2 = (ViewGroup)var2_2.get(var7_7);
            this.u = var2_2;
            var2_2 = com.transsion.subtitle.a.a;
            var7_7 = var5_5.getSimpleName();
            var8_8 = this.r;
            var9_9 = this.F;
            var10_10 = var9_9.size();
            var11_11 /* !! */  = new StringBuilder();
            var11_11 /* !! */ .append((String)var7_7);
            var11_11 /* !! */ .append(" --> onLocalUiChanged() --> currentUiType = ");
            var11_11 /* !! */ .append(var8_8);
            var11_11 /* !! */ .append(" --> subtitleSelectList.size = ");
            var11_11 /* !! */ .append(var10_10);
            var7_7 = var11_11 /* !! */ .toString();
            var2_2.a((String)var7_7);
            var2_2 = ((Iterable)this.F).iterator();
            while (var12_12 = var2_2.hasNext()) {
                block12: {
                    block10: {
                        block16: {
                            block15: {
                                block13: {
                                    block14: {
                                        var7_7 = (eu.a)var2_2.next();
                                        var13_13 = this.G;
                                        var10_10 = 1;
                                        if (!var13_13) break block12;
                                        var8_8 = var7_7.a();
                                        var14_14 = var8_8.hashCode();
                                        if (!var14_14) break block13;
                                        var15_15 = 50770;
                                        if (var14_14 == var15_15) break block14;
                                        var10_10 = 51560;
                                        if (var14_14 == var10_10 && (var13_13 = var8_8.equals(var9_9 = "2nd"))) {
                                            var8_8 = (SimpleSubtitleView)this.t.get(var4_4);
lbl49:
                                            // 2 sources

                                            while (true) {
                                                var10_10 = 0;
                                                var9_9 = null;
                                                break block10;
                                                break;
                                            }
                                        }
                                        break block15;
                                    }
                                    var11_11 /* !! */  = "1st";
                                    var13_13 = var8_8.equals(var11_11 /* !! */ );
                                    if (!var13_13) break block15;
                                    var8_8 = (SimpleSubtitleView)this.t.get(var6_6);
                                    break block10;
                                }
                                var11_11 /* !! */  = "";
                                var13_13 = var8_8.equals(var11_11 /* !! */ );
                                if (var13_13) break block16;
                            }
                            var13_13 = false;
                            var8_8 = null;
                            ** continue;
                        }
                        var8_8 = (SimpleSubtitleView)this.t.get(var6_6);
                    }
                    this.f0((eu.a)var7_7, (SimpleSubtitleView)var8_8, (boolean)var10_10);
                    continue;
                }
                var8_8 = (SimpleSubtitleView)this.t.get(var6_6);
                this.f0((eu.a)var7_7, (SimpleSubtitleView)var8_8, (boolean)var10_10);
            }
        }
        if ((var2_2 = this.q) != null) {
            var6_6 = (SimpleSubtitleView)this.t.get(var6_6);
            var4_4 = (SimpleSubtitleView)this.t.get(var4_4);
            var7_7 = this.u;
            var2_2.i((SimpleSubtitleView)var6_6, (SimpleSubtitleView)var4_4, (LocalVideoUiType)var1_1, (ViewGroup)var7_7);
        }
        var1_1 = com.transsion.subtitle.a.a;
        var2_2 = var5_5.getSimpleName();
        var4_4 = new StringBuilder();
        var4_4.append((String)var2_2);
        var4_4.append(" --> onLocalUiChanged() --> \u9875\u9762\u5207\u6362\u5237\u65b0\u5b57\u5e55\u4f4d\u7f6e\u4fe1\u606f");
        var2_2 = var4_4.toString();
        var1_1.a((String)var2_2);
    }

    public final void R() {
        boolean bl;
        Iterator iterator = this.t.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView)iterator.next().getValue();
            if (simpleSubtitleView == null) continue;
            simpleSubtitleView.pause();
        }
    }

    public final void S(long l8) {
        this.E = l8;
    }

    public final void T() {
        boolean bl;
        Iterator iterator = this.t.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView)iterator.next().getValue();
            if (simpleSubtitleView == null) continue;
            simpleSubtitleView.resume();
        }
    }

    public final void U() {
    }

    public final void Z() {
        Object object;
        Map.Entry entry;
        boolean bl;
        this.H = "";
        this.l.clear();
        Object object2 = this.t.entrySet().iterator();
        while (bl = object2.hasNext()) {
            entry = object2.next();
            object = (SimpleSubtitleView)entry.getValue();
            if (object != null) {
                ((SimpleSubtitleView)object).reset();
            }
            if ((entry = (SimpleSubtitleView)entry.getValue()) == null) continue;
            jg.c.g((View)((Object)entry));
        }
        object2 = com.transsion.subtitle.a.a;
        entry = VideoSubtitleControl.class.getSimpleName();
        object = new StringBuilder();
        ((StringBuilder)object).append((String)((Object)entry));
        ((StringBuilder)object).append(" --> reset() --> \u91cd\u7f6e\u8d44\u6e90");
        entry = ((StringBuilder)object).toString();
        ((com.transsion.subtitle.a)object2).a((String)((Object)entry));
        com.transsion.subtitle.h.a.b().reset();
    }

    public final void b0(LocalVideoUiType object, TextView object2, SimpleSubtitleView object3, SimpleSubtitleView object4, ViewGroup viewGroup, boolean bl) {
        Object object5;
        Intrinsics.h(object, "uiType");
        this.m = bl;
        this.u = viewGroup;
        Object object6 = this.t;
        String string2 = "top";
        object6.put(string2, object3);
        object6 = this.t;
        String string3 = "bottom";
        object6.put(string3, object4);
        if (bl) {
            object5 = new LinkedHashMap();
            object5.put(string2, object3);
            object5.put(string3, object4);
            this.v.put(object, object5);
            object5 = this.w;
            object6 = this.u;
            object5.put(object, object6);
        }
        object5 = com.transsion.subtitle.h.a.b();
        object5.reset();
        if (object2 != null) {
            object5 = new c(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object5);
        }
        if (object3 != null) {
            this.K((SimpleSubtitleView)object3);
        }
        if (object4 != null) {
            this.K((SimpleSubtitleView)object4);
        }
        if ((object2 = this.q) != null) {
            ((f)object2).i((SimpleSubtitleView)object3, (SimpleSubtitleView)object4, (LocalVideoUiType)((Object)object), viewGroup);
        }
        object2 = com.transsion.subtitle.a.a;
        object3 = VideoSubtitleControl.class.getSimpleName();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(" --> setData() --> uiType = ");
        ((StringBuilder)object4).append(object);
        ((StringBuilder)object4).append(" --> END");
        object = ((StringBuilder)object4).toString();
        ((com.transsion.subtitle.a)object2).a((String)object);
    }

    public final void d0(boolean bl) {
        this.o = bl;
    }

    public final void e0(Function1 function1) {
        this.x = function1;
    }

    public final void h0(List object) {
        int n8;
        this.Z();
        Object object2 = object;
        object2 = (Collection)object;
        Object object3 = VideoSubtitleControl.class;
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            int n9;
            object2 = com.transsion.subtitle.a.a;
            Object object4 = ((Class)object3).getSimpleName();
            int n10 = object.size();
            Object object5 = new StringBuilder();
            ((StringBuilder)object5).append((String)object4);
            ((StringBuilder)object5).append(" --> setSubtitleDataList() --> \u5f53\u524d\u53ef\u7528\u5b57\u5e55\u6570\u91cf -- size = ");
            ((StringBuilder)object5).append(n10);
            object4 = ((StringBuilder)object5).toString();
            ((com.transsion.subtitle.a)object2).a((String)object4);
            object2 = new LinkedHashMap();
            object4 = object.listIterator();
            while ((n10 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                Object object6 = (eu.a)object4.next();
                ((eu.a)object6).l(false);
                object5 = ((eu.a)object6).b().getId();
                boolean bl = object2.containsKey(object5);
                if (bl && (bl = object2.containsValue(object5 = ((eu.a)object6).b().getName()))) {
                    object5 = com.transsion.subtitle.a.a;
                    String string2 = ((Class)object3).getSimpleName();
                    object6 = ((eu.a)object6).b().getName();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    string2 = " --> setSubtitleDataList() --> Repeated\uff0cremove~  name = ";
                    stringBuilder.append(string2);
                    stringBuilder.append((String)object6);
                    object6 = stringBuilder.toString();
                    ((com.transsion.subtitle.a)object5).a((String)object6);
                    object4.remove();
                    continue;
                }
                object5 = ((eu.a)object6).b().getId();
                object6 = ((eu.a)object6).b().getName();
                object2.put(object5, object6);
            }
            n8 = object.size();
            if (n8 > (n9 = 1)) {
                object2 = new VideoSubtitleControl$setSubtitleDataList$$inlined$sortBy$1();
                CollectionsKt.A((List)object, (Comparator)object2);
            }
            this.l.clear();
            object2 = this.l;
            object = (Collection)object;
            object2.addAll(object);
            object = this.i;
            object2 = this.l;
            object.invoke(object2);
            this.J();
            return;
        }
        object = this.l;
        boolean bl = object.isEmpty();
        if (!bl) {
            return;
        }
        object = com.transsion.subtitle.a.a;
        object2 = ((Class)object3).getSimpleName();
        object3 = this.p;
        if (object3 != null) {
            object3 = ((DownloadBean)object3).getSubtitleResId();
        } else {
            boolean bl2 = false;
            object3 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> setSubtitleDataList() --> \u65e0\u5b57\u5e55 --> subtitleResId:");
        stringBuilder.append((String)object3);
        object2 = stringBuilder.toString();
        ((com.transsion.subtitle.a)object).a((String)object2);
    }

    public final void i0(hu.a a9) {
        Intrinsics.h(a9, "callback");
    }

    public final void j0(DownloadBean downloadBean) {
        this.p = downloadBean;
    }

    public final void k0(Function1 function1) {
        Intrinsics.h(function1, "callback");
    }

    public final void l0(boolean bl, boolean bl2) {
        boolean bl3;
        Object object = sm.f.c.a();
        boolean bl4 = true;
        if ((object = ((sm.f)object).c("sa_show_no_subtitle_tips", bl4)) != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.m1((String)object)) != null) {
            bl3 = (Boolean)object;
        } else {
            bl3 = false;
            object = null;
        }
        if (!bl3 && !bl2) {
            return;
        }
        Object object2 = this.a;
        bl2 = ((Activity)object2).isDestroyed();
        if (!bl2 && !(bl2 = ((Activity)(object2 = this.a)).isFinishing())) {
            boolean bl5;
            object2 = this.a;
            SubtitleMainDialog2$a subtitleMainDialog2$a = SubtitleMainDialog2.x;
            object = this.r;
            LocalVideoUiType localVideoUiType = LocalVideoUiType.LAND;
            if (object == localVideoUiType) {
                bl5 = bl4;
            } else {
                bl5 = false;
                localVideoUiType = null;
            }
            List list2 = this.d;
            DownloadBean downloadBean = this.p;
            String string2 = this.b;
            SubtitleMainDialog2 subtitleMainDialog2 = subtitleMainDialog2$a.a(bl5, bl, list2, downloadBean, string2);
            object = "fragment_subtitle_main_dialog";
            subtitleMainDialog2.k0((Context)object2, (String)object);
            object2 = this.I;
            subtitleMainDialog2.F0((b)object2);
        }
    }

    public final void r0(List list2) {
        Intrinsics.h(list2, "dubs");
        this.d = list2;
    }

    public final void s0(long l8) {
        this.n = l8;
    }

    public final void t0(float f9) {
        this.c = f9;
    }
}

