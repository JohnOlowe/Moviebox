/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.test.TestAdActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdActivity$a {
    private TestAdActivity$a() {
    }

    public /* synthetic */ TestAdActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(AppCompatActivity appCompatActivity) {
        Intrinsics.h(appCompatActivity, "activity");
        Intent intent = new Intent(appCompatActivity, TestAdActivity.class);
        ((Context)appCompatActivity).startActivity(intent);
    }
}

