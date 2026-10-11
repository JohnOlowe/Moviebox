package com.transsion.ad;

import com.blankj.utilcode.util.Utils;
import java.io.File;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f51138a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f51139b;

    /* renamed from: c  reason: collision with root package name */
    private static final String f51140c;

    static {
        String str;
        File externalFilesDir = Utils.a().getExternalFilesDir("mb");
        String str2 = null;
        if (externalFilesDir != null) {
            str = externalFilesDir.getAbsolutePath();
        } else {
            str = null;
        }
        char c11 = File.separatorChar;
        f51139b = str + c11 + "non_ad";
        File externalFilesDir2 = Utils.a().getExternalFilesDir("ps");
        if (externalFilesDir2 != null) {
            str2 = externalFilesDir2.getAbsolutePath();
        }
        f51140c = str2 + c11 + "non_ad";
    }

    private a() {
    }

    public final String a() {
        return f51140c;
    }

    public final String b() {
        return f51139b;
    }
}
