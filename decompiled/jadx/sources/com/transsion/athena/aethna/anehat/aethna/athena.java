package com.transsion.athena.aethna.anehat.aethna;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.transsion.athena.anateh.anehat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.anateh;
import com.transsion.ga.i;
import java.io.File;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    private static volatile athena f51854a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51855b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f51856c;

    /* renamed from: d  reason: collision with root package name */
    private String f51857d;

    /* renamed from: e  reason: collision with root package name */
    private String f51858e;

    private athena() {
    }

    public static athena b() {
        if (f51854a == null) {
            synchronized (athena.class) {
                try {
                    if (f51854a == null) {
                        f51854a = new athena();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f51854a;
    }

    public void a(@NonNull String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AthenaAnalytics.J().getFilesDir());
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(str);
            this.f51857d = sb2.toString();
            if (!a()) {
                this.f51857d = AthenaAnalytics.J().getFilesDir().getPath();
            }
            this.f51858e = this.f51857d + str2 + "remote_config.cfg";
        }
    }

    @Nullable
    public String c() {
        if (!TextUtils.isEmpty(this.f51857d) && a()) {
            File file = new File(this.f51858e);
            try {
                return anehat.a(file, this.f51855b);
            } catch (Exception e11) {
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("e", e11.getClass().getSimpleName());
                    bundle.putString("pwd", com.transsion.athena.config.data.model.anehat.c(this.f51855b));
                    bundle.putLong("len", file.length());
                    i.a().c(new anateh("bufferRead", bundle));
                    com.transsion.athena.taaneh.athena.b(AthenaAnalytics.J(), file);
                } catch (Exception unused) {
                    e11.printStackTrace();
                }
            }
        }
        return null;
    }

    public void a(byte[] bArr) {
        this.f51855b = bArr;
    }

    private boolean a() {
        if (!this.f51856c) {
            File file = new File(this.f51857d);
            try {
                if (!file.exists()) {
                    this.f51856c = file.mkdirs();
                } else {
                    this.f51856c = true;
                }
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this.f51856c;
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(this.f51857d) && a()) {
            File file = new File(this.f51858e);
            try {
                anehat.a(file, str, this.f51855b);
            } catch (Exception e11) {
                i.a().c(new anateh("bufferSave", (Throwable) e11));
                try {
                    if (file.isDirectory()) {
                        com.transsion.athena.taaneh.athena.a(AthenaAnalytics.J(), this.f51858e);
                    }
                } catch (Exception unused) {
                    e11.printStackTrace();
                }
            }
        }
    }
}
