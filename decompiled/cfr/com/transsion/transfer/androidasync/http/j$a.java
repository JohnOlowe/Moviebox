/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.y;
import java.util.Locale;

class j$a
implements y {
    final /* synthetic */ j a;

    j$a(j j8) {
        this.a = j8;
    }

    public String toString() {
        CharSequence charSequence;
        int n8;
        int n9;
        int n10 = 2;
        int n11 = 1;
        int n12 = 3;
        Object object = this.a;
        Object object2 = ((j)object).h;
        String string2 = "%s %s %s";
        if (object2 != null) {
            object2 = Locale.ENGLISH;
            object = j.a((j)object);
            Uri uri = this.a.p();
            String string3 = j.b(this.a);
            Object[] objectArray = new Object[n12];
            objectArray[0] = object;
            objectArray[n11] = uri;
            objectArray[n10] = string3;
            return String.format((Locale)object2, string2, objectArray);
        }
        if ((object = ((j)object).k()) == null || (n9 = ((String)object).length()) == 0) {
            object = "/";
        }
        if ((object2 = this.a.p().getEncodedQuery()) != null && (n8 = ((String)object2).length()) != 0) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append("?");
            ((StringBuilder)charSequence).append((String)object2);
            object = ((StringBuilder)charSequence).toString();
        }
        object2 = Locale.ENGLISH;
        charSequence = j.a(this.a);
        String string4 = j.b(this.a);
        Object[] objectArray = new Object[n12];
        objectArray[0] = charSequence;
        objectArray[n11] = object;
        objectArray[n10] = string4;
        return String.format((Locale)object2, string2, objectArray);
    }
}

