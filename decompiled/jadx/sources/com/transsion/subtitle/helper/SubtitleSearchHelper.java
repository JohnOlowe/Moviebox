package com.transsion.subtitle.helper;

import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import okio.Okio;

/* compiled from: source */
public final class SubtitleSearchHelper {

    /* renamed from: c  reason: collision with root package name */
    public static final a f2113c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private static final String f2114d = com.transsion.baselib.report.a.f52567a.a();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final Lazy f2115e = LazyKt.b(new g());

    /* renamed from: a  reason: collision with root package name */
    private boolean f2116a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2117b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubtitleSearchHelper a() {
            return (SubtitleSearchHelper) SubtitleSearchHelper.f2115e.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$1 r0 = (com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$1 r0 = new com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$1
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r4) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            lj.d1 r4 = (lj.d1) r4
            kotlin.ResultKt.b(r11)
            goto L_0x00b8
        L_0x0035:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x003d:
            java.lang.Object r2 = r0.L$0
            lj.d1 r2 = (lj.d1) r2
            kotlin.ResultKt.b(r11)
            goto L_0x0066
        L_0x0045:
            kotlin.ResultKt.b(r11)
            com.transsion.baselib.db.AppDatabase$g1 r11 = com.transsion.baselib.db.AppDatabase.f1616p
            android.app.Application r2 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r5 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r5)
            com.transsion.baselib.db.AppDatabase r11 = r11.b(r2)
            lj.d1 r2 = r11.A1()
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r11 = r2.a(r0)
            if (r11 != r1) goto L_0x0066
            return r1
        L_0x0066:
            java.util.List r11 = (java.util.List) r11
            java.util.Collection r11 = (java.util.Collection) r11
            if (r11 == 0) goto L_0x0072
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L_0x00d1
        L_0x0072:
            com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$type$1 r11 = new com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$type$1
            r11.<init>()
            java.lang.reflect.Type r11 = r11.getType()
            java.lang.String r4 = r10.i()
            java.lang.Object r11 = com.blankj.utilcode.util.o.e(r4, r11)
            java.util.List r11 = (java.util.List) r11
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r5 = f2114d
            int r6 = r11.size()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "initLocalLanguage, localListSize:"
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = ", insert "
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.r(r4, r5, r6, r7, r8, r9)
            kotlin.jvm.internal.Intrinsics.e(r11)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r4 = r2
            r2 = r11
        L_0x00b8:
            boolean r11 = r2.hasNext()
            if (r11 == 0) goto L_0x00d1
            java.lang.Object r11 = r2.next()
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r11 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r11
            r0.L$0 = r4
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r11 = r4.c(r11, r0)
            if (r11 != r1) goto L_0x00b8
            return r1
        L_0x00d1:
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.helper.SubtitleSearchHelper.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0247, code lost:
        if (r11.element != false) goto L_0x024f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x024d, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r13, "en") != false) goto L_0x025d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0251, code lost:
        if (r10.element == false) goto L_0x025f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x025b, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r13, r9.getLanguage()) == false) goto L_0x025f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x025d, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x025f, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0260, code lost:
        r14 = new com.transsion.baselib.db.download.SubtitleLanguageMapBean(r6, r7, r0, r13);
        r2.L$0 = r12;
        r2.L$1 = r11;
        r2.L$2 = r10;
        r2.L$3 = r9;
        r2.L$4 = r4;
        r2.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0276, code lost:
        if (r12.c(r14, r2) != r3) goto L_0x0221;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0278, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0279, code lost:
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x027b, code lost:
        if (r0 == null) goto L_0x0283;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0281, code lost:
        if (r0.isEmpty() == false) goto L_0x029e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0283, code lost:
        lg.a.C0299a.z(lg.a.f27369a, f2114d, "language list all null~", false, 4, (java.lang.Object) null);
        r2.L$0 = null;
        r2.L$1 = null;
        r2.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x029b, code lost:
        if (f(r2) != r3) goto L_0x029e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x029d, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x02a0, code lost:
        return kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x02b7, code lost:
        r0 = kotlin.Result.m1constructorimpl(kotlin.Unit.f74408a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a7, code lost:
        return kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00fb, code lost:
        r0 = (java.util.List) r0;
        r4 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0100, code lost:
        if (r4 == null) goto L_0x0279;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0106, code lost:
        if (r4.isEmpty() == false) goto L_0x010a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x010a, code lost:
        lg.a.C0299a.f(lg.a.f27369a, f2114d, "get language , list = " + r12, false, 4, (java.lang.Object) null);
        r10 = new kotlin.jvm.internal.Ref.BooleanRef();
        r9 = new kotlin.jvm.internal.Ref.BooleanRef();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0136, code lost:
        if (android.os.Build.VERSION.SDK_INT < 24) goto L_0x014d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0138, code lost:
        r4 = com.blankj.utilcode.util.Utils.a().getResources().getConfiguration().getLocales().get(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x014d, code lost:
        r4 = com.blankj.utilcode.util.Utils.a().getResources().getConfiguration().locale;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x015b, code lost:
        if (r0 == null) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x015d, code lost:
        r13 = r0.iterator();
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0169, code lost:
        if (r13.hasNext() == false) goto L_0x0199;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x016b, code lost:
        r15 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r13.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0175, code lost:
        if (r15.getInSearch() == false) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0177, code lost:
        r10.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0185, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r15.getLanAbbr(), r4.getLanguage()) == false) goto L_0x018b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0187, code lost:
        r10.element = true;
        r9.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0193, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r15.getLanAbbr(), "en") == false) goto L_0x0196;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0195, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0198, code lost:
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0199, code lost:
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x019b, code lost:
        if (r0 == null) goto L_0x01a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01a1, code lost:
        if (r0.isEmpty() == false) goto L_0x01d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01a3, code lost:
        r0 = r12.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01ae, code lost:
        if (r0.hasNext() == false) goto L_0x01d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01b0, code lost:
        r6 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r0.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01c2, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r6.getLanAbbr(), r4.getLanguage()) == false) goto L_0x01c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01c4, code lost:
        r10.element = true;
        r9.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01d0, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r6.getLanAbbr(), "en") == false) goto L_0x01aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01d2, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01d6, code lost:
        if (r10.element != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01d8, code lost:
        if (r14 == false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01da, code lost:
        r2.L$0 = r12;
        r2.L$1 = r11;
        r2.L$2 = r10;
        r2.L$3 = r9;
        r2.L$4 = r4;
        r2.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01eb, code lost:
        if (r11.b("en", true, r2) != r3) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01ed, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01ee, code lost:
        lg.a.C0299a.f(lg.a.f27369a, f2114d, "get language new,locale =" + r4.getLanguage() + " list = " + r12, false, 4, (java.lang.Object) null);
        r0 = r12.iterator();
        r12 = r11;
        r11 = r10;
        r10 = r9;
        r9 = r4;
        r4 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0225, code lost:
        if (r4.hasNext() == false) goto L_0x02b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0227, code lost:
        r0 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r4.next();
        r6 = r0.component1();
        r7 = r0.component2();
        r0 = r0.component3();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x023f, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r6, "in_id") == false) goto L_0x0244;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0241, code lost:
        r13 = "in";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0244, code lost:
        r13 = r6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0038 A[SYNTHETIC, Splitter:B:11:0x0038] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0072 A[Catch:{ all -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(kotlin.coroutines.Continuation r24) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            boolean r2 = r0 instanceof com.transsion.subtitle.helper.SubtitleSearchHelper$innerUpdateLanguageList$1
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.transsion.subtitle.helper.SubtitleSearchHelper$innerUpdateLanguageList$1 r2 = (com.transsion.subtitle.helper.SubtitleSearchHelper$innerUpdateLanguageList$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.transsion.subtitle.helper.SubtitleSearchHelper$innerUpdateLanguageList$1 r2 = new com.transsion.subtitle.helper.SubtitleSearchHelper$innerUpdateLanguageList$1
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            java.lang.String r5 = "en"
            r6 = 0
            r8 = 1
            switch(r4) {
                case 0: goto L_0x008a;
                case 1: goto L_0x0086;
                case 2: goto L_0x0077;
                case 3: goto L_0x0072;
                case 4: goto L_0x0059;
                case 5: goto L_0x0040;
                case 6: goto L_0x0038;
                case 7: goto L_0x0033;
                default: goto L_0x002b;
            }
        L_0x002b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0033:
            kotlin.ResultKt.b(r0)
            goto L_0x0302
        L_0x0038:
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003d }
            goto L_0x02b7
        L_0x003d:
            r0 = move-exception
            goto L_0x02be
        L_0x0040:
            java.lang.Object r4 = r2.L$4
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r9 = r2.L$3
            java.util.Locale r9 = (java.util.Locale) r9
            java.lang.Object r10 = r2.L$2
            kotlin.jvm.internal.Ref$BooleanRef r10 = (kotlin.jvm.internal.Ref.BooleanRef) r10
            java.lang.Object r11 = r2.L$1
            kotlin.jvm.internal.Ref$BooleanRef r11 = (kotlin.jvm.internal.Ref.BooleanRef) r11
            java.lang.Object r12 = r2.L$0
            lj.d1 r12 = (lj.d1) r12
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003d }
            goto L_0x0221
        L_0x0059:
            java.lang.Object r4 = r2.L$4
            java.util.Locale r4 = (java.util.Locale) r4
            java.lang.Object r9 = r2.L$3
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref.BooleanRef) r9
            java.lang.Object r10 = r2.L$2
            kotlin.jvm.internal.Ref$BooleanRef r10 = (kotlin.jvm.internal.Ref.BooleanRef) r10
            java.lang.Object r11 = r2.L$1
            lj.d1 r11 = (lj.d1) r11
            java.lang.Object r12 = r2.L$0
            java.util.List r12 = (java.util.List) r12
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003d }
            goto L_0x01ee
        L_0x0072:
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003d }
            goto L_0x029e
        L_0x0077:
            java.lang.Object r4 = r2.L$1
            lj.d1 r4 = (lj.d1) r4
            java.lang.Object r9 = r2.L$0
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003d }
            r11 = r4
            r12 = r9
            goto L_0x00fb
        L_0x0086:
            kotlin.ResultKt.b(r0)
            goto L_0x00a5
        L_0x008a:
            kotlin.ResultKt.b(r0)
            boolean r0 = r1.f2117b
            if (r0 == 0) goto L_0x0094
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0094:
            nh.m r0 = nh.m.f34545a
            boolean r0 = r0.e()
            if (r0 != 0) goto L_0x00a8
            r2.label = r8
            java.lang.Object r0 = r1.f(r2)
            if (r0 != r3) goto L_0x00a5
            return r3
        L_0x00a5:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00a8:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x003d }
            sm.f$a r0 = sm.f.f2508c     // Catch:{ all -> 0x003d }
            sm.f r0 = r0.a()     // Catch:{ all -> 0x003d }
            java.lang.String r4 = "subtitle_language"
            com.transsion.mb.config.manager.ConfigBean r0 = r0.c(r4, r8)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x00bd
            java.lang.String r0 = r0.getValue()     // Catch:{ all -> 0x003d }
            goto L_0x00be
        L_0x00bd:
            r0 = 0
        L_0x00be:
            if (r0 == 0) goto L_0x02a1
            int r4 = r0.length()     // Catch:{ all -> 0x003d }
            if (r4 <= 0) goto L_0x02a1
            com.transsion.subtitle.helper.SubtitleSearchHelper$innerUpdateLanguageList$2$type$1 r4 = new com.transsion.subtitle.helper.SubtitleSearchHelper$innerUpdateLanguageList$2$type$1     // Catch:{ all -> 0x003d }
            r4.<init>()     // Catch:{ all -> 0x003d }
            java.lang.reflect.Type r4 = r4.getType()     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = com.blankj.utilcode.util.o.e(r0, r4)     // Catch:{ all -> 0x003d }
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x003d }
            r1.f2117b = r8     // Catch:{ all -> 0x003d }
            com.transsion.baselib.db.AppDatabase$g1 r4 = com.transsion.baselib.db.AppDatabase.f1616p     // Catch:{ all -> 0x003d }
            android.app.Application r9 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x003d }
            java.lang.String r10 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r9, r10)     // Catch:{ all -> 0x003d }
            com.transsion.baselib.db.AppDatabase r4 = r4.b(r9)     // Catch:{ all -> 0x003d }
            lj.d1 r4 = r4.A1()     // Catch:{ all -> 0x003d }
            r2.L$0 = r0     // Catch:{ all -> 0x003d }
            r2.L$1 = r4     // Catch:{ all -> 0x003d }
            r9 = 2
            r2.label = r9     // Catch:{ all -> 0x003d }
            java.lang.Object r9 = r4.a(r2)     // Catch:{ all -> 0x003d }
            if (r9 != r3) goto L_0x00f8
            return r3
        L_0x00f8:
            r12 = r0
            r11 = r4
            r0 = r9
        L_0x00fb:
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x003d }
            r4 = r12
            java.util.Collection r4 = (java.util.Collection) r4     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x0279
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x010a
            goto L_0x0279
        L_0x010a:
            lg.a$a r13 = lg.a.f27369a     // Catch:{ all -> 0x003d }
            java.lang.String r14 = f2114d     // Catch:{ all -> 0x003d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r4.<init>()     // Catch:{ all -> 0x003d }
            java.lang.String r9 = "get language , list = "
            r4.append(r9)     // Catch:{ all -> 0x003d }
            r4.append(r12)     // Catch:{ all -> 0x003d }
            java.lang.String r15 = r4.toString()     // Catch:{ all -> 0x003d }
            r17 = 4
            r18 = 0
            r16 = 0
            lg.a.C0299a.f(r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x003d }
            kotlin.jvm.internal.Ref$BooleanRef r10 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch:{ all -> 0x003d }
            r10.<init>()     // Catch:{ all -> 0x003d }
            kotlin.jvm.internal.Ref$BooleanRef r9 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch:{ all -> 0x003d }
            r9.<init>()     // Catch:{ all -> 0x003d }
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x003d }
            r13 = 24
            if (r4 < r13) goto L_0x014d
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x003d }
            android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x003d }
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch:{ all -> 0x003d }
            android.os.LocaleList r4 = r4.getLocales()     // Catch:{ all -> 0x003d }
            java.util.Locale r4 = r4.get(r6)     // Catch:{ all -> 0x003d }
            goto L_0x015b
        L_0x014d:
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x003d }
            android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x003d }
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch:{ all -> 0x003d }
            java.util.Locale r4 = r4.locale     // Catch:{ all -> 0x003d }
        L_0x015b:
            if (r0 == 0) goto L_0x0198
            r13 = r0
            java.lang.Iterable r13 = (java.lang.Iterable) r13     // Catch:{ all -> 0x003d }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ all -> 0x003d }
            r14 = r6
        L_0x0165:
            boolean r15 = r13.hasNext()     // Catch:{ all -> 0x003d }
            if (r15 == 0) goto L_0x0199
            java.lang.Object r15 = r13.next()     // Catch:{ all -> 0x003d }
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r15 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r15     // Catch:{ all -> 0x003d }
            boolean r16 = r15.getInSearch()     // Catch:{ all -> 0x003d }
            if (r16 == 0) goto L_0x0179
            r10.element = r8     // Catch:{ all -> 0x003d }
        L_0x0179:
            java.lang.String r6 = r15.getLanAbbr()     // Catch:{ all -> 0x003d }
            java.lang.String r7 = r4.getLanguage()     // Catch:{ all -> 0x003d }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)     // Catch:{ all -> 0x003d }
            if (r6 == 0) goto L_0x018b
            r10.element = r8     // Catch:{ all -> 0x003d }
            r9.element = r8     // Catch:{ all -> 0x003d }
        L_0x018b:
            java.lang.String r6 = r15.getLanAbbr()     // Catch:{ all -> 0x003d }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r5)     // Catch:{ all -> 0x003d }
            if (r6 == 0) goto L_0x0196
            r14 = r8
        L_0x0196:
            r6 = 0
            goto L_0x0165
        L_0x0198:
            r14 = 0
        L_0x0199:
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01a3
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01d4
        L_0x01a3:
            r0 = r12
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x003d }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x003d }
        L_0x01aa:
            boolean r6 = r0.hasNext()     // Catch:{ all -> 0x003d }
            if (r6 == 0) goto L_0x01d4
            java.lang.Object r6 = r0.next()     // Catch:{ all -> 0x003d }
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r6 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r6     // Catch:{ all -> 0x003d }
            java.lang.String r7 = r6.getLanAbbr()     // Catch:{ all -> 0x003d }
            java.lang.String r13 = r4.getLanguage()     // Catch:{ all -> 0x003d }
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r13)     // Catch:{ all -> 0x003d }
            if (r7 == 0) goto L_0x01c8
            r10.element = r8     // Catch:{ all -> 0x003d }
            r9.element = r8     // Catch:{ all -> 0x003d }
        L_0x01c8:
            java.lang.String r6 = r6.getLanAbbr()     // Catch:{ all -> 0x003d }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r5)     // Catch:{ all -> 0x003d }
            if (r6 == 0) goto L_0x01aa
            r14 = r8
            goto L_0x01aa
        L_0x01d4:
            boolean r0 = r10.element     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x01ee
            if (r14 == 0) goto L_0x01ee
            r2.L$0 = r12     // Catch:{ all -> 0x003d }
            r2.L$1 = r11     // Catch:{ all -> 0x003d }
            r2.L$2 = r10     // Catch:{ all -> 0x003d }
            r2.L$3 = r9     // Catch:{ all -> 0x003d }
            r2.L$4 = r4     // Catch:{ all -> 0x003d }
            r0 = 4
            r2.label = r0     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = r11.b(r5, r8, r2)     // Catch:{ all -> 0x003d }
            if (r0 != r3) goto L_0x01ee
            return r3
        L_0x01ee:
            lg.a$a r17 = lg.a.f27369a     // Catch:{ all -> 0x003d }
            java.lang.String r18 = f2114d     // Catch:{ all -> 0x003d }
            java.lang.String r0 = r4.getLanguage()     // Catch:{ all -> 0x003d }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r6.<init>()     // Catch:{ all -> 0x003d }
            java.lang.String r7 = "get language new,locale ="
            r6.append(r7)     // Catch:{ all -> 0x003d }
            r6.append(r0)     // Catch:{ all -> 0x003d }
            java.lang.String r0 = " list = "
            r6.append(r0)     // Catch:{ all -> 0x003d }
            r6.append(r12)     // Catch:{ all -> 0x003d }
            java.lang.String r19 = r6.toString()     // Catch:{ all -> 0x003d }
            r21 = 4
            r22 = 0
            r20 = 0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x003d }
            java.util.Iterator r0 = r12.iterator()     // Catch:{ all -> 0x003d }
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r4
            r4 = r0
        L_0x0221:
            boolean r0 = r4.hasNext()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x02b7
            java.lang.Object r0 = r4.next()     // Catch:{ all -> 0x003d }
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r0 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r0     // Catch:{ all -> 0x003d }
            java.lang.String r6 = r0.component1()     // Catch:{ all -> 0x003d }
            java.lang.String r7 = r0.component2()     // Catch:{ all -> 0x003d }
            java.lang.String r0 = r0.component3()     // Catch:{ all -> 0x003d }
            java.lang.String r13 = "in_id"
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r6, r13)     // Catch:{ all -> 0x003d }
            if (r13 == 0) goto L_0x0244
            java.lang.String r13 = "in"
            goto L_0x0245
        L_0x0244:
            r13 = r6
        L_0x0245:
            boolean r14 = r11.element     // Catch:{ all -> 0x003d }
            if (r14 != 0) goto L_0x024f
            boolean r14 = kotlin.jvm.internal.Intrinsics.c(r13, r5)     // Catch:{ all -> 0x003d }
            if (r14 != 0) goto L_0x025d
        L_0x024f:
            boolean r14 = r10.element     // Catch:{ all -> 0x003d }
            if (r14 == 0) goto L_0x025f
            java.lang.String r14 = r9.getLanguage()     // Catch:{ all -> 0x003d }
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r13, r14)     // Catch:{ all -> 0x003d }
            if (r13 == 0) goto L_0x025f
        L_0x025d:
            r13 = r8
            goto L_0x0260
        L_0x025f:
            r13 = 0
        L_0x0260:
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r14 = new com.transsion.baselib.db.download.SubtitleLanguageMapBean     // Catch:{ all -> 0x003d }
            r14.<init>(r6, r7, r0, r13)     // Catch:{ all -> 0x003d }
            r2.L$0 = r12     // Catch:{ all -> 0x003d }
            r2.L$1 = r11     // Catch:{ all -> 0x003d }
            r2.L$2 = r10     // Catch:{ all -> 0x003d }
            r2.L$3 = r9     // Catch:{ all -> 0x003d }
            r2.L$4 = r4     // Catch:{ all -> 0x003d }
            r0 = 5
            r2.label = r0     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = r12.c(r14, r2)     // Catch:{ all -> 0x003d }
            if (r0 != r3) goto L_0x0221
            return r3
        L_0x0279:
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0283
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x029e
        L_0x0283:
            lg.a$a r4 = lg.a.f27369a     // Catch:{ all -> 0x003d }
            java.lang.String r5 = f2114d     // Catch:{ all -> 0x003d }
            java.lang.String r6 = "language list all null~"
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.z(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x003d }
            r4 = 0
            r2.L$0 = r4     // Catch:{ all -> 0x003d }
            r2.L$1 = r4     // Catch:{ all -> 0x003d }
            r0 = 3
            r2.label = r0     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = r1.f(r2)     // Catch:{ all -> 0x003d }
            if (r0 != r3) goto L_0x029e
            return r3
        L_0x029e:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x003d }
            return r0
        L_0x02a1:
            lg.a$a r4 = lg.a.f27369a     // Catch:{ all -> 0x003d }
            java.lang.String r5 = f2114d     // Catch:{ all -> 0x003d }
            java.lang.String r6 = "get language list null~"
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.z(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x003d }
            r0 = 6
            r2.label = r0     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = r1.f(r2)     // Catch:{ all -> 0x003d }
            if (r0 != r3) goto L_0x02b7
            return r3
        L_0x02b7:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x003d }
            goto L_0x02c8
        L_0x02be:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x02c8:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x02cf
            goto L_0x0302
        L_0x02cf:
            r4 = 0
            r1.f2117b = r4
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = f2114d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "get language list error:"
            r4.append(r7)
            r4.append(r0)
            java.lang.String r7 = r4.toString()
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.l(r5, r6, r7, r8, r9, r10)
            r4 = 0
            r2.L$0 = r4
            r2.L$1 = r4
            r2.L$2 = r4
            r2.L$3 = r4
            r2.L$4 = r4
            r0 = 7
            r2.label = r0
            java.lang.Object r0 = r1.f(r2)
            if (r0 != r3) goto L_0x0302
            return r3
        L_0x0302:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.helper.SubtitleSearchHelper.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final SubtitleSearchHelper h() {
        return new SubtitleSearchHelper();
    }

    private final String i() {
        try {
            InputStream open = Utils.a().getResources().getAssets().open("sub_def_la.json");
            Intrinsics.e(open);
            return Okio.buffer(Okio.source(open)).readUtf8();
        } catch (Exception unused) {
            return null;
        }
    }

    public final String e(DownloadBean downloadBean) {
        String str;
        Integer num;
        Integer num2;
        if (downloadBean == null || (str = downloadBean.getTitleName()) == null) {
            if (downloadBean != null) {
                str = downloadBean.getName();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
        }
        String str2 = str;
        if (downloadBean != null) {
            num = Integer.valueOf(downloadBean.getResolution());
        } else {
            num = null;
        }
        String str3 = num + "P";
        if (downloadBean != null) {
            num2 = Integer.valueOf(downloadBean.getResolution());
        } else {
            num2 = null;
        }
        if (StringsKt.c0(str2, num2 + "P", false, 2, (Object) null)) {
            str2 = StringsKt.Q(str2, str3, "", false, 4, (Object) null);
        }
        return new Regex("[\\\\/:#*?\"<>|&]_-").replace((CharSequence) str2, " ");
    }

    public final void j() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubtitleSearchHelper$updateLanguageList$1(this, (Continuation<? super SubtitleSearchHelper$updateLanguageList$1>) null), 3, (Object) null);
    }
}
