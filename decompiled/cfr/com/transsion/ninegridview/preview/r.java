/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ao.e;
import ch.a;
import com.blankj.utilcode.util.y;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$id;
import com.transsion.photoview.PhotoView;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class r
extends a {
    private final g a;
    private final ORPlayerView b;
    private int c;
    private View d;
    private Image e;

    public r(g g9, ORPlayerView oRPlayerView) {
        Intrinsics.h(g9, "player");
        Intrinsics.h(oRPlayerView, "playerView");
        this.a = g9;
        this.b = oRPlayerView;
        this.c = -1;
    }

    private final void e(View view) {
        if (view != null) {
            int n8 = R$id.video_cover;
            view = (PhotoView)view.findViewById(n8);
        } else {
            view = null;
        }
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void h(GifBean object, View object2, boolean bl) {
        e e9;
        this.i((View)object2);
        object2 = this.a;
        Object object3 = ((GifBean)object).getVideoUrl();
        String string2 = "";
        Object object4 = object3 == null ? string2 : object3;
        object = ((GifBean)object).getVideoUrl();
        if (object == null) {
            object = string2;
        }
        object3 = e9;
        string2 = object4;
        object4 = object;
        e9 = new e(string2, (String)object, 0, null, null, 28, null);
        object2.setDataSource(e9);
        this.a.prepare();
        this.a.play();
        this.a.setLooping(bl);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void i(View view) {
        Object object;
        int n8;
        if (view != null) {
            n8 = R$id.video_container;
            view = (FrameLayout)view.findViewById(n8);
        } else {
            view = null;
        }
        Object object2 = this.b.getParent();
        int n9 = object2 instanceof FrameLayout;
        if (n9 != 0) {
            object2 = (FrameLayout)object2;
            object = this.b;
            ((ViewGroup)object2).removeView((View)object);
            object2 = ((View)object2).getParent();
            n9 = object2 instanceof FrameLayout;
            if (n9 != 0) {
                object2 = (FrameLayout)object2;
                n9 = R$id.video_cover;
                if ((object2 = (PhotoView)((View)object2).findViewById(n9)) != null) {
                    jg.c.k((View)object2);
                }
            }
        }
        object2 = this.b;
        n9 = R$id.player_view;
        ((View)object2).setId(n9);
        object2 = this.e;
        n8 = object2 != null && (object2 = ((Image)object2).getWidth()) != null ? (Integer)object2 : y.e();
        float f9 = n8;
        object = this.e;
        n9 = object != null && (object = ((Image)object).getHeight()) != null ? (Integer)object : y.c();
        float f10 = n9;
        float f11 = y.e();
        f10 = f10 / f9 * f11;
        int n10 = (int)f11;
        n9 = (int)f10;
        object2 = new FrameLayout.LayoutParams(n10, n9);
        n9 = 17;
        f10 = 2.4E-44f;
        ((FrameLayout.LayoutParams)object2).gravity = n9;
        object = this.b;
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        if (view != null) {
            object2 = this.b;
            ((ViewGroup)view).addView((View)object2);
        }
    }

    public void c(boolean bl, int n8, View view) {
    }

    public final void f(int n8, Image object, View view) {
        boolean bl;
        GifBean gifBean;
        this.c = n8;
        this.d = view;
        this.e = object;
        if (object != null) {
            gifBean = ((Image)object).getGifBean();
        } else {
            n8 = 0;
            gifBean = null;
        }
        if (gifBean != null && (object = gifBean.getVideoUrl()) != null && (bl = object.length()) > false) {
            bl = true;
            this.h(gifBean, view, bl);
        }
    }

    public void g() {
        View view = this.d;
        this.e(view);
    }
}

