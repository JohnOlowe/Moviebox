/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.app.Activity;
import android.view.Window;

public final class t {
    public static final t a;

    static {
        t t8;
        a = t8 = new t();
    }

    private t() {
    }

    public final String a(Integer object) {
        int n8;
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        if (n9 <= n8 && n8 < (n9 = 10)) {
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "0";
            stringBuilder.append(string2);
            stringBuilder.append(n8);
            object = stringBuilder.toString();
        } else {
            object = String.valueOf(n8);
        }
        return object;
    }

    public final void b(Activity object, boolean bl) {
        object = object != null ? ((Activity)object).getWindow() : null;
        int n8 = 128;
        if (bl) {
            if (object != null) {
                ((Window)object).addFlags(n8);
            }
        } else if (object != null) {
            ((Window)object).clearFlags(n8);
        }
    }
}

