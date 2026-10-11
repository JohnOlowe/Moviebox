/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.content.ComponentName;
import android.content.Intent;

abstract class JobIntentService$h {
    final ComponentName a;
    boolean b;
    int c;

    JobIntentService$h(ComponentName componentName) {
        this.a = componentName;
    }

    abstract void a(Intent var1);

    void b(int n8) {
        block4: {
            block3: {
                int n9;
                block2: {
                    n9 = this.b;
                    if (n9 != 0) break block2;
                    n9 = 1;
                    this.b = n9;
                    this.c = n8;
                    break block3;
                }
                n9 = this.c;
                if (n9 != n8) break block4;
            }
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given job ID ");
        stringBuilder.append(n8);
        stringBuilder.append(" is different than previous ");
        n8 = this.c;
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}

