package com.transsion.ad.scene;

/* compiled from: source */
public final class SceneInterceptManager {

    /* renamed from: a  reason: collision with root package name */
    public static final SceneInterceptManager f51558a = new SceneInterceptManager();

    private SceneInterceptManager() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsion.ad.scene.SceneInterceptManager$intercept$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.ad.scene.SceneInterceptManager$intercept$1 r0 = (com.transsion.ad.scene.SceneInterceptManager$intercept$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.scene.SceneInterceptManager$intercept$1 r0 = new com.transsion.ad.scene.SceneInterceptManager$intercept$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r4) goto L_0x002b
            kotlin.ResultKt.b(r8)
            goto L_0x00cf
        L_0x002b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0033:
            kotlin.ResultKt.b(r8)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 == 0) goto L_0x0048
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "sceneId is empty"
            r7.<init>(r8, r0)
            return r7
        L_0x0048:
            hi.f r8 = hi.f.f61639a
            boolean r8 = r8.c()
            if (r8 == 0) goto L_0x005c
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "客户端 全局关闭广告"
            r7.<init>(r8, r0)
            return r7
        L_0x005c:
            com.transsion.ad.scene.d r8 = com.transsion.ad.scene.d.f51562a
            com.google.gson.JsonObject r8 = r8.b(r7)
            if (r8 != 0) goto L_0x0070
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "场景配置为空"
            r7.<init>(r8, r0)
            return r7
        L_0x0070:
            com.transsion.ad.scene.b r8 = com.transsion.ad.scene.b.f51560a
            boolean r8 = r8.l()
            if (r8 != 0) goto L_0x0084
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "全局场景关闭"
            r7.<init>(r8, r0)
            return r7
        L_0x0084:
            com.transsion.ad.scene.c r8 = com.transsion.ad.scene.c.f51561a
            r2 = 2
            r5 = 0
            boolean r2 = com.transsion.ad.scene.c.f(r8, r7, r3, r2, r5)
            if (r2 == 0) goto L_0x009a
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "当前场景关闭"
            r7.<init>(r8, r0)
            return r7
        L_0x009a:
            com.transsion.ad.strategy.s r2 = com.transsion.ad.strategy.s.f51602a
            boolean r2 = r2.c()
            if (r2 == 0) goto L_0x00ae
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "新用户保护期，不展示广告"
            r7.<init>(r8, r0)
            return r7
        L_0x00ae:
            boolean r8 = r8.g(r7)
            if (r8 == 0) goto L_0x00c0
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "当前是会员,不展示广告"
            r7.<init>(r8, r0)
            return r7
        L_0x00c0:
            com.transsion.ad.scene.AdSceneDisplayLimitManager r8 = com.transsion.ad.scene.AdSceneDisplayLimitManager.f51557a
            if (r7 != 0) goto L_0x00c6
            java.lang.String r7 = ""
        L_0x00c6:
            r0.label = r4
            java.lang.Object r8 = r8.a(r7, r0)
            if (r8 != r1) goto L_0x00cf
            return r1
        L_0x00cf:
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r7 = r8.getFirst()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L_0x00eb
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.Object r8 = r8.getSecond()
            r7.<init>(r0, r8)
            return r7
        L_0x00eb:
            com.transsion.ad.strategy.t r7 = com.transsion.ad.strategy.t.f51606a
            boolean r7 = r7.a()
            if (r7 == 0) goto L_0x00ff
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.String r0 = "青少年模式，不展示广告"
            r7.<init>(r8, r0)
            return r7
        L_0x00ff:
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            java.lang.String r0 = "默认不拦截"
            r7.<init>(r8, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.scene.SceneInterceptManager.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
