package com.transsion.shorttv.subtitle;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.subtitle.manager.b;
import com.transsion.shorttv.utils.h;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.d;
import hj.i;
import java.util.HashMap;
import java.util.List;
import js.e;
import kotlin.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import ms.k0;

/* compiled from: source */
public final class ShortTVSubtitleControlImp implements a, vs.a {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final FragmentActivity f65266b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final k0 f65267c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final ShortTvViewModel f65268d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final e f65269e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final String f65270f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final String f65271g = "ShortTVSubtitleCtr";
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final ws.a f65272h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Function1 f65273i;

    /* renamed from: j  reason: collision with root package name */
    private Function1 f65274j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f65275k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f65276l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public float f65277m;

    /* renamed from: n  reason: collision with root package name */
    private final ShortTVSubtitleControlImp$downloadListener$1 f65278n;

    /* compiled from: source */
    public static final class a implements i5.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVSubtitleControlImp f65279a;

        a(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
            this.f65279a = shortTVSubtitleControlImp;
        }

        public long getCurrentPosition() {
            return this.f65279a.f65276l;
        }

        public Float getSpeed() {
            return Float.valueOf(this.f65279a.f65277m);
        }

        public boolean isPlaying() {
            return this.f65279a.f65275k;
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65280a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65280a = function1;
        }

