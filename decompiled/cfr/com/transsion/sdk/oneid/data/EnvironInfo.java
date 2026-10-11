/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.Context;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;

public class EnvironInfo
extends OneBaseInfo
implements Serializable {
    public String lang;
    public String tz;

    public EnvironInfo(Context object) {
        object = "GMT+00:00";
        Object object2 = "";
        this.tz = object2;
        this.lang = object2;
        object2 = TimeZone.getDefault();
        String string2 = null;
        object2 = ((TimeZone)object2).getDisplayName(false, 0);
        try {
            this.tz = object2;
        }
        catch (AssertionError assertionError) {
            this.tz = object;
        }
        object2 = this.tz;
        string2 = "GMT";
        boolean bl = string2.equals(object2);
        if (bl) {
            this.tz = object;
        }
        this.lang = object = Locale.getDefault().getLanguage();
    }
}

