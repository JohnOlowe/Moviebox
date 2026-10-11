package com.transsion.ugcvideodetail.hepler.subtitle;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.d;
import com.transsion.ugcvideodetail.R$string;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b;
import hu.c;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

/* compiled from: source */
public final class UGCImmVideoSubtitleControlImp implements b, c {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final FragmentActivity f68506a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f68507b;

    /* renamed from: c  reason: collision with root package name */
    private final ViewGroup f68508c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final SimpleSubtitleView f68509d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final a f68510e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final UGCImmVideo f68511f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final UGCVideoPlayStream f68512g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final String f68513h = "UGCVideoSubtitleCtr";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Function1 f68514i;

    /* renamed from: j  reason: collision with root package name */
    private Function1 f68515j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f68516k = true;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f68517l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public float f68518m = 1.0f;

    /* renamed from: n  reason: collision with root package name */
    private final String f68519n;

    /* renamed from: o  reason: collision with root package name */
    private final UGCImmVideoSubtitleControlImp$downloadListener$1 f68520o;

    /* compiled from: source */
    public static final class a implements i5.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoSubtitleControlImp f68521a;

        a(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
            this.f68521a = uGCImmVideoSubtitleControlImp;
        }

        public long getCurrentPosition() {
            return this.f68521a.f68517l;
        }

        public Float getSpeed() {
            return Float.valueOf(this.f68521a.f68518m);
        }

