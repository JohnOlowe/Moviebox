/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import java.io.Serializable;

public class FingerprintInfo
extends OneBaseInfo
implements Serializable {
    public String gsf;
    public String hdid;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public FingerprintInfo(Context object) {
        String string2;
        this.gsf = string2 = "";
        this.hdid = string2;
        String string3 = "content://com.google.android.gsf.gservices";
        try {
            boolean bl;
            Uri uri = Uri.parse(string3);
            ContentResolver contentResolver = ((Context)object).getContentResolver();
            object = "android_id";
            String[] stringArray = new String[]{object};
            object = contentResolver.query(uri, null, null, stringArray, null);
            if (object != null && (bl = object.moveToNext())) {
                int n8 = 1;
                long l8 = object.getLong(n8);
                this.gsf = string2 = Long.toHexString(l8);
            } else {
                this.gsf = string2;
            }
            if (object != null) {
                object.close();
            }
        }
        catch (Exception exception) {}
        this.hdid = object = b.a();
    }
}

