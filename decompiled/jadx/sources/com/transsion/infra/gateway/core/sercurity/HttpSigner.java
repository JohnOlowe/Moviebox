package com.transsion.infra.gateway.core.sercurity;

import android.text.TextUtils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.infra.gateway.core.bean.RequestBean;
import com.transsion.infra.gateway.core.utils.a;
import com.transsion.infra.gateway.core.utils.c;
import com.transsion.infra.gateway.core.utils.d;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* compiled from: source */
public class HttpSigner {

    /* renamed from: a  reason: collision with root package name */
    private final c f55042a;

    public HttpSigner(c cVar) {
        this.f55042a = cVar;
    }

    private String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            URI uri = new URI(str);
            sb2.append(uri.getPath());
            if (!TextUtils.isEmpty(uri.getQuery())) {
                String f11 = f(uri.getQuery());
                if (!TextUtils.isEmpty(f11)) {
                    sb2.append(UrlUtils.QUESTION_MARK);
                    sb2.append(f11);
                }
            }
            return sb2.toString();
        } catch (URISyntaxException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String b(RequestBean requestBean) {
        if (requestBean == null) {
            c.f55056a.g("request bean is null");
            return null;
        } else if (requestBean.getMethod() == null) {
            c.f55056a.g("request method is null");
            return null;
        } else if (TextUtils.isEmpty(requestBean.getUrl())) {
            c.f55056a.g("request url is null");
            return null;
        } else if (requestBean.getKey() == null) {
            c.f55056a.g("request key is null");
            return null;
        } else if (requestBean.getKey().getKey() == null) {
            c.f55056a.g("request key is null");
            return null;
        } else {
            long currentTimeMillis = System.currentTimeMillis() + d.a(a.a()).b("time_offset");
            String str = currentTimeMillis + "|" + requestBean.getKey().getKeyVersion() + "|" + new HttpSigner(new a(requestBean.getKey().getKey())).e(requestBean.getMethod(), requestBean.getAccept(), requestBean.getContentType(), requestBean.getUrl(), requestBean.getBody(), currentTimeMillis, requestBean.getKey().getAlgorithm());
            c.f55056a.g("x-tr-signature: " + str);
            return str;
        }
    }

    private String c(Map map) {
        try {
            ArrayList<Map.Entry> arrayList = new ArrayList<>(map.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, String>>() {
                public int compare(Map.Entry<String, String> entry, Map.Entry<String, String> entry2) {
                    return entry.getKey().compareTo(entry2.getKey());
                }
            });
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : arrayList) {
                if (!"".equals(entry.getKey())) {
                    sb2.append((String) entry.getKey());
                    sb2.append(UrlUtils.EQUAL_MARK);
                    sb2.append((String) entry.getValue());
                    sb2.append(UrlUtils.AND_MARK);
                }
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String d(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, long r16) {
        /*
            r10 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            java.lang.String r2 = ""
            r3 = 0
            if (r0 != 0) goto L_0x0051
            int r0 = r15.length()     // Catch:{ Exception -> 0x0033 }
            long r5 = (long) r0
            java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x002b }
            int r0 = r15.length()     // Catch:{ Exception -> 0x002b }
            r7 = 102400(0x19000, float:1.43493E-40)
            if (r0 <= r7) goto L_0x002d
            r0 = 0
            r8 = r15
            java.lang.String r0 = r15.substring(r0, r7)     // Catch:{ Exception -> 0x002b }
            java.lang.String r0 = com.transsion.infra.gateway.core.utils.b.c(r0)     // Catch:{ Exception -> 0x002b }
            goto L_0x005a
        L_0x002b:
            r0 = move-exception
            goto L_0x0035
        L_0x002d:
            r8 = r15
            java.lang.String r0 = com.transsion.infra.gateway.core.utils.b.c(r15)     // Catch:{ Exception -> 0x002b }
            goto L_0x005a
        L_0x0033:
            r0 = move-exception
            r5 = r3
        L_0x0035:
            com.transsion.infra.gateway.core.utils.ObjectLogUtils r7 = com.transsion.infra.gateway.core.utils.c.f55056a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "generateContent exception"
            r8.append(r9)
            java.lang.String r0 = r0.toString()
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            r7.i(r0)
            r0 = r2
            goto L_0x005a
        L_0x0051:
            com.transsion.infra.gateway.core.utils.ObjectLogUtils r0 = com.transsion.infra.gateway.core.utils.c.f55056a
            java.lang.String r5 = "request body is null"
            r0.g(r5)
            r0 = r2
            r5 = r3
        L_0x005a:
            java.lang.String r7 = r11.toUpperCase()
            r1.append(r7)
            java.lang.String r7 = "\n"
            r1.append(r7)
            if (r12 != 0) goto L_0x006a
            r8 = r2
            goto L_0x006b
        L_0x006a:
            r8 = r12
        L_0x006b:
            r1.append(r8)
            r1.append(r7)
            if (r13 != 0) goto L_0x0075
            r8 = r2
            goto L_0x0076
        L_0x0075:
            r8 = r13
        L_0x0076:
            r1.append(r8)
            r1.append(r7)
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0082
            r3 = r2
            goto L_0x0086
        L_0x0082:
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
        L_0x0086:
            r1.append(r3)
            r1.append(r7)
            r3 = r16
            r1.append(r3)
            r1.append(r7)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L_0x009b
            goto L_0x009c
        L_0x009b:
            r2 = r0
        L_0x009c:
            r1.append(r2)
            r1.append(r7)
            r2 = r10
            r3 = r14
            java.lang.String r0 = r10.a(r14)
            r1.append(r0)
            com.transsion.infra.gateway.core.utils.ObjectLogUtils r0 = com.transsion.infra.gateway.core.utils.c.f55056a
            java.lang.String r3 = r1.toString()
            r0.g(r3)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.infra.gateway.core.sercurity.HttpSigner.d(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long):java.lang.String");
    }

    private String f(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(UrlUtils.AND_MARK)) {
            int indexOf = str2.indexOf(UrlUtils.EQUAL_MARK);
            try {
                hashMap.put(URLDecoder.decode(str2.substring(0, indexOf), "UTF-8"), URLDecoder.decode(str2.substring(indexOf + 1), "UTF-8"));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return c(hashMap);
    }

    public String e(String str, String str2, String str3, String str4, String str5, long j11, SignAlgorithm signAlgorithm) {
        return this.f55042a.a(signAlgorithm, d(str, str2, str3, str4, str5, j11));
    }
}
