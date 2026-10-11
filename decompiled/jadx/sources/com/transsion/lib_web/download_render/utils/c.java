package com.transsion.lib_web.download_render.utils;

import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import java.io.File;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lh.a;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f55144a = new c();

    private c() {
    }

    /* access modifiers changed from: private */
    public static final boolean d(File file) {
        return file.isDirectory();
    }

    public final File b(String str, String str2, String str3, String str4) {
        int v02;
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, "fileUrl");
        Intrinsics.h(str3, "fileMd5");
        File file = new File(Utils.a().getFilesDir(), "DownloadRender");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, a.f34404a.a(str));
        if (!file2.exists()) {
            file2.mkdirs();
        }
        Uri parse = Uri.parse(str2);
        Intrinsics.g(parse, "parse(this)");
        String lastPathSegment = parse.getLastPathSegment();
        String str5 = "";
        if (lastPathSegment == null) {
            lastPathSegment = str5;
        }
        int v03 = StringsKt.v0(lastPathSegment, ".", 0, false, 6, (Object) null);
        if (v03 != -1) {
            str5 = lastPathSegment.substring(v03, lastPathSegment.length());
            Intrinsics.g(str5, "substring(...)");
        }
        if (!(str5.length() != 0 || str4 == null || (v02 = StringsKt.v0(str4, "/", 0, false, 6, (Object) null)) == -1)) {
            String substring = str4.substring(v02, str4.length());
            Intrinsics.g(substring, "substring(...)");
            str5 = StringsKt.Q(substring, "/", ".", false, 4, (Object) null);
        }
        return new File(file2, str3 + str5);
    }

    public final List c(String str) {
        List K0;
        Intrinsics.h(str, "path");
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return CollectionsKt.l();
        }
        File[] listFiles = file.listFiles(new b());
        if (listFiles == null || (K0 = ArraysKt.K0(listFiles)) == null) {
            return CollectionsKt.l();
        }
        return K0;
    }
}
