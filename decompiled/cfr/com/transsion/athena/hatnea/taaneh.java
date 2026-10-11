/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.content.Context;
import android.text.TextUtils;
import com.transsion.athena.config.data.model.aethna;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.anehat;
import com.transsion.athena.hatnea.ehanat;
import com.transsion.athena.taaneh.athena;
import com.transsion.ga.AthenaAnalytics;
import java.io.File;

public class taaneh
extends anateh {
    private final long c;
    private File d;
    private final aethna e;

    public taaneh(long l8, File file, aethna aethna2) {
        this.c = l8;
        this.d = file;
        this.e = aethna2;
    }

    protected void a() {
        int n8;
        Object object;
        int n9;
        int n10 = 0;
        String string2 = null;
        Object object2 = this.d;
        if (object2 != null && (n9 = ((File)object2).exists()) && (n9 = ((File)(object2 = this.d)).isFile()) && (n9 = ((String)(object2 = this.d.getName())).contains((CharSequence)(object = "upload")))) {
            block10: {
                object2 = this.d;
                try {
                    n8 = ((File)object2).exists() ? 1 : 0;
                    if (n8 == 0) break block10;
                }
                catch (Exception exception) {}
                object2 = ((File)object2).getPath();
                object = new com.transsion.athena.anateh.aethna((String)object2);
                object2 = object.a();
            }
            object2 = "";
            object = ((String)object2).split("\n");
            n8 = ((String[])object).length;
        } else {
            n9 = 0;
            object2 = null;
            n8 = 0;
            object = null;
        }
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (!bl && n8 > 0) {
            long l8 = this.c;
            object2 = ((String)object2).getBytes();
            aethna aethna2 = this.e;
            object2 = anehat.a(l8, (byte[])object2, n8, aethna2);
            n9 = ((ehanat)object2).a;
            if (n9) {
                com.transsion.athena.taaneh.aethna.b("PostEventFileTask requestByPost error");
                return;
            }
            object2 = this.d;
            if (object2 != null) {
                object2 = AthenaAnalytics.J();
                Comparable<File> comparable = this.d;
                n9 = athena.b((Context)object2, comparable) ? 1 : 0;
                l8 = this.c;
                comparable = l8;
                object = n8;
                object2 = n9 != 0;
                int n11 = 3;
                Object[] objectArray = new Object[n11];
                objectArray[0] = comparable;
                objectArray[1] = object;
                n10 = 2;
                objectArray[n10] = object2;
                string2 = "PostEventFileTask lines : %d, deleteFile : %s";
                com.transsion.athena.taaneh.aethna.c(string2, objectArray);
            }
        }
    }

    protected String c() {
        return "Upload-File";
    }
}

