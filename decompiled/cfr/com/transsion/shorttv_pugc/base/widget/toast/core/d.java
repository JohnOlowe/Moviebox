/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Application;
import android.os.Handler;
import android.widget.Toast;
import com.transsion.shorttv_pugc.base.widget.toast.core.c;
import com.transsion.shorttv_pugc.base.widget.toast.core.e;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

public class d
extends e {
    public d(Application annotatedElement) {
        block13: {
            IllegalAccessException illegalAccessException2;
            block15: {
                super((Application)((Object)annotatedElement));
                annotatedElement = Toast.class;
                Object object = "mTN";
                annotatedElement = ((Class)annotatedElement).getDeclaredField((String)object);
                boolean bl = true;
                ((AccessibleObject)annotatedElement).setAccessible(bl);
                Object object2 = ((Field)annotatedElement).get(this);
                annotatedElement = ((Field)annotatedElement).getType();
                Object object3 = "mHandler";
                annotatedElement = ((Class)annotatedElement).getDeclaredField((String)object3);
                ((AccessibleObject)annotatedElement).setAccessible(bl);
                object = ((Field)annotatedElement).get(object2);
                object = (Handler)object;
                object3 = new c((Handler)object);
                try {
                    ((Field)annotatedElement).set(object2, object3);
                    break block13;
                }
                catch (NoSuchFieldException noSuchFieldException) {
                }
                catch (IllegalAccessException illegalAccessException2) {
                    break block15;
                }
                noSuchFieldException.printStackTrace();
                break block13;
            }
            illegalAccessException2.printStackTrace();
        }
    }
}

