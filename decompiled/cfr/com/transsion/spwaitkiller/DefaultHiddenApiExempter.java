/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import android.content.Context;
import android.os.Build;
import com.transsion.spwaitkiller.HiddenApiExempter;
import org.lsposed.hiddenapibypass.l;

public final class DefaultHiddenApiExempter
implements HiddenApiExempter {
    public boolean exempt(Context stringArray) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 28;
        if (n8 >= n9) {
            String string2 = "Landroid/os/SystemProperties;";
            stringArray = new String[]{"Landroid/app/QueuedWork;", string2};
            n8 = l.b(stringArray);
        } else {
            n8 = 1;
        }
        return n8 != 0;
    }
}

