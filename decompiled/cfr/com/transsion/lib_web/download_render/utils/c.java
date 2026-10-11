/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import android.content.Context;
import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import com.transsion.lib_web.download_render.utils.b;
import java.io.File;
import java.io.FileFilter;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lh.a;
import lh.a$a;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public static /* synthetic */ boolean a(File file) {
        return c.d(file);
    }

    private static final boolean d(File file) {
        return file.isDirectory();
    }

    public final File b(String object, String object2, String string2, String string3) {
        int n8;
        int n9;
        Intrinsics.h(object, "url");
        Intrinsics.h(object2, "fileUrl");
        Intrinsics.h(string2, "fileMd5");
        File file = ((Context)Utils.a()).getFilesDir();
        Object object3 = "DownloadRender";
        File file2 = new File(file, (String)object3);
        boolean bl = file2.exists();
        if (!bl) {
            file2.mkdirs();
        }
        if ((n9 = (file = new File(file2, (String)(object = ((a$a)(object3 = lh.a.a)).a((String)object)))).exists()) == 0) {
            file.mkdirs();
        }
        object = Uri.parse((String)object2);
        Intrinsics.g(object, "parse(this)");
        object = ((Uri)object).getLastPathSegment();
        object2 = "";
        if (object == null) {
            object = object2;
        }
        int n10 = 6;
        int n11 = 0;
        String string4 = ".";
        String string5 = null;
        String string6 = null;
        object3 = object;
        int n12 = StringsKt.v0((CharSequence)object, string4, 0, false, n10, null);
        object3 = "substring(...)";
        int n13 = -1;
        if (n12 != n13) {
            n8 = ((String)object).length();
            object2 = ((String)object).substring(n12, n8);
            Intrinsics.g(object2, (String)object3);
        }
        if ((n9 = object2.length()) == 0 && string3 != null) {
            int n14 = 6;
            string6 = "/";
            n10 = 0;
            n11 = 0;
            string5 = string3;
            n9 = StringsKt.v0(string3, string6, 0, false, n14, null);
            if (n9 != n13) {
                n8 = string3.length();
                string4 = string3.substring(n9, n8);
                Intrinsics.g(string4, (String)object3);
                n11 = 4;
                n14 = 0;
                string5 = "/";
                string6 = ".";
                n10 = 0;
                object2 = StringsKt.Q(string4, string5, string6, false, n11, null);
            }
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(object2);
        object = ((StringBuilder)object).toString();
        object2 = new File(file, (String)object);
        return object2;
    }

    public final List c(String object) {
        Intrinsics.h(object, "path");
        File file = new File((String)object);
        boolean bl = file.exists();
        if (bl && (bl = file.isDirectory())) {
            object = new b();
            if ((object = file.listFiles((FileFilter)object)) == null || (object = ArraysKt.K0(object)) == null) {
                object = CollectionsKt.l();
            }
            return object;
        }
        return CollectionsKt.l();
    }
}

