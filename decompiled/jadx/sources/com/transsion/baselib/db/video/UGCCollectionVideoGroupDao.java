package com.transsion.baselib.db.video;

import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public interface UGCCollectionVideoGroupDao {

    /* compiled from: source */
    public static final class DefaultImpls {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x006e  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0092  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object a(com.transsion.baselib.db.video.UGCCollectionVideoGroupDao r8, java.lang.String r9, java.util.List r10, kotlin.coroutines.Continuation r11) {
            /*
                boolean r0 = r11 instanceof com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$addUgcVideoIds$1
                if (r0 == 0) goto L_0x0013
                r0 = r11
                com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$addUgcVideoIds$1 r0 = (com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$addUgcVideoIds$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$addUgcVideoIds$1 r0 = new com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$addUgcVideoIds$1
                r0.<init>(r11)
            L_0x0018:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L_0x004e
                if (r2 == r5) goto L_0x003c
                if (r2 == r4) goto L_0x0038
                if (r2 != r3) goto L_0x0030
                kotlin.ResultKt.b(r11)
                goto L_0x00e1
            L_0x0030:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x0038:
                kotlin.ResultKt.b(r11)
                goto L_0x008f
            L_0x003c:
                java.lang.Object r8 = r0.L$2
                r10 = r8
                java.util.List r10 = (java.util.List) r10
                java.lang.Object r8 = r0.L$1
                r9 = r8
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r8 = r0.L$0
                com.transsion.baselib.db.video.UGCCollectionVideoGroupDao r8 = (com.transsion.baselib.db.video.UGCCollectionVideoGroupDao) r8
                kotlin.ResultKt.b(r11)
                goto L_0x0069
            L_0x004e:
                kotlin.ResultKt.b(r11)
                boolean r11 = r10.isEmpty()
                if (r11 == 0) goto L_0x005a
                kotlin.Unit r8 = kotlin.Unit.f74408a
                return r8
            L_0x005a:
                r0.L$0 = r8
                r0.L$1 = r9
                r0.L$2 = r10
                r0.label = r5
                java.lang.Object r11 = r8.d(r9, r0)
                if (r11 != r1) goto L_0x0069
                return r1
            L_0x0069:
                com.transsion.baselib.db.video.UGCCollectionVideoGroup r11 = (com.transsion.baselib.db.video.UGCCollectionVideoGroup) r11
                r2 = 0
                if (r11 != 0) goto L_0x0092
                com.transsion.baselib.db.video.UGCCollectionVideoGroup r11 = new com.transsion.baselib.db.video.UGCCollectionVideoGroup
                java.util.ArrayList r3 = new java.util.ArrayList
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.List r10 = kotlin.collections.CollectionsKt.c0(r10)
                java.util.Collection r10 = (java.util.Collection) r10
                r3.<init>(r10)
                r11.<init>(r9, r3)
                r0.L$0 = r2
                r0.L$1 = r2
                r0.L$2 = r2
                r0.label = r4
                java.lang.Object r8 = r8.b(r11, r0)
                if (r8 != r1) goto L_0x008f
                return r1
            L_0x008f:
                kotlin.Unit r8 = kotlin.Unit.f74408a
                return r8
            L_0x0092:
                java.util.ArrayList r9 = r11.getUgcVideoIds()
                java.util.Set r9 = kotlin.collections.CollectionsKt.W0(r9)
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r10 = r10.iterator()
            L_0x00a5:
                boolean r6 = r10.hasNext()
                if (r6 == 0) goto L_0x00bc
                java.lang.Object r6 = r10.next()
                r7 = r6
                java.lang.String r7 = (java.lang.String) r7
                boolean r7 = r9.contains(r7)
                if (r7 != 0) goto L_0x00a5
                r4.add(r6)
                goto L_0x00a5
            L_0x00bc:
                boolean r9 = r4.isEmpty()
                if (r9 != 0) goto L_0x00e4
                java.util.ArrayList r9 = new java.util.ArrayList
                java.util.ArrayList r10 = r11.getUgcVideoIds()
                r9.<init>(r10)
                r9.addAll(r4)
                com.transsion.baselib.db.video.UGCCollectionVideoGroup r9 = com.transsion.baselib.db.video.UGCCollectionVideoGroup.copy$default(r11, r2, r9, r5, r2)
                r0.L$0 = r2
                r0.L$1 = r2
                r0.L$2 = r2
                r0.label = r3
                java.lang.Object r8 = r8.b(r9, r0)
                if (r8 != r1) goto L_0x00e1
                return r1
            L_0x00e1:
                kotlin.Unit r8 = kotlin.Unit.f74408a
                return r8
            L_0x00e4:
                kotlin.Unit r8 = kotlin.Unit.f74408a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCCollectionVideoGroupDao.DefaultImpls.a(com.transsion.baselib.db.video.UGCCollectionVideoGroupDao, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0049 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object b(com.transsion.baselib.db.video.UGCCollectionVideoGroupDao r4, java.lang.String r5, kotlin.coroutines.Continuation r6) {
            /*
                boolean r0 = r6 instanceof com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1
                if (r0 == 0) goto L_0x0013
                r0 = r6
                com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1 r0 = (com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1 r0 = new com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1
                r0.<init>(r6)
            L_0x0018:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0036
                if (r2 != r3) goto L_0x002e
                java.lang.Object r4 = r0.L$0
                r5 = r4
                java.lang.String r5 = (java.lang.String) r5
                kotlin.ResultKt.b(r6)
                goto L_0x0044
            L_0x002e:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L_0x0036:
                kotlin.ResultKt.b(r6)
                r0.L$0 = r5
                r0.label = r3
                java.lang.Object r6 = r4.e(r0)
                if (r6 != r1) goto L_0x0044
                return r1
            L_0x0044:
                java.util.List r6 = (java.util.List) r6
                r4 = 0
                if (r6 != 0) goto L_0x004a
                return r4
            L_0x004a:
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
            L_0x0050:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L_0x0068
                java.lang.Object r0 = r6.next()
                r1 = r0
                com.transsion.baselib.db.video.UGCCollectionVideoGroup r1 = (com.transsion.baselib.db.video.UGCCollectionVideoGroup) r1
                java.util.ArrayList r1 = r1.getUgcVideoIds()
                boolean r1 = r1.contains(r5)
                if (r1 == 0) goto L_0x0050
                goto L_0x0069
            L_0x0068:
                r0 = r4
            L_0x0069:
                com.transsion.baselib.db.video.UGCCollectionVideoGroup r0 = (com.transsion.baselib.db.video.UGCCollectionVideoGroup) r0
                if (r0 == 0) goto L_0x0071
                java.lang.String r4 = r0.getCollectionId()
            L_0x0071:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCCollectionVideoGroupDao.DefaultImpls.b(com.transsion.baselib.db.video.UGCCollectionVideoGroupDao, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(String str, List list, Continuation continuation);

    Object b(UGCCollectionVideoGroup uGCCollectionVideoGroup, Continuation continuation);

    Object c(String str, Continuation continuation);

    Object d(String str, Continuation continuation);

    Object e(Continuation continuation);
}
