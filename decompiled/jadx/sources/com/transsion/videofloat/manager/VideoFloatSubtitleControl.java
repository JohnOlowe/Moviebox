package com.transsion.videofloat.manager;

import android.app.Application;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.subtitle.helper.e;
import com.transsion.videofloat.bean.FloatPlayType;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.c;

/* compiled from: source */
public final class VideoFloatSubtitleControl {

    /* renamed from: a  reason: collision with root package name */
    private final SimpleSubtitleView f70005a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final px.a f70006b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f70007c = "VideoFloatSubtitle";

    /* renamed from: d  reason: collision with root package name */
    private boolean f70008d = true;

    /* renamed from: e  reason: collision with root package name */
    private long f70009e;

    /* renamed from: f  reason: collision with root package name */
    private float f70010f = 1.0f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f70011g = LazyKt.b(new j());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f70012h = LazyKt.b(new k());

    /* compiled from: source */
    public static final class a implements i5.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoFloatSubtitleControl f70013a;

        a(VideoFloatSubtitleControl videoFloatSubtitleControl) {
            this.f70013a = videoFloatSubtitleControl;
        }

        public long getCurrentPosition() {
            return this.f70013a.k();
        }

        public Float getSpeed() {
            return Float.valueOf(this.f70013a.m());
        }

