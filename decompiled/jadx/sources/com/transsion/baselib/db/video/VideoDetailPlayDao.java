package com.transsion.baselib.db.video;

import kotlin.coroutines.Continuation;

/* compiled from: source */
public interface VideoDetailPlayDao {

    /* compiled from: source */
    public static final class DefaultImpls {
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0060  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0074  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0097  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0101  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x010a  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object a(com.transsion.baselib.db.video.VideoDetailPlayDao r36, java.lang.String r37, kotlin.coroutines.Continuation r38) {
            /*
                r0 = r36
                r1 = r37
                r2 = r38
                boolean r3 = r2 instanceof com.transsion.baselib.db.video.VideoDetailPlayDao$getHistory$1
                if (r3 == 0) goto L_0x0019
                r3 = r2
                com.transsion.baselib.db.video.VideoDetailPlayDao$getHistory$1 r3 = (com.transsion.baselib.db.video.VideoDetailPlayDao$getHistory$1) r3
                int r4 = r3.label
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L_0x0019
                int r4 = r4 - r5
                r3.label = r4
                goto L_0x001e
            L_0x0019:
                com.transsion.baselib.db.video.VideoDetailPlayDao$getHistory$1 r3 = new com.transsion.baselib.db.video.VideoDetailPlayDao$getHistory$1
                r3.<init>(r2)
            L_0x001e:
                java.lang.Object r2 = r3.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r5 = r3.label
                r6 = 3
                r7 = 2
                r8 = 1
                if (r5 == 0) goto L_0x0060
                if (r5 == r8) goto L_0x004f
                if (r5 == r7) goto L_0x003e
                if (r5 != r6) goto L_0x0036
                kotlin.ResultKt.b(r2)
                goto L_0x0118
            L_0x0036:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x003e:
                java.lang.Object r0 = r3.L$1
                com.transsion.baselib.db.video.VideoDetailPlayBean r0 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r0
                java.lang.Object r1 = r3.L$0
                java.lang.String r1 = (java.lang.String) r1
                kotlin.ResultKt.b(r2)
                r35 = r2
                r2 = r1
                r1 = r35
                goto L_0x0093
            L_0x004f:
                java.lang.Object r0 = r3.L$1
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r1 = r3.L$0
                com.transsion.baselib.db.video.VideoDetailPlayDao r1 = (com.transsion.baselib.db.video.VideoDetailPlayDao) r1
                kotlin.ResultKt.b(r2)
                r35 = r1
                r1 = r0
                r0 = r35
                goto L_0x0070
            L_0x0060:
                kotlin.ResultKt.b(r2)
                r3.L$0 = r0
                r3.L$1 = r1
                r3.label = r8
                java.lang.Object r2 = r0.n(r1, r3)
                if (r2 != r4) goto L_0x0070
                return r4
            L_0x0070:
                com.transsion.baselib.db.video.VideoDetailPlayBean r2 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r2
                if (r2 == 0) goto L_0x010a
                java.lang.String r5 = r2.getSubjectId()
                boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r1)
                if (r5 == 0) goto L_0x0080
                goto L_0x0109
            L_0x0080:
                r3.L$0 = r1
                r3.L$1 = r2
                r3.label = r7
                java.lang.Object r0 = r0.e(r1, r3)
                if (r0 != r4) goto L_0x008d
                return r4
            L_0x008d:
                r35 = r1
                r1 = r0
                r0 = r2
                r2 = r35
            L_0x0093:
                com.transsion.baselib.db.video.VideoDetailPlayBean r1 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r1
                if (r1 != 0) goto L_0x0101
                com.transsion.baselib.db.video.VideoDetailPlayBean r34 = new com.transsion.baselib.db.video.VideoDetailPlayBean
                r1 = r34
                java.lang.String r3 = r0.getId()
                int r4 = r0.getEp()
                int r5 = r0.getSe()
                long r6 = r0.getProgress()
                java.lang.String r8 = r0.getTitle()
                java.lang.String r9 = r0.getCoverUrl()
                java.lang.String r10 = r0.getThumbnail()
                java.lang.String r11 = r0.getVideoUrl()
                long r12 = r0.getTimeStamp()
                java.lang.String r14 = r0.getSubtitleSelectId()
                java.lang.Long r15 = r0.getTotalDuration()
                java.lang.Long r16 = r0.getSubjectDurationSeconds()
                java.lang.String r17 = r0.getAverageHueLight()
                java.lang.Integer r18 = r0.getSubjectType()
                boolean r19 = r0.getHasDelete()
                java.lang.String r20 = r0.getPlayMode()
                java.lang.String r21 = r0.getDownloadUrl()
                java.lang.String r22 = r0.getDownloadFilePath()
                long r23 = r0.getDownloadSize()
                java.util.ArrayList r25 = r0.getDubs()
                r32 = 132120576(0x7e00000, float:3.3703774E-34)
                r33 = 0
                r26 = 0
                r27 = 0
                r28 = 0
                r29 = 0
                r30 = 0
                r31 = 0
                r1.<init>(r2, r3, r4, r5, r6, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
                r2 = r34
                goto L_0x0109
            L_0x0101:
                long r2 = r0.getProgress()
                r1.setProgress(r2)
                r2 = r1
            L_0x0109:
                return r2
            L_0x010a:
                r2 = 0
                r3.L$0 = r2
                r3.L$1 = r2
                r3.label = r6
                java.lang.Object r2 = r0.e(r1, r3)
                if (r2 != r4) goto L_0x0118
                return r4
            L_0x0118:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.VideoDetailPlayDao.DefaultImpls.a(com.transsion.baselib.db.video.VideoDetailPlayDao, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0067  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0077  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object b(com.transsion.baselib.db.video.VideoDetailPlayDao r7, com.transsion.baselib.db.video.VideoDetailPlayBean r8, kotlin.coroutines.Continuation r9) {
            /*
                boolean r0 = r9 instanceof com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdate$1
                if (r0 == 0) goto L_0x0013
                r0 = r9
                com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdate$1 r0 = (com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdate$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdate$1 r0 = new com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdate$1
                r0.<init>(r9)
            L_0x0018:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L_0x0048
                if (r2 == r5) goto L_0x003b
                if (r2 == r4) goto L_0x0037
                if (r2 != r3) goto L_0x002f
                kotlin.ResultKt.b(r9)
                goto L_0x0084
            L_0x002f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x0037:
                kotlin.ResultKt.b(r9)
                goto L_0x0074
            L_0x003b:
                java.lang.Object r7 = r0.L$1
                r8 = r7
                com.transsion.baselib.db.video.VideoDetailPlayBean r8 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r8
                java.lang.Object r7 = r0.L$0
                com.transsion.baselib.db.video.VideoDetailPlayDao r7 = (com.transsion.baselib.db.video.VideoDetailPlayDao) r7
                kotlin.ResultKt.b(r9)
                goto L_0x0064
            L_0x0048:
                kotlin.ResultKt.b(r9)
                java.lang.String r9 = r8.getSubjectId()
                int r2 = r8.getSe()
                int r6 = r8.getEp()
                r0.L$0 = r7
                r0.L$1 = r8
                r0.label = r5
                java.lang.Object r9 = r7.m(r9, r2, r6, r0)
                if (r9 != r1) goto L_0x0064
                return r1
            L_0x0064:
                r2 = 0
                if (r9 != 0) goto L_0x0077
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r4
                java.lang.Object r7 = r7.o(r8, r0)
                if (r7 != r1) goto L_0x0074
                return r1
            L_0x0074:
                kotlin.Unit r7 = kotlin.Unit.f74408a
                return r7
            L_0x0077:
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r3
                java.lang.Object r7 = r7.k(r8, r0)
                if (r7 != r1) goto L_0x0084
                return r1
            L_0x0084:
                kotlin.Unit r7 = kotlin.Unit.f74408a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.VideoDetailPlayDao.DefaultImpls.b(com.transsion.baselib.db.video.VideoDetailPlayDao, com.transsion.baselib.db.video.VideoDetailPlayBean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x008e  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x00b5  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00d9  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0118  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x015c A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x0160  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0177  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0032  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object c(com.transsion.baselib.db.video.VideoDetailPlayDao r51, java.lang.String r52, int r53, int r54, long r55, long r57, kotlin.coroutines.Continuation r59) {
            /*
                r0 = r51
                r1 = r52
                r2 = r53
                r3 = r54
                r4 = r59
                boolean r5 = r4 instanceof com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdateProgress$1
                if (r5 == 0) goto L_0x001d
                r5 = r4
                com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdateProgress$1 r5 = (com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdateProgress$1) r5
                int r6 = r5.label
                r7 = -2147483648(0xffffffff80000000, float:-0.0)
                r8 = r6 & r7
                if (r8 == 0) goto L_0x001d
                int r6 = r6 - r7
                r5.label = r6
                goto L_0x0022
            L_0x001d:
                com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdateProgress$1 r5 = new com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdateProgress$1
                r5.<init>(r4)
            L_0x0022:
                java.lang.Object r4 = r5.result
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r7 = r5.label
                r8 = 5
                r9 = 4
                r10 = 3
                r11 = 2
                r12 = 1
                r13 = 0
                if (r7 == 0) goto L_0x008e
                if (r7 == r12) goto L_0x0078
                if (r7 == r11) goto L_0x005a
                if (r7 == r10) goto L_0x0055
                if (r7 == r9) goto L_0x0049
                if (r7 != r8) goto L_0x0041
                kotlin.ResultKt.b(r4)
                goto L_0x0186
            L_0x0041:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0049:
                long r0 = r5.J$0
                java.lang.Object r2 = r5.L$0
                com.transsion.baselib.db.video.VideoDetailPlayDao r2 = (com.transsion.baselib.db.video.VideoDetailPlayDao) r2
                kotlin.ResultKt.b(r4)
                r3 = r4
                goto L_0x0173
            L_0x0055:
                kotlin.ResultKt.b(r4)
                goto L_0x015d
            L_0x005a:
                long r0 = r5.J$1
                long r2 = r5.J$0
                int r7 = r5.I$1
                int r8 = r5.I$0
                java.lang.Object r9 = r5.L$1
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r11 = r5.L$0
                com.transsion.baselib.db.video.VideoDetailPlayDao r11 = (com.transsion.baselib.db.video.VideoDetailPlayDao) r11
                kotlin.ResultKt.b(r4)
                r21 = r0
                r27 = r2
                r19 = r7
                r20 = r8
                r17 = r9
                goto L_0x00d5
            L_0x0078:
                long r0 = r5.J$1
                long r2 = r5.J$0
                int r7 = r5.I$1
                int r12 = r5.I$0
                java.lang.Object r14 = r5.L$1
                java.lang.String r14 = (java.lang.String) r14
                java.lang.Object r15 = r5.L$0
                com.transsion.baselib.db.video.VideoDetailPlayDao r15 = (com.transsion.baselib.db.video.VideoDetailPlayDao) r15
                kotlin.ResultKt.b(r4)
                r8 = r0
                r0 = r4
                goto L_0x00b3
            L_0x008e:
                kotlin.ResultKt.b(r4)
                r5.L$0 = r0
                r5.L$1 = r1
                r5.I$0 = r2
                r5.I$1 = r3
                r14 = r55
                r5.J$0 = r14
                r8 = r57
                r5.J$1 = r8
                r5.label = r12
                java.lang.Object r7 = r0.m(r1, r2, r3, r5)
                if (r7 != r6) goto L_0x00aa
                return r6
            L_0x00aa:
                r12 = r2
                r49 = r14
                r15 = r0
                r14 = r1
                r0 = r7
                r7 = r3
                r2 = r49
            L_0x00b3:
                if (r0 != 0) goto L_0x0160
                r5.L$0 = r15
                r5.L$1 = r14
                r5.I$0 = r12
                r5.I$1 = r7
                r5.J$0 = r2
                r5.J$1 = r8
                r5.label = r11
                java.lang.Object r4 = r15.c(r14, r5)
                if (r4 != r6) goto L_0x00ca
                return r6
            L_0x00ca:
                r27 = r2
                r19 = r7
                r21 = r8
                r20 = r12
                r17 = r14
                r11 = r15
            L_0x00d5:
                com.transsion.baselib.db.video.VideoDetailPlayBean r4 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r4
                if (r4 == 0) goto L_0x0118
                com.transsion.baselib.db.video.VideoDetailPlayBean r0 = new com.transsion.baselib.db.video.VideoDetailPlayBean
                r16 = r0
                java.lang.String r17 = r4.getSubjectId()
                java.lang.String r18 = r4.getId()
                r47 = 134217184(0x7fffde0, float:3.851735E-34)
                r48 = 0
                r23 = 0
                r24 = 0
                r25 = 0
                r26 = 0
                r29 = 0
                r30 = 0
                r31 = 0
                r32 = 0
                r33 = 0
                r34 = 0
                r35 = 0
                r36 = 0
                r37 = 0
                r38 = 0
                r40 = 0
                r41 = 0
                r42 = 0
                r43 = 0
                r44 = 0
                r45 = 0
                r46 = 0
                r16.<init>(r17, r18, r19, r20, r21, r23, r24, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r40, r41, r42, r43, r44, r45, r46, r47, r48)
                goto L_0x0150
            L_0x0118:
                com.transsion.baselib.db.video.VideoDetailPlayBean r0 = new com.transsion.baselib.db.video.VideoDetailPlayBean
                r16 = r0
                r47 = 134217184(0x7fffde0, float:3.851735E-34)
                r48 = 0
                java.lang.String r18 = ""
                r23 = 0
                r24 = 0
                r25 = 0
                r26 = 0
                r29 = 0
                r30 = 0
                r31 = 0
                r32 = 0
                r33 = 0
                r34 = 0
                r35 = 0
                r36 = 0
                r37 = 0
                r38 = 0
                r40 = 0
                r41 = 0
                r42 = 0
                r43 = 0
                r44 = 0
                r45 = 0
                r46 = 0
                r16.<init>(r17, r18, r19, r20, r21, r23, r24, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r40, r41, r42, r43, r44, r45, r46, r47, r48)
            L_0x0150:
                r5.L$0 = r13
                r5.L$1 = r13
                r5.label = r10
                java.lang.Object r0 = r11.o(r0, r5)
                if (r0 != r6) goto L_0x015d
                return r6
            L_0x015d:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            L_0x0160:
                r5.L$0 = r15
                r5.L$1 = r13
                r5.J$0 = r8
                r0 = 4
                r5.label = r0
                java.lang.Object r0 = r15.l(r14, r12, r7, r5)
                if (r0 != r6) goto L_0x0170
                return r6
            L_0x0170:
                r3 = r0
                r0 = r8
                r2 = r15
            L_0x0173:
                com.transsion.baselib.db.video.VideoDetailPlayBean r3 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r3
                if (r3 == 0) goto L_0x0186
                r3.setProgress(r0)
                r5.L$0 = r13
                r0 = 5
                r5.label = r0
                java.lang.Object r0 = r2.k(r3, r5)
                if (r0 != r6) goto L_0x0186
                return r6
            L_0x0186:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.VideoDetailPlayDao.DefaultImpls.c(com.transsion.baselib.db.video.VideoDetailPlayDao, java.lang.String, int, int, long, long, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(Continuation continuation);

    Object b(String str, String str2, Continuation continuation);

    Object c(String str, Continuation continuation);

    Object d(int i11, int i12, Continuation continuation);

    Object e(String str, Continuation continuation);

    Object f(String str, int i11, int i12, long j11, long j12, Continuation continuation);

    Object g(String str, Continuation continuation);

    Object h(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation);

    Object i(int i11, int i12, int i13, Continuation continuation);

    Object j(String str, Continuation continuation);

    Object k(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation);

    Object l(String str, int i11, int i12, Continuation continuation);

    Object m(String str, int i11, int i12, Continuation continuation);

    Object n(String str, Continuation continuation);

    Object o(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation);

    Object p(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation);
}
