/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import android.util.Base64;
import com.blankj.utilcode.util.o;
import com.google.firebase.perf.metrics.h;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.transsion.baselib.report.a;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.subtitle.bean.OpenSubtitleResponse;
import com.transsion.subtitle.helper.b;
import com.transsion.subtitle.helper.c;
import hj.i;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg.a$a;
import pc.e;
import sm.f;
import sm.f$a;

public final class d {
    public static final d a;
    private static final byte[] b;
    private static final Lazy c;

    static {
        Object object = new d();
        a = object;
        Object object2 = object = (Object)new byte[6];
        object2[0] = 37;
        object2[1] = 79;
        object2[2] = 19;
        object2[3] = 106;
        object2[4] = 49;
        object2[5] = 88;
        b = (byte[])object;
        object = new c();
        c = LazyKt.b((Function0)object);
    }

    private d() {
    }

    public static /* synthetic */ b a() {
        return d.k();
    }

    private final List b(String object) {
        Object object2;
        Object[] objectArray;
        object = Base64.decode(((Object)StringsKt.n1((CharSequence)object)).toString(), 11);
        Intrinsics.e(object);
        int n8 = ((Object)object).length;
        Object object3 = null;
        if (n8 == 0) {
            return null;
        }
        n8 = ((Object)object).length;
        byte[] byArray = new byte[n8];
        String string2 = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            objectArray = b;
            object2 = objectArray.length;
            object2 = i8 % object2;
            byte by = objectArray[object2];
            object2 = object[i8];
            byArray[i8] = by = (byte)(by ^ object2);
        }
        object = StandardCharsets.UTF_8;
        String string3 = "UTF_8";
        Intrinsics.g(object, string3);
        string2 = new String(byArray, (Charset)object);
        objectArray = new String[]{"#@!@#"};
        int n9 = 2;
        object2 = 0;
        int n10 = 3;
        object = StringsKt.S0(string2, (String[])objectArray, false, n10, n9, null);
        n8 = object.size();
        int n11 = 3;
        if (n8 == n11) {
            object3 = object;
        }
        return object3;
    }

    private final String c(String string2) {
        int n8;
        int n9 = string2.hashCode();
        if (n9 != (n8 = 3588)) {
            n8 = 3886;
            if (n9 != n8) {
                String string3;
                n8 = 100341365;
                if (n9 == n8 && (n9 = (int)(string2.equals(string3 = "in_id") ? 1 : 0)) != 0) {
                    string2 = "id";
                }
            } else {
                String string4 = "zh";
                n9 = string2.equals(string4) ? 1 : 0;
                if (n9 != 0) {
                    string2 = "zh-cn";
                }
            }
        } else {
            String string5 = "pt";
            n9 = string2.equals(string5) ? 1 : 0;
            if (n9 != 0) {
                string2 = "pt-pt";
            }
        }
        return string2;
    }

    private final b e() {
        return (b)c.getValue();
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String f(InputStream inputStream) {
        block13: {
            Object object = "UTF-8";
            Object object2 = new InputStreamReader(inputStream, (String)object);
            int n8 = 512;
            object = new char[n8];
            StringBuffer stringBuffer = new StringBuffer();
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            while (true) {
                int n9;
                ref$IntRef.element = n9 = ((Reader)object2).read((char[])object);
                int n10 = -1;
                if (n9 == n10) break;
                n10 = 0;
                stringBuffer.append((char[])object, 0, n9);
            }
            object2 = stringBuffer.toString();
            try {
                inputStream.close();
                return object2;
            }
            catch (Exception exception) {
                return object2;
            }
            catch (Throwable throwable) {}
            try {
                inputStream.close();
            }
            catch (Exception exception) {
                throw throwable;
            }
            throw throwable;
            catch (IOException iOException) {}
            iOException.printStackTrace();
            break block13;
            catch (UnsupportedEncodingException unsupportedEncodingException) {}
            unsupportedEncodingException.printStackTrace();
        }
        try {
            inputStream.close();
            return null;
        }
        catch (Exception exception) {}
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final b i() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        Object object7;
        boolean bl;
        Object object8;
        block17: {
            block16: {
                int n8;
                int n9;
                int n10;
                boolean bl2;
                block15: {
                    Throwable throwable2;
                    block14: {
                        block13: {
                            block12: {
                                object8 = null;
                                bl = true;
                                object7 = null;
                                try {
                                    object6 = Result.Companion;
                                    object6 = f.c;
                                    object6 = ((f$a)object6).a();
                                    object5 = "sa_st_rq_v2";
                                    object6 = ((f)object6).c((String)object5, bl);
                                    if (object6 == null || (object6 = ((ConfigBean)object6).getValue()) == null) break block12;
                                    bl2 = StringsKt.q0((CharSequence)object6);
                                    if (bl2) {
                                        object6 = null;
                                    }
                                    if (object6 == null) break block12;
                                    object6 = this.b((String)object6);
                                    break block13;
                                }
                                catch (Throwable throwable2) {
                                    break block14;
                                }
                            }
                            object6 = null;
                        }
                        object6 = Result.constructor-impl(object6);
                        break block15;
                    }
                    object5 = Result.Companion;
                    object6 = Result.constructor-impl(ResultKt.a(throwable2));
                }
                object5 = Result.exceptionOrNull-impl(object6);
                if (object5 != null) {
                    object4 = lg.a.a;
                    object3 = com.transsion.baselib.report.a.a.a();
                    object5 = ((Throwable)object5).getMessage();
                    object2 = new StringBuilder();
                    object = "load subtitle request config failed: ";
                    ((StringBuilder)object2).append((String)object);
                    ((StringBuilder)object2).append((String)object5);
                    object5 = ((StringBuilder)object2).toString();
                    ((a$a)object4).x((String)object3, (String)object5, bl);
                }
                if (bl2 = Result.isFailure-impl(object6)) {
                    object6 = null;
                }
                if ((object6 = (List)object6) == null || (object5 = (String)CollectionsKt.l0((List)object6, 0)) == null || (object5 = ((Object)StringsKt.n1((CharSequence)object5)).toString()) == null || (n10 = object5.length()) <= 0) {
                    bl2 = false;
                    object5 = null;
                }
                if (object6 == null || (object4 = (String)CollectionsKt.l0((List)object6, bl ? 1 : 0)) == null || (object4 = ((Object)StringsKt.n1((CharSequence)object4)).toString()) == null || (n9 = object4.length()) <= 0) {
                    n10 = 0;
                    object4 = null;
                }
                if (object6 != null && (object3 = (String)CollectionsKt.l0((List)object6, n9 = 2)) != null && (object3 = ((Object)StringsKt.n1((CharSequence)object3)).toString()) != null && (n8 = object3.length()) > 0) {
                    object7 = object3;
                }
                if (object5 == null) break block16;
                object3 = new char[bl];
                n8 = 47;
                object3[0] = n8;
                object8 = StringsKt.r1((String)object5, (char[])object3);
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object8);
                ((StringBuilder)object3).append("/");
                object8 = ((StringBuilder)object3).toString();
                if (object8 != null) break block17;
            }
            object8 = "https://api.opensubtitles.com/api/v1/";
        }
        object3 = object4 == null ? "ZRN9QpqcTxje5UH3bV1RuugwitxkqB53" : object4;
        object2 = object7 == null ? "player2024" : object7;
        object = new b((String)object8, (String)object3, (String)object2);
        object8 = lg.a.a;
        object3 = com.transsion.baselib.report.a.a.a();
        object2 = "remote";
        String string2 = "default";
        object6 = object6 == null ? string2 : object2;
        object5 = object5 == null ? string2 : object2;
        object4 = object4 == null ? string2 : object2;
        if (object7 == null) {
            object2 = string2;
        }
        object7 = new StringBuilder();
        ((StringBuilder)object7).append("opsubtitle request config source: payload=");
        ((StringBuilder)object7).append((String)object6);
        ((StringBuilder)object7).append(", host=");
        ((StringBuilder)object7).append((String)object5);
        ((StringBuilder)object7).append(", apiKey=");
        ((StringBuilder)object7).append((String)object4);
        ((StringBuilder)object7).append(", ua=");
        ((StringBuilder)object7).append((String)object2);
        object7 = ((StringBuilder)object7).toString();
        ((a$a)object8).c((String)object3, (String)object7, bl);
        return object;
    }

    private static final b k() {
        return a.i();
    }

    public final String d(String string2) {
        block14: {
            block15: {
                String string3 = "lan";
                Intrinsics.h(string2, string3);
                int n8 = string2.hashCode();
                switch (n8) {
                    default: {
                        break;
                    }
                    case 115814250: {
                        string3 = "zh-cn";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "\u4e2d\u6587(\u7b80\u4f53)";
                        break block14;
                    }
                    case 106936941: {
                        string3 = "pt-pt";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "Portugu\u00eas";
                        break block14;
                    }
                    case 101385: {
                        string3 = "fil";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "Filipino";
                        break block14;
                    }
                    case 3741: {
                        string3 = "ur";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "\u0627\u0631\u062f\u0648";
                        break block14;
                    }
                    case 3684: {
                        string3 = "sw";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "Swahili";
                        break block14;
                    }
                    case 3651: {
                        string3 = "ru";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "\u0420\u0443\u0441\u0441\u043a\u0438\u0439";
                        break block14;
                    }
                    case 3355: {
                        string3 = "id";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "Indonesia";
                        break block14;
                    }
                    case 3329: {
                        string3 = "hi";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "\u0939\u093f\u0928\u094d\u0926\u0940";
                        break block14;
                    }
                    case 3276: {
                        string3 = "fr";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "Fran\u00e7ais";
                        break block14;
                    }
                    case 3241: {
                        string3 = "en";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "English";
                        break block14;
                    }
                    case 3148: {
                        string3 = "bn";
                        boolean bl = string2.equals(string3);
                        if (!bl) break;
                        string2 = "\u09ac\u09be\u0982\u09b2\u09be";
                        break block14;
                    }
                    case 3121: {
                        string3 = "ar";
                        boolean bl = string2.equals(string3);
                        if (bl) break block15;
                    }
                }
                string2 = "";
                break block14;
            }
            string2 = "\u0639\u0631\u0628\u064a";
        }
        return string2;
    }

    /*
     * Exception decompiling
     */
    public final Object g(String var1_1, Continuation var2_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 35[TRYBLOCK] [47 : 449->454)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object h(String object, String string2, Integer object2, Integer comparable, Continuation object3) {
        Throwable throwable2;
        boolean bl;
        int n8;
        Object object4;
        Object object5;
        block9: {
            Object object6;
            block8: {
                Object object7;
                block7: {
                    CharSequence charSequence;
                    Object object8;
                    object3 = "GET";
                    object6 = new Regex("[\\\\/:#*?\"<>|&,]");
                    object5 = "";
                    object = ((Regex)object6).replace((CharSequence)object, (String)object5);
                    object6 = Locale.ROOT;
                    object = ((String)object).toLowerCase((Locale)object6);
                    Intrinsics.g(object, "toLowerCase(...)");
                    string2 = this.c(string2);
                    object6 = this.e();
                    object4 = "&languages=";
                    object7 = "subtitles?query=";
                    if (object2 == null && comparable == null) {
                        object2 = ((b)object6).b();
                        comparable = new Comparable<Integer>();
                        ((StringBuilder)comparable).append((String)object2);
                        ((StringBuilder)comparable).append((String)object7);
                        ((StringBuilder)comparable).append((String)object);
                        ((StringBuilder)comparable).append((String)object4);
                        ((StringBuilder)comparable).append(string2);
                        object = ((StringBuilder)comparable).toString();
                    } else {
                        object8 = ((b)object6).b();
                        charSequence = new StringBuilder();
                        charSequence.append((String)object8);
                        charSequence.append((String)object7);
                        charSequence.append((String)object);
                        charSequence.append((String)object4);
                        charSequence.append(string2);
                        charSequence.append("&season_number=");
                        charSequence.append(object2);
                        charSequence.append("&episode_number=");
                        charSequence.append(comparable);
                        object = charSequence.toString();
                    }
                    n8 = 3;
                    object2 = null;
                    bl = true;
                    try {
                        object4 = lg.a.a;
                        object7 = com.transsion.baselib.report.a.a;
                        object8 = ((a)object7).a();
                        charSequence = new StringBuilder();
                        String string3 = "new api getSubtitleInfo url:";
                        charSequence.append(string3);
                        charSequence.append((String)object);
                        charSequence = charSequence.toString();
                        ((a$a)object4).c((String)object8, (String)charSequence, bl);
                        object8 = new URL((String)object);
                        object8 = ((URL)object8).openConnection();
                        object8 = FirebasePerfUrlConnection.instrument(object8);
                        object8 = (URLConnection)object8;
                        charSequence = "null cannot be cast to non-null type java.net.HttpURLConnection";
                        Intrinsics.f(object8, (String)charSequence);
                        object8 = (HttpURLConnection)object8;
                        int n9 = 15000;
                        ((URLConnection)object8).setConnectTimeout(n9);
                        ((URLConnection)object8).setReadTimeout(n9);
                        ((HttpURLConnection)object8).setRequestMethod((String)object3);
                        charSequence = "User-Agent";
                        string3 = ((b)object6).c();
                        ((URLConnection)object8).setRequestProperty((String)charSequence, string3);
                        charSequence = "Api-Key";
                        object6 = ((b)object6).a();
                        ((URLConnection)object8).setRequestProperty((String)charSequence, (String)object6);
                        ((URLConnection)object8).connect();
                        object6 = ((URLConnection)object8).getInputStream();
                        charSequence = "getInputStream(...)";
                        Intrinsics.g(object6, (String)charSequence);
                        int n10 = ((HttpURLConnection)object8).getResponseCode();
                        n9 = 200;
                        if (n10 != n9) break block7;
                        object7 = ((a)object7).a();
                        object8 = "Subtitle new api success ";
                        ((a$a)object4).c((String)object7, (String)object8, bl);
                        object6 = this.f((InputStream)object6);
                        break block8;
                    }
                    catch (Throwable throwable2) {
                        break block9;
                    }
                }
                object6 = ((a)object7).a();
                object7 = "Subtitle new api fail ";
                ((a$a)object4).x((String)object6, (String)object7, bl);
                object6 = null;
            }
            object4 = OpenSubtitleResponse.class;
            object6 = o.d((String)object6, object4);
            object6 = (OpenSubtitleResponse)object6;
            if (object6 != null) {
                boolean bl2;
                object4 = ((OpenSubtitleResponse)object6).getData();
                if ((object4 = (Collection)object4) != null && !(bl2 = object4.isEmpty())) {
                    object6 = ((OpenSubtitleResponse)object6).getData();
                    object6 = (Collection)object6;
                    return CollectionsKt.U0((Collection)object6);
                }
            }
            object6 = "data is null";
            this.j(n8, (String)object6);
            return object2;
        }
        object4 = throwable2.getMessage();
        if (object4 != null) {
            object5 = object4;
        }
        this.j(n8, (String)object5);
        throwable2.printStackTrace();
        object = e.c().e((String)object, (String)object3);
        string2 = "newHttpMetric(...)";
        Intrinsics.g(object, string2);
        n8 = throwable2 instanceof SSLHandshakeException;
        n8 = n8 != 0 ? 87 : ((n8 = throwable2 instanceof ProtocolException) != 0 ? 86 : ((n8 = throwable2 instanceof IOException) != 0 ? 88 : ((n8 = throwable2 instanceof TimeoutException) != 0 ? 85 : 89)));
        ((h)object).a(n8);
        object = lg.a.a;
        string2 = com.transsion.baselib.report.a.a.a();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("new api getSubtitleInfo FAIL :");
        ((StringBuilder)object3).append(throwable2);
        object3 = ((StringBuilder)object3).toString();
        ((a$a)object).i(string2, (String)object3, bl);
        return null;
    }

    public final void j(int n8, String string2) {
        Intrinsics.h(string2, "msg");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = String.valueOf(n8);
        hashMap.put("from", string3);
        hashMap.put("error_msg", string2);
        i.a.s("subtitle_search", "app_perf", hashMap);
    }
}

