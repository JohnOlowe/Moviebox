package com.transsion.push.service;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.k;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: source */
public abstract class JobIntentService extends Service {

    /* renamed from: h  reason: collision with root package name */
    static final Object f2008h = new Object();

    /* renamed from: i  reason: collision with root package name */
    static final HashMap f2009i = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    b f2010a;

    /* renamed from: b  reason: collision with root package name */
    h f2011b;

    /* renamed from: c  reason: collision with root package name */
    a f2012c;

    /* renamed from: d  reason: collision with root package name */
    boolean f2013d = false;

    /* renamed from: e  reason: collision with root package name */
    boolean f2014e = false;

    /* renamed from: f  reason: collision with root package name */
    boolean f2015f = false;

    /* renamed from: g  reason: collision with root package name */
    final ArrayList f2016g;

    /* compiled from: source */
    final class a extends AsyncTask {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e a11 = JobIntentService.this.a();
                if (a11 == null) {
                    return null;
                }
                try {
                    JobIntentService.this.e(a11.getIntent());
                    a11.a();
                } catch (Exception unused) {
                }
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onCancelled(Void voidR) {
            JobIntentService.this.f();
        }

        /* access modifiers changed from: protected */
        /* renamed from: c */
        public void onPostExecute(Void voidR) {
            JobIntentService.this.f();
        }
    }

    /* compiled from: source */
    interface b {
        IBinder a();

        e b();
    }

    /* compiled from: source */
    static final class c extends h {

        /* renamed from: d  reason: collision with root package name */
        private final Context f59752d;

        /* renamed from: e  reason: collision with root package name */
        private final PowerManager.WakeLock f59753e;

        /* renamed from: f  reason: collision with root package name */
        private final PowerManager.WakeLock f59754f;

        /* renamed from: g  reason: collision with root package name */
        boolean f59755g;

        /* renamed from: h  reason: collision with root package name */
        boolean f59756h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f59752d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f59753e = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f59754f = newWakeLock2;
            newWakeLock2.setReferenceCounted(false);
        }

