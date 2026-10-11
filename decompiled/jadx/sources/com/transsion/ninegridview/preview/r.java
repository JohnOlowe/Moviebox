package com.transsion.ninegridview.preview;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import ao.e;
import ch.a;
import com.blankj.utilcode.util.y;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$id;
import com.transsion.photoview.PhotoView;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import jg.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class r extends a {

    /* renamed from: a  reason: collision with root package name */
    private final g f56629a;

    /* renamed from: b  reason: collision with root package name */
    private final ORPlayerView f56630b;

    /* renamed from: c  reason: collision with root package name */
    private int f56631c = -1;

    /* renamed from: d  reason: collision with root package name */
    private View f56632d;

    /* renamed from: e  reason: collision with root package name */
    private Image f56633e;

    public r(g gVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(gVar, "player");
        Intrinsics.h(oRPlayerView, "playerView");
        this.f56629a = gVar;
        this.f56630b = oRPlayerView;
    }

    private final void e(View view) {
        PhotoView photoView;
        if (view != null) {
            photoView = (PhotoView) view.findViewById(R$id.video_cover);
        } else {
            photoView = null;
        }
        if (photoView != null) {
            c.g(photoView);
        }
    }

    private final void h(GifBean gifBean, View view, boolean z10) {
        String str;
        i(view);
        g gVar = this.f56629a;
        String videoUrl = gifBean.getVideoUrl();
        if (videoUrl == null) {
            str = "";
        } else {
            str = videoUrl;
        }
        String videoUrl2 = gifBean.getVideoUrl();
        if (videoUrl2 == null) {
            videoUrl2 = "";
        }
        gVar.setDataSource(new e(str, videoUrl2, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
        this.f56629a.prepare();
        this.f56629a.play();
        this.f56629a.setLooping(z10);
    }

    private final void i(View view) {
        FrameLayout frameLayout;
        int e11;
        int c11;
        Integer height;
        Integer width;
        PhotoView photoView;
        if (view != null) {
            frameLayout = (FrameLayout) view.findViewById(R$id.video_container);
        } else {
            frameLayout = null;
        }
        ViewParent parent = this.f56630b.getParent();
        if (parent instanceof FrameLayout) {
            FrameLayout frameLayout2 = (FrameLayout) parent;
            frameLayout2.removeView(this.f56630b);
            ViewParent parent2 = frameLayout2.getParent();
            if ((parent2 instanceof FrameLayout) && (photoView = (PhotoView) ((FrameLayout) parent2).findViewById(R$id.video_cover)) != null) {
                c.k(photoView);
            }
        }
        this.f56630b.setId(R$id.player_view);
        Image image = this.f56633e;
        if (image == null || (width = image.getWidth()) == null) {
            e11 = y.e();
        } else {
            e11 = width.intValue();
        }
        float f11 = (float) e11;
        Image image2 = this.f56633e;
        if (image2 == null || (height = image2.getHeight()) == null) {
            c11 = y.c();
        } else {
            c11 = height.intValue();
        }
        float f12 = (float) c11;
        float e12 = (float) y.e();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) e12, (int) ((f12 / f11) * e12));
        layoutParams.gravity = 17;
        this.f56630b.setLayoutParams(layoutParams);
        if (frameLayout != null) {
            frameLayout.addView(this.f56630b);
        }
    }

    public final void f(int i11, Image image, View view) {
        GifBean gifBean;
        String videoUrl;
        this.f56631c = i11;
        this.f56632d = view;
        this.f56633e = image;
        if (image != null) {
            gifBean = image.getGifBean();
        } else {
            gifBean = null;
        }
        if (gifBean != null && (videoUrl = gifBean.getVideoUrl()) != null && videoUrl.length() > 0) {
            h(gifBean, view, true);
        }
    }

    public void g() {
        e(this.f56632d);
    }

    public void c(boolean z10, int i11, View view) {
    }
}
