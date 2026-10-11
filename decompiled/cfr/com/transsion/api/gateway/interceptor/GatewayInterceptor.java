/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.interceptor;

import android.text.TextUtils;
import com.transsion.api.gateway.GateWaySdk;
import com.transsion.api.gateway.bean.GatewayResponse;
import com.transsion.api.gateway.bean.GatewayStrategy;
import com.transsion.api.gateway.bean.TimeBean;
import com.transsion.api.gateway.config.b;
import com.transsion.api.gateway.dns.GateWayDns;
import com.transsion.api.gateway.dns.a;
import com.transsion.api.gateway.interceptor.GatewayInterceptor$1;
import com.transsion.api.gateway.sercurity.c;
import com.transsion.api.gateway.sercurity.d;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.HttpUrl$Builder;
import okhttp3.Interceptor;
import okhttp3.Interceptor$Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

public class GatewayInterceptor
implements Interceptor {
    public boolean isReadResponse = false;
    public Response mResponse = null;
    public long startNs;

    private Request changeRequestUrl(Interceptor$Chain object, GatewayStrategy gatewayStrategy, com.transsion.api.gateway.analytics.a object2) {
        object = object.request();
        if (gatewayStrategy == null) {
            return object;
        }
        Object object3 = ((Request)object).url().newBuilder();
        String string2 = GateWaySdk.getHost();
        object3 = ((HttpUrl$Builder)object3).host(string2).build();
        boolean bl = gatewayStrategy.isUseOriginHost();
        if (bl && !(bl = TextUtils.isEmpty(string2 = ((com.transsion.api.gateway.analytics.a)object2).i))) {
            object3 = ((HttpUrl)object3).newBuilder();
            string2 = ((com.transsion.api.gateway.analytics.a)object2).i;
            object3 = ((HttpUrl$Builder)object3).host(string2).build();
        }
        ((com.transsion.api.gateway.analytics.a)object2).c = bl = gatewayStrategy.isNoDns();
        object = ((Request)object).newBuilder().url((HttpUrl)object3).build().newBuilder();
        boolean bl2 = gatewayStrategy.isUseOriginHost();
        if (!bl2 && !(bl2 = TextUtils.isEmpty((CharSequence)(object3 = ((com.transsion.api.gateway.analytics.a)object2).i)))) {
            object3 = new StringBuilder();
            object2 = ((com.transsion.api.gateway.analytics.a)object2).i;
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(":443");
            object2 = ((StringBuilder)object3).toString();
            object3 = "Host";
            ((Request$Builder)object).addHeader((String)object3, (String)object2);
            object2 = GateWayDns.getInstance();
            boolean bl3 = gatewayStrategy.isNoDns();
            ((GateWayDns)object2).setIsUseGatewayDns(bl3);
        }
        return ((Request$Builder)object).build();
    }

    private Response doGatewayJob(Interceptor$Chain object, com.transsion.api.gateway.analytics.a object2) {
        IOException iOException2;
        block13: {
            int n8;
            String string2;
            long l8;
            long l9;
            int n9;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            int n10;
            int n11;
            CharSequence charSequence;
            Object object7;
            block14: {
                object7 = GatewayUtils.L;
                charSequence = new StringBuilder();
                charSequence.append(" gateway request\uff1a");
                long l10 = this.startNs;
                charSequence.append(l10);
                charSequence = charSequence.toString();
                ((ObjectLogUtils)object7).d(charSequence);
                object7 = b.a().a.k;
                n11 = 0;
                charSequence = null;
                Object object8 = (GatewayStrategy)object7.get(0);
                ((com.transsion.api.gateway.analytics.a)object2).f = object8 = this.changeRequestUrl((Interceptor$Chain)object, (GatewayStrategy)object8, (com.transsion.api.gateway.analytics.a)object2).url().host();
                n10 = 1;
                object6 = object.request();
                object6 = this.doGzipOrSign((Request)object6);
                try {
                    object6 = object.proceed((Request)object6);
                }
                catch (IOException iOException2) {
                    object5 = GatewayUtils.L;
                    object4 = new StringBuilder();
                    object3 = "request fail, reason:";
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(iOException2);
                    object4 = ((StringBuilder)object4).toString();
                    ((ObjectLogUtils)object5).e(object4);
                    n9 = object7.size();
                    if (n9 <= n10) break block13;
                    object6 = null;
                }
                l9 = this.getTimeOffset((Response)object6);
                l8 = 0L;
                long l11 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
                if (l11 > 0) {
                    object3 = SafeStringUtils.getInstance(ContextUtils.getContext());
                    long l12 = System.currentTimeMillis();
                    string2 = "time_offset";
                    ((SafeStringUtils)object3).saveLong(string2, l9 -= l12);
                    object5 = object.request();
                    object5 = this.doGzipOrSign((Request)object5);
                    try {
                        object6 = object.proceed((Request)object5);
                    }
                    catch (Exception exception) {
                        n8 = object7.size();
                        if (n8 > n10) break block14;
                        object = ((Object)exception).toString();
                        this.setRequestResult((String)object, (com.transsion.api.gateway.analytics.a)object2);
                        throw exception;
                    }
                }
            }
            while (object6 == null && n11 < (n9 = object7.size() - n10)) {
                object5 = (GatewayStrategy)object7.get(++n11);
                object5 = this.changeRequestUrl((Interceptor$Chain)object, (GatewayStrategy)object5, (com.transsion.api.gateway.analytics.a)object2);
                ((com.transsion.api.gateway.analytics.a)object2).j = n11;
                try {
                    object5 = this.doGzipOrSign((Request)object5);
                }
                catch (IOException iOException3) {
                    GatewayUtils.L.d("gateway request fail  ");
                    object4 = GatewayUtils.L;
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append("gateway request count: ");
                    ((StringBuilder)object3).append(n11);
                    string2 = "reason";
                    ((StringBuilder)object3).append(string2);
                    String string3 = ((Object)iOException3).toString();
                    ((StringBuilder)object3).append(string3);
                    string3 = "duration";
                    ((StringBuilder)object3).append(string3);
                    long l13 = System.currentTimeMillis();
                    long l14 = this.startNs;
                    ((StringBuilder)object3).append(l13 -= l14);
                    object3 = ((StringBuilder)object3).toString();
                    ((ObjectLogUtils)object4).d(object3);
                    n8 = object7.size() - n10;
                    if (n11 < n8) continue;
                    object = GatewayUtils.L;
                    object7 = new StringBuilder();
                    ((StringBuilder)object7).append("gateway request count: : ");
                    ((StringBuilder)object7).append(n11);
                    ((StringBuilder)object7).append(string2);
                    charSequence = ((Object)iOException3).toString();
                    ((StringBuilder)object7).append((String)charSequence);
                    object7 = ((StringBuilder)object7).toString();
                    ((ObjectLogUtils)object).d(object7);
                    object = ((Object)iOException3).toString();
                    this.setRequestResult((String)object, (com.transsion.api.gateway.analytics.a)object2);
                    throw iOException3;
                }
                object6 = object.proceed((Request)object5);
            }
            this.recordResponse((Response)object6, (com.transsion.api.gateway.analytics.a)object2);
            object = GatewayUtils.L;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(" gateway request success, duration\uff1a");
            l9 = System.currentTimeMillis();
            l8 = this.startNs;
            ((StringBuilder)object2).append(l9 -= l8);
            ((StringBuilder)object2).append("gateway retry count");
            ((StringBuilder)object2).append(n11);
            object2 = ((StringBuilder)object2).toString();
            ((ObjectLogUtils)object).d(object2);
            return object6;
        }
        object = ((Object)iOException2).toString();
        this.setRequestResult((String)object, (com.transsion.api.gateway.analytics.a)object2);
        throw iOException2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Request doGzipOrSign(Request request2) {
        String string2;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        block31: {
            block30: {
                boolean bl;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                String string3;
                CharSequence charSequence;
                long l8;
                block29: {
                    int n8;
                    GatewayUtils.L.d("do sign");
                    object4 = request2.newBuilder();
                    long l9 = SafeStringUtils.getInstance(ContextUtils.getContext()).getLong("time_offset");
                    l8 = System.currentTimeMillis() + l9;
                    object3 = GateWaySdk.getSecret();
                    object2 = new com.transsion.api.gateway.sercurity.a((String)object3);
                    object = new c((com.transsion.api.gateway.sercurity.a)object2);
                    object2 = ((Request$Builder)object4).build();
                    charSequence = new StringBuilder();
                    string3 = ((Request)object2).headers().get("accept");
                    object3 = ((Request)object2).headers().get("content-type");
                    object8 = ((Request)object2).headers();
                    object7 = "content-length";
                    object8 = ((Headers)object8).get((String)object7);
                    try {
                        boolean bl2;
                        object7 = ((Request)object2).body();
                        if (object7 != null && (bl2 = TextUtils.isEmpty((CharSequence)object3))) {
                            object7 = ((Request)object2).body();
                            object7 = ((RequestBody)object7).contentType();
                            object3 = ((MediaType)object7).toString();
                        }
                    }
                    catch (Exception exception) {}
                    object7 = object3;
                    try {
                        object3 = ((Request)object2).body();
                        if (object3 != null && (n8 = TextUtils.isEmpty((CharSequence)object8)) != 0) {
                            object3 = ((Request)object2).body();
                            long l10 = ((RequestBody)object3).contentLength();
                            object8 = String.valueOf(l10);
                        }
                    }
                    catch (Exception exception) {}
                    object3 = ((Request)object2).body();
                    object6 = "";
                    if (object3 != null) {
                        Object object9;
                        Object object10;
                        block28: {
                            long l11;
                            int n9;
                            long l12;
                            block27: {
                                object3 = GatewayUtils.L;
                                object10 = "request body is not null";
                                ((ObjectLogUtils)object3).d(object10);
                                try {
                                    l12 = System.currentTimeMillis();
                                    object3 = ((Request)object2).newBuilder();
                                    object3 = ((Request$Builder)object3).build();
                                    object5 = new Buffer();
                                    object9 = ((Request)object3).body();
                                    if (object9 == null) break block27;
                                    object3 = ((Request)object3).body();
                                    ((RequestBody)object3).writeTo((BufferedSink)object5);
                                }
                                catch (Exception exception) {
                                    object5 = object6;
                                    break block28;
                                }
                            }
                            if ((n8 = Integer.parseInt((String)object8)) > (n9 = 102400)) {
                                object3 = new Buffer();
                                l11 = 0L;
                                long l13 = 102400L;
                                object9 = object3;
                                ((Buffer)object5).copyTo((Buffer)object3, l11, l13);
                                object3 = ((Buffer)object3).md5();
                                object3 = ((ByteString)object3).hex();
                            } else {
                                object3 = ((Buffer)object5).md5();
                                object3 = ((ByteString)object3).hex();
                            }
                            object5 = object3;
                            try {
                                object3 = GatewayUtils.L;
                                object9 = new StringBuilder();
                                String string4 = "md5 duration";
                                ((StringBuilder)object9).append(string4);
                                l11 = System.currentTimeMillis();
                                l12 = l11 - l12;
                                ((StringBuilder)object9).append(l12);
                                object10 = ((StringBuilder)object9).toString();
                                ((ObjectLogUtils)object3).d(object10);
                                break block29;
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                        }
                        object10 = GatewayUtils.L;
                        StringBuilder stringBuilder = new StringBuilder();
                        object9 = "generateContent exception";
                        stringBuilder.append((String)object9);
                        object3 = object3.toString();
                        stringBuilder.append((String)object3);
                        object3 = stringBuilder.toString();
                        ((ObjectLogUtils)object10).e(object3);
                    } else {
                        object3 = GatewayUtils.L;
                        String string5 = "request body is null";
                        ((ObjectLogUtils)object3).d(string5);
                        object5 = object6;
                    }
                }
                object3 = ((Request)object2).method().toUpperCase();
                charSequence.append((String)object3);
                object3 = "\n";
                charSequence.append((String)object3);
                if (string3 == null) {
                    string3 = object6;
                }
                charSequence.append(string3);
                charSequence.append((String)object3);
                if (object7 == null) {
                    object7 = object6;
                }
                charSequence.append((String)object7);
                charSequence.append((String)object3);
                if (object8 == null) {
                    object8 = object6;
                }
                charSequence.append((String)object8);
                charSequence.append((String)object3);
                charSequence.append(l8);
                charSequence.append((String)object3);
                boolean bl3 = TextUtils.isEmpty((CharSequence)object5);
                if (!bl3) {
                    object6 = object5;
                }
                charSequence.append((String)object6);
                charSequence.append((String)object3);
                object3 = new StringBuilder();
                string3 = ((Request)object2).url().uri().getPath();
                ((StringBuilder)object3).append(string3);
                string3 = ((Request)object2).url().uri().getQuery();
                bl3 = TextUtils.isEmpty(string3);
                if (!bl3) {
                    string3 = ((Request)object2).url().uri().getQuery();
                    boolean bl4 = TextUtils.isEmpty(string3 = ((c)object).a(string3));
                    if (!bl4) {
                        object8 = GatewayUtils.L;
                        object7 = new StringBuilder();
                        object6 = "formatedUrl";
                        ((StringBuilder)object7).append((String)object6);
                        ((StringBuilder)object7).append(string3);
                        object7 = ((StringBuilder)object7).toString();
                        ((ObjectLogUtils)object8).d(object7);
                        object8 = "?";
                        ((StringBuilder)object3).append((String)object8);
                        ((StringBuilder)object3).append(string3);
                    }
                }
                object3 = ((StringBuilder)object3).toString();
                charSequence.append((String)object3);
                object3 = GatewayUtils.L;
                string3 = charSequence.toString();
                ((ObjectLogUtils)object3).d(string3);
                object3 = charSequence.toString();
                object2 = ((Request)object2).headers();
                charSequence = "x-tr-signature-method";
                object2 = ((Headers)object2).get((String)charSequence);
                object2 = object2 != null && !(bl = ((String)object2).isEmpty()) ? d.valueOf((String)object2) : d.c;
                object3 = ((c)object).a.a((d)((Object)object2), (String)object3);
                object2 = "x-tr-signature";
                ((Request$Builder)object4).removeHeader((String)object2);
                object = new StringBuilder();
                ((StringBuilder)object).append(l8);
                charSequence = "|2|";
                ((StringBuilder)object).append((String)charSequence);
                ((StringBuilder)object).append((String)object3);
                object = ((StringBuilder)object).toString();
                ((Request$Builder)object4).addHeader((String)object2, (String)object);
                object2 = GatewayUtils.L;
                object = new StringBuilder();
                string3 = "x-tr-signature: ";
                ((StringBuilder)object).append(string3);
                ((StringBuilder)object).append(l8);
                ((StringBuilder)object).append((String)charSequence);
                ((StringBuilder)object).append((String)object3);
                object3 = ((StringBuilder)object).toString();
                ((ObjectLogUtils)object2).d(object3);
                object3 = ((Request$Builder)object4).build();
                object4 = request2.body();
                if (object4 == null) break block30;
                object4 = "Content-Encoding";
                object2 = request2;
                object = request2.header((String)object4);
                if (object == null) break block31;
            }
            object = this;
            return object3;
        }
        object = request2.url().uri().getPath();
        boolean bl = ((String)object).contains(string2 = "/gateway/metric/add");
        if (!bl) {
            return object3;
        }
        object3 = ((Request)object3).newBuilder().header((String)object4, "gzip");
        object4 = request2.method();
        object2 = request2.body();
        object = this;
        object2 = this.gzip((RequestBody)object2);
        return ((Request$Builder)object3).method((String)object4, (RequestBody)object2).build();
    }

    private long getTimeOffset(Response object) {
        long l8;
        block29: {
            l8 = 0L;
            if (object != null) {
                boolean n8 = ((Response)object).isSuccessful();
                if (n8) break block29;
                Class<TimeBean> clazz = ((Response)object).body();
                if (clazz == null) break block29;
                int n9 = ((Response)object).code();
                int n10 = 500;
                if (n9 != n10) break block29;
                boolean bl = true;
                this.isReadResponse = bl;
                clazz = ((Response)object).body();
                clazz = ((ResponseBody)((Object)clazz)).string();
                Object object2 = ((Response)object).body();
                object2 = ((ResponseBody)object2).contentType();
                object = ((Response)object).newBuilder();
                object2 = ResponseBody.create((MediaType)object2, (String)((Object)clazz));
                object = ((Response$Builder)object).body((ResponseBody)object2);
                object = ((Response$Builder)object).build();
                this.mResponse = object;
                object = GatewayUtils.L;
                object2 = new StringBuilder();
                String string2 = "responseString:";
                ((StringBuilder)object2).append(string2);
                ((StringBuilder)object2).append((String)((Object)clazz));
                object2 = ((StringBuilder)object2).toString();
                ((ObjectLogUtils)object).d(object2);
                object = GatewayResponse.class;
                object = com.transsion.json.b.a((String)((Object)clazz), object);
                object = (GatewayResponse)object;
                clazz = "GW.4410";
                object2 = ((GatewayResponse)object).errorCode;
                boolean bl2 = ((String)((Object)clazz)).equals(object2);
                if (!bl2) break block29;
                clazz = GatewayUtils.L;
                object2 = "verify sign failed, retrying update time";
                ((ObjectLogUtils)((Object)clazz)).d(object2);
                object = ((GatewayResponse)object).errorMsg;
                object = a.a((String)object);
                clazz = TimeBean.class;
                object = com.transsion.json.b.a((String)object, clazz);
                object = (TimeBean)object;
                try {
                    return ((TimeBean)object).time;
                }
                catch (Exception exception) {
                    clazz = GatewayUtils.L;
                    ((ObjectLogUtils)((Object)clazz)).e(exception);
                }
            }
        }
        return l8;
    }

    private RequestBody gzip(RequestBody requestBody) {
        GatewayInterceptor$1 gatewayInterceptor$1 = new GatewayInterceptor$1(this, requestBody);
        return gatewayInterceptor$1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void recordRequest(Request object, com.transsion.api.gateway.analytics.a a9) {
        long l11;
        long l8;
        long l9;
        int n8;
        block8: {
            String string2;
            block7: {
                if (object == null) return;
                Object object3 = ((Request)object).url().toString();
                n8 = TextUtils.isEmpty((CharSequence)object3);
                if (n8 != 0) {
                    return;
                }
                a9.d = n8 = 1;
                object3 = ((Request)object).url().host();
                a9.f = object3;
                object3 = ((Request)object).url().toString();
                a9.h = object3;
                object3 = ((Request)object).url().host();
                a9.i = object3;
                object3 = ((Request)object).url().uri().getPath();
                a9.g = object3;
                object3 = ((Request)object).body();
                if (object3 == null) {
                    long l10;
                    GatewayUtils.L.d("recordRequest, request body is null");
                    a9.e = l10 = (long)((Request)object).url().toString().getBytes().length;
                    return;
                }
                l9 = 0L;
                try {
                    l8 = ((RequestBody)object3).contentLength();
                }
                catch (IOException iOException) {
                    l8 = l9;
                    break block7;
                }
                try {
                    object3 = GatewayUtils.L;
                    CharSequence object2 = new StringBuilder();
                    String string3 = "recordRequest, request length is ";
                    object2.append(string3);
                    object2.append(l8);
                    object2 = object2.toString();
                    ((ObjectLogUtils)object3).d(object2);
                    break block8;
                }
                catch (IOException iOException) {}
            }
            ObjectLogUtils objectLogUtils = GatewayUtils.L;
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "recordRequest exception: ";
            stringBuilder.append(string4);
            string2 = string2.toString();
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            objectLogUtils.d(string2);
        }
        n8 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (n8 > 0) {
            a9.e = l8;
            return;
        }
        object = ((Request)object).url().toString().getBytes();
        int n9 = ((Object)object).length;
        a9.e = l11 = (long)n9;
    }

    private void recordResponse(Response response, com.transsion.api.gateway.analytics.a a9) {
        int n8;
        if (response == null) {
            return;
        }
        a9.k = n8 = response.code();
        boolean bl = response.isSuccessful();
        if (!bl) {
            return;
        }
        this.setRequestResult("success", a9);
    }

    private void setRequestResult(String string2, com.transsion.api.gateway.analytics.a a9) {
    }

    public Response intercept(Interceptor$Chain object) {
        long l8;
        Object object2 = "request fail, duration\uff1a";
        int n8 = GateWaySdk.getIsInited();
        if (n8 == 0) {
            object2 = object.request();
            return object.proceed((Request)object2);
        }
        this.startNs = l8 = System.currentTimeMillis();
        n8 = 0;
        Object object3 = null;
        this.isReadResponse = false;
        Object object4 = GatewayUtils.L;
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append(" request start time\uff1a");
        long l9 = this.startNs;
        ((StringBuilder)object5).append(l9);
        object5 = ((StringBuilder)object5).toString();
        ((ObjectLogUtils)object4).d(object5);
        object4 = new com.transsion.api.gateway.analytics.a();
        object5 = object.request();
        this.recordRequest((Request)object5, (com.transsion.api.gateway.analytics.a)object4);
        object5 = ((com.transsion.api.gateway.analytics.a)object4).f;
        CharSequence charSequence = ((com.transsion.api.gateway.analytics.a)object4).g;
        boolean bl = GatewayUtils.canUseGateWay((String)object5, (String)charSequence);
        if (!bl) {
            object5 = GatewayUtils.L;
            charSequence = new StringBuilder();
            String string2 = "transparent request\uff1a";
            ((StringBuilder)charSequence).append(string2);
            long l10 = this.startNs;
            ((StringBuilder)charSequence).append(l10);
            charSequence = ((StringBuilder)charSequence).toString();
            ((ObjectLogUtils)object5).d(charSequence);
            object5 = object.request();
            object5 = this.doGzipOrSign((Request)object5);
            try {
                object5 = object.proceed((Request)object5);
            }
            catch (IOException iOException) {
                GatewayUtils.L.e(iOException);
                object3 = ((Object)iOException).toString();
                this.setRequestResult((String)object3, (com.transsion.api.gateway.analytics.a)object4);
                object3 = GatewayUtils.L;
                object4 = new StringBuilder();
                ((StringBuilder)object4).append((String)object2);
                long l11 = System.currentTimeMillis();
                l10 = this.startNs;
                ((StringBuilder)object4).append(l11 -= l10);
                object2 = ((StringBuilder)object4).toString();
                ((ObjectLogUtils)object3).d(object2);
                throw iOException;
            }
            l9 = System.currentTimeMillis();
            long l12 = this.getTimeOffset((Response)object5);
            long l13 = 0L;
            long l14 = l12 == l13 ? 0 : (l12 < l13 ? -1 : 1);
            if (l14 > 0) {
                this.isReadResponse = false;
                n8 = 0;
                this.mResponse = null;
                object3 = SafeStringUtils.getInstance(ContextUtils.getContext());
                l13 = System.currentTimeMillis();
                object5 = "time_offset";
                ((SafeStringUtils)object3).saveLong((String)object5, l12 -= l13);
                try {
                    object3 = object.request();
                }
                catch (IOException iOException) {
                    GatewayUtils.L.e(iOException);
                    object3 = ((Object)iOException).toString();
                    this.setRequestResult((String)object3, (com.transsion.api.gateway.analytics.a)object4);
                    object3 = GatewayUtils.L;
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append((String)object2);
                    long l15 = System.currentTimeMillis();
                    l10 = this.startNs;
                    ((StringBuilder)object4).append(l15 -= l10);
                    object2 = ((StringBuilder)object4).toString();
                    ((ObjectLogUtils)object3).d(object2);
                    throw iOException;
                }
                object3 = this.doGzipOrSign((Request)object3);
                object5 = object.proceed((Request)object3);
                object = GatewayUtils.L;
                object2 = new StringBuilder();
                object3 = "retry for timeoffset duration\uff1a";
                ((StringBuilder)object2).append((String)object3);
                l12 = System.currentTimeMillis() - l9;
                ((StringBuilder)object2).append(l12);
                object2 = ((StringBuilder)object2).toString();
                ((ObjectLogUtils)object).d(object2);
            }
            this.recordResponse((Response)object5, (com.transsion.api.gateway.analytics.a)object4);
            int n9 = ((com.transsion.api.gateway.analytics.a)object4).k;
            int n10 = 200;
            if (n9 == n10) {
                object = GatewayUtils.L;
                object2 = new StringBuilder();
                object3 = " request success, duration\uff1a";
                ((StringBuilder)object2).append((String)object3);
                l8 = System.currentTimeMillis();
                l9 = this.startNs;
                ((StringBuilder)object2).append(l8 -= l9);
                object2 = ((StringBuilder)object2).toString();
                ((ObjectLogUtils)object).d(object2);
            } else {
                object = GatewayUtils.L;
                object2 = new StringBuilder();
                object3 = " request fail, code:  ";
                ((StringBuilder)object2).append((String)object3);
                n8 = ((com.transsion.api.gateway.analytics.a)object4).k;
                ((StringBuilder)object2).append(n8);
                object2 = ((StringBuilder)object2).toString();
                ((ObjectLogUtils)object).d(object2);
            }
            n9 = this.isReadResponse ? 1 : 0;
            if (n9 != 0 && (object = this.mResponse) != null) {
                return object;
            }
            return object5;
        }
        return this.doGatewayJob((Interceptor$Chain)object, (com.transsion.api.gateway.analytics.a)object4);
    }
}