        /* access modifiers changed from: package-private */
        public void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f59767a);
            if (this.f59752d.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.f59755g) {
                            this.f59755g = true;
                            if (!this.f59756h) {
                                this.f59753e.acquire(60000);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public void c() {
            synchronized (this) {
                try {
                    if (this.f59756h) {
                        if (this.f59755g) {
                            this.f59753e.acquire(60000);
                        }
                        this.f59756h = false;
                        this.f59754f.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void d() {
            synchronized (this) {
                try {
                    if (!this.f59756h) {
                        this.f59756h = true;
                        this.f59754f.acquire(600000);
                        this.f59753e.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void e() {
            synchronized (this) {
                this.f59755g = false;
            }
        }
    }

    /* compiled from: source */
    final class d implements e {

        /* renamed from: a  reason: collision with root package name */
        final Intent f59757a;

        /* renamed from: b  reason: collision with root package name */
        final int f59758b;

        d(Intent intent, int i11) {
            this.f59757a = intent;
            this.f59758b = i11;
        }

        public void a() {
            JobIntentService.this.stopSelf(this.f59758b);
        }

        public Intent getIntent() {
            return this.f59757a;
        }
    }

    /* compiled from: source */
    interface e {
        void a();

        Intent getIntent();
    }

    /* compiled from: source */
    static final class f extends JobServiceEngine implements b {

        /* renamed from: a  reason: collision with root package name */
        final JobIntentService f59760a;

        /* renamed from: b  reason: collision with root package name */
        final Object f59761b = new Object();

        /* renamed from: c  reason: collision with root package name */
        JobParameters f59762c;

        /* compiled from: source */
        final class a implements e {

            /* renamed from: a  reason: collision with root package name */
            final JobWorkItem f59763a;

            a(JobWorkItem jobWorkItem) {
                this.f59763a = jobWorkItem;
            }

            public void a() {
                synchronized (f.this.f59761b) {
                    JobParameters jobParameters = f.this.f59762c;
                    if (jobParameters != null) {
                        try {
                            k.a(jobParameters, this.f59763a);
                        } catch (SecurityException e11) {
                            Log.e("JobServiceEngineImpl", "SecurityException: Failed to run mParams.completeWork(mJobWork)!", e11);
                        } catch (IllegalArgumentException e12) {
                            Log.e("JobServiceEngineImpl", "IllegalArgumentException: Failed to run mParams.completeWork(mJobWork)!", e12);
                        }
                    }
                }
            }

            public Intent getIntent() {
                return this.f59763a.getIntent();
            }
        }

        f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f59760a = jobIntentService;
        }

        public IBinder a() {
            return getBinder();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0011, code lost:
            if (r1 == null) goto L_0x0026;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0013, code lost:
            androidx.core.app.j.a(r1).setExtrasClassLoader(r5.f59760a.getClassLoader());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0025, code lost:
            return new com.transsion.push.service.JobIntentService.f.a(r5, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
            return null;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.transsion.push.service.JobIntentService.e b() {
            /*
                r5 = this;
                java.lang.Object r0 = r5.f59761b
                monitor-enter(r0)
                android.app.job.JobParameters r1 = r5.f59762c     // Catch:{ all -> 0x000a }
                r2 = 0
                if (r1 != 0) goto L_0x000c
                monitor-exit(r0)     // Catch:{ all -> 0x000a }
                return r2
            L_0x000a:
                r1 = move-exception
                goto L_0x0031
            L_0x000c:
                android.app.job.JobWorkItem r1 = r1.dequeueWork()     // Catch:{ SecurityException -> 0x0027 }
                monitor-exit(r0)     // Catch:{ all -> 0x000a }
                if (r1 == 0) goto L_0x0026
                android.content.Intent r0 = r1.getIntent()
                com.transsion.push.service.JobIntentService r2 = r5.f59760a
                java.lang.ClassLoader r2 = r2.getClassLoader()
                r0.setExtrasClassLoader(r2)
                com.transsion.push.service.JobIntentService$f$a r0 = new com.transsion.push.service.JobIntentService$f$a
                r0.<init>(r1)
                return r0
            L_0x0026:
                return r2
            L_0x0027:
                r1 = move-exception
                java.lang.String r3 = "JobServiceEngineImpl"
                java.lang.String r4 = "Failed to run mParams.dequeueWork()!"
                android.util.Log.e(r3, r4, r1)     // Catch:{ all -> 0x000a }
                monitor-exit(r0)     // Catch:{ all -> 0x000a }
                return r2
            L_0x0031:
                monitor-exit(r0)     // Catch:{ all -> 0x000a }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.service.JobIntentService.f.b():com.transsion.push.service.JobIntentService$e");
        }

        public boolean onStartJob(JobParameters jobParameters) {
            this.f59762c = jobParameters;
            this.f59760a.c(false);
            return true;
        }

        public boolean onStopJob(JobParameters jobParameters) {
            boolean b11 = this.f59760a.b();
            synchronized (this.f59761b) {
                this.f59762c = null;
            }
            return b11;
        }
    }

    /* compiled from: source */
    static final class g extends h {

        /* renamed from: d  reason: collision with root package name */
        private final JobInfo f59765d;

        /* renamed from: e  reason: collision with root package name */
        private final JobScheduler f59766e;

        g(Context context, ComponentName componentName, int i11) {
            super(componentName);
            b(i11);
            this.f59765d = new JobInfo.Builder(i11, this.f59767a).setOverrideDeadline(0).build();
            this.f59766e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        /* access modifiers changed from: package-private */
        public void a(Intent intent) {
            int unused = this.f59766e.enqueue(this.f59765d, c.a(intent));
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2016g = null;
        } else {
            this.f2016g = new ArrayList();
        }
    }

    static h d(Context context, ComponentName componentName, boolean z10, int i11) {
        h cVar;
        HashMap hashMap = f2009i;
        h hVar = (h) hashMap.get(componentName);
        if (hVar == null) {
            if (Build.VERSION.SDK_INT < 26) {
                cVar = new c(context, componentName);
            } else if (z10) {
                cVar = new g(context, componentName, i11);
            } else {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            hVar = cVar;
            hashMap.put(componentName, hVar);
        }
        return hVar;
    }

    public static void enqueueWork(@NonNull Context context, @NonNull Class cls, int i11, @NonNull Intent intent) {
        enqueueWork(context, new ComponentName(context, cls), i11, intent);
    }

    /* access modifiers changed from: package-private */
    public e a() {
        b bVar = this.f2010a;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.f2016g) {
            try {
                if (this.f2016g.size() <= 0) {
                    return null;
                }
                e eVar = (e) this.f2016g.remove(0);
                return eVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean b() {
        a aVar = this.f2012c;
        if (aVar != null) {
            aVar.cancel(this.f2013d);
        }
        this.f2014e = true;
        return onStopCurrentWork();
    }

    /* access modifiers changed from: package-private */
    public void c(boolean z10) {
        if (this.f2012c == null) {
            this.f2012c = new a();
            h hVar = this.f2011b;
            if (hVar != null && z10) {
                hVar.d();
            }
            try {
                this.f2012c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            } catch (Exception e11) {
                Log.e("JobIntentService", "RejectedExecutionException: rejected from java.util.concurrent.ThreadPoolExecutor", e11);
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void e(Intent intent);

    /* access modifiers changed from: package-private */
    public void f() {
        ArrayList arrayList = this.f2016g;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f2012c = null;
                    ArrayList arrayList2 = this.f2016g;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        c(false);
                    } else if (!this.f2015f) {
                        this.f2011b.c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public boolean isStopped() {
        return this.f2014e;
    }

    public IBinder onBind(@NonNull Intent intent) {
        b bVar = this.f2010a;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2010a = new f(this);
            this.f2011b = null;
            return;
        }
        this.f2010a = null;
        this.f2011b = d(this, new ComponentName(this, getClass()), false, 0);
    }

    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f2016g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f2015f = true;
                this.f2011b.c();
            }
        }
    }

    public int onStartCommand(@Nullable Intent intent, int i11, int i12) {
        if (this.f2016g == null) {
            return 2;
        }
        this.f2011b.e();
        synchronized (this.f2016g) {
            ArrayList arrayList = this.f2016g;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i12));
            c(true);
        }
        return 3;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    public void setInterruptIfStopped(boolean z10) {
        this.f2013d = z10;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:3|4|5|6|7|9|10) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0013 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void enqueueWork(@androidx.annotation.NonNull android.content.Context r2, @androidx.annotation.NonNull android.content.ComponentName r3, int r4, @androidx.annotation.NonNull android.content.Intent r5) {
        /*
            if (r5 == 0) goto L_0x0017
            java.lang.Object r0 = f2008h
            monitor-enter(r0)
            r1 = 1
            com.transsion.push.service.JobIntentService$h r2 = d(r2, r3, r1, r4)     // Catch:{ all -> 0x0011 }
            r2.b(r4)     // Catch:{ all -> 0x0011 }
            r2.a(r5)     // Catch:{ IllegalStateException -> 0x0013 }
            goto L_0x0013
        L_0x0011:
            r2 = move-exception
            goto L_0x0015
        L_0x0013:
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            return
        L_0x0015:
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            throw r2
        L_0x0017:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "work must not be null"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.service.JobIntentService.enqueueWork(android.content.Context, android.content.ComponentName, int, android.content.Intent):void");
    }

    /* compiled from: source */
    static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f59767a;

        /* renamed from: b  reason: collision with root package name */
        boolean f59768b;

        /* renamed from: c  reason: collision with root package name */
        int f59769c;

        h(ComponentName componentName) {
            this.f59767a = componentName;
        }

        /* access modifiers changed from: package-private */
        public abstract void a(Intent intent);

        /* access modifiers changed from: package-private */
        public void b(int i11) {
            if (!this.f59768b) {
                this.f59768b = true;
                this.f59769c = i11;
            } else if (this.f59769c != i11) {
                throw new IllegalArgumentException("Given job ID " + i11 + " is different than previous " + this.f59769c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }
}
