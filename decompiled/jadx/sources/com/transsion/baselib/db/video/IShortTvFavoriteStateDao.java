package com.transsion.baselib.db.video;

import kotlin.coroutines.Continuation;

/* compiled from: source */
public interface IShortTvFavoriteStateDao {

    /* compiled from: source */
    public static final class DefaultImpls {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: com.transsion.baselib.db.video.ShortTvFavoriteState} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object a(com.transsion.baselib.db.video.IShortTvFavoriteStateDao r6, com.transsion.baselib.db.video.ShortTvFavoriteState r7, kotlin.coroutines.Continuation r8) {
            /*
                boolean r0 = r8 instanceof com.transsion.baselib.db.video.IShortTvFavoriteStateDao$insertOrUpdate$1
                if (r0 == 0) goto L_0x0013
                r0 = r8
                com.transsion.baselib.db.video.IShortTvFavoriteStateDao$insertOrUpdate$1 r0 = (com.transsion.baselib.db.video.IShortTvFavoriteStateDao$insertOrUpdate$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.baselib.db.video.IShortTvFavoriteStateDao$insertOrUpdate$1 r0 = new com.transsion.baselib.db.video.IShortTvFavoriteStateDao$insertOrUpdate$1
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
                com.transsion.baselib.db.video.ShortTvFavoriteState r7 = (com.transsion.baselib.db.video.ShortTvFavoriteState) r7
                java.lang.Object r6 = r0.L$0
                com.transsion.baselib.db.video.IShortTvFavoriteStateDao r6 = (com.transsion.baselib.db.video.IShortTvFavoriteStateDao) r6
                kotlin.ResultKt.b(r8)
                goto L_0x005c
            L_0x0048:
                kotlin.ResultKt.b(r8)
                java.lang.String r8 = r7.getSubjectId()
                r0.L$0 = r6
                r0.L$1 = r7
                r0.label = r5
                java.lang.Object r8 = r6.a(r8, r0)
                if (r8 != r1) goto L_0x005c
                return r1
            L_0x005c:
                r2 = 0
                if (r8 != 0) goto L_0x006f
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r4
                java.lang.Object r6 = r6.c(r7, r0)
                if (r6 != r1) goto L_0x006c
                return r1
            L_0x006c:
                kotlin.Unit r6 = kotlin.Unit.f74408a
                return r6
            L_0x006f:
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r3
                java.lang.Object r6 = r6.b(r7, r0)
                if (r6 != r1) goto L_0x007c
                return r1
            L_0x007c:
                kotlin.Unit r6 = kotlin.Unit.f74408a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.IShortTvFavoriteStateDao.DefaultImpls.a(com.transsion.baselib.db.video.IShortTvFavoriteStateDao, com.transsion.baselib.db.video.ShortTvFavoriteState, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(String str, Continuation continuation);

    Object b(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation);

    Object c(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation);

    Object d(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation);
}
