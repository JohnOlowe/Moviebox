/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.os.Handler;
import android.os.Looper;
import com.transsion.audio.view.FloatingMagnetView;

public class FloatingMagnetView$MoveAnimator
implements Runnable {
    private float destinationX;
    private float destinationY;
    private final Handler handler;
    private long startingTime;
    final /* synthetic */ FloatingMagnetView this$0;

    protected FloatingMagnetView$MoveAnimator(FloatingMagnetView object) {
        this.this$0 = object;
        Looper looper = Looper.getMainLooper();
        this.handler = object = new Handler(looper);
    }

    private void stop() {
        this.handler.removeCallbacks(this);
    }

    public void run() {
        Object object = this.this$0.getRootView();
        if (object != null && (object = this.this$0.getRootView().getParent()) != null) {
            long l8 = System.currentTimeMillis();
            long l9 = this.startingTime;
            float f9 = (float)(l8 -= l9) / 400.0f;
            float f10 = 1.0f;
            f9 = Math.min(f10, f9);
            float f11 = this.destinationX;
            FloatingMagnetView floatingMagnetView = this.this$0;
            float f12 = floatingMagnetView.getX();
            f11 = (f11 - f12) * f9;
            f12 = this.destinationY;
            float f13 = this.this$0.getY();
            f12 = (f12 - f13) * f9;
            FloatingMagnetView floatingMagnetView2 = this.this$0;
            FloatingMagnetView.b(floatingMagnetView2, f11, f12);
            float f14 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
            if (f14 < 0) {
                object = this.handler;
                ((Handler)object).post(this);
            }
        }
    }

    void start(float f9, float f10) {
        long l8;
        this.destinationX = f9;
        this.destinationY = f10;
        this.startingTime = l8 = System.currentTimeMillis();
        this.handler.post(this);
    }
}

