package com.transsion.baselib.helper;

import android.content.Context;
import android.view.OrientationEventListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g extends OrientationEventListener {

    /* renamed from: a  reason: collision with root package name */
    private final Function1 f52522a;

    /* renamed from: b  reason: collision with root package name */
    private final int f52523b = 500;

    /* renamed from: c  reason: collision with root package name */
    private long f52524c;

    /* renamed from: d  reason: collision with root package name */
    private int f52525d = -1;

    /* renamed from: e  reason: collision with root package name */
    private final int f52526e = 1;

    /* renamed from: f  reason: collision with root package name */
    private final int f52527f = 2;

    /* renamed from: g  reason: collision with root package name */
    private final int f52528g = 3;

    /* renamed from: h  reason: collision with root package name */
    private final int f52529h = 4;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(Context context, Function1 function1) {
        super(context);
        Intrinsics.h(context, "context");
        Intrinsics.h(function1, "callback");
        this.f52522a = function1;
    }

    public void onOrientationChanged(int i11) {
        if (i11 != -1 && System.currentTimeMillis() - this.f52524c >= ((long) this.f52523b)) {
            this.f52524c = System.currentTimeMillis();
            if (i11 >= 335 || i11 < 25) {
                int i12 = this.f52525d;
                int i13 = this.f52526e;
                if (i12 != i13) {
                    this.f52525d = i13;
                    this.f52522a.invoke(Boolean.TRUE);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("竖屏：");
                sb2.append(i11);
            } else if (65 <= i11 && i11 < 116) {
                int i14 = this.f52525d;
                int i15 = this.f52527f;
                if (i14 != i15) {
                    this.f52525d = i15;
                    this.f52522a.invoke(Boolean.FALSE);
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("横屏：");
                sb3.append(i11);
            } else if (155 <= i11 && i11 < 206) {
                int i16 = this.f52525d;
                int i17 = this.f52528g;
                if (i16 != i17) {
                    this.f52525d = i17;
                    this.f52522a.invoke(Boolean.TRUE);
                }
                StringBuilder sb4 = new StringBuilder();
                sb4.append("反向-竖屏：");
                sb4.append(i11);
            } else if (245 <= i11 && i11 < 296) {
                int i18 = this.f52525d;
                int i19 = this.f52529h;
                if (i18 != i19) {
                    this.f52525d = i19;
                    this.f52522a.invoke(Boolean.FALSE);
                }
                StringBuilder sb5 = new StringBuilder();
                sb5.append("反向-横屏：");
                sb5.append(i11);
            }
        }
    }
}
