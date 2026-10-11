/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.transsion.push.service.JobIntentService$a;
import com.transsion.push.service.JobIntentService$b;
import com.transsion.push.service.JobIntentService$c;
import com.transsion.push.service.JobIntentService$d;
import com.transsion.push.service.JobIntentService$e;
import com.transsion.push.service.JobIntentService$f;
import com.transsion.push.service.JobIntentService$g;
import com.transsion.push.service.JobIntentService$h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;

public abstract class JobIntentService
extends Service {
    static final Object h;
    static final HashMap i;
    JobIntentService$b a;
    JobIntentService$h b;
    JobIntentService$a c;
    boolean d;
    boolean e;
    boolean f;
    final ArrayList g;

    static {
        HashMap hashMap = new HashMap();
        h = hashMap;
        i = hashMap = new HashMap();
    }

    public JobIntentService() {
        ArrayList arrayList = null;
        this.d = false;
        this.e = false;
        this.f = false;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            n8 = 0;
            arrayList = null;
            this.g = null;
        } else {
            this.g = arrayList = new ArrayList();
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    static JobIntentService$h d(Context object, ComponentName componentName, boolean bl, int n8) {
        HashMap hashMap = i;
        JobIntentService$h jobIntentService$h = (JobIntentService$h)hashMap.get(componentName);
        if (jobIntentService$h == null) {
            void var8_9;
            int n9 = Build.VERSION.SDK_INT;
            int n10 = 26;
            if (n9 >= n10) {
                if (!bl) {
                    object = new IllegalArgumentException("Can't be here without a job id");
                    throw object;
                }
                JobIntentService$g jobIntentService$g = new JobIntentService$g((Context)object, componentName, n8);
            } else {
                JobIntentService$c jobIntentService$c = new JobIntentService$c((Context)object, componentName);
            }
            jobIntentService$h = var8_9;
            hashMap.put(componentName, var8_9);
        }
        return jobIntentService$h;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void enqueueWork(Context object, ComponentName componentName, int n8, Intent intent) {
        if (intent == null) {
            object = new IllegalArgumentException("work must not be null");
            throw object;
        }
        Object object2 = h;
        synchronized (object2) {
            boolean bl = true;
            try {
                object = JobIntentService.d((Context)object, componentName, bl, n8);
                ((JobIntentService$h)object).b(n8);
                try {
                    ((JobIntentService$h)object).a(intent);
                }
                catch (IllegalStateException illegalStateException) {}
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    public static void enqueueWork(Context context, Class clazz, int n8, Intent intent) {
        ComponentName componentName = new ComponentName(context, clazz);
        JobIntentService.enqueueWork(context, componentName, n8, intent);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    JobIntentService$e a() {
        Object object = this.a;
        if (object != null) {
            return object.b();
        }
        object = this.g;
        synchronized (object) {
            try {
                Object object2 = this.g;
                int n8 = ((ArrayList)object2).size();
                if (n8 <= 0) return null;
                object2 = this.g;
                object2 = ((ArrayList)object2).remove(0);
                return (JobIntentService$e)object2;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    boolean b() {
        JobIntentService$a jobIntentService$a = this.c;
        if (jobIntentService$a != null) {
            boolean bl = this.d;
            jobIntentService$a.cancel(bl);
        }
        this.e = true;
        return this.onStopCurrentWork();
    }

    void c(boolean bl) {
        Object object = this.c;
        if (object == null) {
            object = new JobIntentService$a(this);
            this.c = object;
            object = this.b;
            if (object != null && bl) {
                ((JobIntentService$h)object).d();
            }
            JobIntentService$a jobIntentService$a = this.c;
            object = AsyncTask.THREAD_POOL_EXECUTOR;
            Void[] voidArray = null;
            voidArray = new Void[]{};
            try {
                jobIntentService$a.executeOnExecutor((Executor)object, voidArray);
            }
            catch (Exception exception) {
                object = "JobIntentService";
                voidArray = "RejectedExecutionException: rejected from java.util.concurrent.ThreadPoolExecutor";
                Log.e((String)object, (String)voidArray, exception);
            }
        }
    }

    protected abstract void e(Intent var1);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void f() {
        ArrayList arrayList = this.g;
        if (arrayList == null) return;
        synchronized (arrayList) {
            Throwable throwable2;
            block5: {
                block4: {
                    Object object;
                    int n8;
                    block3: {
                        n8 = 0;
                        object = null;
                        try {
                            this.c = null;
                            object = this.g;
                            if (object == null || (n8 = ((ArrayList)object).size()) <= 0) break block3;
                            n8 = 0;
                            object = null;
                            this.c(false);
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    n8 = this.f ? 1 : 0;
                    if (n8 != 0) return;
                    object = this.b;
                    ((JobIntentService$h)object).c();
                }
                return;
            }
            throw throwable2;
        }
    }

    public boolean isStopped() {
        return this.e;
    }

    public IBinder onBind(Intent object) {
        object = this.a;
        if (object != null) {
            return object.a();
        }
        return null;
    }

    public void onCreate() {
        super.onCreate();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            JobIntentService$f jobIntentService$f = new JobIntentService$f(this);
            this.a = jobIntentService$f;
            this.b = null;
        } else {
            this.a = null;
            Class<?> clazz = this.getClass();
            Object object = new ComponentName((Context)this, clazz);
            n9 = 0;
            clazz = null;
            this.b = object = JobIntentService.d(this, (ComponentName)object, false, 0);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.g;
        if (arrayList == null) return;
        synchronized (arrayList) {
            boolean bl;
            this.f = bl = true;
            JobIntentService$h jobIntentService$h = this.b;
            jobIntentService$h.c();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int onStartCommand(Intent intent, int n8, int n9) {
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            return 2;
        }
        this.b.e();
        arrayList = this.g;
        synchronized (arrayList) {
            ArrayList arrayList2 = this.g;
            if (intent == null) {
                intent = new Intent();
            }
            JobIntentService$d jobIntentService$d = new JobIntentService$d(this, intent, n9);
            arrayList2.add(jobIntentService$d);
            boolean bl = true;
            this.c(bl);
            return 3;
        }
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    public void setInterruptIfStopped(boolean bl) {
        this.d = bl;
    }
}

