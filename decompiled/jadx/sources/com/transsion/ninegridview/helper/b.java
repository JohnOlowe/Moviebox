package com.transsion.ninegridview.helper;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f56580a = new b();

    private b() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r0 = new android.content.Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
        r0.addFlags(org.mvel2.ast.ASTNode.DEOP);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0065, code lost:
        if (r7 > 0) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0067, code lost:
        r6.startActivityForResult(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006b, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006d, code lost:
        r6.startActivity(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0071, code lost:
        r6.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x005b */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x002f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.app.Activity r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.String r0 = r6.getPackageName()
            java.lang.String r1 = "getPackageName(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "com.android.setting.ACTION_GET_PERMISSION_DETAILS"
            r1.<init>(r2)
            java.lang.String r2 = "packagename"
            r1.putExtra(r2, r0)
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r1.addFlags(r2)
            if (r7 <= 0) goto L_0x0027
            r6.startActivityForResult(r1, r7)     // Catch:{ ActivityNotFoundException -> 0x002f, Exception -> 0x0025 }
            goto L_0x0074
        L_0x0025:
            r6 = move-exception
            goto L_0x002b
        L_0x0027:
            r6.startActivity(r1)     // Catch:{ ActivityNotFoundException -> 0x002f, Exception -> 0x0025 }
            goto L_0x0074
        L_0x002b:
            r6.printStackTrace()
            goto L_0x0074
        L_0x002f:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ ActivityNotFoundException -> 0x005b }
            java.lang.String r3 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r1.<init>(r3)     // Catch:{ ActivityNotFoundException -> 0x005b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ ActivityNotFoundException -> 0x005b }
            r3.<init>()     // Catch:{ ActivityNotFoundException -> 0x005b }
            java.lang.String r4 = "package:"
            r3.append(r4)     // Catch:{ ActivityNotFoundException -> 0x005b }
            r3.append(r0)     // Catch:{ ActivityNotFoundException -> 0x005b }
            java.lang.String r0 = r3.toString()     // Catch:{ ActivityNotFoundException -> 0x005b }
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch:{ ActivityNotFoundException -> 0x005b }
            r1.setData(r0)     // Catch:{ ActivityNotFoundException -> 0x005b }
            r1.addFlags(r2)     // Catch:{ ActivityNotFoundException -> 0x005b }
            if (r7 <= 0) goto L_0x0057
            r6.startActivityForResult(r1, r7)     // Catch:{ ActivityNotFoundException -> 0x005b }
            goto L_0x0074
        L_0x0057:
            r6.startActivity(r1)     // Catch:{ ActivityNotFoundException -> 0x005b }
            goto L_0x0074
        L_0x005b:
            android.content.Intent r0 = new android.content.Intent     // Catch:{ Exception -> 0x006b }
            java.lang.String r1 = "android.settings.MANAGE_APPLICATIONS_SETTINGS"
            r0.<init>(r1)     // Catch:{ Exception -> 0x006b }
            r0.addFlags(r2)     // Catch:{ Exception -> 0x006b }
            if (r7 <= 0) goto L_0x006d
            r6.startActivityForResult(r0, r7)     // Catch:{ Exception -> 0x006b }
            goto L_0x0074
        L_0x006b:
            r6 = move-exception
            goto L_0x0071
        L_0x006d:
            r6.startActivity(r0)     // Catch:{ Exception -> 0x006b }
            goto L_0x0074
        L_0x0071:
            r6.printStackTrace()
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ninegridview.helper.b.a(android.app.Activity, int):void");
    }
}
