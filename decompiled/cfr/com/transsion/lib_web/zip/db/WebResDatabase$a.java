/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class WebResDatabase$a
extends c {
    WebResDatabase$a() {
        super(1, 2);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN postId TEXT");
        d9.E("ALTER TABLE AUDIO ADD COLUMN ops TEXT");
    }
}

