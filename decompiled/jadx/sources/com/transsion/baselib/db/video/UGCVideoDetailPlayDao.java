package com.transsion.baselib.db.video;

import kotlin.coroutines.Continuation;

/* compiled from: source */
public interface UGCVideoDetailPlayDao {

    /* compiled from: source */
    public static final class DefaultImpls {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0067  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x007d  */
        /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object a(com.transsion.baselib.db.video.UGCVideoDetailPlayDao r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
            /*
                boolean r0 = r8 instanceof com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getDataByUGCVideoId$1
                if (r0 == 0) goto L_0x0013
                r0 = r8
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getDataByUGCVideoId$1 r0 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getDataByUGCVideoId$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getDataByUGCVideoId$1 r0 = new com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getDataByUGCVideoId$1
                r0.<init>(r8)
            L_0x0018:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L_0x0042
                if (r2 == r4) goto L_0x0035
                if (r2 != r3) goto L_0x002d
                kotlin.ResultKt.b(r8)
                goto L_0x0079
            L_0x002d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0035:
                java.lang.Object r6 = r0.L$1
                r7 = r6
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r6 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r6 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r6
                kotlin.ResultKt.b(r8)
                goto L_0x0063
            L_0x0042:
                kotlin.ResultKt.b(r8)
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r2 = "SINGLE_"
                r8.append(r2)
                r8.append(r7)
                java.lang.String r8 = r8.toString()
                r0.L$0 = r6
                r0.L$1 = r7
                r0.label = r4
                java.lang.Object r8 = r6.g(r8, r0)
                if (r8 != r1) goto L_0x0063
                return r1
            L_0x0063:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
                if (r8 == 0) goto L_0x006c
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r6 = r8.toBusinessBean()
                return r6
            L_0x006c:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.label = r3
                java.lang.Object r8 = r6.m(r7, r0)
                if (r8 != r1) goto L_0x0079
                return r1
            L_0x0079:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
                if (r8 == 0) goto L_0x0081
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r5 = r8.toBusinessBean()
            L_0x0081:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCVideoDetailPlayDao.DefaultImpls.a(com.transsion.baselib.db.video.UGCVideoDetailPlayDao, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0087, code lost:
            r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0089, code lost:
            r5 = r7;
            r7 = r6;
            r6 = r8;
            r8 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a2, code lost:
            r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a5, code lost:
            if (r6 == null) goto L_0x00ec;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00af, code lost:
            if (kotlin.jvm.internal.Intrinsics.c(r6.getCollectionId(), r8) == false) goto L_0x00b6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b6, code lost:
            if (r7 == null) goto L_0x00cb;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b8, code lost:
            r0.L$0 = r6;
            r0.L$1 = null;
            r0.L$2 = null;
            r0.label = 3;
            r8 = r2.l(r8, r7, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00c5, code lost:
            if (r8 != r1) goto L_0x00c8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c7, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c8, code lost:
            r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00cb, code lost:
            r0.L$0 = r6;
            r0.L$1 = null;
            r0.L$2 = null;
            r0.label = 4;
            r8 = r2.u(r8, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d8, code lost:
            if (r8 != r1) goto L_0x00db;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00da, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x00db, code lost:
            r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00dd, code lost:
            if (r8 != null) goto L_0x00e0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e0, code lost:
            r8.setProgress(r6.getProgress());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ec, code lost:
            if (r7 == null) goto L_0x0107;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ee, code lost:
            r0.L$0 = null;
            r0.L$1 = null;
            r0.L$2 = null;
            r0.label = 5;
            r8 = r2.l(r8, r7, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00fb, code lost:
            if (r8 != r1) goto L_0x00fe;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fd, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00fe, code lost:
            r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x0100, code lost:
            if (r8 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0107, code lost:
            r0.L$0 = null;
            r0.L$1 = null;
            r0.L$2 = null;
            r0.label = 6;
            r8 = r2.u(r8, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0114, code lost:
            if (r8 != r1) goto L_0x0117;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x0116, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x0117, code lost:
            r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x0119, code lost:
            if (r8 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
            return r8.toBusinessBean();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
            return r6.toBusinessBean();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
            return r8.toBusinessBean();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
            return r8.toBusinessBean();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
            return null;
         */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
        /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x003f  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0058  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0068  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object b(com.transsion.baselib.db.video.UGCVideoDetailPlayDao r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
            /*
                boolean r0 = r8 instanceof com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistory$1
                if (r0 == 0) goto L_0x0013
                r0 = r8
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistory$1 r0 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistory$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistory$1 r0 = new com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistory$1
                r0.<init>(r8)
            L_0x0018:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 0
                switch(r2) {
                    case 0: goto L_0x0068;
                    case 1: goto L_0x0058;
                    case 2: goto L_0x0048;
                    case 3: goto L_0x003f;
                    case 4: goto L_0x0036;
                    case 5: goto L_0x0031;
                    case 6: goto L_0x002c;
                    default: goto L_0x0024;
                }
            L_0x0024:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x002c:
                kotlin.ResultKt.b(r8)
                goto L_0x0117
            L_0x0031:
                kotlin.ResultKt.b(r8)
                goto L_0x00fe
            L_0x0036:
                java.lang.Object r6 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r6 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r6
                kotlin.ResultKt.b(r8)
                goto L_0x00db
            L_0x003f:
                java.lang.Object r6 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r6 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r6
                kotlin.ResultKt.b(r8)
                goto L_0x00c8
            L_0x0048:
                java.lang.Object r6 = r0.L$2
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r7 = r0.L$1
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r2 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r2 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r2
                kotlin.ResultKt.b(r8)
                goto L_0x00a2
            L_0x0058:
                java.lang.Object r6 = r0.L$2
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r7 = r0.L$1
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r2 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r2 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r2
                kotlin.ResultKt.b(r8)
                goto L_0x0087
            L_0x0068:
                kotlin.ResultKt.b(r8)
                ak.o r8 = ak.o.f50104a
                java.lang.String r8 = r8.d()
                if (r8 == 0) goto L_0x008e
                r0.L$0 = r6
                r0.L$1 = r7
                r0.L$2 = r8
                r2 = 1
                r0.label = r2
                java.lang.Object r2 = r6.l(r7, r8, r0)
                if (r2 != r1) goto L_0x0083
                return r1
            L_0x0083:
                r5 = r2
                r2 = r6
                r6 = r8
                r8 = r5
            L_0x0087:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
            L_0x0089:
                r5 = r7
                r7 = r6
                r6 = r8
                r8 = r5
                goto L_0x00a5
            L_0x008e:
                r0.L$0 = r6
                r0.L$1 = r7
                r0.L$2 = r8
                r2 = 2
                r0.label = r2
                java.lang.Object r2 = r6.u(r7, r0)
                if (r2 != r1) goto L_0x009e
                return r1
            L_0x009e:
                r5 = r2
                r2 = r6
                r6 = r8
                r8 = r5
            L_0x00a2:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
                goto L_0x0089
            L_0x00a5:
                if (r6 == 0) goto L_0x00ec
                java.lang.String r4 = r6.getCollectionId()
                boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r8)
                if (r4 == 0) goto L_0x00b6
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r3 = r6.toBusinessBean()
                goto L_0x011f
            L_0x00b6:
                if (r7 == 0) goto L_0x00cb
                r0.L$0 = r6
                r0.L$1 = r3
                r0.L$2 = r3
                r4 = 3
                r0.label = r4
                java.lang.Object r8 = r2.l(r8, r7, r0)
                if (r8 != r1) goto L_0x00c8
                return r1
            L_0x00c8:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
                goto L_0x00dd
            L_0x00cb:
                r0.L$0 = r6
                r0.L$1 = r3
                r0.L$2 = r3
                r7 = 4
                r0.label = r7
                java.lang.Object r8 = r2.u(r8, r0)
                if (r8 != r1) goto L_0x00db
                return r1
            L_0x00db:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
            L_0x00dd:
                if (r8 != 0) goto L_0x00e0
                goto L_0x011f
            L_0x00e0:
                long r6 = r6.getProgress()
                r8.setProgress(r6)
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r3 = r8.toBusinessBean()
                goto L_0x011f
            L_0x00ec:
                if (r7 == 0) goto L_0x0107
                r0.L$0 = r3
                r0.L$1 = r3
                r0.L$2 = r3
                r6 = 5
                r0.label = r6
                java.lang.Object r8 = r2.l(r8, r7, r0)
                if (r8 != r1) goto L_0x00fe
                return r1
            L_0x00fe:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
                if (r8 == 0) goto L_0x011f
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r3 = r8.toBusinessBean()
                goto L_0x011f
            L_0x0107:
                r0.L$0 = r3
                r0.L$1 = r3
                r0.L$2 = r3
                r6 = 6
                r0.label = r6
                java.lang.Object r8 = r2.u(r8, r0)
                if (r8 != r1) goto L_0x0117
                return r1
            L_0x0117:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r8
                if (r8 == 0) goto L_0x011f
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r3 = r8.toBusinessBean()
            L_0x011f:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCVideoDetailPlayDao.DefaultImpls.b(com.transsion.baselib.db.video.UGCVideoDetailPlayDao, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x006b  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0098 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0099  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00bb A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00bc  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00c3  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00cb  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00ce  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x0101 A[LOOP:0: B:43:0x00fb->B:45:0x0101, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object c(com.transsion.baselib.db.video.UGCVideoDetailPlayDao r8, int r9, int r10, kotlin.coroutines.Continuation r11) {
            /*
                boolean r0 = r11 instanceof com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistoryDataOffset$1
                if (r0 == 0) goto L_0x0013
                r0 = r11
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistoryDataOffset$1 r0 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistoryDataOffset$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistoryDataOffset$1 r0 = new com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistoryDataOffset$1
                r0.<init>(r11)
            L_0x0018:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L_0x006b
                if (r2 == r6) goto L_0x0057
                if (r2 == r5) goto L_0x004d
                if (r2 == r4) goto L_0x0041
                if (r2 != r3) goto L_0x0039
                int r8 = r0.I$0
                java.lang.Object r9 = r0.L$0
                java.util.List r9 = (java.util.List) r9
                kotlin.ResultKt.b(r11)
                goto L_0x00bf
            L_0x0039:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x0041:
                int r10 = r0.I$1
                int r9 = r0.I$0
                java.lang.Object r8 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r8
                kotlin.ResultKt.b(r11)
                goto L_0x00ad
            L_0x004d:
                int r8 = r0.I$0
                java.lang.Object r9 = r0.L$0
                java.util.List r9 = (java.util.List) r9
                kotlin.ResultKt.b(r11)
                goto L_0x009b
            L_0x0057:
                int r10 = r0.I$1
                int r9 = r0.I$0
                java.lang.Object r8 = r0.L$1
                java.lang.String r8 = (java.lang.String) r8
                java.lang.Object r2 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r2 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r2
                kotlin.ResultKt.b(r11)
                r7 = r11
                r11 = r8
                r8 = r2
                r2 = r7
                goto L_0x0087
            L_0x006b:
                kotlin.ResultKt.b(r11)
                ak.o r11 = ak.o.f50104a
                java.lang.String r11 = r11.d()
                if (r11 == 0) goto L_0x009e
                r0.L$0 = r8
                r0.L$1 = r11
                r0.I$0 = r9
                r0.I$1 = r10
                r0.label = r6
                java.lang.Object r2 = r8.w(r9, r10, r11, r0)
                if (r2 != r1) goto L_0x0087
                return r1
            L_0x0087:
                java.util.List r2 = (java.util.List) r2
                r0.L$0 = r2
                r3 = 0
                r0.L$1 = r3
                r0.I$0 = r10
                r0.label = r5
                java.lang.Object r11 = r8.i(r9, r10, r11, r0)
                if (r11 != r1) goto L_0x0099
                return r1
            L_0x0099:
                r8 = r10
                r9 = r2
            L_0x009b:
                java.util.List r11 = (java.util.List) r11
                goto L_0x00c1
            L_0x009e:
                r0.L$0 = r8
                r0.I$0 = r9
                r0.I$1 = r10
                r0.label = r4
                java.lang.Object r11 = r8.f(r9, r10, r0)
                if (r11 != r1) goto L_0x00ad
                return r1
            L_0x00ad:
                java.util.List r11 = (java.util.List) r11
                r0.L$0 = r11
                r0.I$0 = r10
                r0.label = r3
                java.lang.Object r8 = r8.o(r9, r10, r0)
                if (r8 != r1) goto L_0x00bc
                return r1
            L_0x00bc:
                r9 = r11
                r11 = r8
                r8 = r10
            L_0x00bf:
                java.util.List r11 = (java.util.List) r11
            L_0x00c1:
                if (r9 != 0) goto L_0x00c7
                java.util.List r9 = kotlin.collections.CollectionsKt.l()
            L_0x00c7:
                java.util.Collection r9 = (java.util.Collection) r9
                if (r11 == 0) goto L_0x00ce
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                goto L_0x00d5
            L_0x00ce:
                java.util.List r10 = kotlin.collections.CollectionsKt.l()
                r11 = r10
                java.lang.Iterable r11 = (java.lang.Iterable) r11
            L_0x00d5:
                java.util.List r9 = kotlin.collections.CollectionsKt.B0(r9, r11)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$DefaultImpls$getHistoryDataOffset$$inlined$sortedByDescending$1 r10 = new com.transsion.baselib.db.video.UGCVideoDetailPlayDao$DefaultImpls$getHistoryDataOffset$$inlined$sortedByDescending$1
                r10.<init>()
                java.util.List r9 = kotlin.collections.CollectionsKt.I0(r9, r10)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.List r8 = kotlin.collections.CollectionsKt.K0(r9, r8)
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.ArrayList r9 = new java.util.ArrayList
                r10 = 10
                int r10 = kotlin.collections.CollectionsKt.v(r8, r10)
                r9.<init>(r10)
                java.util.Iterator r8 = r8.iterator()
            L_0x00fb:
                boolean r10 = r8.hasNext()
                if (r10 == 0) goto L_0x010f
                java.lang.Object r10 = r8.next()
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r10 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r10
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r10 = r10.toBusinessBean()
                r9.add(r10)
                goto L_0x00fb
            L_0x010f:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCVideoDetailPlayDao.DefaultImpls.c(com.transsion.baselib.db.video.UGCVideoDetailPlayDao, int, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0063  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object d(com.transsion.baselib.db.video.UGCVideoDetailPlayDao r6, com.transsion.baselib.db.video.UGCVideoDetailPlayBean r7, kotlin.coroutines.Continuation r8) {
            /*
                boolean r0 = r8 instanceof com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdate$1
                if (r0 == 0) goto L_0x0013
                r0 = r8
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdate$1 r0 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdate$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdate$1 r0 = new com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdate$1
                r0.<init>(r8)
            L_0x0018:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L_0x0048
                if (r2 == r5) goto L_0x003b
                if (r2 == r4) goto L_0x0037
                if (r2 != r3) goto L_0x002f
                kotlin.ResultKt.b(r8)
                goto L_0x0080
            L_0x002f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0037:
                kotlin.ResultKt.b(r8)
                goto L_0x0070
            L_0x003b:
                java.lang.Object r6 = r0.L$1
                r7 = r6
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r7 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r7
                java.lang.Object r6 = r0.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r6 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r6
                kotlin.ResultKt.b(r8)
                goto L_0x0060
            L_0x0048:
                kotlin.ResultKt.b(r8)
                java.lang.String r8 = r7.getCollectionId()
                java.lang.String r2 = r7.getUgcVideoId()
                r0.L$0 = r6
                r0.L$1 = r7
                r0.label = r5
                java.lang.Object r8 = r6.s(r8, r2, r0)
                if (r8 != r1) goto L_0x0060
                return r1
            L_0x0060:
                r2 = 0
                if (r8 != 0) goto L_0x0073
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r4
                java.lang.Object r6 = r6.p(r7, r0)
                if (r6 != r1) goto L_0x0070
                return r1
            L_0x0070:
                kotlin.Unit r6 = kotlin.Unit.f74408a
                return r6
            L_0x0073:
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r3
                java.lang.Object r6 = r6.v(r7, r0)
                if (r6 != r1) goto L_0x0080
                return r1
            L_0x0080:
                kotlin.Unit r6 = kotlin.Unit.f74408a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCVideoDetailPlayDao.DefaultImpls.d(com.transsion.baselib.db.video.UGCVideoDetailPlayDao, com.transsion.baselib.db.video.UGCVideoDetailPlayBean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0095  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00e1  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0141  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0032  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object e(com.transsion.baselib.db.video.UGCVideoDetailPlayDao r59, java.lang.String r60, java.lang.String r61, long r62, long r64, kotlin.coroutines.Continuation r66) {
            /*
                r0 = r59
                r1 = r60
                r2 = r61
                r3 = r62
                r5 = r64
                r7 = r66
                boolean r8 = r7 instanceof com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdateProgress$1
                if (r8 == 0) goto L_0x001f
                r8 = r7
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdateProgress$1 r8 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdateProgress$1) r8
                int r9 = r8.label
                r10 = -2147483648(0xffffffff80000000, float:-0.0)
                r11 = r9 & r10
                if (r11 == 0) goto L_0x001f
                int r9 = r9 - r10
                r8.label = r9
                goto L_0x0024
            L_0x001f:
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdateProgress$1 r8 = new com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdateProgress$1
                r8.<init>(r7)
            L_0x0024:
                java.lang.Object r7 = r8.result
                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r10 = r8.label
                r11 = 4
                r12 = 3
                r13 = 2
                r14 = 1
                if (r10 == 0) goto L_0x0095
                if (r10 == r14) goto L_0x0071
                if (r10 == r13) goto L_0x004c
                if (r10 == r12) goto L_0x0047
                if (r10 != r11) goto L_0x003f
                kotlin.ResultKt.b(r7)
                goto L_0x0155
            L_0x003f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0047:
                kotlin.ResultKt.b(r7)
                goto L_0x013e
            L_0x004c:
                long r0 = r8.J$1
                long r2 = r8.J$0
                java.lang.Object r4 = r8.L$3
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r5 = r8.L$2
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r8.L$1
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r10 = r8.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r10 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r10
                kotlin.ResultKt.b(r7)
                r56 = r7
                r7 = r4
                r3 = r2
                r2 = r5
                r57 = r0
                r1 = r6
                r5 = r57
            L_0x006d:
                r0 = r56
                goto L_0x00db
            L_0x0071:
                long r0 = r8.J$1
                long r2 = r8.J$0
                java.lang.Object r4 = r8.L$3
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r5 = r8.L$2
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r8.L$1
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r10 = r8.L$0
                com.transsion.baselib.db.video.UGCVideoDetailPlayDao r10 = (com.transsion.baselib.db.video.UGCVideoDetailPlayDao) r10
                kotlin.ResultKt.b(r7)
                r56 = r7
                r7 = r4
                r3 = r2
                r2 = r5
                r57 = r0
                r1 = r6
                r5 = r57
            L_0x0092:
                r0 = r56
                goto L_0x00b9
            L_0x0095:
                kotlin.ResultKt.b(r7)
                ak.o r7 = ak.o.f50104a
                java.lang.String r7 = r7.d()
                if (r7 == 0) goto L_0x00c2
                r8.L$0 = r0
                r8.L$1 = r1
                r8.L$2 = r2
                r8.L$3 = r7
                r8.J$0 = r3
                r8.J$1 = r5
                r8.label = r14
                java.lang.Object r10 = r0.t(r1, r2, r7, r8)
                if (r10 != r9) goto L_0x00b5
                return r9
            L_0x00b5:
                r56 = r10
                r10 = r0
                goto L_0x0092
            L_0x00b9:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r0 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r0
            L_0x00bb:
                r14 = r1
                r15 = r2
                r27 = r3
                r52 = r7
                goto L_0x00de
            L_0x00c2:
                r8.L$0 = r0
                r8.L$1 = r1
                r8.L$2 = r2
                r8.L$3 = r7
                r8.J$0 = r3
                r8.J$1 = r5
                r8.label = r13
                java.lang.Object r10 = r0.q(r1, r2, r8)
                if (r10 != r9) goto L_0x00d7
                return r9
            L_0x00d7:
                r56 = r10
                r10 = r0
                goto L_0x006d
            L_0x00db:
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r0 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r0
                goto L_0x00bb
            L_0x00de:
                r1 = 0
                if (r0 != 0) goto L_0x0141
                com.transsion.baselib.db.video.UGCVideoDetailPlayBean r0 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean
                r13 = r0
                r54 = 7
                r55 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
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
                r39 = 0
                r41 = 0
                r42 = 0
                r43 = 0
                r44 = 0
                r45 = 0
                r46 = 0
                r47 = 0
                r48 = 0
                r49 = 0
                r50 = 0
                r51 = 0
                r53 = -4104(0xffffffffffffeff8, float:NaN)
                r16 = r5
                r13.<init>(r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55)
                r8.L$0 = r1
                r8.L$1 = r1
                r8.L$2 = r1
                r8.L$3 = r1
                r8.label = r12
                java.lang.Object r0 = r10.p(r0, r8)
                if (r0 != r9) goto L_0x013e
                return r9
            L_0x013e:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            L_0x0141:
                r0.setProgress(r5)
                r8.L$0 = r1
                r8.L$1 = r1
                r8.L$2 = r1
                r8.L$3 = r1
                r8.label = r11
                java.lang.Object r0 = r10.v(r0, r8)
                if (r0 != r9) goto L_0x0155
                return r9
            L_0x0155:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCVideoDetailPlayDao.DefaultImpls.e(com.transsion.baselib.db.video.UGCVideoDetailPlayDao, java.lang.String, java.lang.String, long, long, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(Continuation continuation);

    Object b(String str, String str2, Continuation continuation);

    Object c(String str, Continuation continuation);

    Object d(int i11, int i12, Continuation continuation);

    Object e(String str, String str2, long j11, long j12, int i11, Continuation continuation);

    Object f(int i11, int i12, Continuation continuation);

    Object g(String str, Continuation continuation);

    Object h(String str, String str2, long j11, Continuation continuation);

    Object i(int i11, int i12, String str, Continuation continuation);

    Object j(String str, Continuation continuation);

    Object k(String str, String str2, long j11, long j12, Continuation continuation);

    Object l(String str, String str2, Continuation continuation);

    Object m(String str, Continuation continuation);

    Object n(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation);

    Object o(int i11, int i12, Continuation continuation);

    Object p(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation);

    Object q(String str, String str2, Continuation continuation);

    Object r(String str, Continuation continuation);

    Object s(String str, String str2, Continuation continuation);

    Object t(String str, String str2, String str3, Continuation continuation);

    Object u(String str, Continuation continuation);

    Object v(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation);

    Object w(int i11, int i12, String str, Continuation continuation);
}
