/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import android.net.Uri;
import bg.e;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class StartupManager$g
extends e {
    StartupManager$g() {
    }

    public String b(String string2) {
        boolean bl;
        Object object = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("replace path :");
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n8 = 4;
        charSequence = "TheRouter-replace";
        a$a.f((a$a)object, (String)charSequence, string3, false, n8, null);
        object = string2 != null ? Uri.parse(string2) : null;
        if (object != null && (bl = Intrinsics.c(charSequence = ((Uri)object).getScheme(), string3 = "oneroom"))) {
            int n9;
            charSequence = ((Uri)object).getQueryParameter("type");
            if (charSequence == null) {
                charSequence = "";
            }
            if ((n9 = charSequence.length()) > 0) {
                string2 = ((Uri)object).buildUpon().path((String)charSequence).build().toString();
            }
        }
        return string2;
    }
}

