/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import java.io.Serializable;

public class RomInfo
extends OneBaseInfo
implements Serializable {
    public String api;
    public String aver;
    public String build_id;
    public String build_spv;
    public String buildt;
    public String buildv;
    public String fp;
    public String gsmv;
    public String osver;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RomInfo(Context object) {
        String string2;
        this.aver = string2 = "";
        this.api = string2;
        this.buildv = string2;
        this.buildt = string2;
        this.osver = string2;
        this.build_id = string2;
        this.build_spv = string2;
        this.gsmv = string2;
        this.fp = string2;
        CharSequence charSequence = Build.VERSION.RELEASE;
        this.aver = charSequence;
        ((StringBuilder)charSequence).append(string2);
        int n8 = Build.VERSION.SDK_INT;
        ((StringBuilder)charSequence).append(n8);
        this.api = string2 = ((StringBuilder)charSequence).toString();
        string2 = "ro.product.build.id";
        try {
            this.buildv = string2 = b.e((Context)object, string2);
        }
        catch (Exception exception) {}
        string2 = "ro.system.build.date.utc";
        try {
            this.buildt = string2 = b.e((Context)object, string2);
        }
        catch (Exception exception) {}
        string2 = "ro.tranos.version";
        try {
            this.osver = string2 = b.e((Context)object, string2);
            n8 = TextUtils.isEmpty(string2) ? 1 : 0;
            if (n8 != 0) {
                string2 = "ro.os_product.version";
                this.osver = string2 = b.e((Context)object, string2);
            }
        }
        catch (Exception exception) {}
        string2 = "ro.system.build.id";
        try {
            this.build_id = string2 = b.e((Context)object, string2);
        }
        catch (Exception exception) {}
        string2 = "ro.vendor.build.security_patch";
        try {
            this.build_spv = string2 = b.e((Context)object, string2);
        }
        catch (Exception exception) {}
        string2 = "gsm.version.baseband";
        try {
            this.gsmv = string2 = b.e((Context)object, string2);
        }
        catch (Exception exception) {}
        string2 = "ro.build.fingerprint";
        try {
            this.fp = object = b.e((Context)object, string2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

