/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.transsion.shorttv_pugc.base.widget.toast.core.a;
import com.transsion.shorttv_pugc.base.widget.toast.core.a$a;
import com.transsion.shorttv_pugc.base.widget.toast.core.b;
import com.transsion.shorttv_pugc.base.widget.toast.core.d;
import com.transsion.shorttv_pugc.base.widget.toast.core.e;
import com.transsion.shorttv_pugc.base.widget.toast.core.g$a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import lt.c;

public class g
extends Handler
implements lt.b {
    public static final g$a e;
    private Application a;
    private a b;
    private WeakReference c;
    private c d;

    static {
        g$a g$a;
        e = g$a = new g$a(null);
    }

    public g() {
        Looper looper = Looper.getMainLooper();
        super(looper);
    }

    private final int d(CharSequence charSequence) {
        int n8;
        int n9 = charSequence.length();
        if (n9 > (n8 = 20)) {
            n9 = 1;
        } else {
            n9 = 0;
            charSequence = null;
        }
        return n9;
    }

    public void a(CharSequence charSequence) {
        int n8 = 1;
        this.removeMessages(n8);
        Message message = Message.obtain();
        message.what = n8;
        message.obj = charSequence;
        this.sendMessageDelayed(message, 200L);
    }

    public void b(c c9) {
        this.d = c9;
    }

    public lt.a c(Application object) {
        lt.a a9;
        block3: {
            int n8;
            int n9;
            Object object2;
            block2: {
                int n10;
                object2 = this.b;
                Intrinsics.e(object2);
                object2 = ((a)object2).a();
                a9 = object2 != null ? new b((Activity)object2) : ((n9 = Build.VERSION.SDK_INT) == (n10 = 25) ? new d((Application)object) : new e((Application)object));
                n9 = a9 instanceof b;
                if (n9 != 0 || (n9 = Build.VERSION.SDK_INT) < (n8 = 30)) break block2;
                Intrinsics.e(object);
                object2 = ((Context)object).getApplicationInfo();
                n9 = ((ApplicationInfo)object2).targetSdkVersion;
                if (n9 >= n8) break block3;
            }
            object2 = this.d;
            Intrinsics.e(object2);
            object = object2.createView((Context)object);
            ((lt.a)a9).setView((View)object);
            object = this.d;
            Intrinsics.e(object);
            int n11 = object.getGravity();
            object2 = this.d;
            Intrinsics.e(object2);
            n9 = object2.getXOffset();
            c c9 = this.d;
            Intrinsics.e(c9);
            n8 = c9.getYOffset();
            ((lt.a)a9).setGravity(n11, n9, n8);
            object = this.d;
            Intrinsics.e(object);
            float f9 = object.getHorizontalMargin();
            object2 = this.d;
            Intrinsics.e(object2);
            float f10 = object2.getVerticalMargin();
            ((lt.a)a9).setMargin(f9, f10);
        }
        return a9;
    }

    public void handleMessage(Message object) {
        Intrinsics.h(object, "msg");
        Object object2 = this.c;
        if (object2 != null) {
            Intrinsics.e(object2);
            object2 = (lt.a)((Reference)object2).get();
        } else {
            object2 = null;
        }
        int n8 = ((Message)object).what;
        int n9 = 1;
        if (n8 != n9) {
            int n10 = 2;
            if (n8 == n10) {
                if (object2 == null) {
                    return;
                }
                object2.cancel();
            }
        } else {
            object = ((Message)object).obj;
            n8 = object instanceof CharSequence;
            if (n8 == 0) {
                return;
            }
            WeakReference<Object> weakReference = "null cannot be cast to non-null type kotlin.CharSequence";
            Intrinsics.f(object, (String)((Object)weakReference));
            object = (CharSequence)object;
            if (object2 != null) {
                object2.cancel();
            }
            object2 = this.a;
            object2 = this.c((Application)object2);
            this.c = weakReference = new WeakReference<Object>(object2);
            Intrinsics.e(object2);
            n8 = this.d((CharSequence)object);
            object2.setDuration(n8);
            object2.setText((CharSequence)object);
            object2.show();
            object = new mt.a();
            this.b((c)object);
        }
    }

    public void registerStrategy(Application object) {
        this.a = object;
        a$a a$a = com.transsion.shorttv_pugc.base.widget.toast.core.a.b;
        Intrinsics.e(object);
        this.b = object = a$a.a((Application)object);
    }
}

