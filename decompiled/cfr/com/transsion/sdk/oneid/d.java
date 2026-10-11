/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.d$a;

public class d
implements ServiceConnection {
    private final Context a;
    private final Handler.Callback b;
    private Messenger c;
    private final Messenger d;

    public d(Context context, Handler.Callback callback) {
        Messenger messenger;
        d$a d$a = new d$a(this);
        this.d = messenger = new Messenger(d$a);
        this.a = context;
        this.b = callback;
    }

    static /* synthetic */ Handler.Callback a(d d9) {
        return d9.b;
    }

    static void c(d object) {
        block4: {
            object.getClass();
            Object object2 = ((d)object).c;
            if (object2 == null) break block4;
            object2 = null;
            ((d)object).c = null;
            object2 = ((d)object).a;
            try {
                ((Context)object2).unbindService((ServiceConnection)object);
            }
            catch (Exception exception) {
                object = Log.getStackTraceString(exception);
                com.transsion.sdk.oneid.b.m(object);
            }
        }
    }

    public void b() {
        Object object = new Intent();
        Object object2 = "com.hoffnung";
        String string2 = "com.transsion.dataservice.binder.DCService";
        ((Intent)object).setClassName((String)object2, string2);
        object2 = this.a;
        int n8 = 1;
        try {
            ((Context)object2).bindService((Intent)object, (ServiceConnection)this, n8);
        }
        catch (Exception exception) {
            object = Log.getStackTraceString(exception);
            com.transsion.sdk.oneid.b.m(object);
        }
    }

    public void onServiceConnected(ComponentName object, IBinder iBinder) {
        com.transsion.sdk.oneid.b.i("onServiceConnected");
        object = null;
        int n8 = 100;
        object = Message.obtain(null, n8);
        Parcelable parcelable = new Bundle();
        String string2 = "key";
        String string3 = "oneid";
        ((BaseBundle)((Object)parcelable)).putString(string2, string3);
        ((Message)object).setData((Bundle)parcelable);
        parcelable = this.d;
        ((Message)object).replyTo = parcelable;
        parcelable = new Messenger(iBinder);
        this.c = parcelable;
        try {
            ((Messenger)parcelable).send((Message)object);
        }
        catch (Exception exception) {
            object = Log.getStackTraceString(exception);
            com.transsion.sdk.oneid.b.m(object);
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        com.transsion.sdk.oneid.b.i("onServiceDisconnected");
    }
}

