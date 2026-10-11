/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test;

import androidx.appcompat.app.AppCompatActivity;
import oi.b;
import oi.b$a;

public abstract class TestBaseActivity
extends AppCompatActivity
implements b {
    public String getClassTag() {
        return b$a.a(this);
    }

    public String getSceneId() {
        return "";
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        b$a.b(this, n8, string2, string3, bl);
    }
}

