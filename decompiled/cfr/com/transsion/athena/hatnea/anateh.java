/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.os.Handler;
import com.transsion.athena.hatnea.athena;

public abstract class anateh
implements Runnable {
    protected Handler a;
    protected Thread b;

    protected anateh() {
    }

    protected anateh(Handler handler) {
        this.a = handler;
    }

    protected abstract void a();

    public String b() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Task-Athena-");
        String string2 = this.c();
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    protected abstract String c();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        Throwable throwable2222222;
        Object object;
        block4: {
            object = Thread.currentThread();
            this.b = object;
            object = ((Thread)object).getName();
            Thread thread = this.b;
            String string2 = this.b();
            thread.setName(string2);
            this.a();
            athena.a().b(this);
            thread = this.b;
            thread.setName((String)object);
            return;
            {
                catch (Throwable throwable2222222) {
                    break block4;
                }
                catch (Exception exception) {}
                {
                    exception.printStackTrace();
                    athena.a().b(this);
                    Thread thread2 = this.b;
                    thread2.setName((String)object);
                }
            }
            return;
        }
        athena.a().b(this);
        this.b.setName((String)object);
        throw throwable2222222;
    }
}

