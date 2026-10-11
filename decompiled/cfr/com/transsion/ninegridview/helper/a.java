/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ninegridview.helper.FileHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

public final class a
implements Function0 {
    public final /* synthetic */ AppCompatActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bitmap c;
    public final /* synthetic */ Function2 d;

    public /* synthetic */ a(AppCompatActivity appCompatActivity, String string2, Bitmap bitmap2, Function2 function2) {
        this.a = appCompatActivity;
        this.b = string2;
        this.c = bitmap2;
        this.d = function2;
    }

    public final Object invoke() {
        AppCompatActivity appCompatActivity = this.a;
        String string2 = this.b;
        Bitmap bitmap2 = this.c;
        Function2 function2 = this.d;
        return FileHelper.a(appCompatActivity, string2, bitmap2, function2);
    }
}

