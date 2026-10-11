/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import java.io.Serializable;

public class PackageInfo
extends OneBaseInfo
implements Serializable {
    public String pkg;
    public String signatures;
    public String ssaid;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PackageInfo(Context object) {
        String string2;
        String string3;
        this.pkg = string3 = "";
        this.signatures = string3;
        this.ssaid = string3;
        this.pkg = string2 = ((Context)object).getPackageName();
        this.signatures = string2 = b.l((Context)object, "SHA-256");
        try {
            object = ((Context)object).getContentResolver();
            string2 = "android_id";
            this.ssaid = object = Settings.Secure.getString((ContentResolver)object, string2);
        }
        catch (Exception exception) {}
        if ((object = this.ssaid) == null) {
            this.ssaid = string3;
        }
    }
}

