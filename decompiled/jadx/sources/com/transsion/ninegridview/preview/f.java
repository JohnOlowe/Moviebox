package com.transsion.ninegridview.preview;

import java.io.File;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class f implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImagePreviewActivity f56607a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f56608b;

    public /* synthetic */ f(ImagePreviewActivity imagePreviewActivity, long j11) {
        this.f56607a = imagePreviewActivity;
        this.f56608b = j11;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ImagePreviewActivity.imageShareClick$lambda$5(this.f56607a, this.f56608b, ((Boolean) obj).booleanValue(), (File) obj2);
    }
}