        public boolean isPlaying() {
            return this.f70013a.p();
        }
    }

    public VideoFloatSubtitleControl(SimpleSubtitleView simpleSubtitleView, px.a aVar) {
        Intrinsics.h(simpleSubtitleView, "subtitleView");
        Intrinsics.h(aVar, "floatBean");
        this.f70005a = simpleSubtitleView;
        this.f70006b = aVar;
        o();
    }

    /* access modifiers changed from: private */
    public static final c i() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).p1();
    }

    /* access modifiers changed from: private */
    public final c j() {
        return (c) this.f70012h.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao l() {
        return (VideoDetailPlayDao) this.f70011g.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01e1  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01e6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(java.lang.String r13, java.util.List r14) {
        /*
            r12 = this;
            java.util.Locale r0 = com.transsion.subtitle.helper.e.a()
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r12.f70007c
            java.lang.String r3 = r0.getLanguage()
            java.lang.String r4 = r0.getCountry()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "------------------cur  language = "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = "， country = "
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            r7 = 1
            r1.u(r2, r3, r7)
            com.transsion.baselib.report.launch.b r2 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r2 = r2.b()
            java.lang.String r3 = "k_subtitle_language"
            java.lang.String r8 = ""
            java.lang.String r9 = r2.getString(r3, r8)
            java.lang.String r2 = r12.f70007c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "initDefaultSubtitle savedDiffId = "
            r3.append(r4)
            r3.append(r13)
            java.lang.String r4 = "， savedLan = "
            r3.append(r4)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            java.util.Iterator r1 = r14.iterator()
            r2 = 0
            r3 = r2
            r4 = r3
        L_0x0063:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x0129
            java.lang.Object r5 = r1.next()
            eu.a r5 = (eu.a) r5
            boolean r6 = r5.d()
            if (r6 != 0) goto L_0x0076
            goto L_0x0063
        L_0x0076:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = r5.b()
            java.lang.String r6 = r6.getLan()
            java.lang.String r10 = "en"
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r10)
            if (r6 == 0) goto L_0x0087
            r3 = r5
        L_0x0087:
            if (r13 == 0) goto L_0x008f
            int r6 = r13.length()
            if (r6 != 0) goto L_0x00c3
        L_0x008f:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = r5.b()
            java.lang.String r6 = r6.getLanAbbr()
            java.lang.String r10 = r0.getLanguage()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r10)
            if (r6 == 0) goto L_0x00c3
            com.transsion.subtitle_download.db.SubtitleDownloadTable r4 = r5.b()
            java.lang.String r8 = r4.getId()
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r6 = r12.f70007c
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "111 phone set def language = "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            r4.c(r6, r10, r7)
        L_0x00c1:
            r4 = r5
            goto L_0x0063
        L_0x00c3:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = r5.b()
            java.lang.String r6 = r6.getId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r13)
            if (r6 == 0) goto L_0x00f2
            com.transsion.subtitle_download.db.SubtitleDownloadTable r4 = r5.b()
            java.lang.String r8 = r4.getId()
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r6 = r12.f70007c
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "222 saved flag = "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            r4.c(r6, r10, r7)
            goto L_0x00c1
        L_0x00f2:
            if (r13 == 0) goto L_0x00fa
            int r6 = r13.length()
            if (r6 != 0) goto L_0x0063
        L_0x00fa:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = r5.b()
            java.lang.String r6 = r6.getLanName()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r9)
            if (r6 == 0) goto L_0x0063
            com.transsion.subtitle_download.db.SubtitleDownloadTable r4 = r5.b()
            java.lang.String r8 = r4.getId()
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r6 = r12.f70007c
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "555 local set savedLan = "
            r10.append(r11)
            r10.append(r9)
            java.lang.String r10 = r10.toString()
            r4.c(r6, r10, r7)
            goto L_0x00c1
        L_0x0129:
            int r13 = r8.length()
            if (r13 != 0) goto L_0x0192
            if (r3 == 0) goto L_0x0158
            boolean r13 = r3.d()
            if (r13 == 0) goto L_0x0158
            com.transsion.subtitle_download.db.SubtitleDownloadTable r13 = r3.b()
            java.lang.String r8 = r13.getId()
            lg.a$a r13 = lg.a.f27369a
            java.lang.String r14 = r12.f70007c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "333 english set def language = "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r13.c(r14, r0, r7)
            goto L_0x0193
        L_0x0158:
            r13 = r14
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto L_0x0192
            java.util.Iterator r13 = r14.iterator()
        L_0x0165:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0181
            java.lang.Object r14 = r13.next()
            eu.a r14 = (eu.a) r14
            boolean r0 = r14.d()
            if (r0 == 0) goto L_0x0165
            com.transsion.subtitle_download.db.SubtitleDownloadTable r13 = r14.b()
            java.lang.String r8 = r13.getId()
            r3 = r14
            goto L_0x0182
        L_0x0181:
            r3 = r4
        L_0x0182:
            int r13 = r8.length()
            if (r13 != 0) goto L_0x0193
            lg.a$a r13 = lg.a.f27369a
            java.lang.String r14 = r12.f70007c
            java.lang.String r0 = "没有对应的语言，不设置，需要用户手动设置或当前下载后自动设置上"
            r13.c(r14, r0, r7)
            return
        L_0x0192:
            r3 = r4
        L_0x0193:
            if (r3 == 0) goto L_0x01a6
            com.transsion.subtitle_download.db.SubtitleDownloadTable r13 = r3.b()
            if (r13 == 0) goto L_0x01a6
            java.lang.String r13 = r13.getPath()
            if (r13 == 0) goto L_0x01a6
            com.avery.subtitle.widget.SimpleSubtitleView r14 = r12.f70005a
            r14.setDefaultSubtitle(r13)
        L_0x01a6:
            if (r3 == 0) goto L_0x01d5
            com.transsion.subtitle_download.db.SubtitleDownloadTable r13 = r3.b()
            if (r13 == 0) goto L_0x01d5
            java.lang.Long r13 = r13.getDelay()
            if (r13 == 0) goto L_0x01d5
            long r13 = r13.longValue()
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r12.f70007c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "default delayDuration = "
            r4.append(r5)
            r4.append(r13)
            java.lang.String r4 = r4.toString()
            r0.c(r1, r4, r7)
            com.avery.subtitle.widget.SimpleSubtitleView r0 = r12.f70005a
            r0.subtitleDelay(r13)
        L_0x01d5:
            lg.a$a r13 = lg.a.f27369a
            java.lang.String r14 = r12.f70007c
            if (r3 == 0) goto L_0x01e6
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r3.b()
            if (r0 == 0) goto L_0x01e6
            java.lang.String r0 = r0.getName()
            goto L_0x01e7
        L_0x01e6:
            r0 = r2
        L_0x01e7:
            if (r3 == 0) goto L_0x01f3
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r3.b()
            if (r1 == 0) goto L_0x01f3
            java.lang.String r2 = r1.getPath()
        L_0x01f3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "default select subtitle defDiffId = "
            r1.append(r3)
            r1.append(r8)
            java.lang.String r3 = ", name= "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = "，path:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            r13.c(r14, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.VideoFloatSubtitleControl.n(java.lang.String, java.util.List):void");
    }

    private final void o() {
        if (!this.f70006b.x()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f70007c;
            FloatPlayType i11 = this.f70006b.i();
            aVar.c(str, "float subtitle----intercept， " + i11, true);
            return;
        }
        this.f70005a.initSubtitle(new a(this), false);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new VideoFloatSubtitleControl$initSubtitle$2(this, (Continuation<? super VideoFloatSubtitleControl$initSubtitle$2>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void t(List list) {
        String path;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eu.a aVar = (eu.a) it.next();
            if (aVar.d() && (path = aVar.b().getPath()) != null) {
                this.f70005a.setSubtitlePath(path, e.b(aVar));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao x() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    public final long k() {
        return this.f70009e;
    }

    public final float m() {
        return this.f70010f;
    }

    public final boolean p() {
        return this.f70008d;
    }

    public final void q() {
        if (this.f70006b.x()) {
            this.f70005a.pause();
        }
    }

    public final void r() {
        if (this.f70006b.x()) {
            this.f70005a.stop();
            this.f70005a.destroy();
        }
    }

    public final void s() {
        if (this.f70006b.x()) {
            this.f70005a.resume();
        }
    }

    public final void u(long j11) {
        this.f70009e = j11;
    }

    public final void v(boolean z10) {
        this.f70008d = z10;
    }

    public final void w(float f11) {
        this.f70010f = f11;
    }
}
