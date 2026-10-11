package com.transsion.sdk.oneid.data;

import android.annotation.SuppressLint;
import android.content.Context;
import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: source */
public class EnvironInfo extends OneBaseInfo implements Serializable {
    public String lang = "";

    /* renamed from: tz  reason: collision with root package name */
    public String f2039tz = "";

    @SuppressLint({"DefaultLocale"})
    public EnvironInfo(Context context) {
        try {
            this.f2039tz = TimeZone.getDefault().getDisplayName(false, 0);
        } catch (AssertionError unused) {
            this.f2039tz = "GMT+00:00";
        }
        if ("GMT".equals(this.f2039tz)) {
            this.f2039tz = "GMT+00:00";
        }
        this.lang = Locale.getDefault().getLanguage();
    }
}
