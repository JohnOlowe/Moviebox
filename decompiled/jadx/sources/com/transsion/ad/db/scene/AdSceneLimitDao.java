package com.transsion.ad.db.scene;

import kotlin.coroutines.Continuation;

/* compiled from: source */
public interface AdSceneLimitDao {

    /* compiled from: source */
    public static final class DefaultImpls {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x008f  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object a(com.transsion.ad.db.scene.AdSceneLimitDao r7, java.lang.String r8, java.lang.String r9, long r10, long r12, int r14, kotlin.coroutines.Continuation r15) {
            /*
                boolean r0 = r15 instanceof com.transsion.ad.db.scene.AdSceneLimitDao$canDisplayAd$1
                if (r0 == 0) goto L_0x0013
                r0 = r15
                com.transsion.ad.db.scene.AdSceneLimitDao$canDisplayAd$1 r0 = (com.transsion.ad.db.scene.AdSceneLimitDao$canDisplayAd$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.ad.db.scene.AdSceneLimitDao$canDisplayAd$1 r0 = new com.transsion.ad.db.scene.AdSceneLimitDao$canDisplayAd$1
                r0.<init>(r15)
            L_0x0018:
                java.lang.Object r15 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0047
                if (r2 == r4) goto L_0x0034
                if (r2 != r3) goto L_0x002c
                kotlin.ResultKt.b(r15)
                goto L_0x0083
            L_0x002c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x0034:
                int r14 = r0.I$0
                long r12 = r0.J$1
                long r10 = r0.J$0
                java.lang.Object r7 = r0.L$1
                r9 = r7
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r7 = r0.L$0
                com.transsion.ad.db.scene.AdSceneLimitDao r7 = (com.transsion.ad.db.scene.AdSceneLimitDao) r7
                kotlin.ResultKt.b(r15)
                goto L_0x005d
            L_0x0047:
                kotlin.ResultKt.b(r15)
                r0.L$0 = r7
                r0.L$1 = r9
                r0.J$0 = r10
                r0.J$1 = r12
                r0.I$0 = r14
                r0.label = r4
                java.lang.Object r15 = r7.d(r8, r9, r0)
                if (r15 != r1) goto L_0x005d
                return r1
            L_0x005d:
                com.transsion.ad.db.scene.AdSceneLimit r15 = (com.transsion.ad.db.scene.AdSceneLimit) r15
                java.lang.String r8 = r15.getLastDisplayAdDate()
                boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r9)
                r5 = 0
                r2 = 0
                if (r8 != 0) goto L_0x008f
                r15.setLastDisplayAdDate(r9)
                r15.setDisplayTimes(r2)
                r15.setLastDisplayAdTimestamp(r5)
                r8 = 0
                r0.L$0 = r8
                r0.L$1 = r8
                r0.label = r3
                java.lang.Object r7 = r7.f(r15, r0)
                if (r7 != r1) goto L_0x0083
                return r1
            L_0x0083:
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
                java.lang.String r9 = "满足条件展示广告"
                r7.<init>(r8, r9)
                return r7
            L_0x008f:
                if (r14 <= 0) goto L_0x00be
                int r7 = r15.getDisplayTimes()
                if (r7 < r14) goto L_0x00be
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                int r9 = r15.getDisplayTimes()
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                r10.<init>()
                java.lang.String r11 = "超过最大展示次数，今日已展示"
                r10.append(r11)
                r10.append(r9)
                java.lang.String r9 = ",限制为"
                r10.append(r9)
                r10.append(r14)
                java.lang.String r9 = r10.toString()
                r7.<init>(r8, r9)
                return r7
            L_0x00be:
                int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
                if (r7 <= 0) goto L_0x00fc
                long r7 = r15.getLastDisplayAdTimestamp()
                long r10 = r10 - r7
                int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                if (r7 > 0) goto L_0x00fc
                int r7 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r7 >= 0) goto L_0x00fc
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                r9 = 1000(0x3e8, float:1.401E-42)
                long r14 = (long) r9
                long r10 = r10 / r14
                long r12 = r12 / r14
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                java.lang.String r14 = "展示间隔限制，间隔为"
                r9.append(r14)
                r9.append(r10)
                java.lang.String r10 = "秒,限制为"
                r9.append(r10)
                r9.append(r12)
                java.lang.String r10 = "秒"
                r9.append(r10)
                java.lang.String r9 = r9.toString()
                r7.<init>(r8, r9)
                return r7
            L_0x00fc:
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
                java.lang.String r9 = "满足展示条件"
                r7.<init>(r8, r9)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.scene.AdSceneLimitDao.DefaultImpls.a(com.transsion.ad.db.scene.AdSceneLimitDao, java.lang.String, java.lang.String, long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x004c  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object b(com.transsion.ad.db.scene.AdSceneLimitDao r10, java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
            /*
                boolean r0 = r13 instanceof com.transsion.ad.db.scene.AdSceneLimitDao$getOrCreateSceneLimit$1
                if (r0 == 0) goto L_0x0013
                r0 = r13
                com.transsion.ad.db.scene.AdSceneLimitDao$getOrCreateSceneLimit$1 r0 = (com.transsion.ad.db.scene.AdSceneLimitDao$getOrCreateSceneLimit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.ad.db.scene.AdSceneLimitDao$getOrCreateSceneLimit$1 r0 = new com.transsion.ad.db.scene.AdSceneLimitDao$getOrCreateSceneLimit$1
                r0.<init>(r13)
            L_0x0018:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x004c
                if (r2 == r4) goto L_0x0038
                if (r2 != r3) goto L_0x0030
                java.lang.Object r10 = r0.L$0
                com.transsion.ad.db.scene.AdSceneLimit r10 = (com.transsion.ad.db.scene.AdSceneLimit) r10
                kotlin.ResultKt.b(r13)
                goto L_0x007c
            L_0x0030:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L_0x0038:
                java.lang.Object r10 = r0.L$2
                r12 = r10
                java.lang.String r12 = (java.lang.String) r12
                java.lang.Object r10 = r0.L$1
                r11 = r10
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r10 = r0.L$0
                com.transsion.ad.db.scene.AdSceneLimitDao r10 = (com.transsion.ad.db.scene.AdSceneLimitDao) r10
                kotlin.ResultKt.b(r13)
            L_0x0049:
                r5 = r11
                r6 = r12
                goto L_0x005e
            L_0x004c:
                kotlin.ResultKt.b(r13)
                r0.L$0 = r10
                r0.L$1 = r11
                r0.L$2 = r12
                r0.label = r4
                java.lang.Object r13 = r10.a(r11, r0)
                if (r13 != r1) goto L_0x0049
                return r1
            L_0x005e:
                com.transsion.ad.db.scene.AdSceneLimit r13 = (com.transsion.ad.db.scene.AdSceneLimit) r13
                if (r13 != 0) goto L_0x007d
                com.transsion.ad.db.scene.AdSceneLimit r11 = new com.transsion.ad.db.scene.AdSceneLimit
                r7 = 0
                r9 = 0
                r4 = r11
                r4.<init>(r5, r6, r7, r9)
                r0.L$0 = r11
                r12 = 0
                r0.L$1 = r12
                r0.L$2 = r12
                r0.label = r3
                java.lang.Object r10 = r10.e(r11, r0)
                if (r10 != r1) goto L_0x007b
                return r1
            L_0x007b:
                r10 = r11
            L_0x007c:
                r13 = r10
            L_0x007d:
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.scene.AdSceneLimitDao.DefaultImpls.b(com.transsion.ad.db.scene.AdSceneLimitDao, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0043  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0065  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0080 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object c(com.transsion.ad.db.scene.AdSceneLimitDao r5, java.lang.String r6, java.lang.String r7, long r8, kotlin.coroutines.Continuation r10) {
            /*
                boolean r0 = r10 instanceof com.transsion.ad.db.scene.AdSceneLimitDao$recordAdDisplayed$1
                if (r0 == 0) goto L_0x0013
                r0 = r10
                com.transsion.ad.db.scene.AdSceneLimitDao$recordAdDisplayed$1 r0 = (com.transsion.ad.db.scene.AdSceneLimitDao$recordAdDisplayed$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.ad.db.scene.AdSceneLimitDao$recordAdDisplayed$1 r0 = new com.transsion.ad.db.scene.AdSceneLimitDao$recordAdDisplayed$1
                r0.<init>(r10)
            L_0x0018:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0043
                if (r2 == r4) goto L_0x0034
                if (r2 != r3) goto L_0x002c
                kotlin.ResultKt.b(r10)
                goto L_0x0081
            L_0x002c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x0034:
                long r8 = r0.J$0
                java.lang.Object r5 = r0.L$1
                r7 = r5
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r5 = r0.L$0
                com.transsion.ad.db.scene.AdSceneLimitDao r5 = (com.transsion.ad.db.scene.AdSceneLimitDao) r5
                kotlin.ResultKt.b(r10)
                goto L_0x0055
            L_0x0043:
                kotlin.ResultKt.b(r10)
                r0.L$0 = r5
                r0.L$1 = r7
                r0.J$0 = r8
                r0.label = r4
                java.lang.Object r10 = r5.d(r6, r7, r0)
                if (r10 != r1) goto L_0x0055
                return r1
            L_0x0055:
                com.transsion.ad.db.scene.AdSceneLimit r10 = (com.transsion.ad.db.scene.AdSceneLimit) r10
                java.lang.String r6 = r10.getLastDisplayAdDate()
                boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
                if (r6 != 0) goto L_0x0065
                r10.setDisplayTimes(r4)
                goto L_0x006d
            L_0x0065:
                int r6 = r10.getDisplayTimes()
                int r6 = r6 + r4
                r10.setDisplayTimes(r6)
            L_0x006d:
                r10.setLastDisplayAdDate(r7)
                r10.setLastDisplayAdTimestamp(r8)
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.label = r3
                java.lang.Object r5 = r5.f(r10, r0)
                if (r5 != r1) goto L_0x0081
                return r1
            L_0x0081:
                kotlin.Unit r5 = kotlin.Unit.f74408a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.scene.AdSceneLimitDao.DefaultImpls.c(com.transsion.ad.db.scene.AdSceneLimitDao, java.lang.String, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(String str, Continuation continuation);

    Object b(String str, String str2, long j11, long j12, int i11, Continuation continuation);

    Object c(String str, String str2, long j11, Continuation continuation);

    Object d(String str, String str2, Continuation continuation);

    Object e(AdSceneLimit adSceneLimit, Continuation continuation);

    Object f(AdSceneLimit adSceneLimit, Continuation continuation);
}
