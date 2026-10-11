package com.transsion.api.gateway.interceptor;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.api.gateway.GateWaySdk;
import com.transsion.api.gateway.analytics.a;
import com.transsion.api.gateway.bean.GatewayResponse;
import com.transsion.api.gateway.bean.GatewayStrategy;
import com.transsion.api.gateway.bean.TimeBean;
import com.transsion.api.gateway.config.b;
import com.transsion.api.gateway.dns.GateWayDns;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;
import okio.Sink;

/* compiled from: source */
public class GatewayInterceptor implements Interceptor {
    public boolean isReadResponse = false;
    public Response mResponse = null;
    public long startNs;

    private Request changeRequestUrl(Interceptor.Chain chain, GatewayStrategy gatewayStrategy, a aVar) {
        Request request = chain.request();
        if (gatewayStrategy == null) {
            return request;
        }
        HttpUrl build = request.url().newBuilder().host(GateWaySdk.getHost()).build();
        if (gatewayStrategy.isUseOriginHost() && !TextUtils.isEmpty(aVar.f1551i)) {
            build = build.newBuilder().host(aVar.f1551i).build();
        }
        aVar.f1545c = gatewayStrategy.isNoDns();
        Request.Builder newBuilder = request.newBuilder().url(build).build().newBuilder();
        if (!gatewayStrategy.isUseOriginHost() && !TextUtils.isEmpty(aVar.f1551i)) {
            newBuilder.addHeader(HttpHeaders.HOST, aVar.f1551i + ":443");
            GateWayDns.getInstance().setIsUseGatewayDns(gatewayStrategy.isNoDns());
        }
        return newBuilder.build();
    }

