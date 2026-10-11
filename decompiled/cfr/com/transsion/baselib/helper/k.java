/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class k
extends ContentObserver {
    private final WeakReference a;
    private final Function1 b;

    public k(Handler handler, WeakReference weakReference, Function1 function1) {
        Intrinsics.h(weakReference, "contextWeak");
        Intrinsics.h(function1, "callback");
        super(handler);
        this.a = weakReference;
        this.b = function1;
    }

    public final boolean a(Context object) {
        Intrinsics.h(object, "context");
        boolean bl = false;
        object = ((Context)object).getContentResolver();
        CharSequence charSequence = "accelerometer_rotation";
        try {
            boolean bl2 = Settings.System.getInt((ContentResolver)object, (String)charSequence);
            boolean bl3 = true;
            if (bl2 == bl3) {
                bl = bl3;
            }
        }
        catch (Settings.SettingNotFoundException settingNotFoundException) {
            settingNotFoundException.printStackTrace();
            String string2 = settingNotFoundException.getMessage();
            charSequence = new StringBuilder();
            String string3 = "Setting not found: ";
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append(string2);
            string2 = ((StringBuilder)charSequence).toString();
            charSequence = "ScreenRotationObserver";
            Log.e((String)charSequence, string2);
        }
        return bl;
    }

    public void onChange(boolean bl) {
        super.onChange(bl);
        Object object = (Context)this.a.get();
        if (object != null) {
            bl = this.a((Context)object);
        } else {
            bl = false;
            object = null;
        }
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("Auto-rotate is now isAutoRotateEnabled\uff1a");
        ((StringBuilder)object2).append(bl);
        object2 = this.b;
        object = bl;
        object2.invoke(object);
    }
}

