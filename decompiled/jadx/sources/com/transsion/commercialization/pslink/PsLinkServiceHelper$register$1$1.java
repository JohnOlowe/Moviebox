package com.transsion.commercialization.pslink;

import ky.a;

/* compiled from: source */
public final class PsLinkServiceHelper$register$1$1 extends a.C0824a {
    PsLinkServiceHelper$register$1$1() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.String} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0048, code lost:
        if (r9.equals("addTask") != false) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004a, code lost:
        r0 = com.blankj.utilcode.util.o.e(r10, new com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1$callBackCommon$1().getType());
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005a, code lost:
        if (r3 == null) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005c, code lost:
        r2 = r3.getPkgName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0060, code lost:
        r7 = r2;
        r2 = r0;
        r0 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0064, code lost:
        r0 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006a, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r9, "onProgress") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0079, code lost:
        if ((java.lang.System.currentTimeMillis() - com.transsion.commercialization.pslink.PsLinkServiceHelper.f53019d) >= 1000) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007c, code lost:
        r1 = com.transsion.commercialization.pslink.PsLinkServiceHelper.f53016a;
        com.transsion.commercialization.pslink.PsLinkServiceHelper.f53019d = java.lang.System.currentTimeMillis();
        r1 = com.transsion.commercialization.pslink.PsLinkServiceHelper.f53018c.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0091, code lost:
        if (r1.hasNext() == false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0093, code lost:
        ((com.transsion.commercialization.pslink.b) r1.next()).a(r9, r10, (com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo) r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a0, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0019, code lost:
        if (r9.equals("onProgress") == false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x003f, code lost:
        if (r9.equals("onAction") == false) goto L_0x0064;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N0(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "callBackName"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            int r0 = r9.hashCode()
            java.lang.String r1 = "onProgress"
            r2 = 0
            switch(r0) {
                case -1148589626: goto L_0x0042;
                case 975459573: goto L_0x0039;
                case 1098563625: goto L_0x001c;
                case 1768875308: goto L_0x0015;
                default: goto L_0x0014;
            }
        L_0x0014:
            goto L_0x0064
        L_0x0015:
            boolean r0 = r9.equals(r1)
            if (r0 != 0) goto L_0x004a
            goto L_0x0064
        L_0x001c:
            java.lang.String r0 = "removeTask"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0025
            goto L_0x0064
        L_0x0025:
            com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1$callBackCommon$info$1 r0 = new com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1$callBackCommon$info$1
            r0.<init>()
            java.lang.reflect.Type r0 = r0.getType()
            java.lang.Object r0 = com.blankj.utilcode.util.o.e(r10, r0)
            com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo r0 = (com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo) r0
            java.lang.String r0 = r0.getPkgName()
            goto L_0x0066
        L_0x0039:
            java.lang.String r0 = "onAction"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x004a
            goto L_0x0064
        L_0x0042:
            java.lang.String r0 = "addTask"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L_0x0064
        L_0x004a:
            com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1$callBackCommon$1 r0 = new com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1$callBackCommon$1
            r0.<init>()
            java.lang.reflect.Type r0 = r0.getType()
            java.lang.Object r0 = com.blankj.utilcode.util.o.e(r10, r0)
            r3 = r0
            com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo r3 = (com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo) r3
            if (r3 == 0) goto L_0x0060
            java.lang.String r2 = r3.getPkgName()
        L_0x0060:
            r7 = r2
            r2 = r0
            r0 = r7
            goto L_0x0066
        L_0x0064:
            java.lang.String r0 = ""
        L_0x0066:
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r9, r1)
            if (r1 == 0) goto L_0x007c
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = com.transsion.commercialization.pslink.PsLinkServiceHelper.f53019d
            long r3 = r3 - r5
            r5 = 1000(0x3e8, double:4.94E-321)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x007c
            return
        L_0x007c:
            com.transsion.commercialization.pslink.PsLinkServiceHelper r1 = com.transsion.commercialization.pslink.PsLinkServiceHelper.f53016a
            long r3 = java.lang.System.currentTimeMillis()
            com.transsion.commercialization.pslink.PsLinkServiceHelper.f53019d = r3
            java.util.concurrent.CopyOnWriteArrayList r1 = com.transsion.commercialization.pslink.PsLinkServiceHelper.f53018c
            java.util.Iterator r1 = r1.iterator()
        L_0x008d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x00a0
            java.lang.Object r3 = r1.next()
            com.transsion.commercialization.pslink.b r3 = (com.transsion.commercialization.pslink.b) r3
            r4 = r2
            com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo r4 = (com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo) r4
            r3.a(r9, r10, r4, r0)
            goto L_0x008d
        L_0x00a0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1.N0(java.lang.String, java.lang.String):void");
    }
}
