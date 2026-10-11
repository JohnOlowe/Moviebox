/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.d$a;
import go.b;

public final class VideoContentInterceptView$a
implements d {
    final /* synthetic */ VideoContentInterceptView a;
    final /* synthetic */ d b;

    VideoContentInterceptView$a(VideoContentInterceptView videoContentInterceptView, d d9) {
        this.a = videoContentInterceptView;
        this.b = d9;
    }

    public void a() {
        d$a.d(this);
        Object[] objectArray = new Object[]{};
        ToastUtils.s("Ad not ready, please try again later", objectArray);
    }

    public void b() {
        d$a.b(this);
    }

    public b c() {
        return d$a.a(this);
    }

    public void d() {
        d$a.e(this);
        Object object = this.a;
        int n8 = 8;
        ((View)object).setVisibility(n8);
        object = this.b;
        if (object != null) {
            object.d();
        }
    }

    public void e() {
        d$a.g(this);
    }

    public void f() {
        d$a.f(this);
    }

    public void onComplete() {
        d$a.c(this);
    }
}

