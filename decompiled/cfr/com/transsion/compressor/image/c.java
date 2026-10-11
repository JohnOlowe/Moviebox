/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import com.transsion.compressor.image.d;
import java.io.IOException;
import java.io.InputStream;

public abstract class c
implements d {
    private InputStream a;

    public abstract InputStream a();

    /*
     * Unable to fully structure code
     */
    public void close() {
        var1_1 = this.a;
        if (var1_1 != null) {
            try {
                var1_1.close();
lbl5:
                // 2 sources

                while (true) {
                    this.a = null;
                    break;
                }
            }
            catch (Throwable var1_2) {
                this.a = null;
                throw var1_2;
            }
        }
        return;
        catch (IOException v0) {
            ** continue;
        }
    }

    public InputStream open() {
        InputStream inputStream;
        this.close();
        this.a = inputStream = this.a();
        return inputStream;
    }
}

