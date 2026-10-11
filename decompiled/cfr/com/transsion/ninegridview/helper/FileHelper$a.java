/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class FileHelper$a {
    private File a;

    public FileHelper$a() {
        this(null, 1, null);
    }

    public FileHelper$a(File file) {
        this.a = file;
    }

    public /* synthetic */ FileHelper$a(File file, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            file = null;
        }
        this(file);
    }

    public final File a() {
        return this.a;
    }

    public final void b(File file) {
        this.a = file;
    }
}