        public boolean isPlaying() {
            return this.f68521a.f68516k;
        }
    }

    public UGCImmVideoSubtitleControlImp(FragmentActivity fragmentActivity, String str, ViewGroup viewGroup, SimpleSubtitleView simpleSubtitleView, a aVar, UGCImmVideo uGCImmVideo, UGCVideoPlayStream uGCVideoPlayStream) {
        String str2;
        UGCVideo ugcVideo;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str, "pageName");
        Intrinsics.h(viewGroup, "subtitleLayout");
        Intrinsics.h(simpleSubtitleView, "subtitleView");
        this.f68506a = fragmentActivity;
        this.f68507b = str;
        this.f68508c = viewGroup;
        this.f68509d = simpleSubtitleView;
        this.f68510e = aVar;
        this.f68511f = uGCImmVideo;
        this.f68512g = uGCVideoPlayStream;
        String str3 = null;
        if (uGCImmVideo == null || (ugcVideo = uGCImmVideo.getUgcVideo()) == null) {
            str2 = null;
        } else {
            str2 = ugcVideo.getUgcVideoId();
        }
        this.f68519n = str2 + "_" + (uGCVideoPlayStream != null ? uGCVideoPlayStream.getIdType() : str3);
        UGCImmVideoSubtitleControlImp$downloadListener$1 uGCImmVideoSubtitleControlImp$downloadListener$1 = new UGCImmVideoSubtitleControlImp$downloadListener$1(this);
        this.f68520o = uGCImmVideoSubtitleControlImp$downloadListener$1;
        if (aVar != null) {
            aVar.b();
        }
        b.a aVar2 = b.f68537a;
        aVar2.b().b(uGCImmVideoSubtitleControlImp$downloadListener$1);
        aVar2.b().d(this);
        w(simpleSubtitleView);
    }

    private final void A() {
        this.f68509d.turnOff(false);
        jg.c.k(this.f68508c);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01c8 A[LOOP:2: B:45:0x01c2->B:47:0x01c8, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x01f3  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(java.util.List r19, java.lang.String r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            java.util.Locale r2 = com.transsion.subtitle.helper.e.a()
            lg.a$a r9 = lg.a.f27369a
            java.lang.String r4 = r0.f68513h
            java.lang.String r3 = r2.getLanguage()
            java.lang.String r5 = r2.getCountry()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = " initDefaultSubtitle() --> cur language = "
            r6.append(r7)
            r6.append(r3)
            java.lang.String r3 = " -- country = "
            r6.append(r3)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r9
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            com.transsion.baselib.report.launch.b r3 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r3 = r3.b()
            java.lang.String r4 = "k_subtitle_language"
            java.lang.String r10 = ""
            java.lang.String r11 = r3.getString(r4, r10)
            java.lang.String r4 = r0.f68513h
            int r3 = r19.size()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = " initDefaultSubtitle() --> savedDiffId = "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r6 = " -- savedLan = "
            r5.append(r6)
            r5.append(r11)
            java.lang.String r6 = ", subListSize:"
            r5.append(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            r6 = 0
            r3 = r9
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            java.util.Iterator r3 = r19.iterator()
            r4 = 0
            r5 = r4
        L_0x0074:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x0149
            java.lang.Object r6 = r3.next()
            eu.a r6 = (eu.a) r6
            boolean r7 = r6.d()
            if (r7 != 0) goto L_0x0087
            goto L_0x0074
        L_0x0087:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r7 = r6.b()
            java.lang.String r7 = r7.getLan()
            java.lang.String r8 = "en"
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
            if (r7 == 0) goto L_0x0098
            r4 = r6
        L_0x0098:
            if (r1 == 0) goto L_0x00a0
            int r7 = r20.length()
            if (r7 != 0) goto L_0x00d5
        L_0x00a0:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r7 = r6.b()
            java.lang.String r7 = r7.getLanName()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r11)
            if (r7 == 0) goto L_0x00d5
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r6.b()
            java.lang.String r10 = r5.getId()
            lg.a$a r12 = lg.a.f27369a
            java.lang.String r13 = r0.f68513h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = " initDefaultSubtitle() --> 使用之前选择的语言 local set savedLan = "
            r5.append(r7)
            r5.append(r11)
            java.lang.String r14 = r5.toString()
            r16 = 4
            r17 = 0
            r15 = 0
            lg.a.C0299a.f(r12, r13, r14, r15, r16, r17)
        L_0x00d3:
            r5 = r6
            goto L_0x0074
        L_0x00d5:
            if (r1 == 0) goto L_0x00dd
            int r7 = r20.length()
            if (r7 != 0) goto L_0x0115
        L_0x00dd:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r7 = r6.b()
            java.lang.String r7 = r7.getLanAbbr()
            java.lang.String r8 = r2.getLanguage()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
            if (r7 == 0) goto L_0x0115
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r6.b()
            java.lang.String r10 = r5.getId()
            lg.a$a r12 = lg.a.f27369a
            java.lang.String r13 = r0.f68513h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = " initDefaultSubtitle() --> 没有自己选择的默认语言，使用手机语言 -- phone set def language = "
            r5.append(r7)
            r5.append(r10)
            java.lang.String r14 = r5.toString()
            r16 = 4
            r17 = 0
            r15 = 0
            lg.a.C0299a.f(r12, r13, r14, r15, r16, r17)
            goto L_0x00d3
        L_0x0115:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r7 = r6.b()
            java.lang.String r7 = r7.getId()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r1)
            if (r7 == 0) goto L_0x0074
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r6.b()
            java.lang.String r10 = r5.getId()
            lg.a$a r12 = lg.a.f27369a
            java.lang.String r13 = r0.f68513h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = " initDefaultSubtitle() --> 使用之前选择的字幕 saved flag = "
            r5.append(r7)
            r5.append(r10)
            java.lang.String r14 = r5.toString()
            r16 = 4
            r17 = 0
            r15 = 0
            lg.a.C0299a.f(r12, r13, r14, r15, r16, r17)
            goto L_0x00d3
        L_0x0149:
            int r1 = r10.length()
            if (r1 != 0) goto L_0x01b9
            if (r4 == 0) goto L_0x017b
            boolean r1 = r4.d()
            if (r1 == 0) goto L_0x017b
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r4.b()
            java.lang.String r1 = r1.getId()
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r0.f68513h
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = " initDefaultSubtitle() --> 没有设置默认语言 --> english set def language = "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r7 = r2.toString()
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            goto L_0x01ba
        L_0x017b:
            r1 = r19
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x01b9
            java.util.Iterator r1 = r19.iterator()
        L_0x0189:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x01a5
            java.lang.Object r2 = r1.next()
            eu.a r2 = (eu.a) r2
            boolean r3 = r2.d()
            if (r3 == 0) goto L_0x0189
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r2.b()
            java.lang.String r10 = r1.getId()
            r4 = r2
            goto L_0x01a6
        L_0x01a5:
            r4 = r5
        L_0x01a6:
            int r1 = r10.length()
            if (r1 != 0) goto L_0x01ba
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r0.f68513h
            r9 = 4
            r10 = 0
            java.lang.String r7 = " initDefaultSubtitle() --> 可能外部只读取到了数据库前面没下载的字幕 --> 没有对应的语言，不设置，需要用户手动设置或当前下载后自动设置上"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            return
        L_0x01b9:
            r4 = r5
        L_0x01ba:
            r1 = r19
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x01c2:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x01e0
            java.lang.Object r2 = r1.next()
            eu.a r2 = (eu.a) r2
            com.avery.subtitle.widget.SimpleSubtitleView r3 = r0.f68509d
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r2.b()
            java.lang.String r5 = r5.getPath()
            java.lang.String r2 = com.transsion.subtitle.helper.e.b(r2)
            r3.setSubtitlePath(r5, r2)
            goto L_0x01c2
        L_0x01e0:
            r0.f(r4)
            if (r4 == 0) goto L_0x01e9
            r1 = 1
            r4.l(r1)
        L_0x01e9:
            com.transsion.ugcvideodetail.hepler.subtitle.a r1 = r0.f68510e
            if (r1 == 0) goto L_0x01f8
            androidx.lifecycle.b0 r1 = r1.f()
            if (r1 == 0) goto L_0x01f8
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.q(r2)
        L_0x01f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp.v(java.util.List, java.lang.String):void");
    }

    private final void w(SimpleSubtitleView simpleSubtitleView) {
        if (simpleSubtitleView != null) {
            simpleSubtitleView.setBgColor(Utils.a().getResources().getColor(R$color.black_80));
        }
        if (simpleSubtitleView != null) {
            simpleSubtitleView.setBgdRadius(dk.a.b(8));
        }
        if (simpleSubtitleView != null) {
            simpleSubtitleView.initSubtitle(new a(this), false);
        } else {
            a.C0299a.f(lg.a.f27369a, this.f68513h, " vdSubtitle --> initSubtitle() --> null", false, 4, (Object) null);
        }
    }

    private final void y() {
        b0 e11;
        b0 d11;
        a aVar = this.f68510e;
        if (!(aVar == null || (d11 = aVar.d()) == null)) {
            d11.q((Object) null);
        }
        a aVar2 = this.f68510e;
        if (!(aVar2 == null || (e11 = aVar2.e()) == null)) {
            e11.q((Object) null);
        }
        this.f68509d.reset();
        a.C0299a.f(lg.a.f27369a, this.f68513h, " reset() --> 重置资源", false, 4, (Object) null);
    }

    public void J(boolean z10, DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f68513h;
        a.C0299a.f(aVar, str, " checkResult --> " + z10, false, 4, (Object) null);
        Function1 function1 = this.f68514i;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
    }

    public void a(Function1 function1) {
        this.f68514i = function1;
    }

    public void b(Function1 function1) {
        this.f68515j = function1;
    }

    public void c(boolean z10) {
        this.f68516k = z10;
        if (z10) {
            this.f68509d.resume();
        } else {
            this.f68509d.pause();
        }
    }

    public void d(long j11) {
        this.f68517l = j11;
    }

    public void e() {
        t1 unused = k.d(v.a(this.f68506a), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoSubtitleControlImp$checkSubtitle$1(this, (Continuation<? super UGCImmVideoSubtitleControlImp$checkSubtitle$1>) null), 3, (Object) null);
    }

    public void f(eu.a aVar) {
        Long l11;
        String str;
        Boolean bool;
        SubtitleDownloadTable b11;
        SubtitleDownloadTable b12;
        Long delay;
        SubtitleDownloadTable b13;
        SubtitleDownloadTable b14;
        SubtitleDownloadTable b15;
        SubtitleDownloadTable b16;
        String path;
        b0 c11;
        b0 d11;
        List<eu.a> list;
        String str2;
        SubtitleDownloadTable b17;
        a aVar2 = this.f68510e;
        if (!(aVar2 == null || (d11 = aVar2.d()) == null || (list = (List) d11.f()) == null)) {
            for (eu.a aVar3 : list) {
                String id2 = aVar3.b().getId();
                if (aVar == null || (b17 = aVar.b()) == null) {
                    str2 = null;
                } else {
                    str2 = b17.getId();
                }
                aVar3.l(Intrinsics.c(id2, str2));
            }
        }
        Function1 function1 = this.f68515j;
        if (function1 != null) {
            function1.invoke(aVar);
        }
        a aVar4 = this.f68510e;
        if (!(aVar4 == null || (c11 = aVar4.c()) == null)) {
            c11.q(aVar);
        }
        if (!(aVar == null || (b16 = aVar.b()) == null || (path = b16.getPath()) == null)) {
            A();
            this.f68509d.selectSubtitle(path, e.b(aVar), new c());
        }
        a.C0299a aVar5 = lg.a.f27369a;
        String str3 = this.f68513h;
        if (aVar == null || (b15 = aVar.b()) == null) {
            l11 = null;
        } else {
            l11 = b15.getDelay();
        }
        if (aVar == null || (b14 = aVar.b()) == null) {
            str = null;
        } else {
            str = b14.getLanName();
        }
        if (aVar == null || (b13 = aVar.b()) == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(b13.isAutoDownload());
        }
        aVar5.c(str3, "selectSubtitle delayDuration:" + l11 + ", name:" + str + ", isAutoDownload:" + bool, true);
        if (!(aVar == null || (b12 = aVar.b()) == null || (delay = b12.getDelay()) == null)) {
            this.f68509d.subtitleDelay(delay.longValue());
        }
        if (!(aVar == null || (b11 = aVar.b()) == null)) {
            if (!b11.isAutoDownload()) {
                com.transsion.baselib.report.launch.b.f1681a.b().putString("k_subtitle_language", b11.getLanName());
                d.f67180a.b().putString("k_subtitle_select_lan", b11.getLan());
            }
            uh.b.f35468a.e(Utils.a().getString(R$string.ugc_imm_video_enable_toast, new Object[]{b11.getName()}));
        }
        if (aVar != null) {
            x(aVar);
        }
        t1 unused = k.d(v.a(this.f68506a), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoSubtitleControlImp$selectSubtitle$6(aVar, this, (Continuation<? super UGCImmVideoSubtitleControlImp$selectSubtitle$6>) null), 3, (Object) null);
    }

    public void g(eu.a aVar) {
        c.a.b(this, aVar);
    }

    public void onDestroy() {
        y();
        jg.c.g(this.f68508c);
        this.f68509d.stop();
        this.f68509d.destroy();
        b.a aVar = b.f68537a;
        aVar.b().f(this);
        aVar.b().c(this.f68520o);
        a.C0299a.f(lg.a.f27369a, this.f68513h, " onDestroy()", false, 4, (Object) null);
    }

    public final String u() {
        return this.f68519n;
    }

    private final void x(eu.a aVar) {
    }

    /* access modifiers changed from: private */
    public static final void z(boolean z10) {
    }
}
