/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import android.content.Context;
import android.os.AsyncTask;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.compressor.image.Checker;
import com.transsion.compressor.image.a;
import com.transsion.compressor.image.b;
import com.transsion.compressor.image.d;
import com.transsion.compressor.image.e;
import com.transsion.compressor.image.g;
import com.transsion.compressor.image.h$a;
import com.transsion.compressor.image.i;
import com.transsion.compressor.image.j;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class h
implements Handler.Callback {
    private static Random h;
    private String a;
    private final boolean b;
    private final int c;
    private final e d;
    private final a e;
    private final List f;
    private final Handler g;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        NoSuchAlgorithmException noSuchAlgorithmException2;
        block3: {
            Random random;
            try {
                int n8 = Build.VERSION.SDK_INT;
                int n9 = 26;
                if (n8 >= n9) {
                    SecureRandom secureRandom = com.bytedance.sdk.component.utils.a.a();
                    h = secureRandom;
                    return;
                }
            }
            catch (NoSuchAlgorithmException noSuchAlgorithmException2) {
                break block3;
            }
            h = random = new Random();
            return;
        }
        String string2 = Log.getStackTraceString(noSuchAlgorithmException2);
        j.f(string2);
    }

    private h(h$a object) {
        boolean bl;
        int n8;
        Object object2 = h$a.g((h$a)object);
        this.a = object2;
        h$a.e((h$a)object);
        this.f = object2 = h$a.f((h$a)object);
        this.d = object2 = h$a.b((h$a)object);
        this.c = n8 = h$a.d((h$a)object);
        this.e = object2 = h$a.c((h$a)object);
        this.b = bl = h$a.a((h$a)object);
        object2 = Looper.getMainLooper();
        this.g = object = new Handler((Looper)object2, this);
    }

    /* synthetic */ h(h$a h$a, i i8) {
        this(h$a);
    }

    public static /* synthetic */ void a(h h9, d d9, Context context) {
        h9.f(d9, context);
    }

    static /* bridge */ /* synthetic */ void b(h h9, Context context) {
        h9.g(context);
    }

    private File c(Context object, d d9) {
        try {
            object = this.d((Context)object, d9);
            return object;
        }
        finally {
            d9.close();
        }
    }

    private File d(Context object, d object2) {
        Object object3 = Checker.SINGLE;
        Object object4 = ((Checker)((Object)object3)).extSuffix((d)object2);
        object = this.e((Context)object, (String)object4);
        object4 = this.e;
        if (object4 != null) {
            boolean bl;
            String string2 = object2.getPath();
            boolean bl2 = object4.a(string2);
            if (bl2 && (bl = ((Checker)((Object)object3)).needCompress((bl2 = this.c) ? 1 : 0, string2 = object2.getPath()))) {
                bl2 = this.b;
                object3 = new b((d)object2, (File)object, bl2);
                object = ((b)object3).a();
            } else {
                object2 = object2.getPath();
                object = new File((String)object2);
            }
        } else {
            int n8 = this.c;
            String string3 = object2.getPath();
            boolean bl = ((Checker)((Object)object3)).needCompress(n8, string3);
            if (bl) {
                n8 = this.b ? 1 : 0;
                object3 = new b((d)object2, (File)object, n8 != 0);
                object = ((b)object3).a();
            } else {
                object2 = object2.getPath();
                object = new File((String)object2);
            }
        }
        return object;
    }

    private File e(Context object, String object2) {
        Object object3 = this.a;
        int n8 = TextUtils.isEmpty((CharSequence)object3);
        if (n8 != 0 && (object = j.e((Context)object)) != null) {
            this.a = object = ((File)object).getAbsolutePath();
        }
        object = new StringBuilder();
        object3 = this.a;
        ((StringBuilder)object).append((String)object3);
        object3 = File.separator;
        ((StringBuilder)object).append((String)object3);
        long l8 = System.currentTimeMillis();
        ((StringBuilder)object).append(l8);
        object3 = h;
        int n9 = 1000;
        n8 = ((Random)object3).nextInt(n9);
        ((StringBuilder)object).append(n8);
        n8 = TextUtils.isEmpty((CharSequence)object2) ? 1 : 0;
        if (n8 != 0) {
            object2 = ".jpg";
        }
        ((StringBuilder)object).append((String)object2);
        object = ((StringBuilder)object).toString();
        object2 = new File((String)object);
        j.c((File)object2);
        return object2;
    }

    private /* synthetic */ void f(d object, Context object2) {
        Object object3 = this.g;
        int n8 = 1;
        object3 = ((Handler)object3).obtainMessage(n8);
        Object object4 = object.getPath();
        ((Message)object3).obj = object4;
        object4 = this.g;
        ((Handler)object4).sendMessage((Message)object3);
        object = this.c((Context)object2, (d)object);
        object2 = j.a((File)object);
        object3 = this.g;
        n8 = 0;
        object4 = null;
        object3 = ((Handler)object3).obtainMessage(0, object);
        object4 = new Bundle();
        String string2 = "tag_image_info";
        ((BaseBundle)object4).putIntArray(string2, (int[])object2);
        object2 = "tag_image_size";
        long l8 = ((File)object).length();
        long l9 = 1024L;
        l8 /= l9;
        ((BaseBundle)object4).putLong((String)object2, l8);
        ((Message)object3).setData((Bundle)object4);
        object = this.g;
        try {
            ((Handler)object).sendMessage((Message)object3);
        }
        catch (IOException iOException) {
            object2 = this.g;
            int n9 = 2;
            Message message = ((Handler)object2).obtainMessage(n9, iOException);
            ((Handler)object2).sendMessage(message);
        }
    }

    private void g(Context object) {
        boolean bl;
        int n8;
        Object object2;
        Object object3;
        Iterator iterator;
        if (object == null && (iterator = this.d) != null) {
            object3 = "context cannot be null";
            object2 = new NullPointerException((String)object3);
            iterator.onError((Throwable)object2);
        }
        if ((n8 = (iterator = this.f).size()) == 0 && (iterator = this.d) != null) {
            object = new NullPointerException("image file cannot be null");
            iterator.onError((Throwable)object);
            return;
        }
        iterator = this.f.iterator();
        while (bl = iterator.hasNext()) {
            object2 = (d)iterator.next();
            object3 = AsyncTask.SERIAL_EXECUTOR;
            g g9 = new g(this, (d)object2, (Context)object);
            object3.execute(g9);
            iterator.remove();
        }
    }

    public static h$a h(Context context) {
        context = context.getApplicationContext();
        h$a h$a = new h$a(context);
        return h$a;
    }

    public boolean handleMessage(Message object) {
        Object object2 = this.d;
        int n8 = 1;
        if (object2 == null) {
            return n8 != 0;
        }
        int n9 = ((Message)object).what;
        if (n9 != 0) {
            if (n9 != n8) {
                n8 = 2;
                if (n9 == n8) {
                    object = (Throwable)((Message)object).obj;
                    object2.onError((Throwable)object);
                }
            } else {
                object = (String)((Message)object).obj;
                object2.a((String)object);
            }
        } else {
            object2 = (File)((Message)object).obj;
            object = ((Message)object).getData();
            int[] nArray = ((BaseBundle)object).getIntArray("tag_image_info");
            String string2 = "tag_image_size";
            long l8 = ((BaseBundle)object).getLong(string2);
            object = this.d;
            object.b((File)object2, nArray, l8);
        }
        return false;
    }
}

