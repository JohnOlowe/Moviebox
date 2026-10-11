package com.transsion.ninegridview.helper;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f56576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56577b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bitmap f56578c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Function2 f56579d;

    public /* synthetic */ a(AppCompatActivity appCompatActivity, String str, Bitmap bitmap, Function2 function2) {
        this.f56576a = appCompatActivity;
        this.f56577b = str;
        this.f56578c = bitmap;
        this.f56579d = function2;
    }

    public final Object invoke() {
        return FileHelper.s(this.f56576a, this.f56577b, this.f56578c, this.f56579d);
    }
}
