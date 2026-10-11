package com.transsion.postdetail.util;

import android.app.Activity;
import android.view.Window;

/* compiled from: source */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f59067a = new t();

    private t() {
    }

    public final String a(Integer num) {
        int i11;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        if (1 > i11 || i11 >= 10) {
            return String.valueOf(i11);
        }
        return "0" + i11;
    }

    public final void b(Activity activity, boolean z10) {
        Window window;
        if (activity != null) {
            window = activity.getWindow();
        } else {
            window = null;
        }
        if (z10) {
            if (window != null) {
                window.addFlags(128);
            }
        } else if (window != null) {
            window.clearFlags(128);
        }
    }
}
