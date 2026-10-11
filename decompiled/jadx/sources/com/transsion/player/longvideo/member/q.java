package com.transsion.player.longvideo.member;

import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: source */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f57122a = new q();

    private q() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: go.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final go.b a(java.util.List r6) {
        /*
            r5 = this;
            java.lang.String r0 = "resolutionList"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto L_0x0013
            r6 = 0
            goto L_0x0048
        L_0x0013:
            java.lang.Object r0 = r6.next()
            boolean r1 = r6.hasNext()
            if (r1 != 0) goto L_0x001f
        L_0x001d:
            r6 = r0
            goto L_0x0048
        L_0x001f:
            r1 = r0
            go.b r1 = (go.b) r1
            com.transsion.player.longvideo.member.q r2 = f57122a
            java.lang.String r1 = r1.d()
            int r1 = r2.e(r1)
        L_0x002c:
            java.lang.Object r2 = r6.next()
            r3 = r2
            go.b r3 = (go.b) r3
            com.transsion.player.longvideo.member.q r4 = f57122a
            java.lang.String r3 = r3.d()
            int r3 = r4.e(r3)
            if (r1 >= r3) goto L_0x0041
            r0 = r2
            r1 = r3
        L_0x0041:
            boolean r2 = r6.hasNext()
            if (r2 != 0) goto L_0x002c
            goto L_0x001d
        L_0x0048:
            go.b r6 = (go.b) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.member.q.a(java.util.List):go.b");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: go.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final go.b b(java.util.List r6) {
        /*
            r5 = this;
            java.lang.String r0 = "resolutionList"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto L_0x0013
            r6 = 0
            goto L_0x0048
        L_0x0013:
            java.lang.Object r0 = r6.next()
            boolean r1 = r6.hasNext()
            if (r1 != 0) goto L_0x001f
        L_0x001d:
            r6 = r0
            goto L_0x0048
        L_0x001f:
            r1 = r0
            go.b r1 = (go.b) r1
            com.transsion.player.longvideo.member.q r2 = f57122a
            java.lang.String r1 = r1.d()
            int r1 = r2.e(r1)
        L_0x002c:
            java.lang.Object r2 = r6.next()
            r3 = r2
            go.b r3 = (go.b) r3
            com.transsion.player.longvideo.member.q r4 = f57122a
            java.lang.String r3 = r3.d()
            int r3 = r4.e(r3)
            if (r1 <= r3) goto L_0x0041
            r0 = r2
            r1 = r3
        L_0x0041:
            boolean r2 = r6.hasNext()
            if (r2 != 0) goto L_0x002c
            goto L_0x001d
        L_0x0048:
            go.b r6 = (go.b) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.member.q.b(java.util.List):go.b");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c() {
        /*
            r3 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0018 }
            sm.f$a r0 = sm.f.f2508c     // Catch:{ all -> 0x0018 }
            sm.f r0 = r0.a()     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = "stream_resolution_ratio"
            r2 = 1
            com.transsion.mb.config.manager.ConfigBean r0 = r0.c(r1, r2)     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = r0.getValue()     // Catch:{ all -> 0x0018 }
            if (r0 != 0) goto L_0x001c
            goto L_0x001a
        L_0x0018:
            r0 = move-exception
            goto L_0x0030
        L_0x001a:
            java.lang.String r0 = ""
        L_0x001c:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x0018 }
            r1.<init>(r0)     // Catch:{ all -> 0x0018 }
            java.lang.String r0 = "vipResolutionRatio"
            int r0 = r1.optInt(r0)     // Catch:{ all -> 0x0018 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0018 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0018 }
            goto L_0x003a
        L_0x0030:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x003a:
            java.lang.Throwable r1 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r1 != 0) goto L_0x0041
            goto L_0x0047
        L_0x0041:
            r0 = 1080(0x438, float:1.513E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x0047:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.member.q.c():int");
    }

    public final String d() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m1constructorimpl(f(c()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = String.valueOf(f57122a.c());
        }
        return (String) obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int e(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x008a
            boolean r1 = kotlin.text.StringsKt.q0(r4)
            if (r1 == 0) goto L_0x000b
            goto L_0x008a
        L_0x000b:
            java.lang.CharSequence r4 = kotlin.text.StringsKt.n1(r4)
            java.lang.String r4 = r4.toString()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toUpperCase(r1)
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r1)
            int r1 = r4.hashCode()
            r2 = 1625(0x659, float:2.277E-42)
            if (r1 == r2) goto L_0x0063
            r2 = 1687(0x697, float:2.364E-42)
            if (r1 == r2) goto L_0x0053
            r2 = 1718(0x6b6, float:2.407E-42)
            if (r1 == r2) goto L_0x0043
            r2 = 1811(0x713, float:2.538E-42)
            if (r1 == r2) goto L_0x0033
            goto L_0x0072
        L_0x0033:
            java.lang.String r1 = "8K"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L_0x003c
            goto L_0x0072
        L_0x003c:
            r1 = 4320(0x10e0, float:6.054E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0073
        L_0x0043:
            java.lang.String r1 = "5K"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L_0x004c
            goto L_0x0072
        L_0x004c:
            r1 = 2880(0xb40, float:4.036E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0073
        L_0x0053:
            java.lang.String r1 = "4K"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L_0x005c
            goto L_0x0072
        L_0x005c:
            r1 = 2160(0x870, float:3.027E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0073
        L_0x0063:
            java.lang.String r1 = "2K"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x0072
            r1 = 1440(0x5a0, float:2.018E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0073
        L_0x0072:
            r1 = 0
        L_0x0073:
            if (r1 == 0) goto L_0x007a
            int r4 = r1.intValue()
            return r4
        L_0x007a:
            java.lang.String r1 = "P"
            java.lang.String r4 = kotlin.text.StringsKt.J0(r4, r1)
            java.lang.Integer r4 = kotlin.text.StringsKt.v(r4)
            if (r4 == 0) goto L_0x008a
            int r0 = r4.intValue()
        L_0x008a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.member.q.e(java.lang.String):int");
    }

    public final String f(int i11) {
        if (i11 >= 4320) {
            return "8K";
        }
        if (i11 >= 2880) {
            return "5K";
        }
        if (i11 >= 2160) {
            return "4K";
        }
        if (i11 >= 1440) {
            return "2K";
        }
        if (i11 >= 1080) {
            return "1080P";
        }
        if (i11 >= 720) {
            return "720P";
        }
        if (i11 >= 576) {
            return "576P";
        }
        if (i11 >= 480) {
            return "480P";
        }
        if (i11 >= 360) {
            return "360P";
        }
        if (i11 >= 240) {
            return "240P";
        }
        return i11 + "P";
    }
}
