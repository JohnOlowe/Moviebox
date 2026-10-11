/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.aethna.anehat.aethna;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.anateh.anehat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.anateh;
import com.transsion.ga.i;
import java.io.File;

public class athena {
    private static volatile athena a;
    private byte[] b;
    public boolean c;
    private String d;
    private String e;

    private athena() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        Exception exception2;
        block3: {
            boolean bl = this.c;
            if (bl) return this.c;
            String string2 = this.d;
            File file = new File(string2);
            try {
                boolean bl2 = file.exists();
                if (!bl2) {
                    this.c = bl = file.mkdirs();
                    return this.c;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            this.c = bl = true;
            return this.c;
        }
        String string3 = Log.getStackTraceString(exception2);
        aethna.b(string3);
        return this.c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static athena b() {
        Object object = a;
        if (object != null) return a;
        object = athena.class;
        synchronized (object) {
            try {
                athena athena2 = a;
                if (athena2 != null) return a;
                a = athena2 = new athena();
                return a;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public void a(String charSequence) {
        boolean bl = TextUtils.isEmpty(charSequence);
        if (bl) {
            return;
        }
        CharSequence charSequence2 = new StringBuilder();
        Object object = AthenaAnalytics.J().getFilesDir();
        charSequence2.append(object);
        object = File.separator;
        charSequence2.append((String)object);
        charSequence2.append((String)charSequence);
        charSequence = charSequence2.toString();
        this.d = charSequence;
        boolean bl2 = this.a();
        if (!bl2) {
            charSequence = AthenaAnalytics.J().getFilesDir().getPath();
            this.d = charSequence;
        }
        charSequence = new StringBuilder();
        charSequence2 = this.d;
        ((StringBuilder)charSequence).append((String)charSequence2);
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append("remote_config.cfg");
        charSequence = ((StringBuilder)charSequence).toString();
        this.e = charSequence;
    }

    public void a(byte[] byArray) {
        this.b = byArray;
    }

    public void b(String string2) {
        block10: {
            Object object = this.d;
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            if (bl) {
                return;
            }
            bl = this.a();
            if (bl) {
                Object object2 = this.e;
                object = new File((String)object2);
                object2 = this.b;
                try {
                    anehat.a((File)object, string2, (byte[])object2);
                }
                catch (Exception exception) {
                    object2 = new anateh("bufferSave", exception);
                    i i8 = i.a();
                    i8.c((anateh)object2);
                    bl = ((File)object).isDirectory();
                    if (!bl) break block10;
                    object = AthenaAnalytics.J();
                    object2 = this.e;
                    try {
                        com.transsion.athena.taaneh.athena.a((Context)object, (String)object2);
                    }
                    catch (Exception exception2) {
                        exception.printStackTrace();
                    }
                }
            }
        }
    }

    public String c() {
        Object object = this.d;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return null;
        }
        bl = this.a();
        if (bl) {
            Object object2 = this.e;
            object = new File((String)object2);
            object2 = this.b;
            try {
                return anehat.a((File)object, (byte[])object2);
            }
            catch (Exception exception) {
                Object object3 = new Bundle();
                Object object4 = "e";
                Object object5 = exception.getClass();
                object5 = ((Class)object5).getSimpleName();
                ((BaseBundle)object3).putString((String)object4, (String)object5);
                object4 = "pwd";
                object5 = this.b;
                object5 = com.transsion.athena.config.data.model.anehat.c((byte[])object5);
                ((BaseBundle)object3).putString((String)object4, (String)object5);
                object4 = "len";
                long l8 = ((File)object).length();
                ((BaseBundle)object3).putLong((String)object4, l8);
                object5 = "bufferRead";
                object4 = new anateh((String)object5, (Bundle)object3);
                object3 = i.a();
                ((i)object3).c((anateh)object4);
                object3 = AthenaAnalytics.J();
                try {
                    com.transsion.athena.taaneh.athena.b((Context)object3, (File)object);
                }
                catch (Exception exception2) {
                    exception.printStackTrace();
                }
            }
        }
        return null;
    }
}

