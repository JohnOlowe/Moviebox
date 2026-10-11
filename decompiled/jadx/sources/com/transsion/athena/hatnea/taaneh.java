package com.transsion.athena.hatnea;

import android.text.TextUtils;
import com.transsion.athena.config.data.model.aethna;
import com.transsion.athena.taaneh.athena;
import com.transsion.ga.AthenaAnalytics;
import java.io.File;

/* compiled from: source */
public class taaneh extends anateh {

    /* renamed from: c  reason: collision with root package name */
    private final long f52093c;

    /* renamed from: d  reason: collision with root package name */
    private File f52094d;

    /* renamed from: e  reason: collision with root package name */
    private final aethna f52095e;

    public taaneh(long j11, File file, aethna aethna) {
        this.f52093c = j11;
        this.f52094d = file;
        this.f52095e = aethna;
    }

    /* access modifiers changed from: protected */
    public void a() {
        int i11;
        String str;
        File file = this.f52094d;
        if (file == null || !file.exists() || !this.f52094d.isFile() || !this.f52094d.getName().contains("upload")) {
            str = null;
            i11 = 0;
        } else {
            File file2 = this.f52094d;
            try {
                if (!file2.exists()) {
                    str = "";
                    i11 = str.split("\n").length;
                } else {
                    str = new com.transsion.athena.anateh.aethna(file2.getPath()).a();
                    i11 = str.split("\n").length;
                }
            } catch (Exception unused) {
            }
        }
        if (!TextUtils.isEmpty(str) && i11 > 0) {
            if (anehat.a(this.f52093c, str.getBytes(), i11, this.f52095e).f52077a != 0) {
                com.transsion.athena.taaneh.aethna.b("PostEventFileTask requestByPost error");
            } else if (this.f52094d != null) {
                com.transsion.athena.taaneh.aethna.c("PostEventFileTask lines : %d, deleteFile : %s", Long.valueOf(this.f52093c), Integer.valueOf(i11), Boolean.valueOf(athena.b(AthenaAnalytics.J(), this.f52094d)));
            }
        }
    }

    /* access modifiers changed from: protected */
    public String c() {
        return "Upload-File";
    }
}
