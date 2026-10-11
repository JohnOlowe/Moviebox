package com.transsion.baselib.db.video;

import kotlin.coroutines.Continuation;

/* compiled from: source */
public interface ShortTVPlayDao {

    /* compiled from: source */
    public static final class DefaultImpls {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: com.transsion.baselib.db.video.ShortTVPlayBean} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object a(com.transsion.baselib.db.video.ShortTVPlayDao r6, com.transsion.baselib.db.video.ShortTVPlayBean r7, kotlin.coroutines.Continuation r8) {
            /*
                boolean r0 = r8 instanceof com.transsion.baselib.db.video.ShortTVPlayDao$insertOrUpdate$1
                if (r0 == 0) goto L_0x0013
                r0 = r8
                com.transsion.baselib.db.video.ShortTVPlayDao$insertOrUpdate$1 r0 = (com.transsion.baselib.db.video.ShortTVPlayDao$insertOrUpdate$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.ShortTVPlayDao$insertOrUpdate$1 r0 = new com.transsion.baselib.db.video.ShortTVPlayDao$insertOrUpdate$1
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
                goto L_0x007c
            L_0x002f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0037:
                kotlin.ResultKt.b(r8)
                goto L_0x006c
            L_0x003b:
                java.lang.Object r6 = r0.L$1
                r7 = r6
                com.transsion.baselib.db.video.ShortTVPlayBean r7 = (com.transsion.baselib.db.video.ShortTVPlayBean) r7
                java.lang.Object r6 = r0.L$0
                com.transsion.baselib.db.video.ShortTVPlayDao r6 = (com.transsion.baselib.db.video.ShortTVPlayDao) r6
                kotlin.ResultKt.b(r8)
                goto L_0x005c
            L_0x0048:
                kotlin.ResultKt.b(r8)
                java.lang.String r8 = r7.getSubjectId()
                r0.L$0 = r6
                r0.L$1 = r7
                r0.label = r5
                java.lang.Object r8 = r6.e(r8, r0)
                if (r8 != r1) goto L_0x005c
                return r1
            L_0x005c:
                r2 = 0
                if (r8 != 0) goto L_0x006f
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r4
                java.lang.Object r6 = r6.f(r7, r0)
                if (r6 != r1) goto L_0x006c
                return r1
            L_0x006c:
                kotlin.Unit r6 = kotlin.Unit.f74408a
                return r6
            L_0x006f:
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r3
                java.lang.Object r6 = r6.i(r7, r0)
                if (r6 != r1) goto L_0x007c
                return r1
            L_0x007c:
                kotlin.Unit r6 = kotlin.Unit.f74408a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.ShortTVPlayDao.DefaultImpls.a(com.transsion.baselib.db.video.ShortTVPlayDao, com.transsion.baselib.db.video.ShortTVPlayBean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(Continuation continuation);

    Object b(String str, String str2, Continuation continuation);

    Object d(int i11, int i12, Continuation continuation);

    Object e(String str, Continuation continuation);

    Object f(ShortTVPlayBean shortTVPlayBean, Continuation continuation);

    Object g(ShortTVPlayBean shortTVPlayBean, Continuation continuation);

    Object h(String str, int i11, long j11, Continuation continuation);

    Object i(ShortTVPlayBean shortTVPlayBean, Continuation continuation);

    Object j(ShortTVPlayBean shortTVPlayBean, Continuation continuation);
}