    private Response doGatewayJob(Interceptor.Chain chain, a aVar) throws IOException {
        Response response;
        ObjectLogUtils objectLogUtils = GatewayUtils.L;
        objectLogUtils.d(" gateway request：" + this.startNs);
        List list = b.a().f1576a.f1564k;
        int i11 = 0;
        aVar.f1548f = changeRequestUrl(chain, (GatewayStrategy) list.get(0), aVar).url().host();
        try {
            response = chain.proceed(doGzipOrSign(chain.request()));
        } catch (IOException e11) {
            ObjectLogUtils objectLogUtils2 = GatewayUtils.L;
            objectLogUtils2.e("request fail, reason:" + e11);
            if (list.size() > 1) {
                response = null;
            } else {
                setRequestResult(e11.toString(), aVar);
                throw e11;
            }
        }
        long timeOffset = getTimeOffset(response);
        if (timeOffset > 0) {
            SafeStringUtils.getInstance(ContextUtils.getContext()).saveLong("time_offset", timeOffset - System.currentTimeMillis());
            try {
                response = chain.proceed(doGzipOrSign(chain.request()));
            } catch (Exception e12) {
                if (list.size() <= 1) {
                    setRequestResult(e12.toString(), aVar);
                    throw e12;
                }
            }
        }
        while (response == null && i11 < list.size() - 1) {
            i11++;
            Request changeRequestUrl = changeRequestUrl(chain, (GatewayStrategy) list.get(i11), aVar);
            aVar.f1552j = i11;
            try {
                response = chain.proceed(doGzipOrSign(changeRequestUrl));
            } catch (IOException e13) {
                GatewayUtils.L.d("gateway request fail  ");
                ObjectLogUtils objectLogUtils3 = GatewayUtils.L;
                objectLogUtils3.d("gateway request count: " + i11 + "reason" + e13.toString() + "duration" + (System.currentTimeMillis() - this.startNs));
                if (i11 >= list.size() - 1) {
                    ObjectLogUtils objectLogUtils4 = GatewayUtils.L;
                    objectLogUtils4.d("gateway request count: : " + i11 + "reason" + e13.toString());
                    setRequestResult(e13.toString(), aVar);
                    throw e13;
                }
            }
        }
        recordResponse(response, aVar);
        ObjectLogUtils objectLogUtils5 = GatewayUtils.L;
        objectLogUtils5.d(" gateway request success, duration：" + (System.currentTimeMillis() - this.startNs) + "gateway retry count" + i11);
        return response;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x023b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private okhttp3.Request doGzipOrSign(okhttp3.Request r20) {
        /*
            r19 = this;
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r1 = "do sign"
            r0.d(r1)
            okhttp3.Request$Builder r1 = r20.newBuilder()
            android.content.Context r0 = com.transsion.api.gateway.utils.ContextUtils.getContext()
            com.transsion.api.gateway.utils.SafeStringUtils r0 = com.transsion.api.gateway.utils.SafeStringUtils.getInstance(r0)
            java.lang.String r2 = "time_offset"
            long r2 = r0.getLong(r2)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 + r2
            java.lang.String r0 = com.transsion.api.gateway.GateWaySdk.getSecret()
            com.transsion.api.gateway.sercurity.a r2 = new com.transsion.api.gateway.sercurity.a
            r2.<init>(r0)
            com.transsion.api.gateway.sercurity.c r3 = new com.transsion.api.gateway.sercurity.c
            r3.<init>(r2)
            okhttp3.Request r2 = r1.build()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            okhttp3.Headers r0 = r2.headers()
            java.lang.String r7 = "accept"
            java.lang.String r7 = r0.get(r7)
            okhttp3.Headers r0 = r2.headers()
            java.lang.String r8 = "content-type"
            java.lang.String r0 = r0.get(r8)
            okhttp3.Headers r8 = r2.headers()
            java.lang.String r9 = "content-length"
            java.lang.String r8 = r8.get(r9)
            okhttp3.RequestBody r9 = r2.body()     // Catch:{ Exception -> 0x006b }
            if (r9 == 0) goto L_0x006b
            boolean r9 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x006b }
            if (r9 == 0) goto L_0x006b
            okhttp3.RequestBody r9 = r2.body()     // Catch:{ Exception -> 0x006b }
            okhttp3.MediaType r9 = r9.contentType()     // Catch:{ Exception -> 0x006b }
            java.lang.String r0 = r9.toString()     // Catch:{ Exception -> 0x006b }
        L_0x006b:
            r9 = r0
            okhttp3.RequestBody r0 = r2.body()     // Catch:{ Exception -> 0x0084 }
            if (r0 == 0) goto L_0x0084
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x0084 }
            if (r0 == 0) goto L_0x0084
            okhttp3.RequestBody r0 = r2.body()     // Catch:{ Exception -> 0x0084 }
            long r10 = r0.contentLength()     // Catch:{ Exception -> 0x0084 }
            java.lang.String r8 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x0084 }
        L_0x0084:
            okhttp3.RequestBody r0 = r2.body()
            java.lang.String r10 = ""
            if (r0 == 0) goto L_0x0118
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r11 = "request body is not null"
            r0.d(r11)
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00b2 }
            okhttp3.Request$Builder r0 = r2.newBuilder()     // Catch:{ Exception -> 0x00b2 }
            okhttp3.Request r0 = r0.build()     // Catch:{ Exception -> 0x00b2 }
            okio.Buffer r13 = new okio.Buffer     // Catch:{ Exception -> 0x00b2 }
            r13.<init>()     // Catch:{ Exception -> 0x00b2 }
            okhttp3.RequestBody r14 = r0.body()     // Catch:{ Exception -> 0x00b2 }
            if (r14 == 0) goto L_0x00b5
            okhttp3.RequestBody r0 = r0.body()     // Catch:{ Exception -> 0x00b2 }
            r0.writeTo(r13)     // Catch:{ Exception -> 0x00b2 }
            goto L_0x00b5
        L_0x00b2:
            r0 = move-exception
            r13 = r10
            goto L_0x00fd
        L_0x00b5:
            int r0 = java.lang.Integer.parseInt(r8)     // Catch:{ Exception -> 0x00b2 }
            r14 = 102400(0x19000, float:1.43493E-40)
            if (r0 <= r14) goto L_0x00d6
            okio.Buffer r0 = new okio.Buffer     // Catch:{ Exception -> 0x00b2 }
            r0.<init>()     // Catch:{ Exception -> 0x00b2 }
            r15 = 0
            r17 = 102400(0x19000, double:5.05923E-319)
            r14 = r0
            r13.copyTo((okio.Buffer) r14, (long) r15, (long) r17)     // Catch:{ Exception -> 0x00b2 }
            okio.ByteString r0 = r0.md5()     // Catch:{ Exception -> 0x00b2 }
            java.lang.String r0 = r0.hex()     // Catch:{ Exception -> 0x00b2 }
        L_0x00d4:
            r13 = r0
            goto L_0x00df
        L_0x00d6:
            okio.ByteString r0 = r13.md5()     // Catch:{ Exception -> 0x00b2 }
            java.lang.String r0 = r0.hex()     // Catch:{ Exception -> 0x00b2 }
            goto L_0x00d4
        L_0x00df:
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L     // Catch:{ Exception -> 0x00fc }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00fc }
            r14.<init>()     // Catch:{ Exception -> 0x00fc }
            java.lang.String r15 = "md5 duration"
            r14.append(r15)     // Catch:{ Exception -> 0x00fc }
            long r15 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00fc }
            long r11 = r15 - r11
            r14.append(r11)     // Catch:{ Exception -> 0x00fc }
            java.lang.String r11 = r14.toString()     // Catch:{ Exception -> 0x00fc }
            r0.d(r11)     // Catch:{ Exception -> 0x00fc }
            goto L_0x0120
        L_0x00fc:
            r0 = move-exception
        L_0x00fd:
            com.transsion.api.gateway.utils.ObjectLogUtils r11 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r14 = "generateContent exception"
            r12.append(r14)
            java.lang.String r0 = r0.toString()
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            r11.e(r0)
            goto L_0x0120
        L_0x0118:
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r11 = "request body is null"
            r0.d(r11)
            r13 = r10
        L_0x0120:
            java.lang.String r0 = r2.method()
            java.lang.String r0 = r0.toUpperCase()
            r6.append(r0)
            java.lang.String r0 = "\n"
            r6.append(r0)
            if (r7 != 0) goto L_0x0133
            r7 = r10
        L_0x0133:
            r6.append(r7)
            r6.append(r0)
            if (r9 != 0) goto L_0x013c
            r9 = r10
        L_0x013c:
            r6.append(r9)
            r6.append(r0)
            if (r8 != 0) goto L_0x0145
            r8 = r10
        L_0x0145:
            r6.append(r8)
            r6.append(r0)
            r6.append(r4)
            r6.append(r0)
            boolean r7 = android.text.TextUtils.isEmpty(r13)
            if (r7 == 0) goto L_0x0158
            goto L_0x0159
        L_0x0158:
            r10 = r13
        L_0x0159:
            r6.append(r10)
            r6.append(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            okhttp3.HttpUrl r7 = r2.url()
            java.net.URI r7 = r7.uri()
            java.lang.String r7 = r7.getPath()
            r0.append(r7)
            okhttp3.HttpUrl r7 = r2.url()
            java.net.URI r7 = r7.uri()
            java.lang.String r7 = r7.getQuery()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto L_0x01b9
            okhttp3.HttpUrl r7 = r2.url()
            java.net.URI r7 = r7.uri()
            java.lang.String r7 = r7.getQuery()
            java.lang.String r7 = r3.a(r7)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L_0x01b9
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
        L_0x01b9:
            java.lang.String r0 = r0.toString()
            r6.append(r0)
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r7 = r6.toString()
            r0.d(r7)
            java.lang.String r0 = r6.toString()
            okhttp3.Headers r2 = r2.headers()
            java.lang.String r6 = "x-tr-signature-method"
            java.lang.String r2 = r2.get(r6)
            if (r2 == 0) goto L_0x01e4
            boolean r6 = r2.isEmpty()
            if (r6 != 0) goto L_0x01e4
            com.transsion.api.gateway.sercurity.d r2 = com.transsion.api.gateway.sercurity.d.valueOf(r2)
            goto L_0x01e6
        L_0x01e4:
            com.transsion.api.gateway.sercurity.d r2 = com.transsion.api.gateway.sercurity.d.HmacMD5
        L_0x01e6:
            com.transsion.api.gateway.sercurity.a r3 = r3.f1578a
            java.lang.String r0 = r3.a(r2, r0)
            java.lang.String r2 = "x-tr-signature"
            r1.removeHeader(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            java.lang.String r6 = "|2|"
            r3.append(r6)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r1.addHeader(r2, r3)
            com.transsion.api.gateway.utils.ObjectLogUtils r2 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r7 = "x-tr-signature: "
            r3.append(r7)
            r3.append(r4)
            r3.append(r6)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.d(r0)
            okhttp3.Request r0 = r1.build()
            okhttp3.RequestBody r1 = r20.body()
            if (r1 == 0) goto L_0x0238
            java.lang.String r1 = "Content-Encoding"
            r2 = r20
            java.lang.String r3 = r2.header(r1)
            if (r3 == 0) goto L_0x023b
        L_0x0238:
            r3 = r19
            goto L_0x0270
        L_0x023b:
            okhttp3.HttpUrl r3 = r20.url()
            java.net.URI r3 = r3.uri()
            java.lang.String r3 = r3.getPath()
            java.lang.String r4 = "/gateway/metric/add"
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto L_0x0250
            return r0
        L_0x0250:
            okhttp3.Request$Builder r0 = r0.newBuilder()
            java.lang.String r3 = "gzip"
            okhttp3.Request$Builder r0 = r0.header(r1, r3)
            java.lang.String r1 = r20.method()
            okhttp3.RequestBody r2 = r20.body()
            r3 = r19
            okhttp3.RequestBody r2 = r3.gzip(r2)
            okhttp3.Request$Builder r0 = r0.method(r1, r2)
            okhttp3.Request r0 = r0.build()
        L_0x0270:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.api.gateway.interceptor.GatewayInterceptor.doGzipOrSign(okhttp3.Request):okhttp3.Request");
    }

    private long getTimeOffset(Response response) {
        if (response != null) {
            try {
                if (!response.isSuccessful() && response.body() != null) {
                    if (response.code() == 500) {
                        this.isReadResponse = true;
                        String string = response.body().string();
                        this.mResponse = response.newBuilder().body(ResponseBody.create(response.body().contentType(), string)).build();
                        ObjectLogUtils objectLogUtils = GatewayUtils.L;
                        objectLogUtils.d("responseString:" + string);
                        GatewayResponse gatewayResponse = (GatewayResponse) com.transsion.json.b.a(string, GatewayResponse.class);
                        if ("GW.4410".equals(gatewayResponse.errorCode)) {
                            GatewayUtils.L.d("verify sign failed, retrying update time");
                            return ((TimeBean) com.transsion.json.b.a(com.transsion.api.gateway.dns.a.a(gatewayResponse.errorMsg), TimeBean.class)).time;
                        }
                    }
                }
            } catch (Exception e11) {
                GatewayUtils.L.e(e11);
            }
        }
        return 0;
    }

    private RequestBody gzip(final RequestBody requestBody) {
        return new RequestBody() {
            public MediaType contentType() {
                return requestBody.contentType();
            }

            public void writeTo(BufferedSink bufferedSink) throws IOException {
                BufferedSink buffer = Okio.buffer((Sink) new GzipSink(bufferedSink));
                requestBody.writeTo(buffer);
                buffer.close();
            }
        };
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00a1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void recordRequest(okhttp3.Request r9, com.transsion.api.gateway.analytics.a r10) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x00b1
            okhttp3.HttpUrl r0 = r9.url()
            java.lang.String r0 = r0.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0012
            goto L_0x00b1
        L_0x0012:
            r0 = 1
            r10.f1546d = r0
            okhttp3.HttpUrl r0 = r9.url()
            java.lang.String r0 = r0.host()
            r10.f1548f = r0
            okhttp3.HttpUrl r0 = r9.url()
            java.lang.String r0 = r0.toString()
            r10.f1550h = r0
            okhttp3.HttpUrl r0 = r9.url()
            java.lang.String r0 = r0.host()
            r10.f1551i = r0
            okhttp3.HttpUrl r0 = r9.url()
            java.net.URI r0 = r0.uri()
            java.lang.String r0 = r0.getPath()
            r10.f1549g = r0
            okhttp3.RequestBody r0 = r9.body()
            if (r0 != 0) goto L_0x005f
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.String r1 = "recordRequest, request body is null"
            r0.d(r1)
            okhttp3.HttpUrl r9 = r9.url()
            java.lang.String r9 = r9.toString()
            byte[] r9 = r9.getBytes()
            int r9 = r9.length
            long r0 = (long) r9
            r10.f1547e = r0
            return
        L_0x005f:
            r1 = 0
            long r3 = r0.contentLength()     // Catch:{ IOException -> 0x007e }
            com.transsion.api.gateway.utils.ObjectLogUtils r0 = com.transsion.api.gateway.utils.GatewayUtils.L     // Catch:{ IOException -> 0x007c }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x007c }
            r5.<init>()     // Catch:{ IOException -> 0x007c }
            java.lang.String r6 = "recordRequest, request length is "
            r5.append(r6)     // Catch:{ IOException -> 0x007c }
            r5.append(r3)     // Catch:{ IOException -> 0x007c }
            java.lang.String r5 = r5.toString()     // Catch:{ IOException -> 0x007c }
            r0.d(r5)     // Catch:{ IOException -> 0x007c }
            goto L_0x009a
        L_0x007c:
            r0 = move-exception
            goto L_0x0080
        L_0x007e:
            r0 = move-exception
            r3 = r1
        L_0x0080:
            com.transsion.api.gateway.utils.ObjectLogUtils r5 = com.transsion.api.gateway.utils.GatewayUtils.L
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "recordRequest exception: "
            r6.append(r7)
            java.lang.String r0 = r0.toString()
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r5.d(r0)
        L_0x009a:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a1
            r10.f1547e = r3
            goto L_0x00b1
        L_0x00a1:
            okhttp3.HttpUrl r9 = r9.url()
            java.lang.String r9 = r9.toString()
            byte[] r9 = r9.getBytes()
            int r9 = r9.length
            long r0 = (long) r9
            r10.f1547e = r0
        L_0x00b1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.api.gateway.interceptor.GatewayInterceptor.recordRequest(okhttp3.Request, com.transsion.api.gateway.analytics.a):void");
    }

    private void recordResponse(Response response, a aVar) {
        if (response != null) {
            aVar.f1553k = response.code();
            if (response.isSuccessful()) {
                setRequestResult(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, aVar);
            }
        }
    }

    private void setRequestResult(String str, a aVar) {
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response response;
        if (!GateWaySdk.getIsInited()) {
            return chain.proceed(chain.request());
        }
        this.startNs = System.currentTimeMillis();
        this.isReadResponse = false;
        ObjectLogUtils objectLogUtils = GatewayUtils.L;
        objectLogUtils.d(" request start time：" + this.startNs);
        a aVar = new a();
        recordRequest(chain.request(), aVar);
        if (GatewayUtils.canUseGateWay(aVar.f1548f, aVar.f1549g)) {
            return doGatewayJob(chain, aVar);
        }
        ObjectLogUtils objectLogUtils2 = GatewayUtils.L;
        objectLogUtils2.d("transparent request：" + this.startNs);
        try {
            Response proceed = chain.proceed(doGzipOrSign(chain.request()));
            long currentTimeMillis = System.currentTimeMillis();
            long timeOffset = getTimeOffset(proceed);
            if (timeOffset > 0) {
                this.isReadResponse = false;
                this.mResponse = null;
                SafeStringUtils.getInstance(ContextUtils.getContext()).saveLong("time_offset", timeOffset - System.currentTimeMillis());
                try {
                    proceed = chain.proceed(doGzipOrSign(chain.request()));
                    ObjectLogUtils objectLogUtils3 = GatewayUtils.L;
                    objectLogUtils3.d("retry for timeoffset duration：" + (System.currentTimeMillis() - currentTimeMillis));
                } catch (IOException e11) {
                    GatewayUtils.L.e(e11);
                    setRequestResult(e11.toString(), aVar);
                    ObjectLogUtils objectLogUtils4 = GatewayUtils.L;
                    objectLogUtils4.d("request fail, duration：" + (System.currentTimeMillis() - this.startNs));
                    throw e11;
                }
            }
            recordResponse(proceed, aVar);
            if (aVar.f1553k == 200) {
                ObjectLogUtils objectLogUtils5 = GatewayUtils.L;
                objectLogUtils5.d(" request success, duration：" + (System.currentTimeMillis() - this.startNs));
            } else {
                ObjectLogUtils objectLogUtils6 = GatewayUtils.L;
                objectLogUtils6.d(" request fail, code:  " + aVar.f1553k);
            }
            if (!this.isReadResponse || (response = this.mResponse) == null) {
                return proceed;
            }
            return response;
        } catch (IOException e12) {
            GatewayUtils.L.e(e12);
            setRequestResult(e12.toString(), aVar);
            ObjectLogUtils objectLogUtils7 = GatewayUtils.L;
            objectLogUtils7.d("request fail, duration：" + (System.currentTimeMillis() - this.startNs));
            throw e12;
        }
    }
}
