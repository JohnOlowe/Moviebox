/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import android.view.MotionEvent;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.music.MusicFloatManager;

public abstract class BaseMusicFloatActivity
extends BaseCommonActivity {
    public static final int $stable = 8;

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object object;
        int n8;
        if (motionEvent != null) {
            n8 = motionEvent.getAction();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == 0) {
            object = MusicFloatManager.h.b();
            ((MusicFloatManager)object).i(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getMarginBottom() {
        return 0;
    }

    public int getMarginLeft() {
        return 0;
    }

    public int getMarginRight() {
        return 0;
    }

    public int getMarginTop() {
        return 0;
    }

    public int getTipViewBottomMargin() {
        int n8 = ImmersionBar.hasNavigationBar(this);
        int n9 = 0x41400000;
        float f9 = 12.0f;
        if (n8 != 0) {
            n8 = a0.a(f9);
            n9 = ImmersionBar.getNavigationBarHeight(this);
            n8 += n9;
        } else {
            n8 = a0.a(f9);
        }
        return n8;
    }

    public boolean isMusicFloatingAttach() {
        return true;
    }

    public boolean isShowMemberPushViewTip() {
        return false;
    }

    public boolean isShowedMusicFloatView() {
        return MusicFloatManager.h.b().x(this);
    }

    public void onCloseMusicFloating() {
    }

    protected void onResume() {
        super.onResume();
        boolean bl = this.isMusicFloatingAttach();
        if (bl) {
            MusicFloatManager musicFloatManager = MusicFloatManager.h.b();
            int n8 = this.getMarginBottom();
            musicFloatManager.l(this, n8);
        }
    }

    public final void showMusicFloating() {
        MusicFloatManager musicFloatManager = MusicFloatManager.h.b();
        int n8 = this.getMarginBottom();
        musicFloatManager.l(this, n8);
    }
}

