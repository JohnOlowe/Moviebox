/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.transsion.publish.PublishManager;
import com.transsion.publish.PublishService$a;
import com.transsion.publish.api.bean.RequestPostEntity;
import com.transsion.publish.l;
import com.transsion.publish.p;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class PublishService
extends Service {
    public static final PublishService$a e;
    private static boolean f;
    private static String g;
    private Context a;
    private int b = 100012;
    private RequestPostEntity c;
    private int d;

    static {
        PublishService$a publishService$a;
        e = publishService$a = new PublishService$a(null);
        g = "PublishService";
    }

    public static /* synthetic */ void a(PublishService publishService, Intent intent) {
        PublishService.e(publishService, intent);
    }

    private final void b(Runnable runnable2) {
        p.b.a().d(runnable2);
    }

    private final void c(Intent intent) {
        int n8;
        boolean bl;
        f = bl = true;
        Intrinsics.e(intent);
        Serializable serializable = intent.getSerializableExtra("entity");
        String string2 = "sourceType";
        this.d = n8 = intent.getIntExtra(string2, 0);
        if (serializable != null && (n8 = serializable instanceof RequestPostEntity) != 0) {
            serializable = (RequestPostEntity)serializable;
            this.c = serializable;
        }
        this.d();
    }

    private final void d() {
        Object object = this.c;
        if (object == null) {
            return;
        }
        object = lg.a.a;
        String string2 = g;
        int n8 = 4;
        Object object2 = object;
        a$a.f((a$a)object, string2, "disposePost", false, n8, null);
        string2 = g;
        String string3 = String.valueOf(this.c);
        object2 = object;
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = PublishManager.Companion.a();
        object2 = this.c;
        Intrinsics.e(object2);
        int n9 = this.d;
        ((PublishManager)object).publish((RequestPostEntity)object2, n9);
    }

    private static final void e(PublishService publishService, Intent intent) {
        publishService.c(intent);
    }

    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate() {
        Context context;
        super.onCreate();
        this.a = context = ((Context)this).getApplicationContext();
    }

    public void onDestroy() {
        a$a a$a = lg.a.a;
        String string2 = g;
        a$a.f(a$a, string2, "onDestroy", false, 4, null);
        f = false;
        this.stopForeground(true);
        super.onDestroy();
    }

    public int onStartCommand(Intent intent, int n8, int n9) {
        Object object = lg.a.a;
        String string2 = g;
        a$a.f((a$a)object, string2, "onStartCommand", false, 4, null);
        object = new l(this, intent);
        this.b((Runnable)object);
        return super.onStartCommand(intent, n8, n9);
    }
}

