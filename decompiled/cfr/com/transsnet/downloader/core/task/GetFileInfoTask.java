/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.task;

import android.net.Uri;
import android.text.TextUtils;
import com.blankj.utilcode.util.c0;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsnet.downloader.core.c;
import com.transsnet.downloader.core.task.GetFileInfoTask$a;
import com.transsnet.downloader.exception.DownloadPauseException;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.proxy.b;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collection;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class GetFileInfoTask
implements Runnable {
    private final DownloadBean downloadInfo;
    private final c downloadResponse;
    private final GetFileInfoTask$a onGetFileInfoListener;
    private final b proxyHelper;

    public GetFileInfoTask(c c9, DownloadBean downloadBean, b b9, GetFileInfoTask$a getFileInfoTask$a) {
        Intrinsics.h(c9, "downloadResponse");
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(b9, "proxyHelper");
        Intrinsics.h(getFileInfoTask$a, "onGetFileInfoListener");
        this.proxyHelper = b9;
        this.downloadResponse = c9;
        this.downloadInfo = downloadBean;
    }

    private final void checkIfPause() {
        Object object = this.downloadInfo;
        boolean bl = ((DownloadBean)object).isPause();
        if (!bl) {
            return;
        }
        object = new DownloadPauseException(7);
        throw object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void executeConnection() {
        block23: {
            block24: {
                var1_1 = 4;
                var2_2 = 0;
                var3_3 = null;
                try {
                    var5_7 = this.downloadInfo;
                    var5_7 = var5_7.getUrl();
                    var4_6 = new URL((String)var5_7);
                    var4_6 = var4_6.openConnection();
                    var4_6 = FirebasePerfUrlConnection.instrument(var4_6);
                    var4_6 = (URLConnection)var4_6;
                    var5_7 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                    Intrinsics.f(var4_6, (String)var5_7);
                    var4_6 = (HttpURLConnection)var4_6;
                    var2_2 = 60000;
                }
                catch (Throwable var8_12) {
                    break block23;
                }
                catch (Exception var11_20) {
                    var4_6 = null;
                    var3_3 = var11_20;
                    ** GOTO lbl-1000
                }
                catch (ProtocolException var11_21) {
                    var4_6 = null;
                    var3_3 = var11_21;
                    ** GOTO lbl-1000
                }
                catch (MalformedURLException var8_13) {
                    ** GOTO lbl-1000
                }
                catch (DownloadPauseException v0) {
                    ** GOTO lbl-1000
                }
                try {
                    var4_6.setConnectTimeout(var2_2);
                    var4_6.setReadTimeout(var2_2);
                    var3_3 = "GET";
                    var4_6.setRequestMethod((String)var3_3);
                    var3_3 = "Range";
                    var5_7 = "bytes=0-";
                    var4_6.setRequestProperty((String)var3_3, (String)var5_7);
                    var2_2 = var4_6.getResponseCode();
                    var5_7 = this.proxyHelper;
                    var6_8 = var4_6.getContentType();
                    var7_9 = "getContentType(...)";
                    Intrinsics.g(var6_8, (String)var7_9);
                    var7_9 = this.downloadInfo;
                    var7_9 = var7_9.getResourceId();
                    if (var7_9 == null) {
                        var7_9 = "";
                    }
                }
                catch (Throwable var8_10) {
                    var3_3 = var4_6;
                    break block23;
                }
                catch (Exception var3_4) {
                    ** GOTO lbl-1000
                }
                catch (DownloadPauseException v1) {
                    var3_3 = var4_6;
                    ** GOTO lbl-1000
                }
                catch (ProtocolException var3_5) {
                    ** GOTO lbl-1000
                }
                catch (MalformedURLException var8_11) {
                    var3_3 = var4_6;
                    ** GOTO lbl-1000
                }
                {
                    var5_7.j((String)var6_8, (String)var7_9);
                    var9_17 = 200;
                    if (var2_2 != var9_17) {
                        var9_17 = 206;
                        if (var2_2 != var9_17) {
                            var6_8 = new StringBuilder();
                            var7_9 = "error response code:";
                            var6_8.append((String)var7_9);
                            var6_8.append(var2_2);
                            var3_3 = var6_8.toString();
                            var10_18 = 3;
                            var5_7 = new DownloadException(var10_18, (String)var3_3);
                            throw var5_7;
                        }
                        var2_2 = 1;
                        this.parseHttpResponse((HttpURLConnection)var4_6, (boolean)var2_2);
                        break block24;
                    }
                    var2_2 = 0;
                    var3_3 = null;
                    this.parseHttpResponse((HttpURLConnection)var4_6, false);
                }
            }
            var4_6.disconnect();
            return;
lbl-1000:
            // 2 sources

            {
                var6_8 = var3_3.getMessage();
                if (var6_8 == null) {
                    var6_8 = "header error";
                }
                var5_7 = new DownloadException(var1_1, (String)var6_8, (Throwable)var3_3);
                throw var5_7;
            }
lbl-1000:
            // 2 sources

            {
                var4_6 = a.a;
                var5_7 = "download";
                var8_14 = this.downloadInfo;
                var8_14 = var8_14.getUrl();
                var6_8 = new StringBuilder();
                var7_9 = "file downloadPauseException downloadInfo: ";
                var6_8.append((String)var7_9);
                var6_8.append((String)var8_14);
                var6_8 = var6_8.toString();
                var12_22 = 4;
                var7_9 = null;
                a$a.f((a$a)var4_6, (String)var5_7, (String)var6_8, false, var12_22, null);
                if (var3_3 == null) return;
                var3_3.disconnect();
            }
            return;
lbl-1000:
            // 2 sources

            {
                var6_8 = var3_3.getMessage();
                if (var6_8 == null) {
                    var6_8 = "Protocol error";
                }
                var5_7 = new DownloadException(var1_1, (String)var6_8, (Throwable)var3_3);
                throw var5_7;
            }
lbl-1000:
            // 2 sources

            {
                var5_7 = var8_15.getMessage();
                if (var5_7 == null) {
                    var5_7 = "Bad url.";
                }
                var10_19 = 2;
                var4_6 = new DownloadException(var10_19, (String)var5_7, (Throwable)var8_15);
                throw var4_6;
            }
        }
        if (var3_3 == null) throw var8_16;
        var3_3.disconnect();
        throw var8_16;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void parseHttpResponse(HttpURLConnection var1_1, boolean var2_2) {
        var3_3 = "0";
        if (var1_1 == null || (var4_4 = var1_1.getHeaderField("Content-Length")) == null) {
            var4_4 = var3_3;
        }
        if ((var5_5 = TextUtils.isEmpty((CharSequence)var4_4)) == 0 && !(var2_2 = Intrinsics.c(var4_4, var3_3)) && !(var2_2 = Intrinsics.c(var4_4, var3_3 = "-1"))) {
            var6_6 = Long.parseLong((String)var4_4);
            var3_3 = var6_6;
        } else if (var1_1 != null) {
            var2_2 = var1_1.getContentLength();
            var6_6 = (long)var2_2;
            var3_3 = var6_6;
        } else {
            var2_2 = false;
            var3_3 = null;
        }
        var4_4 = this.downloadInfo.getName();
        var8_7 = TextUtils.isEmpty((CharSequence)var4_4);
        if (var8_7) {
            var4_4 = this.downloadInfo;
            var9_8 = System.currentTimeMillis();
            var11_9 = c0.h(var9_8);
            var12_10 = new Random();
            var13_11 = 'd';
            var14_12 = var12_10.nextInt(var13_11);
            var15_13 = new StringBuilder();
            var15_13.append((String)var11_9);
            var15_13.append("-");
            var15_13.append((int)var14_12);
            var11_9 = var15_13.toString();
            var4_4.setName((String)var11_9);
        }
        if (var1_1 != null) {
            var4_4 = "Content-Disposition";
            var12_10 = var1_1 = var1_1.getHeaderField((String)var4_4);
        } else {
            var14_12 = '\u0000';
            var12_10 = null;
        }
        var1_1 = a.a;
        var4_4 = new StringBuilder();
        var11_9 = "file contentDis  ";
        var4_4.append((String)var11_9);
        var4_4.append((String)var12_10);
        var16_14 = var4_4.toString();
        var17_15 = 4;
        var18_16 = "download";
        var19_17 = 0;
        var15_13 = var1_1;
        a$a.f((a$a)var1_1, (String)var18_16, var16_14, false, var17_15, null);
        if (var12_10 != null) {
            var15_13 = new String[]{"filename="};
            var19_17 = 6;
            var17_15 = 0;
            var18_16 = null;
            var16_14 = null;
            var4_4 = StringsKt.S0((CharSequence)var12_10, (String[])var15_13, false, 0, var19_17, null);
        } else {
            var8_7 = false;
            var4_4 = null;
        }
        if (var4_4 == null) ** GOTO lbl-1000
        var11_9 = var4_4;
        var11_9 = (Collection)var4_4;
        var5_5 = var11_9.isEmpty();
        var14_12 = '\u0001';
        if ((var5_5 ^= var14_12) == var14_12 && (var5_5 = var4_4.size()) > var14_12) {
            var4_4 = Uri.decode((String)var4_4.get(var14_12)).toString();
            var11_9 = new Regex("[\\\\/:*?\"<>|]");
            var4_4 = var11_9.replace((CharSequence)var4_4, "");
            var11_9 = this.downloadInfo;
            var12_10 = DownloadEsHelper.m.a().h().getAbsolutePath();
            var13_11 = File.separatorChar;
            var18_16 = new StringBuilder();
            var18_16.append((String)var12_10);
            var18_16.append(var13_11);
            var18_16.append((String)var4_4);
            var4_4 = var18_16.toString();
            var11_9.setPath((String)var4_4);
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = this.downloadInfo;
            var11_9 = DownloadEsHelper.m.a().h().getAbsolutePath();
            var14_12 = File.separatorChar;
            var15_13 = Uri.decode(this.downloadInfo.getName());
            var13_11 = var15_13.hashCode();
            var18_16 = new StringBuilder();
            var18_16.append((String)var11_9);
            var18_16.append(var14_12);
            var18_16.append((int)var13_11);
            var11_9 = var18_16.toString();
            var4_4.setPath((String)var11_9);
        }
        var4_4 = this.downloadInfo.getPath();
        var11_9 = new StringBuilder();
        var12_10 = "filename  ";
        var11_9.append((String)var12_10);
        var11_9.append((String)var4_4);
        var16_14 = var11_9.toString();
        var17_15 = 4;
        var18_16 = "download";
        var19_17 = 0;
        var15_13 = var1_1;
        a$a.f((a$a)var1_1, (String)var18_16, var16_14, false, var17_15, null);
        if (var3_3 != null && (var22_19 = (cfr_temp_0 = (var20_18 = var3_3.longValue()) - (var6_6 = 0L)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) > 0) {
            this.checkIfPause();
            throw null;
        }
        var1_1 = new DownloadException(6, "content-length <= 0");
        throw var1_1;
    }

    public void run() {
        Object object = "GetFileInfoTask --> run() --> executeConnection() --> e = ";
        boolean bl = true;
        try {
            this.executeConnection();
        }
        catch (Exception exception) {
            Object object2 = a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(exception);
            object = stringBuilder.toString();
            ((a$a)object2).j((String)object, bl);
            object = this.downloadResponse;
            DownloadBean downloadBean = this.downloadInfo;
            int n8 = 9;
            object2 = new DownloadException(n8, (Throwable)exception);
            object.b(downloadBean, (DownloadException)object2);
        }
        catch (DownloadException downloadException) {
            a$a a$a = a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(downloadException);
            object = stringBuilder.toString();
            a$a.j((String)object, bl);
            object = this.downloadResponse;
            DownloadBean downloadBean = this.downloadInfo;
            object.b(downloadBean, downloadException);
        }
    }
}