        public final Function a() {
            return this.f65280a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f65280a.invoke(obj);
        }
    }

    public ShortTVSubtitleControlImp(FragmentActivity fragmentActivity, k0 k0Var, ShortTvViewModel shortTvViewModel, e eVar, String str) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(k0Var, "viewBinding");
        Intrinsics.h(eVar, "epItem");
        this.f65266b = fragmentActivity;
        this.f65267c = k0Var;
        this.f65268d = shortTvViewModel;
        this.f65269e = eVar;
        this.f65270f = str;
        ws.a aVar = (ws.a) new v0((y0) fragmentActivity).a(ws.a.class);
        this.f65272h = aVar;
        this.f65275k = true;
        this.f65277m = 1.0f;
        ShortTVSubtitleControlImp$downloadListener$1 shortTVSubtitleControlImp$downloadListener$1 = new ShortTVSubtitleControlImp$downloadListener$1(this);
        this.f65278n = shortTVSubtitleControlImp$downloadListener$1;
        aVar.b();
        aVar.e().j(fragmentActivity, new b(new b(this)));
        b.a aVar2 = com.transsion.shorttv.subtitle.manager.b.f65297a;
        aVar2.b().b(shortTVSubtitleControlImp$downloadListener$1);
        aVar2.b().e(this);
        z(k0Var.K);
    }

    private final void A(boolean z10) {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65271g;
        a.C0299a.g(aVar, str + " --> onSubtitleSwitchClick() --> turnOn = " + z10 + " --> 字幕开关状态变化", false, 2, (Object) null);
        if (z10) {
            E();
        } else {
            x();
        }
        this.f65272h.f().q(Boolean.valueOf(!z10));
    }

    private final void B(ts.b bVar) {
        String str;
        Integer num;
        String str2;
        HashMap hashMap = new HashMap();
        hashMap.put("subject_id", this.f65269e.e());
        ShortTVItem d11 = this.f65269e.d();
        String str3 = "";
        if (d11 == null || (str = d11.getId()) == null) {
            str = str3;
        }
        hashMap.put("mini_id", str);
        ShortTVItem d12 = this.f65269e.d();
        if (d12 != null) {
            num = Integer.valueOf(d12.getSe());
        } else {
            num = null;
        }
        hashMap.put("se", String.valueOf(num));
        hashMap.put("ep", String.valueOf(this.f65269e.c()));
        ShortTVItem d13 = this.f65269e.d();
        if (d13 == null || (str2 = d13.getVideoId()) == null) {
            str2 = str3;
        }
        hashMap.put("video_id", str2);
        hashMap.put("opt_type", "subtitle_select");
        String ops = bVar.a().getOps();
        if (ops != null) {
            hashMap.put("ops", ops);
        }
        hashMap.put("name", bVar.a().getName());
        String lan = bVar.a().getLan();
        if (lan == null) {
            lan = str3;
        }
        hashMap.put("lan", lan);
        String lanName = bVar.a().getLanName();
        if (lanName != null) {
            str3 = lanName;
        }
        hashMap.put("lan_name", str3);
        i.f61672a.p("minitv_play", hashMap);
    }

    private final void C() {
        this.f65272h.d().q((Object) null);
        this.f65272h.e().q((Object) null);
        this.f65267c.K.reset();
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65271g;
        a.C0299a.g(aVar, str + " --> reset() --> 重置资源", false, 2, (Object) null);
    }

    private final void E() {
        this.f65267c.K.turnOff(false);
        FrameLayout frameLayout = this.f65267c.f75843f;
        Intrinsics.g(frameLayout, "flSubtitle");
        yr.b.e(frameLayout);
    }

    /* access modifiers changed from: private */
    public static final Unit k(ShortTVSubtitleControlImp shortTVSubtitleControlImp, ts.b bVar) {
        if (bVar == null) {
            return Unit.f74408a;
        }
        if (bVar.c()) {
            fs.b.f73077a.d(R$string.short_tv_subtitle_turn_off_toast);
        }
        shortTVSubtitleControlImp.A(!bVar.c());
        if (!bVar.c()) {
            shortTVSubtitleControlImp.h(bVar);
        }
        return Unit.f74408a;
    }

    private final void x() {
        this.f65267c.K.turnOff(true);
        FrameLayout frameLayout = this.f65267c.f75843f;
        Intrinsics.g(frameLayout, "flSubtitle");
        yr.b.b(frameLayout);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: ts.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: ts.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v15, resolved type: ts.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: ts.b} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x021c A[LOOP:2: B:59:0x0216->B:61:0x021c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x02cc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(java.util.List r18, java.lang.String r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            java.util.Locale r2 = us.a.a()
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r0.f65271g
            java.lang.String r5 = r2.getLanguage()
            java.lang.String r6 = r2.getCountry()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r4)
            java.lang.String r4 = " --> initDefaultSubtitle() --> cur language = "
            r7.append(r4)
            r7.append(r5)
            java.lang.String r4 = " -- country = "
            r7.append(r4)
            r7.append(r6)
            java.lang.String r4 = r7.toString()
            r5 = 0
            r6 = 2
            r7 = 0
            lg.a.C0299a.g(r3, r4, r5, r6, r7)
            com.transsion.shorttv.utils.h r4 = com.transsion.shorttv.utils.h.f65860a
            com.tencent.mmkv.MMKV r4 = r4.d()
            java.lang.String r8 = "k_subtitle_language"
            java.lang.String r9 = ""
            java.lang.String r4 = r4.getString(r8, r9)
            com.transsion.subtitle_download.utils.d r8 = com.transsion.subtitle_download.utils.d.f67180a
            com.tencent.mmkv.MMKV r8 = r8.b()
            java.lang.String r10 = "k_subtitle_select_lan"
            r8.getString(r10, r9)
            java.lang.String r8 = "off"
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r4, r8)
            java.lang.String r10 = "OFF"
            if (r8 == 0) goto L_0x0073
            kotlin.jvm.functions.Function1 r1 = r0.f65273i
            if (r1 == 0) goto L_0x0062
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.invoke(r2)
        L_0x0062:
            ws.a r1 = r0.f65272h
            androidx.lifecycle.b0 r1 = r1.f()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.q(r2)
            ws.a r1 = r0.f65272h
            r1.g(r10)
            return
        L_0x0073:
            java.lang.String r8 = r0.f65271g
            int r11 = r18.size()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r8)
            java.lang.String r8 = " --> initDefaultSubtitle() --> savedDiffId = "
            r12.append(r8)
            r12.append(r1)
            java.lang.String r8 = " -- savedLan = "
            r12.append(r8)
            r12.append(r4)
            java.lang.String r8 = ", subListSize:"
            r12.append(r8)
            r12.append(r11)
            java.lang.String r8 = r12.toString()
            lg.a.C0299a.g(r3, r8, r5, r6, r7)
            java.util.Iterator r3 = r18.iterator()
            r8 = r7
            r11 = r8
            r12 = r11
            r13 = r12
        L_0x00a8:
            boolean r14 = r3.hasNext()
            java.lang.String r15 = "en"
            if (r14 == 0) goto L_0x0135
            java.lang.Object r14 = r3.next()
            ts.b r14 = (ts.b) r14
            if (r8 != 0) goto L_0x00d0
            if (r4 == 0) goto L_0x00d0
            int r16 = r4.length()
            if (r16 != 0) goto L_0x00c1
            goto L_0x00d0
        L_0x00c1:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r16 = r14.a()
            java.lang.String r5 = r16.getLanName()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r4)
            if (r5 == 0) goto L_0x00d0
            r8 = r14
        L_0x00d0:
            if (r11 != 0) goto L_0x00e5
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r14.a()
            java.lang.String r5 = r5.getLanAbbr()
            java.lang.String r6 = r2.getLanguage()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 == 0) goto L_0x00e5
            r11 = r14
        L_0x00e5:
            boolean r5 = r14.b()
            if (r5 != 0) goto L_0x00ee
        L_0x00eb:
            r5 = 0
            r6 = 2
            goto L_0x00a8
        L_0x00ee:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r14.a()
            java.lang.String r5 = r5.getLan()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r15)
            if (r5 == 0) goto L_0x00fd
            r12 = r14
        L_0x00fd:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r14.a()
            java.lang.String r5 = r5.getId()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r1)
            if (r5 == 0) goto L_0x00eb
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r14.a()
            java.lang.String r9 = r5.getId()
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r0.f65271g
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r6)
            java.lang.String r6 = " --> initDefaultSubtitle() --> 使用之前选择的字幕 saved flag = "
            r13.append(r6)
            r13.append(r9)
            java.lang.String r6 = r13.toString()
            r13 = 0
            r15 = 2
            lg.a.C0299a.g(r5, r6, r13, r15, r7)
            r5 = r13
            r13 = r14
            r6 = r15
            goto L_0x00a8
        L_0x0135:
            int r1 = r9.length()
            if (r1 != 0) goto L_0x018c
            if (r8 == 0) goto L_0x0163
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r8.a()
            java.lang.String r9 = r1.getId()
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r0.f65271g
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " --> initDefaultSubtitle() --> 使用之前选择的语言 local set savedLan = "
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = r3.toString()
            r3 = 0
            r4 = 2
            lg.a.C0299a.g(r1, r2, r3, r4, r7)
            goto L_0x018d
        L_0x0163:
            if (r11 == 0) goto L_0x018c
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r11.a()
            java.lang.String r9 = r1.getId()
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r0.f65271g
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " --> initDefaultSubtitle() --> 没有自己选择的默认语言，使用手机语言 -- phone set def language = "
            r3.append(r2)
            r3.append(r9)
            java.lang.String r2 = r3.toString()
            r3 = 0
            r4 = 2
            lg.a.C0299a.g(r1, r2, r3, r4, r7)
            r8 = r11
            goto L_0x018d
        L_0x018c:
            r8 = r13
        L_0x018d:
            int r1 = r9.length()
            if (r1 != 0) goto L_0x020d
            if (r12 == 0) goto L_0x01c1
            boolean r1 = r12.b()
            if (r1 == 0) goto L_0x01c1
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r12.a()
            java.lang.String r1 = r1.getId()
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r0.f65271g
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = " --> initDefaultSubtitle() --> 没有设置默认语言 --> english set def language = "
            r4.append(r3)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3 = 0
            r4 = 2
            lg.a.C0299a.g(r2, r1, r3, r4, r7)
            goto L_0x020e
        L_0x01c1:
            r1 = r18
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x020d
            java.util.Iterator r1 = r18.iterator()
        L_0x01cf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x01eb
            java.lang.Object r2 = r1.next()
            ts.b r2 = (ts.b) r2
            boolean r3 = r2.b()
            if (r3 == 0) goto L_0x01cf
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r2.a()
            java.lang.String r9 = r1.getId()
            r12 = r2
            goto L_0x01ec
        L_0x01eb:
            r12 = r8
        L_0x01ec:
            int r1 = r9.length()
            if (r1 != 0) goto L_0x020e
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r0.f65271g
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " --> initDefaultSubtitle() --> 可能外部只读取到了数据库前面没下载的字幕 --> 没有对应的语言，不设置，需要用户手动设置或当前下载后自动设置上"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 0
            r4 = 2
            lg.a.C0299a.g(r1, r2, r3, r4, r7)
            return
        L_0x020d:
            r12 = r8
        L_0x020e:
            r1 = r18
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r2 = r1.iterator()
        L_0x0216:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0236
            java.lang.Object r3 = r2.next()
            ts.b r3 = (ts.b) r3
            ms.k0 r4 = r0.f65267c
            com.avery.subtitle.widget.SimpleSubtitleView r4 = r4.K
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r3.a()
            java.lang.String r5 = r5.getPath()
            java.lang.String r3 = us.a.b(r3)
            r4.setSubtitlePath(r5, r3)
            goto L_0x0216
        L_0x0236:
            r2 = 1
            if (r12 == 0) goto L_0x02cc
            boolean r3 = r12.b()
            if (r3 != 0) goto L_0x02cc
            com.transsion.subtitle_download.db.SubtitleDownloadTable r3 = r12.a()
            r4 = 0
            r3.setAutoDownload(r4)
            com.transsion.subtitle_download.db.SubtitleDownloadTable r3 = r12.a()
            r3.setSetImmediately(r2)
            com.transsion.shorttv.subtitle.manager.b$a r3 = com.transsion.shorttv.subtitle.manager.b.f65297a
            com.transsion.shorttv.subtitle.manager.b r3 = r3.b()
            r3.d(r12)
            java.util.Iterator r3 = r1.iterator()
        L_0x025b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x027d
            java.lang.Object r4 = r3.next()
            r5 = r4
            ts.b r5 = (ts.b) r5
            boolean r6 = r5.b()
            if (r6 == 0) goto L_0x025b
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r5.a()
            java.lang.String r5 = r5.getLan()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r15)
            if (r5 == 0) goto L_0x025b
            goto L_0x027e
        L_0x027d:
            r4 = r7
        L_0x027e:
            ts.b r4 = (ts.b) r4
            if (r4 != 0) goto L_0x029d
            java.util.Iterator r1 = r1.iterator()
        L_0x0286:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x029a
            java.lang.Object r3 = r1.next()
            r4 = r3
            ts.b r4 = (ts.b) r4
            boolean r4 = r4.b()
            if (r4 == 0) goto L_0x0286
            r7 = r3
        L_0x029a:
            r4 = r7
            ts.b r4 = (ts.b) r4
        L_0x029d:
            if (r4 == 0) goto L_0x02cb
            r0.h(r4)
            r4.f(r2)
            ws.a r1 = r0.f65272h
            androidx.lifecycle.b0 r1 = r1.f()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.q(r2)
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r4.a()
            java.lang.String r1 = r1.getId()
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x02cb
            ws.a r1 = r0.f65272h
            com.transsion.subtitle_download.db.SubtitleDownloadTable r2 = r4.a()
            java.lang.String r2 = r2.getId()
            r1.g(r2)
        L_0x02cb:
            return
        L_0x02cc:
            r0.h(r12)
            if (r12 == 0) goto L_0x02d4
            r12.f(r2)
        L_0x02d4:
            ws.a r1 = r0.f65272h
            androidx.lifecycle.b0 r1 = r1.f()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.q(r2)
            if (r12 == 0) goto L_0x02ef
            ws.a r1 = r0.f65272h
            com.transsion.subtitle_download.db.SubtitleDownloadTable r2 = r12.a()
            java.lang.String r2 = r2.getId()
            r1.g(r2)
            goto L_0x02f4
        L_0x02ef:
            ws.a r1 = r0.f65272h
            r1.g(r10)
        L_0x02f4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp.y(java.util.List, java.lang.String):void");
    }

    private final void z(SimpleSubtitleView simpleSubtitleView) {
        if (simpleSubtitleView != null) {
            simpleSubtitleView.setBgColor(Utils.a().getResources().getColor(R$color.short_tv_black_80));
        }
        if (simpleSubtitleView != null) {
            simpleSubtitleView.setBgdRadius(yr.a.a(8));
        }
        if (simpleSubtitleView != null) {
            simpleSubtitleView.initSubtitle(new a(this), false);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65271g;
        a.C0299a.g(aVar, str + " --> vdSubtitle --> initSubtitle() --> null", false, 2, (Object) null);
    }

    public void a(Function1 function1) {
        this.f65273i = function1;
    }

    public void b(Function1 function1) {
        this.f65274j = function1;
    }

    public void c(boolean z10) {
        this.f65275k = z10;
        if (z10) {
            this.f65267c.K.resume();
        } else {
            this.f65267c.K.pause();
        }
    }

    public void d(long j11) {
        this.f65276l = j11;
    }

    public void e() {
        t1 unused = k.d(v.a(this.f65266b), (CoroutineContext) null, (CoroutineStart) null, new ShortTVSubtitleControlImp$checkSubtitle$1(this, (Continuation<? super ShortTVSubtitleControlImp$checkSubtitle$1>) null), 3, (Object) null);
    }

    public void f() {
        x();
        List<ts.b> list = (List) this.f65272h.d().f();
        if (list != null) {
            for (ts.b f11 : list) {
                f11.f(false);
            }
        }
        this.f65272h.f().q(Boolean.TRUE);
        h.f65860a.d().putString("k_subtitle_language", "off");
        d.f67180a.b().putString("k_subtitle_select_lan", "off");
        if (!lr.a.f75628a.c()) {
            fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_subtitles_off));
        }
    }

    public void g(boolean z10) {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65271g;
        a.C0299a.g(aVar, str + " --> checkResult --> " + z10, false, 2, (Object) null);
        Function1 function1 = this.f65273i;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
    }

    public void h(ts.b bVar) {
        Long l11;
        String str;
        Boolean bool;
        SubtitleDownloadTable a11;
        SubtitleDownloadTable a12;
        Long delay;
        SubtitleDownloadTable a13;
        SubtitleDownloadTable a14;
        SubtitleDownloadTable a15;
        SubtitleDownloadTable a16;
        String path;
        String str2;
        SubtitleDownloadTable a17;
        List<ts.b> list = (List) this.f65272h.d().f();
        if (list != null) {
            for (ts.b bVar2 : list) {
                String id2 = bVar2.a().getId();
                if (bVar == null || (a17 = bVar.a()) == null) {
                    str2 = null;
                } else {
                    str2 = a17.getId();
                }
                bVar2.f(Intrinsics.c(id2, str2));
            }
        }
        Function1 function1 = this.f65274j;
        if (function1 != null) {
            function1.invoke(bVar);
        }
        if (!(bVar == null || (a16 = bVar.a()) == null || (path = a16.getPath()) == null)) {
            E();
            this.f65267c.K.selectSubtitle(path, us.a.b(bVar), new c());
        }
        a.C0299a aVar = lg.a.f27369a;
        if (bVar == null || (a15 = bVar.a()) == null) {
            l11 = null;
        } else {
            l11 = a15.getDelay();
        }
        if (bVar == null || (a14 = bVar.a()) == null) {
            str = null;
        } else {
            str = a14.getLanName();
        }
        if (bVar == null || (a13 = bVar.a()) == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(a13.isAutoDownload());
        }
        aVar.c("short_tv_subtitle", "selectSubtitle delayDuration:" + l11 + ", name:" + str + ", isAutoDownload:" + bool, true);
        if (!(bVar == null || (a12 = bVar.a()) == null || (delay = a12.getDelay()) == null)) {
            this.f65267c.K.subtitleDelay(delay.longValue());
        }
        if (!(bVar == null || (a11 = bVar.a()) == null)) {
            if (!a11.isAutoDownload()) {
                h.f65860a.d().putString("k_subtitle_language", a11.getLanName());
                d.f67180a.b().putString("k_subtitle_select_lan", a11.getLan());
            }
            if (!lr.a.f75628a.c()) {
                fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_subtitle_enable_toast, new Object[]{a11.getName()}));
            }
        }
        if (bVar != null) {
            B(bVar);
        }
        t1 unused = k.d(v.a(this.f65266b), (CoroutineContext) null, (CoroutineStart) null, new ShortTVSubtitleControlImp$selectSubtitle$6(bVar, this, (Continuation<? super ShortTVSubtitleControlImp$selectSubtitle$6>) null), 3, (Object) null);
    }

    public void onDestroy() {
        C();
        FrameLayout frameLayout = this.f65267c.f75843f;
        Intrinsics.g(frameLayout, "flSubtitle");
        yr.b.b(frameLayout);
        this.f65267c.K.stop();
        this.f65267c.K.destroy();
        b.a aVar = com.transsion.shorttv.subtitle.manager.b.f65297a;
        aVar.b().f(this);
        aVar.b().c(this.f65278n);
        a.C0299a aVar2 = lg.a.f27369a;
        String str = this.f65271g;
        a.C0299a.g(aVar2, str + " --> onDestroy()", false, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void D(boolean z10) {
    }
}
