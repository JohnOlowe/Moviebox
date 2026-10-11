package com.transsion.subtitle_download.task;

import android.text.TextUtils;
import com.transsion.subtitle_download.bean.SubtitleItem;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.e;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ku.a;
import zg.c;

/* compiled from: source */
public final class GetInStationSubtitleListTask {

    /* renamed from: a  reason: collision with root package name */
    public static final GetInStationSubtitleListTask f67149a = new GetInStationSubtitleListTask();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f67150b = LazyKt.b(new c());

    private GetInStationSubtitleListTask() {
    }

    /* access modifiers changed from: private */
    public static final a f() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0480, code lost:
        r2 = r34;
        r1 = r35;
        r35 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0487, code lost:
        r0 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x048b, code lost:
        r9 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x048e, code lost:
        if (r9.element != false) goto L_0x04c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0490, code lost:
        r0 = com.transsion.subtitle_download.utils.b.f67179a;
        r1 = f67149a;
        r2 = r1.l();
        r0.a(r2 + " --> disposeResponse() --> 本次没有生成新的字幕下载任务");
        r0 = com.transsion.subtitle_download.utils.ObserveNetworkState.f2122a;
        r1 = r1.l();
        r0.c(r1 + " --> disposeResponse()");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x04c6, code lost:
        r1 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x04f5, code lost:
        r2 = com.transsion.subtitle_download.utils.b.f67179a;
        r0 = r0.l();
        r2.b(r0 + " --> disposeResponse() --> subtitles.data?.extSubtitle == null -- 当前资源没有对应的字幕资源");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0511, code lost:
        return kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x016f, code lost:
        r1 = com.transsion.subtitle_download.utils.b.f67179a;
        r4 = f67149a.l();
        r1.c(r4 + " --> disposeResponse() --> subtitleItemList.isEmpty() == true -- 当前资源没有对应的字幕资源 --> resourceId = " + r2 + " -- subjectId = " + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0198, code lost:
        return kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x01da, code lost:
        r0 = com.transsion.subtitle_download.db.SubtitleDownloadDatabase.f67139p;
        r16 = r10;
        r10 = com.blankj.utilcode.util.Utils.a();
        kotlin.jvm.internal.Intrinsics.g(r10, "getApp(...)");
        r0 = r0.b(r10).l0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x01ed, code lost:
        if (r15 != null) goto L_0x01f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x01ef, code lost:
        r10 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x01f2, code lost:
        r10 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x01f3, code lost:
        r5.L$0 = r1;
        r5.L$1 = r15;
        r5.L$2 = r3;
        r5.L$3 = r11;
        r5.L$4 = r12;
        r5.L$5 = r13;
        r5.L$6 = r8;
        r5.L$7 = r14;
        r5.I$0 = r2;
        r5.I$1 = r4;
        r5.I$2 = r7;
        r34 = r1;
        r5.label = 3;
        r0 = r0.a(r10, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0212, code lost:
        if (r0 != r6) goto L_0x0215;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0214, code lost:
        return r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0215, code lost:
        r1 = r34;
        r31 = r4;
        r4 = r0;
        r0 = r3;
        r3 = r2;
        r2 = r31;
        r32 = r13;
        r13 = r11;
        r11 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0223, code lost:
        r4 = (java.util.List) r4;
        r10 = new kotlin.jvm.internal.Ref.BooleanRef();
        r34 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x022c, code lost:
        if (r4 == null) goto L_0x032f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x022e, code lost:
        r35 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0235, code lost:
        if (r4.isEmpty() != true) goto L_0x0329;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0237, code lost:
        r0 = com.transsion.subtitle_download.utils.b.f67179a;
        r1 = f67149a.l();
        r4 = r14.size();
        r9 = com.transsion.subtitle_download.utils.e.f67182a.f();
        r36 = r2;
        r0.a(r1 + " --> disposeResponse() --> 数据库还没有对应的数据 --> 全部保存 --> 下载对应系统语言的字幕 -- subtitleItemList.size = " + r4 + " -- getSystemLanguage = " + r9);
        r0 = new kotlin.jvm.internal.Ref.BooleanRef();
        r0.element = true;
        r1 = r14.iterator();
        r4 = r34;
        r2 = r36;
        r9 = r10;
        r14 = r13;
        r13 = r12;
        r12 = r11;
        r11 = r8;
        r8 = r0;
        r0 = r1;
        r1 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0289, code lost:
        if (r0.hasNext() == false) goto L_0x048c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x028b, code lost:
        r24 = (com.transsion.subtitle_download.bean.SubtitleItem) r0.next();
        r10 = r24.getLanAbbr();
        r30 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0299, code lost:
        if (r10 == null) goto L_0x02a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x029b, code lost:
        r6 = r10.toUpperCase(java.util.Locale.ROOT);
        r10 = r16;
        kotlin.jvm.internal.Intrinsics.g(r6, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x02a7, code lost:
        r10 = r16;
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x02aa, code lost:
        r34 = r7;
        r16 = r2;
        r2 = com.transsion.subtitle_download.utils.e.f67182a.f().toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.g(r2, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x02c1, code lost:
        if (android.text.TextUtils.equals(r6, r2) == false) goto L_0x02c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x02c3, code lost:
        r8.element = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x02c6, code lost:
        r17 = f67149a;
        r2 = r8.element;
        r5.L$0 = r1;
        r5.L$1 = r15;
        r5.L$2 = r4;
        r5.L$3 = r14;
        r5.L$4 = r13;
        r5.L$5 = r12;
        r5.L$6 = r11;
        r5.L$7 = r9;
        r5.L$8 = r8;
        r5.L$9 = r0;
        r5.I$0 = r3;
        r6 = r16;
        r5.I$1 = r6;
        r7 = r34;
        r5.I$2 = r7;
        r34 = r0;
        r5.label = 4;
        r0 = r17.o(r4, r15, r14, r3, r6, r7, r24, r2, r13, r12, r11, r5);
        r2 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0309, code lost:
        if (r0 != r2) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x030b, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x030c, code lost:
        r16 = r15;
        r15 = r4;
        r4 = r0;
        r0 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0318, code lost:
        if (((java.lang.Boolean) r4).booleanValue() == false) goto L_0x031d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x031a, code lost:
        r9.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x031d, code lost:
        r4 = r15;
        r15 = r16;
        r16 = r10;
        r31 = r6;
        r6 = r2;
        r2 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0329, code lost:
        r36 = r2;
        r2 = r6;
        r0 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x032f, code lost:
        r35 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0332, code lost:
        r1 = com.transsion.subtitle_download.utils.b.f67179a;
        r6 = f67149a.l();
        r1.a(r6 + " --> disposeResponse() --> 获取到了字幕列表，对比本地数据库，增量更新 --> 数据库有数据了，增量更新");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x034e, code lost:
        if (r4 == null) goto L_0x03c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0350, code lost:
        r1 = r4.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0358, code lost:
        if (r1.hasNext() == false) goto L_0x03c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x035a, code lost:
        r6 = (com.transsion.subtitle_download.db.SubtitleDownloadTable) r1.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0364, code lost:
        if (r6.getResourceStreamType() == r3) goto L_0x0367;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x036b, code lost:
        if (r6.isDownloaded() == false) goto L_0x0374;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0371, code lost:
        if (r6.isInner() != false) goto L_0x0374;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0374, code lost:
        r11 = f67149a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x037e, code lost:
        if (r11.n(r6.getId(), r14) != false) goto L_0x0354;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0386, code lost:
        if (nh.m.f34545a.e() == false) goto L_0x0354;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0388, code lost:
        r37 = r1;
        com.transsion.subtitle_download.utils.e.f67182a.b(r6.getPath());
        r1 = com.transsion.subtitle_download.db.SubtitleDownloadDatabase.f67139p;
        r12 = com.blankj.utilcode.util.Utils.a();
        kotlin.jvm.internal.Intrinsics.g(r12, "getApp(...)");
        r1.b(r12).l0().g(r6);
        r1 = com.transsion.subtitle_download.utils.b.f67179a;
        r11 = r11.l();
        r1.a(r11 + " --> disposeResponse() --> delete(dbItem) --> 删除无效字幕数据&资源文件成功 --> it = " + r6);
        r1 = r37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x03c7, code lost:
        r1 = new kotlin.jvm.internal.Ref.BooleanRef();
        r1.element = true;
        r6 = r14.iterator();
        r11 = r34;
        r9 = r1;
        r1 = r7;
        r14 = r10;
        r12 = r15;
        r7 = r6;
        r15 = r8;
        r8 = r13;
        r13 = r4;
        r6 = r5;
        r4 = r36;
        r5 = r3;
        r3 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x03e9, code lost:
        if (r7.hasNext() == false) goto L_0x048b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x03eb, code lost:
        r23 = (com.transsion.subtitle_download.bean.SubtitleItem) r7.next();
        r10 = r23.getLanAbbr();
        r34 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x03f9, code lost:
        if (r10 == null) goto L_0x0405;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x03fb, code lost:
        r2 = r10.toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.g(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0405, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0406, code lost:
        r35 = r1;
        r1 = com.transsion.subtitle_download.utils.e.f67182a.f().toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.g(r1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x041b, code lost:
        if (android.text.TextUtils.equals(r2, r1) == false) goto L_0x0421;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x041d, code lost:
        r9.element = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0422, code lost:
        r2 = f67149a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x042c, code lost:
        if (r2.m(r23.getId(), r5, r13) != false) goto L_0x0480;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x042e, code lost:
        r10 = r9.element;
        r6.L$0 = r3;
        r6.L$1 = r12;
        r6.L$2 = r11;
        r6.L$3 = r8;
        r6.L$4 = r15;
        r6.L$5 = r14;
        r6.L$6 = r13;
        r6.L$7 = r9;
        r6.L$8 = r7;
        r6.I$0 = r5;
        r6.I$1 = r4;
        r1 = r35;
        r6.I$2 = r1;
        r35 = r0;
        r6.label = 5;
        r0 = p(r2, r11, r12, r8, r5, r4, r1, r23, r10, (java.lang.String) null, (java.lang.String) null, r15, r6, 768, (java.lang.Object) null);
        r2 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0471, code lost:
        if (r0 != r2) goto L_0x0474;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0473, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x047a, code lost:
        if (((java.lang.Boolean) r0).booleanValue() == false) goto L_0x0486;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x047c, code lost:
        r14.element = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(com.tn.lib.net.bean.BaseDto r34, kotlin.jvm.functions.Function1 r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, int r39, int r40, int r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, kotlin.coroutines.Continuation r45) {
        /*
            r33 = this;
            r0 = r33
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r45
            boolean r5 = r4 instanceof com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$1
            if (r5 == 0) goto L_0x001d
            r5 = r4
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$1 r5 = (com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$1) r5
            int r6 = r5.label
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L_0x001d
            int r6 = r6 - r7
            r5.label = r6
            goto L_0x0022
        L_0x001d:
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$1 r5 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$1
            r5.<init>(r0, r4)
        L_0x0022:
            java.lang.Object r4 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r7 = r5.label
            java.lang.String r9 = "getApp(...)"
            java.lang.String r10 = "toUpperCase(...)"
            switch(r7) {
                case 0: goto L_0x013b;
                case 1: goto L_0x012e;
                case 2: goto L_0x00f6;
                case 3: goto L_0x00c3;
                case 4: goto L_0x0082;
                case 5: goto L_0x0047;
                case 6: goto L_0x0039;
                default: goto L_0x0031;
            }
        L_0x0031:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0039:
            java.lang.Object r1 = r5.L$0
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r1 = (com.transsion.subtitle_download.task.GetInStationSubtitleListTask) r1
            kotlin.ResultKt.b(r4)
            r31 = r1
            r1 = r0
            r0 = r31
            goto L_0x04f5
        L_0x0047:
            int r1 = r5.I$2
            int r2 = r5.I$1
            int r3 = r5.I$0
            java.lang.Object r7 = r5.L$8
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r9 = r5.L$7
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref.BooleanRef) r9
            java.lang.Object r13 = r5.L$6
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r14 = r5.L$5
            kotlin.jvm.internal.Ref$BooleanRef r14 = (kotlin.jvm.internal.Ref.BooleanRef) r14
            java.lang.Object r15 = r5.L$4
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r8 = r5.L$3
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r11 = r5.L$2
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r5.L$1
            java.lang.String r12 = (java.lang.String) r12
            r34 = r1
            java.lang.Object r1 = r5.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r4)
            r0 = r4
            r35 = r10
            r4 = r2
            r2 = r6
            r6 = r5
            r5 = r3
            r3 = r1
            r1 = r34
            goto L_0x0474
        L_0x0082:
            int r1 = r5.I$2
            int r2 = r5.I$1
            int r3 = r5.I$0
            java.lang.Object r7 = r5.L$9
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r5.L$8
            kotlin.jvm.internal.Ref$BooleanRef r8 = (kotlin.jvm.internal.Ref.BooleanRef) r8
            java.lang.Object r9 = r5.L$7
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref.BooleanRef) r9
            java.lang.Object r11 = r5.L$6
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r5.L$5
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r5.L$4
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r5.L$3
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r5.L$2
            java.lang.String r15 = (java.lang.String) r15
            r34 = r1
            java.lang.Object r1 = r5.L$1
            java.lang.String r1 = (java.lang.String) r1
            r35 = r1
            java.lang.Object r1 = r5.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r4)
            r16 = r35
            r0 = r7
            r7 = r34
            r31 = r6
            r6 = r2
            r2 = r31
            goto L_0x0312
        L_0x00c3:
            int r1 = r5.I$2
            int r2 = r5.I$1
            int r3 = r5.I$0
            java.lang.Object r7 = r5.L$7
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r5.L$6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r11 = r5.L$5
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r5.L$4
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r5.L$3
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r5.L$2
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r5.L$1
            java.lang.String r15 = (java.lang.String) r15
            r34 = r1
            java.lang.Object r1 = r5.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r4)
            r16 = r10
            r0 = r14
            r14 = r7
            r7 = r34
            goto L_0x0223
        L_0x00f6:
            int r1 = r5.I$2
            int r2 = r5.I$1
            int r3 = r5.I$0
            java.lang.Object r7 = r5.L$7
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r5.L$6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r11 = r5.L$5
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r5.L$4
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r5.L$3
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r5.L$2
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r5.L$1
            java.lang.String r15 = (java.lang.String) r15
            r34 = r1
            java.lang.Object r1 = r5.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r4)
            r4 = r2
            r2 = r3
            r3 = r14
            r14 = r7
            r7 = r34
            r31 = r13
            r13 = r11
            r11 = r31
            goto L_0x01da
        L_0x012e:
            java.lang.Object r1 = r5.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r5.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r4)
            r3 = r1
            goto L_0x016f
        L_0x013b:
            kotlin.ResultKt.b(r4)
            java.lang.Object r4 = r34.getData()
            com.transsion.subtitle_download.bean.SubtitleListBean r4 = (com.transsion.subtitle_download.bean.SubtitleListBean) r4
            if (r4 == 0) goto L_0x014b
            java.util.List r4 = r4.getExtSubtitle()
            goto L_0x014c
        L_0x014b:
            r4 = 0
        L_0x014c:
            r0.q(r4)
            if (r4 == 0) goto L_0x04c9
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto L_0x0199
            kotlinx.coroutines.a2 r4 = kotlinx.coroutines.y0.c()
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$2$1 r7 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$2$1
            r8 = 0
            r7.<init>(r1, r8)
            r5.L$0 = r2
            r5.L$1 = r3
            r1 = 1
            r5.label = r1
            java.lang.Object r1 = kotlinx.coroutines.i.g(r4, r7, r5)
            if (r1 != r6) goto L_0x016f
            return r6
        L_0x016f:
            com.transsion.subtitle_download.utils.b r1 = com.transsion.subtitle_download.utils.b.f67179a
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r4 = f67149a
            java.lang.String r4 = r4.l()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = " --> disposeResponse() --> subtitleItemList.isEmpty() == true -- 当前资源没有对应的字幕资源 --> resourceId = "
            r5.append(r4)
            r5.append(r2)
            java.lang.String r2 = " -- subjectId = "
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
            r1.c(r2)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0199:
            kotlinx.coroutines.a2 r7 = kotlinx.coroutines.y0.c()
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$2$2 r8 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$2$2
            r11 = 0
            r8.<init>(r1, r11)
            r5.L$0 = r1
            r5.L$1 = r2
            r5.L$2 = r3
            r11 = r38
            r5.L$3 = r11
            r12 = r42
            r5.L$4 = r12
            r13 = r43
            r5.L$5 = r13
            r14 = r44
            r5.L$6 = r14
            r5.L$7 = r4
            r15 = r39
            r5.I$0 = r15
            r2 = r40
            r5.I$1 = r2
            r2 = r41
            r5.I$2 = r2
            r2 = 2
            r5.label = r2
            java.lang.Object r2 = kotlinx.coroutines.i.g(r7, r8, r5)
            if (r2 != r6) goto L_0x01d1
            return r6
        L_0x01d1:
            r7 = r41
            r8 = r14
            r2 = r15
            r15 = r36
            r14 = r4
            r4 = r40
        L_0x01da:
            com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d r0 = com.transsion.subtitle_download.db.SubtitleDownloadDatabase.f67139p
            r16 = r10
            android.app.Application r10 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r10, r9)
            com.transsion.subtitle_download.db.SubtitleDownloadDatabase r0 = r0.b(r10)
            mu.a r0 = r0.l0()
            if (r15 != 0) goto L_0x01f2
            java.lang.String r10 = ""
            goto L_0x01f3
        L_0x01f2:
            r10 = r15
        L_0x01f3:
            r5.L$0 = r1
            r5.L$1 = r15
            r5.L$2 = r3
            r5.L$3 = r11
            r5.L$4 = r12
            r5.L$5 = r13
            r5.L$6 = r8
            r5.L$7 = r14
            r5.I$0 = r2
            r5.I$1 = r4
            r5.I$2 = r7
            r34 = r1
            r1 = 3
            r5.label = r1
            java.lang.Object r0 = r0.a(r10, r5)
            if (r0 != r6) goto L_0x0215
            return r6
        L_0x0215:
            r1 = r34
            r31 = r4
            r4 = r0
            r0 = r3
            r3 = r2
            r2 = r31
            r32 = r13
            r13 = r11
            r11 = r32
        L_0x0223:
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.Ref$BooleanRef r10 = new kotlin.jvm.internal.Ref$BooleanRef
            r10.<init>()
            r34 = r0
            if (r4 == 0) goto L_0x032f
            boolean r0 = r4.isEmpty()
            r35 = r1
            r1 = 1
            if (r0 != r1) goto L_0x0329
            com.transsion.subtitle_download.utils.b r0 = com.transsion.subtitle_download.utils.b.f67179a
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r1 = f67149a
            java.lang.String r1 = r1.l()
            int r4 = r14.size()
            com.transsion.subtitle_download.utils.e r9 = com.transsion.subtitle_download.utils.e.f67182a
            java.lang.String r9 = r9.f()
            r36 = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> disposeResponse() --> 数据库还没有对应的数据 --> 全部保存 --> 下载对应系统语言的字幕 -- subtitleItemList.size = "
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = " -- getSystemLanguage = "
            r2.append(r1)
            r2.append(r9)
            java.lang.String r1 = r2.toString()
            r0.a(r1)
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            r1 = 1
            r0.element = r1
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r1 = r14.iterator()
            r4 = r34
            r2 = r36
            r9 = r10
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r8
            r8 = r0
            r0 = r1
            r1 = r35
        L_0x0285:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L_0x048c
            java.lang.Object r10 = r0.next()
            r24 = r10
            com.transsion.subtitle_download.bean.SubtitleItem r24 = (com.transsion.subtitle_download.bean.SubtitleItem) r24
            java.lang.String r10 = r24.getLanAbbr()
            r30 = r6
            if (r10 == 0) goto L_0x02a7
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r6 = r10.toUpperCase(r6)
            r10 = r16
            kotlin.jvm.internal.Intrinsics.g(r6, r10)
            goto L_0x02aa
        L_0x02a7:
            r10 = r16
            r6 = 0
        L_0x02aa:
            com.transsion.subtitle_download.utils.e r16 = com.transsion.subtitle_download.utils.e.f67182a
            r34 = r7
            java.lang.String r7 = r16.f()
            r16 = r2
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r2 = r7.toUpperCase(r2)
            kotlin.jvm.internal.Intrinsics.g(r2, r10)
            boolean r2 = android.text.TextUtils.equals(r6, r2)
            if (r2 == 0) goto L_0x02c6
            r2 = 0
            r8.element = r2
        L_0x02c6:
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r17 = f67149a
            boolean r2 = r8.element
            r5.L$0 = r1
            r5.L$1 = r15
            r5.L$2 = r4
            r5.L$3 = r14
            r5.L$4 = r13
            r5.L$5 = r12
            r5.L$6 = r11
            r5.L$7 = r9
            r5.L$8 = r8
            r5.L$9 = r0
            r5.I$0 = r3
            r6 = r16
            r5.I$1 = r6
            r7 = r34
            r5.I$2 = r7
            r34 = r0
            r0 = 4
            r5.label = r0
            r18 = r4
            r19 = r15
            r20 = r14
            r21 = r3
            r22 = r6
            r23 = r7
            r25 = r2
            r26 = r13
            r27 = r12
            r28 = r11
            r29 = r5
            java.lang.Object r0 = r17.o(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r2 = r30
            if (r0 != r2) goto L_0x030c
            return r2
        L_0x030c:
            r16 = r15
            r15 = r4
            r4 = r0
            r0 = r34
        L_0x0312:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x031d
            r4 = 1
            r9.element = r4
        L_0x031d:
            r4 = r15
            r15 = r16
            r16 = r10
            r31 = r6
            r6 = r2
            r2 = r31
            goto L_0x0285
        L_0x0329:
            r36 = r2
            r2 = r6
            r0 = r16
            goto L_0x0332
        L_0x032f:
            r35 = r1
            goto L_0x0329
        L_0x0332:
            com.transsion.subtitle_download.utils.b r1 = com.transsion.subtitle_download.utils.b.f67179a
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r6 = f67149a
            java.lang.String r6 = r6.l()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r6)
            java.lang.String r6 = " --> disposeResponse() --> 获取到了字幕列表，对比本地数据库，增量更新 --> 数据库有数据了，增量更新"
            r11.append(r6)
            java.lang.String r6 = r11.toString()
            r1.a(r6)
            if (r4 == 0) goto L_0x03c7
            java.util.Iterator r1 = r4.iterator()
        L_0x0354:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x03c7
            java.lang.Object r6 = r1.next()
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = (com.transsion.subtitle_download.db.SubtitleDownloadTable) r6
            int r11 = r6.getResourceStreamType()
            if (r11 == r3) goto L_0x0367
            goto L_0x0354
        L_0x0367:
            boolean r11 = r6.isDownloaded()
            if (r11 == 0) goto L_0x0374
            boolean r11 = r6.isInner()
            if (r11 != 0) goto L_0x0374
            goto L_0x0354
        L_0x0374:
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r11 = f67149a
            java.lang.String r12 = r6.getId()
            boolean r12 = r11.n(r12, r14)
            if (r12 != 0) goto L_0x0354
            nh.m r12 = nh.m.f34545a
            boolean r12 = r12.e()
            if (r12 == 0) goto L_0x0354
            com.transsion.subtitle_download.utils.e r12 = com.transsion.subtitle_download.utils.e.f67182a
            r37 = r1
            java.lang.String r1 = r6.getPath()
            r12.b(r1)
            com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d r1 = com.transsion.subtitle_download.db.SubtitleDownloadDatabase.f67139p
            android.app.Application r12 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r12, r9)
            com.transsion.subtitle_download.db.SubtitleDownloadDatabase r1 = r1.b(r12)
            mu.a r1 = r1.l0()
            r1.g(r6)
            com.transsion.subtitle_download.utils.b r1 = com.transsion.subtitle_download.utils.b.f67179a
            java.lang.String r11 = r11.l()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            java.lang.String r11 = " --> disposeResponse() --> delete(dbItem) --> 删除无效字幕数据&资源文件成功 --> it = "
            r12.append(r11)
            r12.append(r6)
            java.lang.String r6 = r12.toString()
            r1.a(r6)
            r1 = r37
            goto L_0x0354
        L_0x03c7:
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            r6 = 1
            r1.element = r6
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r6 = r14.iterator()
            r11 = r34
            r9 = r1
            r1 = r7
            r14 = r10
            r12 = r15
            r7 = r6
            r15 = r8
            r8 = r13
            r13 = r4
            r6 = r5
            r4 = r36
            r5 = r3
            r3 = r35
        L_0x03e5:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x048b
            java.lang.Object r10 = r7.next()
            r23 = r10
            com.transsion.subtitle_download.bean.SubtitleItem r23 = (com.transsion.subtitle_download.bean.SubtitleItem) r23
            java.lang.String r10 = r23.getLanAbbr()
            r34 = r2
            if (r10 == 0) goto L_0x0405
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r2 = r10.toUpperCase(r2)
            kotlin.jvm.internal.Intrinsics.g(r2, r0)
            goto L_0x0406
        L_0x0405:
            r2 = 0
        L_0x0406:
            com.transsion.subtitle_download.utils.e r10 = com.transsion.subtitle_download.utils.e.f67182a
            java.lang.String r10 = r10.f()
            r35 = r1
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = r10.toUpperCase(r1)
            kotlin.jvm.internal.Intrinsics.g(r1, r0)
            boolean r1 = android.text.TextUtils.equals(r2, r1)
            if (r1 == 0) goto L_0x0421
            r1 = 0
            r9.element = r1
            goto L_0x0422
        L_0x0421:
            r1 = 0
        L_0x0422:
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r2 = f67149a
            java.lang.String r10 = r23.getId()
            boolean r10 = r2.m(r10, r5, r13)
            if (r10 != 0) goto L_0x0480
            boolean r10 = r9.element
            r6.L$0 = r3
            r6.L$1 = r12
            r6.L$2 = r11
            r6.L$3 = r8
            r6.L$4 = r15
            r6.L$5 = r14
            r6.L$6 = r13
            r6.L$7 = r9
            r6.L$8 = r7
            r6.I$0 = r5
            r6.I$1 = r4
            r1 = r35
            r6.I$2 = r1
            r35 = r0
            r0 = 5
            r6.label = r0
            r25 = 0
            r26 = 0
            r29 = 768(0x300, float:1.076E-42)
            r30 = 0
            r16 = r2
            r17 = r11
            r18 = r12
            r19 = r8
            r20 = r5
            r21 = r4
            r22 = r1
            r24 = r10
            r27 = r15
            r28 = r6
            java.lang.Object r0 = p(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r2 = r34
            if (r0 != r2) goto L_0x0474
            return r2
        L_0x0474:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0486
            r0 = 1
            r14.element = r0
            goto L_0x0487
        L_0x0480:
            r2 = r34
            r1 = r35
            r35 = r0
        L_0x0486:
            r0 = 1
        L_0x0487:
            r0 = r35
            goto L_0x03e5
        L_0x048b:
            r9 = r14
        L_0x048c:
            boolean r0 = r9.element
            if (r0 != 0) goto L_0x04c6
            com.transsion.subtitle_download.utils.b r0 = com.transsion.subtitle_download.utils.b.f67179a
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r1 = f67149a
            java.lang.String r2 = r1.l()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " --> disposeResponse() --> 本次没有生成新的字幕下载任务"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.a(r2)
            com.transsion.subtitle_download.utils.ObserveNetworkState r0 = com.transsion.subtitle_download.utils.ObserveNetworkState.f2122a
            java.lang.String r1 = r1.l()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> disposeResponse()"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.c(r1)
        L_0x04c6:
            r1 = r33
            goto L_0x050f
        L_0x04c9:
            r2 = r6
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$3$1 r3 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$3$1
            r4 = 0
            r3.<init>(r1, r4)
            r1 = r33
            r5.L$0 = r1
            r5.L$1 = r4
            r5.L$2 = r4
            r5.L$3 = r4
            r5.L$4 = r4
            r5.L$5 = r4
            r5.L$6 = r4
            r5.L$7 = r4
            r5.L$8 = r4
            r5.L$9 = r4
            r4 = 6
            r5.label = r4
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r3, r5)
            if (r0 != r2) goto L_0x04f4
            return r2
        L_0x04f4:
            r0 = r1
        L_0x04f5:
            com.transsion.subtitle_download.utils.b r2 = com.transsion.subtitle_download.utils.b.f67179a
            java.lang.String r0 = r0.l()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = " --> disposeResponse() --> subtitles.data?.extSubtitle == null -- 当前资源没有对应的字幕资源"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.b(r0)
        L_0x050f:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.task.GetInStationSubtitleListTask.g(com.tn.lib.net.bean.BaseDto, kotlin.jvm.functions.Function1, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final a k() {
        return (a) f67150b.getValue();
    }

    /* access modifiers changed from: private */
    public final String l() {
        String simpleName = GetInStationSubtitleListTask.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final boolean m(String str, int i11, List list) {
        boolean z10 = false;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SubtitleDownloadTable subtitleDownloadTable = (SubtitleDownloadTable) it.next();
                if (TextUtils.equals(str, subtitleDownloadTable.getId()) && i11 == subtitleDownloadTable.getResourceStreamType()) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    private final boolean n(String str, List list) {
        Iterator it = list.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (TextUtils.equals(str, ((SubtitleItem) it.next()).getId())) {
                z10 = true;
            }
        }
        return z10;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o(java.lang.String r20, java.lang.String r21, java.lang.String r22, int r23, int r24, int r25, com.transsion.subtitle_download.bean.SubtitleItem r26, boolean r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, kotlin.coroutines.Continuation r31) {
        /*
            r19 = this;
            r0 = r31
            boolean r1 = r0 instanceof com.transsion.subtitle_download.task.GetInStationSubtitleListTask$saveAdnDownload$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$saveAdnDownload$1 r1 = (com.transsion.subtitle_download.task.GetInStationSubtitleListTask$saveAdnDownload$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r19
            goto L_0x001e
        L_0x0017:
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$saveAdnDownload$1 r1 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$saveAdnDownload$1
            r2 = r19
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r1.label
            r5 = 1
            if (r4 == 0) goto L_0x003e
            if (r4 != r5) goto L_0x0036
            boolean r3 = r1.Z$0
            java.lang.Object r1 = r1.L$0
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = (com.transsion.subtitle_download.db.SubtitleDownloadTable) r1
            kotlin.ResultKt.b(r0)
            goto L_0x00a1
        L_0x0036:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003e:
            kotlin.ResultKt.b(r0)
            com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d r0 = com.transsion.subtitle_download.db.SubtitleDownloadDatabase.f67139p
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r6 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r6)
            com.transsion.subtitle_download.db.SubtitleDownloadDatabase r4 = r0.b(r4)
            mu.a r4 = r4.l0()
            java.lang.String r7 = r26.getId()
            if (r7 != 0) goto L_0x005c
            java.lang.String r7 = ""
        L_0x005c:
            r12 = r23
            com.transsion.subtitle_download.db.SubtitleDownloadTable r4 = r4.c(r7, r12)
            if (r4 != 0) goto L_0x00a8
            lu.a r8 = lu.a.f75644a
            r9 = r20
            r10 = r21
            r11 = r22
            r12 = r23
            r13 = r24
            r14 = r25
            r15 = r26
            r16 = r28
            r17 = r29
            r18 = r30
            com.transsion.subtitle_download.db.SubtitleDownloadTable r4 = r8.b(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r4.setType(r5)
            android.app.Application r7 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r7, r6)
            com.transsion.subtitle_download.db.SubtitleDownloadDatabase r0 = r0.b(r7)
            mu.a r0 = r0.l0()
            r1.L$0 = r4
            r6 = r27
            r1.Z$0 = r6
            r1.label = r5
            java.lang.Object r0 = r0.e(r4, r1)
            if (r0 != r3) goto L_0x009f
            return r3
        L_0x009f:
            r1 = r4
            r3 = r6
        L_0x00a1:
            com.transsion.subtitle_download.SubtitleDownloadManager r0 = com.transsion.subtitle_download.SubtitleDownloadManager.f2118a
            r0.q(r1)
            r4 = r1
            goto L_0x00ab
        L_0x00a8:
            r6 = r27
            r3 = r6
        L_0x00ab:
            com.transsion.subtitle_download.utils.d r0 = com.transsion.subtitle_download.utils.d.f67180a
            com.tencent.mmkv.MMKV r0 = r0.b()
            java.lang.String r1 = "k_subtitle_select_lan"
            r6 = 0
            java.lang.String r0 = r0.getString(r1, r6)
            r1 = 2
            r7 = 0
            java.lang.String r8 = "toUpperCase(...)"
            if (r0 == 0) goto L_0x00ed
            int r9 = r0.length()
            if (r9 != 0) goto L_0x00c5
            goto L_0x00ed
        L_0x00c5:
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r9)
            kotlin.jvm.internal.Intrinsics.g(r0, r8)
            java.lang.String r10 = r4.getLanAbbr()
            if (r10 == 0) goto L_0x00dc
            java.lang.String r9 = r10.toUpperCase(r9)
            kotlin.jvm.internal.Intrinsics.g(r9, r8)
            goto L_0x00dd
        L_0x00dc:
            r9 = r6
        L_0x00dd:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r9)
            if (r0 == 0) goto L_0x00ed
            com.transsion.subtitle_download.task.p r0 = com.transsion.subtitle_download.task.p.f67174a
            com.transsion.subtitle_download.task.p.e(r0, r4, r7, r1, r6)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r0
        L_0x00ed:
            java.lang.String r0 = r4.getLanAbbr()
            if (r0 == 0) goto L_0x00fd
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r9)
            kotlin.jvm.internal.Intrinsics.g(r0, r8)
            goto L_0x00fe
        L_0x00fd:
            r0 = r6
        L_0x00fe:
            com.transsion.subtitle_download.utils.e r9 = com.transsion.subtitle_download.utils.e.f67182a
            java.lang.String r10 = r9.f()
            java.util.Locale r11 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toUpperCase(r11)
            kotlin.jvm.internal.Intrinsics.g(r10, r8)
            boolean r0 = android.text.TextUtils.equals(r0, r10)
            if (r0 == 0) goto L_0x0119
            com.transsion.subtitle_download.task.p r0 = com.transsion.subtitle_download.task.p.f67174a
            com.transsion.subtitle_download.task.p.e(r0, r4, r7, r1, r6)
            goto L_0x0142
        L_0x0119:
            java.lang.String r0 = r4.getLanAbbr()
            if (r0 == 0) goto L_0x0127
            java.lang.String r0 = r0.toUpperCase(r11)
            kotlin.jvm.internal.Intrinsics.g(r0, r8)
            goto L_0x0128
        L_0x0127:
            r0 = r6
        L_0x0128:
            java.lang.String r9 = r9.e()
            java.lang.String r9 = r9.toUpperCase(r11)
            kotlin.jvm.internal.Intrinsics.g(r9, r8)
            boolean r0 = android.text.TextUtils.equals(r0, r9)
            if (r0 == 0) goto L_0x0141
            if (r3 == 0) goto L_0x0141
            com.transsion.subtitle_download.task.p r0 = com.transsion.subtitle_download.task.p.f67174a
            com.transsion.subtitle_download.task.p.e(r0, r4, r7, r1, r6)
            goto L_0x0142
        L_0x0141:
            r5 = r7
        L_0x0142:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.task.GetInStationSubtitleListTask.o(java.lang.String, java.lang.String, java.lang.String, int, int, int, com.transsion.subtitle_download.bean.SubtitleItem, boolean, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object p(GetInStationSubtitleListTask getInStationSubtitleListTask, String str, String str2, String str3, int i11, int i12, int i13, SubtitleItem subtitleItem, boolean z10, String str4, String str5, String str6, Continuation continuation, int i14, Object obj) {
        int i15;
        int i16;
        boolean z11;
        String str7;
        String str8;
        String str9;
        int i17 = i14;
        if ((i17 & 16) != 0) {
            i15 = 0;
        } else {
            i15 = i12;
        }
        if ((i17 & 32) != 0) {
            i16 = 0;
        } else {
            i16 = i13;
        }
        if ((i17 & 128) != 0) {
            z11 = true;
        } else {
            z11 = z10;
        }
        if ((i17 & 256) != 0) {
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i17 & 512) != 0) {
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i17 & 1024) != 0) {
            str9 = null;
        } else {
            str9 = str6;
        }
        return getInStationSubtitleListTask.o(str, str2, str3, i11, i15, i16, subtitleItem, z11, str7, str8, str9, continuation);
    }

    private final void q(List list) {
        SubtitleItem subtitleItem;
        String str;
        try {
            Result.Companion companion = Result.Companion;
            int i11 = -1;
            if (list != null) {
                int i12 = 0;
                for (Object next : list) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    String lanAbbr = ((SubtitleItem) next).getLanAbbr();
                    if (lanAbbr != null) {
                        str = lanAbbr.toUpperCase(Locale.ROOT);
                        Intrinsics.g(str, "toUpperCase(...)");
                    } else {
                        str = null;
                    }
                    String upperCase = e.f67182a.f().toUpperCase(Locale.ROOT);
                    Intrinsics.g(upperCase, "toUpperCase(...)");
                    if (TextUtils.equals(str, upperCase)) {
                        i11 = i12;
                    }
                    i12 = i13;
                }
            }
            if (!(i11 <= 0 || list == null || (subtitleItem = (SubtitleItem) list.remove(i11)) == null)) {
                list.add(0, subtitleItem);
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final void h(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new GetInStationSubtitleListTask$download$2(subtitleDownloadTable, (Continuation<? super GetInStationSubtitleListTask$download$2>) null), 3, (Object) null);
    }

    public final void i(String str, String str2, String str3, int i11, int i12, int i13, String str4, String str5, String str6, int i14, Function1 function1) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new GetInStationSubtitleListTask$download$1(i14, str, str4, str3, i11, str2, i12, function1, str5, i13, str6, (Continuation<? super GetInStationSubtitleListTask$download$1>) null), 3, (Object) null);
    }

    public final void j(String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1 function1) {
        Intrinsics.h(str3, "videoResourceId");
        String str8 = str7;
        Intrinsics.h(str8, "idType");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new GetInStationSubtitleListTask$downloadUGCVideo$1(str4, str3, str8, str, str2, str5, function1, str6, (Continuation<? super GetInStationSubtitleListTask$downloadUGCVideo$1>) null), 3, (Object) null);
    }
}
