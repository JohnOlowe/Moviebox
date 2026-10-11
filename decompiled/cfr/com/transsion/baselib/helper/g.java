/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import android.content.Context;
import android.view.OrientationEventListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class g
extends OrientationEventListener {
    private final Function1 a;
    private final int b;
    private long c;
    private int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;

    public g(Context context, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(function1, "callback");
        super(context);
        this.a = function1;
        this.b = 500;
        this.d = -1;
        this.e = 1;
        this.f = 2;
        this.g = 3;
        this.h = 4;
    }

    public void onOrientationChanged(int n8) {
        int n9 = -1;
        if (n8 != n9) {
            long l8 = System.currentTimeMillis();
            long l9 = this.c;
            int n10 = this.b;
            long l10 = (l8 -= l9) - (l9 = (long)n10);
            n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n9 >= 0) {
                this.c = l8 = System.currentTimeMillis();
                n9 = 335;
                if (n8 < n9 && n8 >= (n9 = 25)) {
                    n9 = 65;
                    if (n9 <= n8 && n8 < (n9 = 116)) {
                        Object object;
                        Object object2;
                        n9 = this.d;
                        int n11 = this.f;
                        if (n9 != n11) {
                            this.d = n11;
                            object2 = this.a;
                            object = Boolean.FALSE;
                            object2.invoke(object);
                        }
                        object2 = new StringBuilder();
                        object = "\u6a2a\u5c4f\uff1a";
                        ((StringBuilder)object2).append((String)object);
                        ((StringBuilder)object2).append(n8);
                    } else {
                        n9 = 155;
                        if (n9 <= n8 && n8 < (n9 = 206)) {
                            Object object;
                            Object object3;
                            n9 = this.d;
                            int n12 = this.g;
                            if (n9 != n12) {
                                this.d = n12;
                                object3 = this.a;
                                object = Boolean.TRUE;
                                object3.invoke(object);
                            }
                            object3 = new StringBuilder();
                            object = "\u53cd\u5411-\u7ad6\u5c4f\uff1a";
                            ((StringBuilder)object3).append((String)object);
                            ((StringBuilder)object3).append(n8);
                        } else {
                            n9 = 245;
                            if (n9 <= n8 && n8 < (n9 = 296)) {
                                Object object;
                                Object object4;
                                n9 = this.d;
                                int n13 = this.h;
                                if (n9 != n13) {
                                    this.d = n13;
                                    object4 = this.a;
                                    object = Boolean.FALSE;
                                    object4.invoke(object);
                                }
                                object4 = new StringBuilder();
                                object = "\u53cd\u5411-\u6a2a\u5c4f\uff1a";
                                ((StringBuilder)object4).append((String)object);
                                ((StringBuilder)object4).append(n8);
                            }
                        }
                    }
                } else {
                    Object object;
                    Object object5;
                    n9 = this.d;
                    int n14 = this.e;
                    if (n9 != n14) {
                        this.d = n14;
                        object5 = this.a;
                        object = Boolean.TRUE;
                        object5.invoke(object);
                    }
                    object5 = new StringBuilder();
                    object = "\u7ad6\u5c4f\uff1a";
                    ((StringBuilder)object5).append((String)object);
                    ((StringBuilder)object5).append(n8);
                }
            }
        }
    }
}

