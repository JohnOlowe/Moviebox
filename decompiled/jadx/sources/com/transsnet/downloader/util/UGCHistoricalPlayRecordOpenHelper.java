package com.transsnet.downloader.util;

import ak.k;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class UGCHistoricalPlayRecordOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final UGCHistoricalPlayRecordOpenHelper f71878a = new UGCHistoricalPlayRecordOpenHelper();

    /* compiled from: source */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f71879a;

        /* renamed from: b  reason: collision with root package name */
        private final Integer f71880b;

        /* renamed from: c  reason: collision with root package name */
        private final String f71881c;

        /* renamed from: d  reason: collision with root package name */
        private final String f71882d;

        /* renamed from: e  reason: collision with root package name */
        private final String f71883e;

        /* renamed from: f  reason: collision with root package name */
        private final String f71884f;

        /* renamed from: g  reason: collision with root package name */
        private final String f71885g;

        /* renamed from: h  reason: collision with root package name */
        private final String f71886h;

        public a(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f71879a = str;
            this.f71880b = num;
            this.f71881c = str2;
            this.f71882d = str3;
            this.f71883e = str4;
            this.f71884f = str5;
            this.f71885g = str6;
            this.f71886h = str7;
        }

        public final String a() {
            return this.f71879a;
        }

        public final Integer b() {
            return this.f71880b;
        }

        public final String c() {
            return this.f71881c;
        }

        public final String d() {
            return this.f71882d;
        }

        public final String e() {
            return this.f71883e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f71879a, aVar.f71879a) && Intrinsics.c(this.f71880b, aVar.f71880b) && Intrinsics.c(this.f71881c, aVar.f71881c) && Intrinsics.c(this.f71882d, aVar.f71882d) && Intrinsics.c(this.f71883e, aVar.f71883e) && Intrinsics.c(this.f71884f, aVar.f71884f) && Intrinsics.c(this.f71885g, aVar.f71885g) && Intrinsics.c(this.f71886h, aVar.f71886h)) {
                return true;
            }
            return false;
        }

        public final String f() {
            return this.f71884f;
        }

        public final String g() {
            return this.f71885g;
        }

        public final String h() {
            return this.f71886h;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            String str = this.f71879a;
            int i18 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i19 = i11 * 31;
            Integer num = this.f71880b;
            if (num == null) {
                i12 = 0;
            } else {
                i12 = num.hashCode();
            }
            int i20 = (i19 + i12) * 31;
            String str2 = this.f71881c;
            if (str2 == null) {
                i13 = 0;
            } else {
                i13 = str2.hashCode();
            }
            int i21 = (i20 + i13) * 31;
            String str3 = this.f71882d;
            if (str3 == null) {
                i14 = 0;
            } else {
                i14 = str3.hashCode();
            }
            int i22 = (i21 + i14) * 31;
            String str4 = this.f71883e;
            if (str4 == null) {
                i15 = 0;
            } else {
                i15 = str4.hashCode();
            }
            int i23 = (i22 + i15) * 31;
            String str5 = this.f71884f;
            if (str5 == null) {
                i16 = 0;
            } else {
                i16 = str5.hashCode();
            }
            int i24 = (i23 + i16) * 31;
            String str6 = this.f71885g;
            if (str6 == null) {
                i17 = 0;
            } else {
                i17 = str6.hashCode();
            }
            int i25 = (i24 + i17) * 31;
            String str7 = this.f71886h;
            if (str7 != null) {
                i18 = str7.hashCode();
            }
            return i25 + i18;
        }

        public String toString() {
            String str = this.f71879a;
            Integer num = this.f71880b;
            String str2 = this.f71881c;
            String str3 = this.f71882d;
            String str4 = this.f71883e;
            String str5 = this.f71884f;
            String str6 = this.f71885g;
            String str7 = this.f71886h;
            return "VideoParams(subjectId=" + str + ", subjectType=" + num + ", queryVideoId=" + str2 + ", ugcVideoId=" + str3 + ", collectionId=" + str4 + ", ugcVideoType=" + str5 + ", ops=" + str6 + ", videoStyle=" + str7 + ")";
        }
    }

    private UGCHistoricalPlayRecordOpenHelper() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0228 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0229 A[PHI: r9 
      PHI: (r9v2 java.lang.Object) = (r9v4 java.lang.Object), (r9v1 java.lang.Object) binds: [B:51:0x0226, B:13:0x0043] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(java.lang.String r33, java.lang.Integer r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, kotlin.coroutines.Continuation r42) {
        /*
            r32 = this;
            r0 = r33
            r1 = r34
            r2 = r35
            r3 = r36
            r4 = r37
            r5 = r38
            r6 = r39
            r7 = r40
            r8 = r41
            r9 = r42
            boolean r10 = r9 instanceof com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$1
            if (r10 == 0) goto L_0x0029
            r10 = r9
            com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$1 r10 = (com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$1) r10
            int r11 = r10.label
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            r13 = r11 & r12
            if (r13 == 0) goto L_0x0029
            int r11 = r11 - r12
            r10.label = r11
            r11 = r32
            goto L_0x0030
        L_0x0029:
            com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$1 r10 = new com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$1
            r11 = r32
            r10.<init>(r11, r9)
        L_0x0030:
            java.lang.Object r9 = r10.result
            java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r13 = r10.label
            r14 = 1
            if (r13 == 0) goto L_0x00a2
            if (r13 == r14) goto L_0x0079
            r0 = 2
            if (r13 == r0) goto L_0x0050
            r0 = 3
            if (r13 != r0) goto L_0x0048
            kotlin.ResultKt.b(r9)
            goto L_0x0229
        L_0x0048:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0050:
            java.lang.Object r0 = r10.L$8
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r10.L$7
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r10.L$6
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r10.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r10.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r10.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r10.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r10.L$1
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Object r8 = r10.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r9)
            goto L_0x00e6
        L_0x0079:
            java.lang.Object r0 = r10.L$8
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r10.L$7
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r10.L$6
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r10.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r10.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r10.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r10.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r10.L$1
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Object r8 = r10.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r9)
            goto L_0x0139
        L_0x00a2:
            kotlin.ResultKt.b(r9)
            if (r0 == 0) goto L_0x0102
            int r9 = r33.length()
            if (r9 != 0) goto L_0x00ae
            goto L_0x0102
        L_0x00ae:
            if (r2 == 0) goto L_0x00eb
            com.transsnet.downloader.manager.DownloadEsHelper$a r9 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r9 = r9.a()
            r10.L$0 = r0
            r10.L$1 = r1
            r10.L$2 = r2
            r10.L$3 = r3
            r10.L$4 = r4
            r10.L$5 = r5
            r10.L$6 = r6
            r10.L$7 = r7
            r10.L$8 = r8
            r13 = 2
            r10.label = r13
            java.lang.Object r9 = r9.p(r2, r10)
            if (r9 != r12) goto L_0x00d2
            return r12
        L_0x00d2:
            r28 = r8
            r8 = r0
            r0 = r28
            r29 = r7
            r7 = r1
            r1 = r29
            r30 = r6
            r6 = r2
            r2 = r30
            r31 = r5
            r5 = r3
            r3 = r31
        L_0x00e6:
            com.transsion.baselib.db.download.DownloadBean r9 = (com.transsion.baselib.db.download.DownloadBean) r9
        L_0x00e8:
            r19 = r9
            goto L_0x013c
        L_0x00eb:
            r19 = 0
            r28 = r8
            r8 = r0
            r0 = r28
            r29 = r7
            r7 = r1
            r1 = r29
            r30 = r6
            r6 = r2
            r2 = r30
            r31 = r5
            r5 = r3
            r3 = r31
            goto L_0x013c
        L_0x0102:
            if (r2 == 0) goto L_0x00eb
            com.transsnet.downloader.manager.DownloadEsHelper$a r9 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r9 = r9.a()
            r10.L$0 = r0
            r10.L$1 = r1
            r10.L$2 = r2
            r10.L$3 = r3
            r10.L$4 = r4
            r10.L$5 = r5
            r10.L$6 = r6
            r10.L$7 = r7
            r10.L$8 = r8
            r10.label = r14
            java.lang.Object r9 = r9.R(r2, r10)
            if (r9 != r12) goto L_0x0125
            return r12
        L_0x0125:
            r28 = r8
            r8 = r0
            r0 = r28
            r29 = r7
            r7 = r1
            r1 = r29
            r30 = r6
            r6 = r2
            r2 = r30
            r31 = r5
            r5 = r3
            r3 = r31
        L_0x0139:
            com.transsion.baselib.db.download.DownloadBean r9 = (com.transsion.baselib.db.download.DownloadBean) r9
            goto L_0x00e8
        L_0x013c:
            if (r8 == 0) goto L_0x0158
            int r13 = r8.length()
            if (r13 != 0) goto L_0x0145
            goto L_0x0158
        L_0x0145:
            com.transsion.moviedetailapi.SubjectType r13 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r13 = r13.getValue()
            if (r7 != 0) goto L_0x014e
            goto L_0x0156
        L_0x014e:
            int r9 = r7.intValue()
            if (r9 != r13) goto L_0x0156
            r9 = r14
            goto L_0x0162
        L_0x0156:
            r9 = 0
            goto L_0x0162
        L_0x0158:
            com.transsion.ugcvideodetail.api.UGCVideoType r9 = com.transsion.ugcvideodetail.api.UGCVideoType.SHORT_TV
            java.lang.String r9 = r9.getValue()
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r3, r9)
        L_0x0162:
            if (r19 == 0) goto L_0x016b
            boolean r13 = r19.isCompleted()
            if (r13 != r14) goto L_0x016b
            goto L_0x016c
        L_0x016b:
            r14 = 0
        L_0x016c:
            lg.a$a r13 = lg.a.f27369a
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r11 = "\n                "
            r15.append(r11)
            r15.append(r0)
            java.lang.String r0 = " gotoUGCVideoDetail isDownloaded:"
            r15.append(r0)
            r15.append(r14)
            java.lang.String r0 = ",isShortTV"
            r15.append(r0)
            r15.append(r9)
            java.lang.String r0 = "\n                subjectId:"
            r15.append(r0)
            r15.append(r8)
            java.lang.String r0 = ",subjectType:"
            r15.append(r0)
            r15.append(r7)
            java.lang.String r0 = ",queryVideoId:"
            r15.append(r0)
            r15.append(r6)
            java.lang.String r0 = ",\n                ugcVideoId:"
            r15.append(r0)
            r15.append(r5)
            java.lang.String r0 = ",collectionId:"
            r15.append(r0)
            r15.append(r4)
            java.lang.String r0 = ",ugcVideoType:"
            r15.append(r0)
            r15.append(r3)
            java.lang.String r0 = ",\n                ops:"
            r15.append(r0)
            r15.append(r2)
            java.lang.String r0 = ", videoStyle:"
            r15.append(r0)
            r15.append(r1)
            java.lang.String r0 = "\n            "
            r15.append(r0)
            java.lang.String r0 = r15.toString()
            java.lang.String r0 = kotlin.text.StringsKt.n(r0)
            r7 = 4
            r11 = 0
            java.lang.String r15 = "UGCVideoOpen"
            r16 = 0
            r33 = r13
            r34 = r15
            r35 = r0
            r36 = r16
            r37 = r7
            r38 = r11
            lg.a.C0299a.f(r33, r34, r35, r36, r37, r38)
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$2 r7 = new com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$2
            r27 = 0
            r16 = r7
            r17 = r1
            r18 = r14
            r20 = r5
            r21 = r6
            r22 = r8
            r23 = r4
            r24 = r2
            r25 = r3
            r26 = r9
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r1 = 0
            r10.L$0 = r1
            r10.L$1 = r1
            r10.L$2 = r1
            r10.L$3 = r1
            r10.L$4 = r1
            r10.L$5 = r1
            r10.L$6 = r1
            r10.L$7 = r1
            r10.L$8 = r1
            r1 = 3
            r10.label = r1
            java.lang.Object r9 = kotlinx.coroutines.i.g(r0, r7, r10)
            if (r9 != r12) goto L_0x0229
            return r12
        L_0x0229:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper.f(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void g(String str, String str2, String str3, DownloadBean downloadBean) {
        k.p(TheRouter.c("/ugc_video/local_detail").K("id", str).K("resource_id", downloadBean.getResourceId()).K("collection_id", str2).K("ops", str3));
    }

    /* access modifiers changed from: private */
    public final void h(String str, String str2, String str3, String str4, String str5, String str6) {
        k.p(TheRouter.c("/ugc_video/detail").K("id", str2).K("subject_id", str).K("collection_id", str3).K("ugcCategory", str5).K("videoStyle", str6).K("ops", str4));
    }

    public final Object d(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, VideoDetailPlayBean videoDetailPlayBean, String str, Continuation continuation) {
        Object g11 = i.g(y0.b(), new UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4(uGCVideoDetailPlayBean, videoDetailPlayBean, str, (Continuation<? super UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    public final Object e(Object obj, String str, Continuation continuation) {
        Object g11 = i.g(y0.b(), new UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2(obj, str, (Continuation<? super UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }
}
