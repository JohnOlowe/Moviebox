package com.transsion.subtitle.helper;

import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.o;
import com.cloud.config.utils.ConstantsKt;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.google.firebase.perf.metrics.h;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.transsion.subtitle.bean.OpenSubtitleResponse;
import hj.i;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg.a;
import pc.e;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f67038a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f67039b = {37, 79, 19, 106, 49, 88};

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f67040c = LazyKt.b(new c());

    private d() {
    }

    private final List b(String str) {
        byte[] decode = Base64.decode(StringsKt.n1(str).toString(), 11);
        Intrinsics.e(decode);
        if (decode.length == 0) {
            return null;
        }
        int length = decode.length;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            byte[] bArr2 = f67039b;
            bArr[i11] = (byte) (bArr2[i11 % bArr2.length] ^ decode[i11]);
        }
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.g(charset, "UTF_8");
        List S0 = StringsKt.S0(new String(bArr, charset), new String[]{"#@!@#"}, false, 3, 2, (Object) null);
        if (S0.size() == 3) {
            return S0;
        }
        return null;
    }

    private final String c(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 3588) {
            if (hashCode != 3886) {
                if (hashCode == 100341365 && str.equals("in_id")) {
                    return "id";
                }
                return str;
            } else if (!str.equals("zh")) {
                return str;
            } else {
                return "zh-cn";
            }
        } else if (!str.equals("pt")) {
            return str;
        } else {
            return "pt-pt";
        }
    }

    private final b e() {
        return (b) f67040c.getValue();
    }

    private final String f(InputStream inputStream) {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            char[] cArr = new char[512];
            StringBuffer stringBuffer = new StringBuffer();
            Ref.IntRef intRef = new Ref.IntRef();
            while (true) {
                int read = inputStreamReader.read(cArr);
                intRef.element = read;
                if (read == -1) {
                    break;
                }
                stringBuffer.append(cArr, 0, read);
            }
            String stringBuffer2 = stringBuffer.toString();
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
            return stringBuffer2;
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            try {
                inputStream.close();
                return null;
            } catch (Exception unused2) {
                return null;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
            inputStream.close();
            return null;
        } catch (Throwable th2) {
            try {
                inputStream.close();
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00da, code lost:
        if (r0 == null) goto L_0x00dc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.transsion.subtitle.helper.b i() {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch:{ all -> 0x0028 }
            sm.f$a r3 = sm.f.f2508c     // Catch:{ all -> 0x0028 }
            sm.f r3 = r3.a()     // Catch:{ all -> 0x0028 }
            java.lang.String r4 = "sa_st_rq_v2"
            com.transsion.mb.config.manager.ConfigBean r3 = r3.c(r4, r1)     // Catch:{ all -> 0x0028 }
            if (r3 == 0) goto L_0x002a
            java.lang.String r3 = r3.getValue()     // Catch:{ all -> 0x0028 }
            if (r3 == 0) goto L_0x002a
            boolean r4 = kotlin.text.StringsKt.q0(r3)     // Catch:{ all -> 0x0028 }
            if (r4 != 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r3 = r2
        L_0x0021:
            if (r3 == 0) goto L_0x002a
            java.util.List r3 = r10.b(r3)     // Catch:{ all -> 0x0028 }
            goto L_0x002b
        L_0x0028:
            r3 = move-exception
            goto L_0x0030
        L_0x002a:
            r3 = r2
        L_0x002b:
            java.lang.Object r3 = kotlin.Result.m1constructorimpl(r3)     // Catch:{ all -> 0x0028 }
            goto L_0x003a
        L_0x0030:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.a(r3)
            java.lang.Object r3 = kotlin.Result.m1constructorimpl(r3)
        L_0x003a:
            java.lang.Throwable r4 = kotlin.Result.m4exceptionOrNullimpl(r3)
            if (r4 == 0) goto L_0x0060
            lg.a$a r5 = lg.a.f27369a
            com.transsion.baselib.report.a r6 = com.transsion.baselib.report.a.f52567a
            java.lang.String r6 = r6.a()
            java.lang.String r4 = r4.getMessage()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "load subtitle request config failed: "
            r7.append(r8)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r5.x(r6, r4, r1)
        L_0x0060:
            boolean r4 = kotlin.Result.m7isFailureimpl(r3)
            if (r4 == 0) goto L_0x0067
            r3 = r2
        L_0x0067:
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L_0x0084
            java.lang.Object r4 = kotlin.collections.CollectionsKt.l0(r3, r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x0084
            java.lang.CharSequence r4 = kotlin.text.StringsKt.n1(r4)
            java.lang.String r4 = r4.toString()
            if (r4 == 0) goto L_0x0084
            int r5 = r4.length()
            if (r5 <= 0) goto L_0x0084
            goto L_0x0085
        L_0x0084:
            r4 = r2
        L_0x0085:
            if (r3 == 0) goto L_0x00a0
            java.lang.Object r5 = kotlin.collections.CollectionsKt.l0(r3, r1)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L_0x00a0
            java.lang.CharSequence r5 = kotlin.text.StringsKt.n1(r5)
            java.lang.String r5 = r5.toString()
            if (r5 == 0) goto L_0x00a0
            int r6 = r5.length()
            if (r6 <= 0) goto L_0x00a0
            goto L_0x00a1
        L_0x00a0:
            r5 = r2
        L_0x00a1:
            if (r3 == 0) goto L_0x00bd
            r6 = 2
            java.lang.Object r6 = kotlin.collections.CollectionsKt.l0(r3, r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x00bd
            java.lang.CharSequence r6 = kotlin.text.StringsKt.n1(r6)
            java.lang.String r6 = r6.toString()
            if (r6 == 0) goto L_0x00bd
            int r7 = r6.length()
            if (r7 <= 0) goto L_0x00bd
            r2 = r6
        L_0x00bd:
            if (r4 == 0) goto L_0x00dc
            char[] r6 = new char[r1]
            r7 = 47
            r6[r0] = r7
            java.lang.String r0 = kotlin.text.StringsKt.r1(r4, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r0)
            java.lang.String r0 = "/"
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            if (r0 != 0) goto L_0x00de
        L_0x00dc:
            java.lang.String r0 = "https://api.opensubtitles.com/api/v1/"
        L_0x00de:
            if (r5 != 0) goto L_0x00e3
            java.lang.String r6 = "ZRN9QpqcTxje5UH3bV1RuugwitxkqB53"
            goto L_0x00e4
        L_0x00e3:
            r6 = r5
        L_0x00e4:
            if (r2 != 0) goto L_0x00e9
            java.lang.String r7 = "player2024"
            goto L_0x00ea
        L_0x00e9:
            r7 = r2
        L_0x00ea:
            com.transsion.subtitle.helper.b r8 = new com.transsion.subtitle.helper.b
            r8.<init>(r0, r6, r7)
            lg.a$a r0 = lg.a.f27369a
            com.transsion.baselib.report.a r6 = com.transsion.baselib.report.a.f52567a
            java.lang.String r6 = r6.a()
            java.lang.String r7 = "remote"
            java.lang.String r9 = "default"
            if (r3 != 0) goto L_0x00ff
            r3 = r9
            goto L_0x0100
        L_0x00ff:
            r3 = r7
        L_0x0100:
            if (r4 != 0) goto L_0x0104
            r4 = r9
            goto L_0x0105
        L_0x0104:
            r4 = r7
        L_0x0105:
            if (r5 != 0) goto L_0x0109
            r5 = r9
            goto L_0x010a
        L_0x0109:
            r5 = r7
        L_0x010a:
            if (r2 != 0) goto L_0x010d
            r7 = r9
        L_0x010d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r9 = "opsubtitle request config source: payload="
            r2.append(r9)
            r2.append(r3)
            java.lang.String r3 = ", host="
            r2.append(r3)
            r2.append(r4)
            java.lang.String r3 = ", apiKey="
            r2.append(r3)
            r2.append(r5)
            java.lang.String r3 = ", ua="
            r2.append(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r0.c(r6, r2, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.helper.d.i():com.transsion.subtitle.helper.b");
    }

    /* access modifiers changed from: private */
    public static final b k() {
        return f67038a.i();
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a2 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String d(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "lan"
            kotlin.jvm.internal.Intrinsics.h(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case 3121: goto L_0x009a;
                case 3148: goto L_0x008e;
                case 3241: goto L_0x0082;
                case 3276: goto L_0x0076;
                case 3329: goto L_0x006a;
                case 3355: goto L_0x005e;
                case 3651: goto L_0x0052;
                case 3684: goto L_0x0046;
                case 3741: goto L_0x0038;
                case 101385: goto L_0x002a;
                case 106936941: goto L_0x001c;
                case 115814250: goto L_0x000e;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x00a2
        L_0x000e:
            java.lang.String r0 = "zh-cn"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0018
            goto L_0x00a2
        L_0x0018:
            java.lang.String r2 = "中文(简体)"
            goto L_0x00a7
        L_0x001c:
            java.lang.String r0 = "pt-pt"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0026
            goto L_0x00a2
        L_0x0026:
            java.lang.String r2 = "Português"
            goto L_0x00a7
        L_0x002a:
            java.lang.String r0 = "fil"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0034
            goto L_0x00a2
        L_0x0034:
            java.lang.String r2 = "Filipino"
            goto L_0x00a7
        L_0x0038:
            java.lang.String r0 = "ur"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0042
            goto L_0x00a2
        L_0x0042:
            java.lang.String r2 = "اردو"
            goto L_0x00a7
        L_0x0046:
            java.lang.String r0 = "sw"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x004f
            goto L_0x00a2
        L_0x004f:
            java.lang.String r2 = "Swahili"
            goto L_0x00a7
        L_0x0052:
            java.lang.String r0 = "ru"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005b
            goto L_0x00a2
        L_0x005b:
            java.lang.String r2 = "Русский"
            goto L_0x00a7
        L_0x005e:
            java.lang.String r0 = "id"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0067
            goto L_0x00a2
        L_0x0067:
            java.lang.String r2 = "Indonesia"
            goto L_0x00a7
        L_0x006a:
            java.lang.String r0 = "hi"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0073
            goto L_0x00a2
        L_0x0073:
            java.lang.String r2 = "हिन्दी"
            goto L_0x00a7
        L_0x0076:
            java.lang.String r0 = "fr"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x007f
            goto L_0x00a2
        L_0x007f:
            java.lang.String r2 = "Français"
            goto L_0x00a7
        L_0x0082:
            java.lang.String r0 = "en"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x008b
            goto L_0x00a2
        L_0x008b:
            java.lang.String r2 = "English"
            goto L_0x00a7
        L_0x008e:
            java.lang.String r0 = "bn"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0097
            goto L_0x00a2
        L_0x0097:
            java.lang.String r2 = "বাংলা"
            goto L_0x00a7
        L_0x009a:
            java.lang.String r0 = "ar"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00a5
        L_0x00a2:
            java.lang.String r2 = ""
            goto L_0x00a7
        L_0x00a5:
            java.lang.String r2 = "عربي"
        L_0x00a7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.helper.d.d(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00e3, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        kotlin.io.CloseableKt.a(r12, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00e7, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            java.lang.String r12 = "application/json"
            java.lang.String r0 = " "
            com.transsion.subtitle.helper.b r1 = r10.e()
            java.lang.String r2 = r1.b()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = "download"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 0
            r4 = 1
            lg.a$a r5 = lg.a.f27369a     // Catch:{ all -> 0x00cb }
            com.transsion.baselib.report.a r6 = com.transsion.baselib.report.a.f52567a     // Catch:{ all -> 0x00cb }
            java.lang.String r7 = r6.a()     // Catch:{ all -> 0x00cb }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x00cb }
            r8.<init>()     // Catch:{ all -> 0x00cb }
            java.lang.String r9 = "Subtitle new api download info start:"
            r8.append(r9)     // Catch:{ all -> 0x00cb }
            r8.append(r11)     // Catch:{ all -> 0x00cb }
            r8.append(r0)     // Catch:{ all -> 0x00cb }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x00cb }
            r5.x(r7, r8, r4)     // Catch:{ all -> 0x00cb }
            java.net.URL r7 = new java.net.URL     // Catch:{ all -> 0x00cb }
            r7.<init>(r2)     // Catch:{ all -> 0x00cb }
            java.net.URLConnection r7 = r7.openConnection()     // Catch:{ all -> 0x00cb }
            java.lang.Object r7 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r7)     // Catch:{ all -> 0x00cb }
            java.net.URLConnection r7 = (java.net.URLConnection) r7     // Catch:{ all -> 0x00cb }
            java.lang.String r8 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            kotlin.jvm.internal.Intrinsics.f(r7, r8)     // Catch:{ all -> 0x00cb }
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch:{ all -> 0x00cb }
            r8 = 15000(0x3a98, float:2.102E-41)
            r7.setConnectTimeout(r8)     // Catch:{ all -> 0x00cb }
            r7.setReadTimeout(r8)     // Catch:{ all -> 0x00cb }
            java.lang.String r8 = "POST"
            r7.setRequestMethod(r8)     // Catch:{ all -> 0x00cb }
            java.lang.String r8 = "User-Agent"
            java.lang.String r9 = r1.c()     // Catch:{ all -> 0x00cb }
            r7.setRequestProperty(r8, r9)     // Catch:{ all -> 0x00cb }
            java.lang.String r8 = "Api-Key"
            java.lang.String r1 = r1.a()     // Catch:{ all -> 0x00cb }
            r7.setRequestProperty(r8, r1)     // Catch:{ all -> 0x00cb }
            java.lang.String r1 = "Content-Type"
            r7.setRequestProperty(r1, r12)     // Catch:{ all -> 0x00cb }
            java.lang.String r1 = "Accept"
            r7.setRequestProperty(r1, r12)     // Catch:{ all -> 0x00cb }
            r7.getDoOutput()     // Catch:{ all -> 0x00cb }
            java.io.OutputStream r12 = r7.getOutputStream()     // Catch:{ all -> 0x00cb }
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00e1 }
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ all -> 0x00e1 }
            r1.<init>(r12, r8)     // Catch:{ all -> 0x00e1 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e1 }
            r8.<init>()     // Catch:{ all -> 0x00e1 }
            java.lang.String r9 = "{\"file_id\":"
            r8.append(r9)     // Catch:{ all -> 0x00e1 }
            r8.append(r11)     // Catch:{ all -> 0x00e1 }
            java.lang.String r11 = "}"
            r8.append(r11)     // Catch:{ all -> 0x00e1 }
            java.lang.String r11 = r8.toString()     // Catch:{ all -> 0x00e1 }
            r1.write(r11)     // Catch:{ all -> 0x00e1 }
            r1.flush()     // Catch:{ all -> 0x00e1 }
            kotlin.Unit r11 = kotlin.Unit.f74408a     // Catch:{ all -> 0x00e1 }
            kotlin.io.CloseableKt.a(r12, r3)     // Catch:{ all -> 0x00cb }
            java.io.InputStream r11 = r7.getInputStream()     // Catch:{ all -> 0x00cb }
            java.lang.String r12 = "getInputStream(...)"
            kotlin.jvm.internal.Intrinsics.g(r11, r12)     // Catch:{ all -> 0x00cb }
            int r12 = r7.getResponseCode()     // Catch:{ all -> 0x00cb }
            r1 = 200(0xc8, float:2.8E-43)
            if (r12 != r1) goto L_0x00cd
            java.lang.String r12 = r6.a()     // Catch:{ all -> 0x00cb }
            java.lang.String r1 = "Subtitle new api, download info success "
            r5.c(r12, r1, r4)     // Catch:{ all -> 0x00cb }
            java.lang.String r11 = r10.f(r11)     // Catch:{ all -> 0x00cb }
            goto L_0x00d7
        L_0x00cb:
            r11 = move-exception
            goto L_0x00e8
        L_0x00cd:
            java.lang.String r11 = r6.a()     // Catch:{ all -> 0x00cb }
            java.lang.String r12 = "Subtitle new api download info fail "
            r5.x(r11, r12, r4)     // Catch:{ all -> 0x00cb }
            r11 = r3
        L_0x00d7:
            java.lang.Class<com.transsion.subtitle.bean.OpenSubtitleDownloadInfo> r12 = com.transsion.subtitle.bean.OpenSubtitleDownloadInfo.class
            java.lang.Object r11 = com.blankj.utilcode.util.o.d(r11, r12)     // Catch:{ all -> 0x00cb }
            com.transsion.subtitle.bean.OpenSubtitleDownloadInfo r11 = (com.transsion.subtitle.bean.OpenSubtitleDownloadInfo) r11     // Catch:{ all -> 0x00cb }
            r3 = r11
            goto L_0x013a
        L_0x00e1:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x00e3 }
        L_0x00e3:
            r1 = move-exception
            kotlin.io.CloseableKt.a(r12, r11)     // Catch:{ all -> 0x00cb }
            throw r1     // Catch:{ all -> 0x00cb }
        L_0x00e8:
            pc.e r12 = pc.e.c()
            java.lang.String r1 = "GET"
            com.google.firebase.perf.metrics.h r12 = r12.e(r2, r1)
            java.lang.String r1 = "newHttpMetric(...)"
            kotlin.jvm.internal.Intrinsics.g(r12, r1)
            boolean r1 = r11 instanceof javax.net.ssl.SSLHandshakeException
            if (r1 == 0) goto L_0x00fe
            r1 = 87
            goto L_0x0115
        L_0x00fe:
            boolean r1 = r11 instanceof java.net.ProtocolException
            if (r1 == 0) goto L_0x0105
            r1 = 86
            goto L_0x0115
        L_0x0105:
            boolean r1 = r11 instanceof java.io.IOException
            if (r1 == 0) goto L_0x010c
            r1 = 88
            goto L_0x0115
        L_0x010c:
            boolean r1 = r11 instanceof java.util.concurrent.TimeoutException
            if (r1 == 0) goto L_0x0113
            r1 = 85
            goto L_0x0115
        L_0x0113:
            r1 = 89
        L_0x0115:
            r12.a(r1)
            r11.printStackTrace()
            lg.a$a r12 = lg.a.f27369a
            com.transsion.baselib.report.a r1 = com.transsion.baselib.report.a.f52567a
            java.lang.String r1 = r1.a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Subtitle new api download info fail: "
            r2.append(r5)
            r2.append(r11)
            r2.append(r0)
            java.lang.String r11 = r2.toString()
            r12.c(r1, r11, r4)
        L_0x013a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.helper.d.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object h(String str, String str2, Integer num, Integer num2, Continuation continuation) {
        String str3;
        int i11;
        String str4;
        Collection data;
        String str5 = "";
        String lowerCase = new Regex("[\\\\/:#*?\"<>|&,]").replace((CharSequence) str, str5).toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        String c11 = c(str2);
        b e11 = e();
        if (num == null && num2 == null) {
            str3 = e11.b() + "subtitles?query=" + lowerCase + "&languages=" + c11;
        } else {
            str3 = e11.b() + "subtitles?query=" + lowerCase + "&languages=" + c11 + "&season_number=" + num + "&episode_number=" + num2;
        }
        try {
            a.C0299a aVar = a.f27369a;
            com.transsion.baselib.report.a aVar2 = com.transsion.baselib.report.a.f52567a;
            aVar.c(aVar2.a(), "new api getSubtitleInfo url:" + str3, true);
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str3).openConnection());
            Intrinsics.f(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
            httpURLConnection.setReadTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("User-Agent", e11.c());
            httpURLConnection.setRequestProperty("Api-Key", e11.a());
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            Intrinsics.g(inputStream, "getInputStream(...)");
            if (httpURLConnection.getResponseCode() == 200) {
                aVar.c(aVar2.a(), "Subtitle new api success ", true);
                str4 = f(inputStream);
            } else {
                aVar.x(aVar2.a(), "Subtitle new api fail ", true);
                str4 = null;
            }
            OpenSubtitleResponse openSubtitleResponse = (OpenSubtitleResponse) o.d(str4, OpenSubtitleResponse.class);
            if (!(openSubtitleResponse == null || (data = openSubtitleResponse.getData()) == null)) {
                if (!data.isEmpty()) {
                    return CollectionsKt.U0(openSubtitleResponse.getData());
                }
            }
            j(3, ConstantsKt.ERROR_1000_MESSAGE);
            return null;
        } catch (Throwable th2) {
            String message = th2.getMessage();
            if (message != null) {
                str5 = message;
            }
            j(3, str5);
            th2.printStackTrace();
            h e12 = e.c().e(str3, "GET");
            Intrinsics.g(e12, "newHttpMetric(...)");
            if (th2 instanceof SSLHandshakeException) {
                i11 = 87;
            } else if (th2 instanceof ProtocolException) {
                i11 = 86;
            } else if (th2 instanceof IOException) {
                i11 = 88;
            } else {
                i11 = th2 instanceof TimeoutException ? 85 : 89;
            }
            e12.a(i11);
            a.f27369a.i(com.transsion.baselib.report.a.f52567a.a(), "new api getSubtitleInfo FAIL :" + th2, true);
            return null;
        }
    }

    public final void j(int i11, String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        HashMap hashMap = new HashMap();
        hashMap.put("from", String.valueOf(i11));
        hashMap.put(OfflineConstantsKt.TRACK_KEY_PRE_ERROR_MSG, str);
        i.f61672a.s("subtitle_search", "app_perf", hashMap);
    }
}
