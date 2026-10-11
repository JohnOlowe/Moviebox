package com.transsion.postdetail.comment;

import android.content.Context;
import com.transsion.postdetail.R$string;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f57667a = new t();

    private t() {
    }

    private final String b(Context context, long j11) {
        boolean z10;
        if (j11 == 0) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(currentTimeMillis);
        boolean z11 = true;
        int i11 = instance.get(1);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTimeInMillis(j11);
        if (instance2.get(1) == i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (instance2.get(6) != Calendar.getInstance().get(6)) {
            z11 = false;
        }
        if (!z10 || z11) {
            String format = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date(j11));
            Intrinsics.g(format, "format(...)");
            return format;
        }
        String format2 = new SimpleDateFormat("dd/MM", Locale.getDefault()).format(new Date(j11));
        Intrinsics.g(format2, "format(...)");
        return format2;
    }

    public final String a(int i11) {
        if (i11 < 1000) {
            return String.valueOf(i11);
        }
        if (i11 < 1000000) {
            BigDecimal divide = new BigDecimal(i11).divide(new BigDecimal(1000), 1, 4);
            Intrinsics.g(divide, "divide(...)");
            return divide + " k";
        }
        BigDecimal divide2 = new BigDecimal(i11).divide(new BigDecimal(1000000), 1, 4);
        Intrinsics.g(divide2, "divide(...)");
        return divide2 + " m";
    }

    public final String c(Context context, long j11) {
        Intrinsics.h(context, "context");
        long currentTimeMillis = System.currentTimeMillis() - j11;
        if (currentTimeMillis < -30000) {
            return b(context, j11);
        }
        if (-30000 <= currentTimeMillis && currentTimeMillis < 10000) {
            String string = context.getString(R$string.comment_just_now);
            Intrinsics.e(string);
            return string;
        } else if (10000 <= currentTimeMillis && currentTimeMillis < 60000) {
            return ((int) (currentTimeMillis / 1000)) + "s";
        } else if (60000 <= currentTimeMillis && currentTimeMillis < 3600000) {
            return ((int) (currentTimeMillis / 60000)) + "min";
        } else if (3600000 > currentTimeMillis || currentTimeMillis >= 86400000) {
            return b(context, j11);
        } else {
            return ((int) (currentTimeMillis / 3600000)) + "h";
        }
    }
}
