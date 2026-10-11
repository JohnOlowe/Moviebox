/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.a;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$a;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$checkDownloadSubtitle$1$1;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$getSubtitleList$1;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$resDownloadListener$1;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;

public final class UGCVideoSubtitleManagerImp
implements b {
    public static final UGCVideoSubtitleManagerImp$a f;
    private Set b;
    private final String c;
    private final n0 d;
    private final UGCVideoSubtitleManagerImp$resDownloadListener$1 e;

    static {
        UGCVideoSubtitleManagerImp$a uGCVideoSubtitleManagerImp$a;
        f = uGCVideoSubtitleManagerImp$a = new UGCVideoSubtitleManagerImp$a(null);
    }

    public UGCVideoSubtitleManagerImp() {
        Object object = new CopyOnWriteArraySet();
        this.b = object;
        this.c = object = UGCVideoSubtitleManagerImp.class.getSimpleName();
        this.d = object = o0.a(y0.c());
        this.e = object = new UGCVideoSubtitleManagerImp$resDownloadListener$1(this);
    }

    public static /* synthetic */ Unit g(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        return UGCVideoSubtitleManagerImp.m(uGCVideoSubtitleManagerImp, function1, downloadBean, bl);
    }

    public static final /* synthetic */ String i(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp) {
        return uGCVideoSubtitleManagerImp.c;
    }

    public static final /* synthetic */ Set j(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp) {
        return uGCVideoSubtitleManagerImp.b;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void k(DownloadBean downloadBean, Function1 function1) {
        UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp = this;
        Object object = function1;
        int n8 = downloadBean.isVideo();
        if (n8 != 0 && (n8 = downloadBean.isMusic()) == 0) {
            Object object2 = m.a;
            n8 = ((m)object2).e();
            boolean bl = true;
            if (n8 == 0) {
                object = lg.a.a;
                object2 = com.transsion.ugcvideodetail.hepler.subtitle.manager.b.a.c();
                String string2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" checkDownloadSubtitle ,\u65e0\u7f51\u7edc\u4e0d\u505a\u68c0\u6d4b");
                string2 = stringBuilder.toString();
                ((a$a)object).x((String)object2, string2, bl);
                return;
            }
            object2 = downloadBean.getUgcVideoId();
            if (object2 != null && (n8 = object2.length()) != 0) {
                String string3 = downloadBean.getResourceId();
                if (string3 != null && (n8 = string3.length()) != 0) {
                    object2 = downloadBean.getSubtitleIdType();
                    if (object2 == null) {
                        n8 = downloadBean.isStream() ? 1 : 0;
                        object2 = n8 != 0 ? "StreamId" : "ResourceId";
                    }
                    Object object3 = object2;
                    object2 = lg.a.a;
                    Object object4 = a.a.a();
                    String string4 = uGCVideoSubtitleManagerImp.c;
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
                    stringBuilder.append(string3);
                    stringBuilder.append(" idType:");
                    stringBuilder.append((String)object3);
                    String string8 = stringBuilder.toString();
                    ((a$a)object2).c((String)object4, string8, bl);
                    object4 = SubtitleDownloadManager.a;
                    String string9 = downloadBean.getSubjectId();
                    string5 = downloadBean.getSubtitleResId();
                    string6 = downloadBean.getUgcVideoId();
                    string7 = downloadBean.getUgcVideoCollectionId();
                    String string10 = downloadBean.getOps();
                    object2 = downloadBean;
                    c c9 = new c(uGCVideoSubtitleManagerImp, (Function1)object, downloadBean);
                    ((SubtitleDownloadManager)object4).f(string9, string5, string3, string6, string7, string10, (String)object3, c9);
                    return;
                }
                a$a a$a = lg.a.a;
                String string11 = a.a.a();
                object2 = uGCVideoSubtitleManagerImp.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                object2 = " checkUGCVideoSubtitle fail\uff0cUGC\u89c6\u9891\u7f3a\u5c11resourceId\uff08videoResourceId\uff09";
                stringBuilder.append((String)object2);
                String string12 = stringBuilder.toString();
                int n9 = 4;
                a$a.f(a$a, string11, string12, false, n9, null);
                if (object != null) {
                    object2 = Boolean.FALSE;
                    object.invoke(object2);
                }
                return;
            }
            a$a a$a = lg.a.a;
            String string13 = a.a.a();
            object2 = uGCVideoSubtitleManagerImp.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            object2 = " checkUGCVideoSubtitle fail\uff0cUGC\u89c6\u9891\u7f3a\u5c11ugcVideoId";
            stringBuilder.append((String)object2);
            String string14 = stringBuilder.toString();
            int n10 = 4;
            Object var13_27 = null;
            Object var12_24 = null;
            a$a.f(a$a, string13, string14, false, n10, null);
            if (object != null) {
                object2 = Boolean.FALSE;
                object.invoke(object2);
            }
            return;
        }
        a$a a$a = lg.a.a;
        String string15 = com.transsion.ugcvideodetail.hepler.subtitle.manager.b.a.c();
        Object object5 = uGCVideoSubtitleManagerImp.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object5);
        object5 = " checkDownloadSubtitle fail\uff0c has no shorTvId";
        stringBuilder.append((String)object5);
        String string16 = stringBuilder.toString();
        int n11 = 4;
        Object var13_28 = null;
        Object var12_25 = null;
        a$a.f(a$a, string15, string16, false, n11, null);
        if (object != null) {
            object5 = Boolean.FALSE;
            object.invoke(object5);
        }
    }

    static /* synthetic */ void l(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, DownloadBean downloadBean, Function1 function1, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function1 = null;
        }
        uGCVideoSubtitleManagerImp.k(downloadBean, function1);
    }

    private static final Unit m(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean bl) {
        n0 n02 = uGCVideoSubtitleManagerImp.d;
        UGCVideoSubtitleManagerImp$checkDownloadSubtitle$1$1 uGCVideoSubtitleManagerImp$checkDownloadSubtitle$1$1 = new UGCVideoSubtitleManagerImp$checkDownloadSubtitle$1$1(function1, bl, uGCVideoSubtitleManagerImp, downloadBean, null);
        i.d(n02, null, null, uGCVideoSubtitleManagerImp$checkDownloadSubtitle$1$1, 3, null);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public Object a(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof UGCVideoSubtitleManagerImp$getSubtitleList$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (UGCVideoSubtitleManagerImp$getSubtitleList$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new UGCVideoSubtitleManagerImp$getSubtitleList$1(this, (Continuation)var2_2);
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

    public void b(com.transsion.subtitle_download.a a9) {
        Intrinsics.h(a9, "listener");
        SubtitleDownloadManager.a.b(a9);
    }

    public void c(com.transsion.subtitle_download.a a9) {
        Intrinsics.h(a9, "listener");
        SubtitleDownloadManager.a.s(a9);
    }

    public void d(hu.c c9) {
        Intrinsics.h(c9, "listener");
        this.b.add(c9);
    }

    public void e(DownloadBean downloadBean, Function1 function1) {
        Intrinsics.h(downloadBean, "bean");
        UGCVideoSubtitleManagerImp.l(this, downloadBean, null, 2, null);
    }

    public void f(hu.c c9) {
        Intrinsics.h(c9, "listener");
        this.b.remove(c9);
    }

    public void h(eu.a object) {
        Intrinsics.h(object, "bean");
        SubtitleDownloadManager subtitleDownloadManager = SubtitleDownloadManager.a;
        object = ((eu.a)object).b();
        subtitleDownloadManager.d((SubtitleDownloadTable)object);
    }
}

