package com.transsion.athena.hatnea;

import android.os.Handler;
import android.os.Message;

/* compiled from: source */
public class atnhae extends anateh {

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f52074c = {"https://time1.google.com", "https://time.cloudflare.com", "https://www.pool.ntp.org"};

    /* renamed from: d  reason: collision with root package name */
    private int f52075d = 0;

    public atnhae(Handler handler) {
        super(handler);
    }

    /* access modifiers changed from: protected */
    public void a() {
        Message obtainMessage = this.f52062a.obtainMessage(503);
        obtainMessage.obj = 0L;
        while (true) {
            int i11 = this.f52075d;
            if (i11 >= 3) {
                break;
            }
            ehanat<Long> a11 = anehat.a(f52074c[i11]);
            if (a11.f52077a == 0) {
                obtainMessage.obj = a11.f52078b;
                break;
            }
            this.f52075d++;
        }
        this.f52062a.sendMessageAtFrontOfQueue(obtainMessage);
    }

    /* access modifiers changed from: protected */
    public String c() {
        return "Retrieve-Time";
    }
}
