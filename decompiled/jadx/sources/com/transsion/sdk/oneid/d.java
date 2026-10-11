package com.transsion.sdk.oneid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;

/* compiled from: source */
public class d implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    private final Context f2035a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Handler.Callback f2036b;

    /* renamed from: c  reason: collision with root package name */
    private Messenger f2037c;

    /* renamed from: d  reason: collision with root package name */
    private final Messenger f2038d = new Messenger(new a());

    /* compiled from: source */
    class a extends Handler {
        a() {
        }

        public void handleMessage(Message message) {
            b.i("ReplyMessenger msg.what = " + message.what);
            if (d.this.f2036b != null) {
                d.this.f2036b.handleMessage(message);
            }
            d.c(d.this);
        }
    }

    public d(Context context, Handler.Callback callback) {
        this.f2035a = context;
        this.f2036b = callback;
    }

    static void c(d dVar) {
        dVar.getClass();
        try {
            if (dVar.f2037c != null) {
                dVar.f2037c = null;
                dVar.f2035a.unbindService(dVar);
            }
        } catch (Exception e11) {
            b.m(Log.getStackTraceString(e11));
        }
    }

    public void b() {
        try {
            Intent intent = new Intent();
            intent.setClassName("com.hoffnung", "com.transsion.dataservice.binder.DCService");
            this.f2035a.bindService(intent, this, 1);
        } catch (Exception e11) {
            b.m(Log.getStackTraceString(e11));
        }
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b.i("onServiceConnected");
        try {
            Message obtain = Message.obtain((Handler) null, 100);
            Bundle bundle = new Bundle();
            bundle.putString("key", "oneid");
            obtain.setData(bundle);
            obtain.replyTo = this.f2038d;
            Messenger messenger = new Messenger(iBinder);
            this.f2037c = messenger;
            messenger.send(obtain);
        } catch (Exception e11) {
            b.m(Log.getStackTraceString(e11));
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        b.i("onServiceDisconnected");
    }
}
