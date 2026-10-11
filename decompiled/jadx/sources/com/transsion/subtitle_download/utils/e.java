package com.transsion.subtitle_download.utils;

import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.m;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.io.File;
import java.util.Locale;
import java.util.Random;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lh.a;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f67182a = new e();

    private e() {
    }

    private final String d() {
        String simpleName = e.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void a(String str) {
        Intrinsics.h(str, "directoryPath");
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public final void b(String str) {
        Object obj;
        String str2;
        String str3;
        try {
            Result.Companion companion = Result.Companion;
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            File file = new File(str2);
            if (!file.exists()) {
                str3 = "文件不存在";
            } else if (file.delete()) {
                str3 = "文件删除成功";
            } else {
                str3 = "文件删除失败";
            }
            b bVar = b.f67179a;
            String d11 = f67182a.d();
            bVar.a(d11 + " --> deleteFile() --> " + str3 + " --> path = " + str);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r52 = Result.m4exceptionOrNullimpl(obj);
        if (r52 != null) {
            b bVar2 = b.f67179a;
            String d12 = f67182a.d();
            bVar2.b(d12 + " --> deleteFile() --> 删除文件发生异常 --> it = " + r52);
        }
    }

    public final String c(int i11) {
        Random random = new Random();
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return sb2.toString();
    }

    public final String e() {
        return "en";
    }

    public final String f() {
        Object obj;
        Locale locale;
        String str;
        try {
            Result.Companion companion = Result.Companion;
            String g11 = SubtitleDownloadManager.f2118a.g();
            if (Build.VERSION.SDK_INT >= 24) {
                locale = Utils.a().getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Utils.a().getResources().getConfiguration().locale;
            }
            if (Intrinsics.c(locale.getLanguage(), g11) || g11 == null || g11.length() <= 0) {
                str = locale.getLanguage();
            } else {
                str = new Locale(g11, locale.getCountry()).getLanguage();
            }
            obj = Result.m1constructorimpl(str);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = "";
        }
        return (String) obj;
    }

    public final String g() {
        long currentTimeMillis = System.currentTimeMillis();
        String c11 = c(10);
        return a.f34404a.a(currentTimeMillis + c11);
    }

    public final File h(String str, String str2) {
        Intrinsics.h(str, "directory");
        Intrinsics.h(str2, "fileName");
        String k12 = StringsKt.k1(str2, '.', (String) null, 2, (Object) null);
        String str3 = "";
        String c12 = StringsKt.c1(str2, '.', str3);
        if (c12.length() > 0) {
            str3 = "." + c12;
        }
        File file = new File(str, str2);
        int i11 = 1;
        while (file.exists()) {
            file = new File(str, k12 + "_" + i11 + str3);
            i11++;
        }
        return file;
    }

    public final boolean i(String str) {
        if (str != null) {
            return new File(str).exists();
        }
        return false;
    }

    public final boolean j(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "subtitleBean");
        String path = subtitleDownloadTable.getPath();
        if (path == null) {
            path = "";
        }
        if (!new File(path).exists()) {
            return false;
        }
        try {
            String path2 = subtitleDownloadTable.getPath();
            Intrinsics.e(path2);
            String b11 = sz.a.b(m.b(path2), true);
            b bVar = b.f67179a;
            String d11 = d();
            bVar.a(d11 + " --> parseFileCharsetName() --> fileCharsetName = " + b11);
            Intrinsics.e(b11);
            if (b11.length() <= 0) {
                return true;
            }
            subtitleDownloadTable.setFileCharsetName(b11);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
