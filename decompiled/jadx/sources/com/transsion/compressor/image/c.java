package com.transsion.compressor.image;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: source */
public abstract class c implements d {

    /* renamed from: a  reason: collision with root package name */
    private InputStream f53182a;

    public abstract InputStream a();

    public void close() {
        InputStream inputStream = this.f53182a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            } catch (Throwable th2) {
                this.f53182a = null;
                throw th2;
            }
            this.f53182a = null;
        }
    }

    public InputStream open() {
        close();
        InputStream a11 = a();
        this.f53182a = a11;
        return a11;
    }
}
