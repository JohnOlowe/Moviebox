package com.transsion.baselib.helper;

import android.content.Context;
import android.os.Build;
import androidx.core.content.b;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f52519a = new e();

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f52520b = (Build.VERSION.SDK_INT < 33 ? new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_VIDEO"});

    private e() {
    }

    public final String[] a() {
        return f52520b;
    }

    public final boolean b(Context context, String[] strArr) {
        if (context == null || strArr == null) {
            return false;
        }
        Iterator a11 = ArrayIteratorKt.a(strArr);
        while (a11.hasNext()) {
            if (b.checkSelfPermission(context, (String) a11.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(Context context) {
        return b(context, f52520b);
    }
}
