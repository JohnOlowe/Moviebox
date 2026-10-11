package com.transsion.api.gateway;

import android.text.TextUtils;
import com.transsion.api.gateway.bean.GatewayResponse;
import com.transsion.api.gateway.bean.TimeBean;
import com.transsion.api.gateway.dns.a;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.json.b;

/* compiled from: source */
public class GatewaySignManager {
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x010e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String doSign(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            long r1 = java.lang.System.currentTimeMillis()
            android.content.Context r0 = com.transsion.api.gateway.utils.ContextUtils.getContext()
            com.transsion.api.gateway.utils.SafeStringUtils r0 = com.transsion.api.gateway.utils.SafeStringUtils.getInstance(r0)
            java.lang.String r3 = "time_offset"
            long r3 = r0.getLong(r3)
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 + r3
            java.lang.String r0 = com.transsion.api.gateway.GateWaySdk.getSecret()
            com.transsion.api.gateway.sercurity.a r3 = new com.transsion.api.gateway.sercurity.a
            r3.<init>(r0)
            com.transsion.api.gateway.sercurity.c r4 = new com.transsion.api.gateway.sercurity.c
            r4.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r20)
            java.lang.String r7 = ""
            if (r0 != 0) goto L_0x009e
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r10 = "request body is not null"
            r0.d(r10)
            int r0 = r20.length()     // Catch:{ Exception -> 0x007f }
            long r10 = (long) r0
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0058 }
            int r0 = r20.length()     // Catch:{ Exception -> 0x0058 }
            r14 = 102400(0x19000, float:1.43493E-40)
            if (r0 <= r14) goto L_0x005a
            r0 = 0
            r15 = r20
            java.lang.String r0 = r15.substring(r0, r14)     // Catch:{ Exception -> 0x0058 }
            java.lang.String r0 = com.transsion.api.gateway.utils.EncoderUtil.md5(r0)     // Catch:{ Exception -> 0x0058 }
        L_0x0056:
            r14 = r0
            goto L_0x0061
        L_0x0058:
            r0 = move-exception
            goto L_0x0082
        L_0x005a:
            r15 = r20
            java.lang.String r0 = com.transsion.api.gateway.utils.EncoderUtil.md5(r20)     // Catch:{ Exception -> 0x0058 }
            goto L_0x0056
        L_0x0061:
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L     // Catch:{ Exception -> 0x007d }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x007d }
            r15.<init>()     // Catch:{ Exception -> 0x007d }
            java.lang.String r8 = "md5 duration"
            r15.append(r8)     // Catch:{ Exception -> 0x007d }
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x007d }
            long r8 = r8 - r12
            r15.append(r8)     // Catch:{ Exception -> 0x007d }
            java.lang.String r8 = r15.toString()     // Catch:{ Exception -> 0x007d }
            r0.d(r8)     // Catch:{ Exception -> 0x007d }
            goto L_0x00a8
        L_0x007d:
            r0 = move-exception
            goto L_0x0083
        L_0x007f:
            r0 = move-exception
            r10 = 0
        L_0x0082:
            r14 = r7
        L_0x0083:
            com.transsion.api.gateway.utils.ObjectLogUtils r8 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r12 = "generateContent exception"
            r9.append(r12)
            java.lang.String r0 = r0.toString()
            r9.append(r0)
            java.lang.String r0 = r9.toString()
            r8.e(r0)
            goto L_0x00a8
        L_0x009e:
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r8 = "request body is null"
            r0.d(r8)
            r14 = r7
            r10 = 0
        L_0x00a8:
            java.lang.String r0 = r16.toUpperCase()
            r3.append(r0)
            java.lang.String r0 = "\n"
            r3.append(r0)
            if (r17 != 0) goto L_0x00b8
            r8 = r7
            goto L_0x00ba
        L_0x00b8:
            r8 = r17
        L_0x00ba:
            r3.append(r8)
            r3.append(r0)
            if (r18 != 0) goto L_0x00c4
            r8 = r7
            goto L_0x00c6
        L_0x00c4:
            r8 = r18
        L_0x00c6:
            r3.append(r8)
            r3.append(r0)
            r8 = 0
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 != 0) goto L_0x00d4
            r8 = r7
            goto L_0x00d8
        L_0x00d4:
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
        L_0x00d8:
            r3.append(r8)
            r3.append(r0)
            r3.append(r5)
            r3.append(r0)
            boolean r8 = android.text.TextUtils.isEmpty(r14)
            if (r8 == 0) goto L_0x00eb
            r14 = r7
        L_0x00eb:
            r3.append(r14)
            r3.append(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.net.URI r8 = new java.net.URI     // Catch:{ URISyntaxException -> 0x013f }
            r9 = r19
            r8.<init>(r9)     // Catch:{ URISyntaxException -> 0x013f }
            java.lang.String r7 = r8.getPath()
            r0.append(r7)
            java.lang.String r7 = r8.getQuery()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto L_0x013a
            java.lang.String r7 = r8.getQuery()
            java.lang.String r7 = r4.a(r7)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L_0x013a
            com.transsion.api.gateway.utils.ObjectLogUtils r8 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "formatedUrl"
            r9.append(r10)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            r8.d(r9)
            java.lang.String r8 = "?"
            r0.append(r8)
            r0.append(r7)
        L_0x013a:
            java.lang.String r7 = r0.toString()
            goto L_0x0143
        L_0x013f:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0143:
            r3.append(r7)
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r7 = r3.toString()
            r0.d(r7)
            java.lang.String r0 = r3.toString()
            com.transsion.api.gateway.sercurity.a r3 = r4.f1578a
            com.transsion.api.gateway.sercurity.d r4 = com.transsion.api.gateway.sercurity.d.HmacMD5
            java.lang.String r0 = r3.a(r4, r0)
            com.transsion.api.gateway.utils.ObjectLogUtils r3 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "x-tr-signature: "
            r4.append(r7)
            r4.append(r5)
            java.lang.String r7 = "|2|"
            r4.append(r7)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.d(r4)
            com.transsion.api.gateway.utils.ObjectLogUtils r3 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r8 = "doSign latency: "
            r4.append(r8)
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r1
            r4.append(r8)
            java.lang.String r1 = r4.toString()
            r3.d(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r7)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.api.gateway.GatewaySignManager.doSign(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public static boolean needRetryForTimeIssue(int i11, String str) {
        if (i11 != 500 && TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            ObjectLogUtils objectLogUtils = GatewayUtils.L;
            objectLogUtils.d("response" + str);
            GatewayResponse gatewayResponse = (GatewayResponse) b.a(str, GatewayResponse.class);
            if ("GW.4410".equals(gatewayResponse.errorCode)) {
                GatewayUtils.L.d("verify sign failed, retrying update time");
                TimeBean timeBean = (TimeBean) b.a(a.a(gatewayResponse.errorMsg), TimeBean.class);
                if (timeBean.time > 0) {
                    SafeStringUtils.getInstance(ContextUtils.getContext()).saveLong("time_offset", timeBean.time - System.currentTimeMillis());
                    return true;
                }
            }
        } catch (Exception e11) {
            GatewayUtils.L.e(e11);
        }
        return false;
    }
}
