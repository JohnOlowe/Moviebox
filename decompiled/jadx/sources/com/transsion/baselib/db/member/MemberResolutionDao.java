package com.transsion.baselib.db.member;

import kotlin.coroutines.Continuation;

/* compiled from: source */
public interface MemberResolutionDao {

    /* compiled from: source */
    public static final class DefaultImpls {
        /* JADX WARNING: Removed duplicated region for block: B:20:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x009d  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00a0  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object a(com.transsion.baselib.db.member.MemberResolutionDao r15, java.lang.String r16, int r17, int r18, boolean r19, kotlin.coroutines.Continuation r20) {
            /*
                r0 = r20
                boolean r1 = r0 instanceof com.transsion.baselib.db.member.MemberResolutionDao$updateIsUnlockOrCreate$1
                if (r1 == 0) goto L_0x0015
                r1 = r0
                com.transsion.baselib.db.member.MemberResolutionDao$updateIsUnlockOrCreate$1 r1 = (com.transsion.baselib.db.member.MemberResolutionDao$updateIsUnlockOrCreate$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L_0x0015
                int r2 = r2 - r3
                r1.label = r2
                goto L_0x001a
            L_0x0015:
                com.transsion.baselib.db.member.MemberResolutionDao$updateIsUnlockOrCreate$1 r1 = new com.transsion.baselib.db.member.MemberResolutionDao$updateIsUnlockOrCreate$1
                r1.<init>(r0)
            L_0x001a:
                java.lang.Object r0 = r1.result
                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r1.label
                r9 = 3
                r10 = 2
                r3 = 1
                if (r2 == 0) goto L_0x006c
                if (r2 == r3) goto L_0x0054
                if (r2 == r10) goto L_0x003a
                if (r2 != r9) goto L_0x0032
                kotlin.ResultKt.b(r0)
                goto L_0x00e5
            L_0x0032:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x003a:
                boolean r2 = r1.Z$0
                int r3 = r1.I$1
                int r4 = r1.I$0
                java.lang.Object r5 = r1.L$1
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r1.L$0
                com.transsion.baselib.db.member.MemberResolutionDao r6 = (com.transsion.baselib.db.member.MemberResolutionDao) r6
                kotlin.ResultKt.b(r0)     // Catch:{ SQLiteConstraintException -> 0x004d }
                goto L_0x00e5
            L_0x004d:
                r14 = r2
                r13 = r3
                r12 = r4
                r11 = r5
                r0 = r6
                goto L_0x00cc
            L_0x0054:
                boolean r2 = r1.Z$0
                int r3 = r1.I$1
                int r4 = r1.I$0
                java.lang.Object r5 = r1.L$1
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r1.L$0
                com.transsion.baselib.db.member.MemberResolutionDao r6 = (com.transsion.baselib.db.member.MemberResolutionDao) r6
                kotlin.ResultKt.b(r0)
                r14 = r2
                r13 = r3
                r12 = r4
                r11 = r5
                r2 = r0
                r0 = r6
                goto L_0x0095
            L_0x006c:
                kotlin.ResultKt.b(r0)
                r0 = r15
                r1.L$0 = r0
                r11 = r16
                r1.L$1 = r11
                r12 = r17
                r1.I$0 = r12
                r13 = r18
                r1.I$1 = r13
                r14 = r19
                r1.Z$0 = r14
                r1.label = r3
                r2 = r15
                r3 = r16
                r4 = r17
                r5 = r18
                r6 = r19
                r7 = r1
                java.lang.Object r2 = r2.e(r3, r4, r5, r6, r7)
                if (r2 != r8) goto L_0x0095
                return r8
            L_0x0095:
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                if (r2 <= 0) goto L_0x00a0
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            L_0x00a0:
                com.transsion.baselib.db.member.MemberResolutionBean r2 = new com.transsion.baselib.db.member.MemberResolutionBean
                r3 = 0
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r14)
                r15 = r2
                r16 = r11
                r17 = r13
                r18 = r12
                r19 = r3
                r20 = r4
                r15.<init>(r16, r17, r18, r19, r20)
                r1.L$0 = r0     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.L$1 = r11     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.I$0 = r12     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.I$1 = r13     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.Z$0 = r14     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.label = r10     // Catch:{ SQLiteConstraintException -> 0x00cc }
                java.lang.Object r0 = r0.d(r2, r1)     // Catch:{ SQLiteConstraintException -> 0x00cc }
                if (r0 != r8) goto L_0x00e5
                return r8
            L_0x00cc:
                r2 = 0
                r1.L$0 = r2
                r1.L$1 = r2
                r1.label = r9
                r15 = r0
                r16 = r11
                r17 = r12
                r18 = r13
                r19 = r14
                r20 = r1
                java.lang.Object r0 = r15.e(r16, r17, r18, r19, r20)
                if (r0 != r8) goto L_0x00e5
                return r8
            L_0x00e5:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.member.MemberResolutionDao.DefaultImpls.a(com.transsion.baselib.db.member.MemberResolutionDao, java.lang.String, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x009d  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00a0  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object b(com.transsion.baselib.db.member.MemberResolutionDao r15, java.lang.String r16, int r17, int r18, boolean r19, kotlin.coroutines.Continuation r20) {
            /*
                r0 = r20
                boolean r1 = r0 instanceof com.transsion.baselib.db.member.MemberResolutionDao$updateVipResolutionTipOrCreate$1
                if (r1 == 0) goto L_0x0015
                r1 = r0
                com.transsion.baselib.db.member.MemberResolutionDao$updateVipResolutionTipOrCreate$1 r1 = (com.transsion.baselib.db.member.MemberResolutionDao$updateVipResolutionTipOrCreate$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L_0x0015
                int r2 = r2 - r3
                r1.label = r2
                goto L_0x001a
            L_0x0015:
                com.transsion.baselib.db.member.MemberResolutionDao$updateVipResolutionTipOrCreate$1 r1 = new com.transsion.baselib.db.member.MemberResolutionDao$updateVipResolutionTipOrCreate$1
                r1.<init>(r0)
            L_0x001a:
                java.lang.Object r0 = r1.result
                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r1.label
                r9 = 3
                r10 = 2
                r3 = 1
                if (r2 == 0) goto L_0x006c
                if (r2 == r3) goto L_0x0054
                if (r2 == r10) goto L_0x003a
                if (r2 != r9) goto L_0x0032
                kotlin.ResultKt.b(r0)
                goto L_0x00e5
            L_0x0032:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x003a:
                boolean r2 = r1.Z$0
                int r3 = r1.I$1
                int r4 = r1.I$0
                java.lang.Object r5 = r1.L$1
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r1.L$0
                com.transsion.baselib.db.member.MemberResolutionDao r6 = (com.transsion.baselib.db.member.MemberResolutionDao) r6
                kotlin.ResultKt.b(r0)     // Catch:{ SQLiteConstraintException -> 0x004d }
                goto L_0x00e5
            L_0x004d:
                r14 = r2
                r13 = r3
                r12 = r4
                r11 = r5
                r0 = r6
                goto L_0x00cc
            L_0x0054:
                boolean r2 = r1.Z$0
                int r3 = r1.I$1
                int r4 = r1.I$0
                java.lang.Object r5 = r1.L$1
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r1.L$0
                com.transsion.baselib.db.member.MemberResolutionDao r6 = (com.transsion.baselib.db.member.MemberResolutionDao) r6
                kotlin.ResultKt.b(r0)
                r14 = r2
                r13 = r3
                r12 = r4
                r11 = r5
                r2 = r0
                r0 = r6
                goto L_0x0095
            L_0x006c:
                kotlin.ResultKt.b(r0)
                r0 = r15
                r1.L$0 = r0
                r11 = r16
                r1.L$1 = r11
                r12 = r17
                r1.I$0 = r12
                r13 = r18
                r1.I$1 = r13
                r14 = r19
                r1.Z$0 = r14
                r1.label = r3
                r2 = r15
                r3 = r16
                r4 = r17
                r5 = r18
                r6 = r19
                r7 = r1
                java.lang.Object r2 = r2.c(r3, r4, r5, r6, r7)
                if (r2 != r8) goto L_0x0095
                return r8
            L_0x0095:
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                if (r2 <= 0) goto L_0x00a0
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            L_0x00a0:
                com.transsion.baselib.db.member.MemberResolutionBean r2 = new com.transsion.baselib.db.member.MemberResolutionBean
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.a(r14)
                r4 = 0
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
                r15 = r2
                r16 = r11
                r17 = r13
                r18 = r12
                r19 = r3
                r20 = r4
                r15.<init>(r16, r17, r18, r19, r20)
                r1.L$0 = r0     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.L$1 = r11     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.I$0 = r12     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.I$1 = r13     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.Z$0 = r14     // Catch:{ SQLiteConstraintException -> 0x00cc }
                r1.label = r10     // Catch:{ SQLiteConstraintException -> 0x00cc }
                java.lang.Object r0 = r0.d(r2, r1)     // Catch:{ SQLiteConstraintException -> 0x00cc }
                if (r0 != r8) goto L_0x00e5
                return r8
            L_0x00cc:
                r2 = 0
                r1.L$0 = r2
                r1.L$1 = r2
                r1.label = r9
                r15 = r0
                r16 = r11
                r17 = r12
                r18 = r13
                r19 = r14
                r20 = r1
                java.lang.Object r0 = r15.c(r16, r17, r18, r19, r20)
                if (r0 != r8) goto L_0x00e5
                return r8
            L_0x00e5:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.member.MemberResolutionDao.DefaultImpls.b(com.transsion.baselib.db.member.MemberResolutionDao, java.lang.String, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(String str, int i11, int i12, boolean z10, Continuation continuation);

    Object b(String str, int i11, int i12, Continuation continuation);

    Object c(String str, int i11, int i12, boolean z10, Continuation continuation);

    Object d(MemberResolutionBean memberResolutionBean, Continuation continuation);

    Object e(String str, int i11, int i12, boolean z10, Continuation continuation);

    Object f(String str, int i11, int i12, boolean z10, Continuation continuation);
}
