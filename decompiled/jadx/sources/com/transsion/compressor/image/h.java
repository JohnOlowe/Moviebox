package com.transsion.compressor.image;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* compiled from: source */
public class h implements Handler.Callback {

    /* renamed from: h  reason: collision with root package name */
    private static Random f53186h;

    /* renamed from: a  reason: collision with root package name */
    private String f53187a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f53188b;

    /* renamed from: c  reason: collision with root package name */
    private final int f53189c;

    /* renamed from: d  reason: collision with root package name */
    private final e f53190d;

    /* renamed from: e  reason: collision with root package name */
    private final a f53191e;

    /* renamed from: f  reason: collision with root package name */
    private final List f53192f;

    /* renamed from: g  reason: collision with root package name */
    private final Handler f53193g;

    /* compiled from: source */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Context f53194a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f53195b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public boolean f53196c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f53197d = 100;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public e f53198e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public a f53199f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public final List f53200g;

        /* renamed from: com.transsion.compressor.image.h$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        class C0674a extends c {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f53201b;

            C0674a(String str) {
                this.f53201b = str;
            }

            public InputStream a() {
                return new FileInputStream(this.f53201b);
            }

            public String getPath() {
                return this.f53201b;
            }
        }

        a(Context context) {
            this.f53194a = context;
            this.f53200g = new ArrayList();
        }

        private h h() {
            return new h(this);
        }

        public void i() {
            try {
                File e11 = j.e(this.f53194a);
                if (e11 != null) {
                    this.f53195b = e11.getAbsolutePath();
                }
                j.d(new File(this.f53195b));
            } catch (Exception unused) {
            }
        }

        public a j(a aVar) {
            this.f53199f = aVar;
            return this;
        }

        public void k() {
            h().g(this.f53194a);
        }

        public a l(String str) {
            this.f53200g.add(new C0674a(str));
            return this;
        }

        public a m(e eVar) {
            this.f53198e = eVar;
            return this;
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                f53186h = SecureRandom.getInstanceStrong();
            } else {
                f53186h = new Random();
            }
        } catch (NoSuchAlgorithmException e11) {
            j.f(Log.getStackTraceString(e11));
        }
    }

    private File c(Context context, d dVar) {
        try {
            return d(context, dVar);
        } finally {
            dVar.close();
        }
    }

    private File d(Context context, d dVar) {
        Checker checker = Checker.SINGLE;
        File e11 = e(context, checker.extSuffix(dVar));
        a aVar = this.f53191e;
        if (aVar != null) {
            if (!aVar.a(dVar.getPath()) || !checker.needCompress(this.f53189c, dVar.getPath())) {
                return new File(dVar.getPath());
            }
            return new b(dVar, e11, this.f53188b).a();
        } else if (checker.needCompress(this.f53189c, dVar.getPath())) {
            return new b(dVar, e11, this.f53188b).a();
        } else {
            return new File(dVar.getPath());
        }
    }

    private File e(Context context, String str) {
        File e11;
        if (TextUtils.isEmpty(this.f53187a) && (e11 = j.e(context)) != null) {
            this.f53187a = e11.getAbsolutePath();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f53187a);
        sb2.append(File.separator);
        sb2.append(System.currentTimeMillis());
        sb2.append(f53186h.nextInt(1000));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb2.append(str);
        File file = new File(sb2.toString());
        j.c(file);
        return file;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(d dVar, Context context) {
        try {
            Message obtainMessage = this.f53193g.obtainMessage(1);
            obtainMessage.obj = dVar.getPath();
            this.f53193g.sendMessage(obtainMessage);
            File c11 = c(context, dVar);
            int[] a11 = j.a(c11);
            Message obtainMessage2 = this.f53193g.obtainMessage(0, c11);
            Bundle bundle = new Bundle();
            bundle.putIntArray("tag_image_info", a11);
            bundle.putLong("tag_image_size", c11.length() / 1024);
            obtainMessage2.setData(bundle);
            this.f53193g.sendMessage(obtainMessage2);
        } catch (IOException e11) {
            Handler handler = this.f53193g;
            handler.sendMessage(handler.obtainMessage(2, e11));
        }
    }

    /* access modifiers changed from: private */
    public void g(Context context) {
        e eVar;
        e eVar2;
        if (context == null && (eVar2 = this.f53190d) != null) {
            eVar2.onError(new NullPointerException("context cannot be null"));
        }
        if (this.f53192f.size() != 0 || (eVar = this.f53190d) == null) {
            Iterator it = this.f53192f.iterator();
            while (it.hasNext()) {
                AsyncTask.SERIAL_EXECUTOR.execute(new g(this, (d) it.next(), context));
                it.remove();
            }
            return;
        }
        eVar.onError(new NullPointerException("image file cannot be null"));
    }

    public static a h(Context context) {
        return new a(context.getApplicationContext());
    }

    public boolean handleMessage(Message message) {
        e eVar = this.f53190d;
        if (eVar == null) {
            return true;
        }
        int i11 = message.what;
        if (i11 == 0) {
            Bundle data = message.getData();
            int[] intArray = data.getIntArray("tag_image_info");
            long j11 = data.getLong("tag_image_size");
            this.f53190d.b((File) message.obj, intArray, j11);
            return false;
        } else if (i11 == 1) {
            eVar.a((String) message.obj);
            return false;
        } else if (i11 != 2) {
            return false;
        } else {
            eVar.onError((Throwable) message.obj);
            return false;
        }
    }

    private h(a aVar) {
        this.f53187a = aVar.f53195b;
        f unused = aVar.getClass();
        this.f53192f = aVar.f53200g;
        this.f53190d = aVar.f53198e;
        this.f53189c = aVar.f53197d;
        this.f53191e = aVar.f53199f;
        this.f53188b = aVar.f53196c;
        this.f53193g = new Handler(Looper.getMainLooper(), this);
    }
}
