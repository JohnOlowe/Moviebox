/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import kotlin.jvm.internal.Intrinsics;

public final class BaseLibWebFragment$d
implements View.OnTouchListener {
    private float a;
    private float b;
    private boolean c;
    private final int d;

    BaseLibWebFragment$d(BridgeWebView bridgeWebView) {
        int n8;
        this.d = n8 = ViewConfiguration.get(bridgeWebView.getContext()).getScaledTouchSlop();
    }

    public boolean onTouch(View object, MotionEvent motionEvent) {
        block6: {
            float f9;
            float f10;
            boolean bl;
            block3: {
                block4: {
                    float f11;
                    float f12;
                    int n8;
                    float f13;
                    float f14;
                    float f15;
                    float f16;
                    block5: {
                        Intrinsics.h(object, "v");
                        String string2 = "event";
                        Intrinsics.h(motionEvent, string2);
                        boolean bl3 = motionEvent.getAction();
                        bl = true;
                        if (!bl3) break block3;
                        if (bl3 == bl) break block4;
                        boolean bl2 = 2 != 0;
                        f16 = 2.8E-45f;
                        if (bl3 == bl2) break block5;
                        boolean bl4 = 3 != 0;
                        float f17 = 4.2E-45f;
                        if (bl3 == bl4) break block4;
                        break block6;
                    }
                    float f18 = motionEvent.getX();
                    f16 = this.a;
                    f18 = Math.abs(f18 - f16);
                    float f19 = motionEvent.getY();
                    f16 = this.b;
                    f19 = Math.abs(f19 - f16);
                    boolean bl5 = this.c;
                    if (!(bl5 || (f15 = (f14 = f18 - (f13 = (float)(n8 = this.d))) == 0.0f ? (char)'\u0000' : (f14 > 0.0f ? (char)'\u0001' : '\uffffffff')) <= 0 && (f12 = (f11 = f19 - (f16 = (float)n8)) == 0.0f ? (char)'\u0000' : (f11 > 0.0f ? (char)'\u0001' : '\uffffffff')) <= 0)) {
                        this.c = bl;
                        int n9 = 1067030938;
                        f16 = 1.2f;
                        float f20 = f18 - (f19 *= f16);
                        float f21 = f20 == 0.0f ? (char)'\u0000' : (f20 > 0.0f ? (char)'\u0001' : '\uffffffff');
                        if (f21 > 0) {
                            object = ((View)object).getParent();
                            object.requestDisallowInterceptTouchEvent(false);
                        } else {
                            object = ((View)object).getParent();
                            object.requestDisallowInterceptTouchEvent(bl);
                        }
                    }
                    break block6;
                }
                object = ((View)object).getParent();
                object.requestDisallowInterceptTouchEvent(false);
                this.c = false;
                break block6;
            }
            this.a = f10 = motionEvent.getX();
            this.b = f9 = motionEvent.getY();
            object = ((View)object).getParent();
            object.requestDisallowInterceptTouchEvent(bl);
            this.c = false;
        }
        return false;
    }
}

