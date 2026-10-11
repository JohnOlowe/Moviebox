/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$a;
import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1;
import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$getSubtitleList$1;
import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$resDownloadListener$1;
import com.transsion.shorttv.subtitle.manager.b;
import com.transsion.shorttv.subtitle.manager.c;
import com.transsion.shorttv.subtitle.manager.d;
import com.transsion.shorttv.subtitle.manager.e;
import com.transsion.shorttv.utils.h;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.bean.SubtitleAppType;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.util.ArrayList;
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
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import qs.n;

public final class ShortTvVideoSubtitleManagerImp
implements b {
    public static final ShortTvVideoSubtitleManagerImp$a g;
    private Set b;
    private final String c;
    private final n0 d;
    private final Lazy e;
    private final ShortTvVideoSubtitleManagerImp$resDownloadListener$1 f;

    static {
        ShortTvVideoSubtitleManagerImp$a shortTvVideoSubtitleManagerImp$a;
        g = shortTvVideoSubtitleManagerImp$a = new ShortTvVideoSubtitleManagerImp$a(null);
    }

    public ShortTvVideoSubtitleManagerImp() {
        Object object = new CopyOnWriteArraySet();
        this.b = object;
        this.c = object = ShortTvVideoSubtitleManagerImp.class.getSimpleName();
        this.d = object = o0.a(y0.c());
        object = new c();
        this.e = object = LazyKt.b((Function0)object);
        this.f = object = new ShortTvVideoSubtitleManagerImp$resDownloadListener$1(this);
    }

    public static /* synthetic */ qs.d h() {
        return ShortTvVideoSubtitleManagerImp.r();
    }

    public static /* synthetic */ String i() {
        return ShortTvVideoSubtitleManagerImp.q();
    }

    public static /* synthetic */ Unit j(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Function1 function1, boolean bl) {
        return ShortTvVideoSubtitleManagerImp.o(shortTvVideoSubtitleManagerImp, function1, bl);
    }

    public static final /* synthetic */ String k(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp) {
        return shortTvVideoSubtitleManagerImp.c;
    }

    public static final /* synthetic */ Set l(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp) {
        return shortTvVideoSubtitleManagerImp.b;
    }

    private final void m(ts.a a9, Function1 function1) {
        int n8;
        ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp = this;
        Object object = function1;
        Object object2 = a9.d();
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = StringsKt.x(a9.d());
            if (object2 == null) {
                a$a a$a = lg.a.a;
                object2 = this.c;
                CharSequence charSequence = new StringBuilder();
                charSequence.append((String)object2);
                object2 = " checkDownloadSubtitle ,shorTvId is abnormal";
                charSequence.append((String)object2);
                String string2 = charSequence.toString();
                int n9 = 4;
                Object var11_15 = null;
                charSequence = "short_tv_subtitle";
                Object var12_17 = null;
                a$a.z(a$a, (String)charSequence, string2, false, n9, null);
                if (function1 != null) {
                    object2 = Boolean.FALSE;
                    function1.invoke(object2);
                }
                return;
            }
            object2 = m.a;
            n8 = ((m)object2).e() ? 1 : 0;
            boolean bl = true;
            String string3 = "short_tv_subtitle";
            if (n8 == 0) {
                object = lg.a.a;
                object2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                stringBuilder.append(" checkDownloadSubtitle ,\u65e0\u7f51\u7edc\u4e0d\u505a\u68c0\u6d4b");
                object2 = stringBuilder.toString();
                ((a$a)object).x(string3, (String)object2, bl);
                return;
            }
            object2 = lg.a.a;
            String string4 = this.c;
            Object object3 = a9.h();
            String string5 = a9.e();
            String string6 = a9.g();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            stringBuilder.append(" checkDownloadSubtitle, name = ");
            stringBuilder.append((String)object3);
            stringBuilder.append(" subjectId:");
            stringBuilder.append(string5);
            stringBuilder.append(" subtitleResId:");
            stringBuilder.append(string6);
            string4 = stringBuilder.toString();
            ((a$a)object2).c(string3, string4, bl);
            object3 = SubtitleDownloadManager.a;
            string5 = a9.e();
            string6 = a9.g();
            String string7 = a9.d();
            String string8 = a9.f();
            int n10 = a9.a();
            int n11 = a9.c();
            String string9 = a9.b();
            Object object4 = object2 = new e(this, function1);
            ((SubtitleDownloadManager)object3).e(string5, string6, null, string7, string8, 3, 0, n10, n11, string9, (Function1)object2);
            return;
        }
        a$a a$a = lg.a.a;
        object2 = shortTvVideoSubtitleManagerImp.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        object2 = " checkDownloadSubtitle fail\uff0c has no shorTvId";
        stringBuilder.append((String)object2);
        String string10 = stringBuilder.toString();
        int n12 = 4;
        String string11 = "short_tv_subtitle";
        a$a.f(a$a, string11, string10, false, n12, null);
        if (object != null) {
            object2 = Boolean.FALSE;
            object.invoke(object2);
        }
    }

    static /* synthetic */ void n(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, ts.a a9, Function1 function1, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function1 = null;
        }
        shortTvVideoSubtitleManagerImp.m(a9, function1);
    }

    private static final Unit o(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Function1 function1, boolean bl) {
        n0 n02 = shortTvVideoSubtitleManagerImp.d;
        ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1 shortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1 = new ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1(function1, bl, shortTvVideoSubtitleManagerImp, null);
        i.d(n02, null, null, shortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1, 3, null);
        return Unit.a;
    }

    private final qs.d p() {
        return (qs.d)this.e.getValue();
    }

    private static final String q() {
        return h.a.e().getString("k_language_short_name", null);
    }

    private static final qs.d r() {
        Object object = lr.c.a.c();
        object = object != null ? object.b() : null;
        return object;
    }

    /*
     * Unable to fully structure code
     */
    public Object a(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof ShortTvVideoSubtitleManagerImp$getSubtitleList$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (ShortTvVideoSubtitleManagerImp$getSubtitleList$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new ShortTvVideoSubtitleManagerImp$getSubtitleList$1(this, (Continuation)var2_2);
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
                var8_8 = new ts.b((SubtitleDownloadTable)var4_4);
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

    public void d(ts.b object) {
        Intrinsics.h(object, "bean");
        SubtitleDownloadManager subtitleDownloadManager = SubtitleDownloadManager.a;
        object = ((ts.b)object).a();
        subtitleDownloadManager.d((SubtitleDownloadTable)object);
    }

    public void e(vs.a a9) {
        Intrinsics.h(a9, "listener");
        this.b.add(a9);
    }

    public void f(vs.a a9) {
        Intrinsics.h(a9, "listener");
        this.b.remove(a9);
    }

    public void g(ts.a a9, Function1 function1) {
        Intrinsics.h(a9, "bean");
        this.m(a9, function1);
    }

    public void init() {
        String string2 = "mb";
        Object object = SubtitleAppType.NOVEL;
        Object object2 = object.getValue();
        boolean bl = Intrinsics.c(string2, object2);
        if (!bl) {
            object = SubtitleAppType.MB;
        }
        object2 = SubtitleDownloadManager.a;
        ((SubtitleDownloadManager)object2).k((SubtitleAppType)((Object)object));
        object = new d();
        ((SubtitleDownloadManager)object2).l((Function0)object);
        object = this.p();
        if (object != null) {
            object2 = this.f;
            object.j((n)object2);
        }
    }
}

