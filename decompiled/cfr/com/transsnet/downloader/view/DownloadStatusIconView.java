/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import ak.x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.compose.foundation.e;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.a0;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.view.a;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import py.f1;

public final class DownloadStatusIconView
extends FrameLayout {
    private final f1 a;
    private boolean b;
    private String c;
    private LottieAnimationView d;
    private int e;

    public DownloadStatusIconView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadStatusIconView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadStatusIconView(Context context, AttributeSet object, int n8) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        object = this.getContext();
        n8 = R$layout.view_download_status_icon;
        View.inflate((Context)object, n8, this);
        object = f1.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        this.d();
        object = new AsyncLayoutInflater(context);
        int n9 = R$layout.view_download_status_icon_lav;
        a a9 = new a(this);
        ((AsyncLayoutInflater)object).a(n9, null, a9);
    }

    public static /* synthetic */ void a(DownloadStatusIconView downloadStatusIconView, View view, int n8, ViewGroup viewGroup) {
        DownloadStatusIconView.b(downloadStatusIconView, view, n8, viewGroup);
    }

    private static final void b(DownloadStatusIconView downloadStatusIconView, View object, int n8, ViewGroup viewGroup) {
        Object object2 = "view";
        Intrinsics.h(object, (String)object2);
        n8 = object instanceof LottieAnimationView;
        if (n8 != 0) {
            object = (LottieAnimationView)object;
            downloadStatusIconView.d = object;
            float f9 = 24.0f;
            int n9 = a0.a(f9);
            object2 = new FrameLayout.LayoutParams(n9, n9);
            object = downloadStatusIconView.d;
            downloadStatusIconView.addView((View)object, 0, (ViewGroup.LayoutParams)object2);
            object = downloadStatusIconView.c;
            if (object != null && (object2 = downloadStatusIconView.d) != null) {
                ((LottieAnimationView)object2).setAnimation((String)object);
            }
            if ((n9 = (int)(downloadStatusIconView.b ? 1 : 0)) != 0) {
                downloadStatusIconView.c();
            } else {
                downloadStatusIconView.h();
            }
        }
    }

    private final void c() {
        boolean bl;
        ImageView imageView = this.d;
        if (imageView == null) {
            return;
        }
        if (imageView != null) {
            int n8 = -1;
            imageView.setRepeatCount(n8);
        }
        if (bl = this.isAttachedToWindow()) {
            imageView = this.d;
            if (imageView != null) {
                imageView.playAnimation();
            }
        } else {
            imageView = this.d;
            if (imageView != null) {
                imageView.pauseAnimation();
            }
        }
        if ((imageView = this.d) != null) {
            jg.c.k(imageView);
        }
        imageView = this.a.c;
        Intrinsics.g(imageView, "ivDownloadIcon");
        jg.c.g(imageView);
    }

    private final void d() {
        View view = this.a.e;
        Intrinsics.g(view, "vDownloadTips");
        jg.c.g(view);
        view = this.a.b;
        Intrinsics.g(view, "ivDownloadFail");
        jg.c.g(view);
        view = this.a.d;
        Intrinsics.g(view, "tvDownloadStatus");
        jg.c.g(view);
    }

    private final void e() {
        View view = this.a.e;
        Intrinsics.g(view, "vDownloadTips");
        jg.c.g(view);
        view = this.a.b;
        Intrinsics.g(view, "ivDownloadFail");
        jg.c.k(view);
        view = this.a.d;
        Intrinsics.g(view, "tvDownloadStatus");
        jg.c.g(view);
    }

    private final void f(int n8) {
        Object object = this.a.e;
        Intrinsics.g(object, "vDownloadTips");
        jg.c.g((View)object);
        object = this.a.b;
        Object object2 = "ivDownloadFail";
        Intrinsics.g(object, (String)object2);
        jg.c.g((View)object);
        object = "tvDownloadStatus";
        if (n8 <= 0) {
            AppCompatTextView appCompatTextView = this.a.d;
            Intrinsics.g(appCompatTextView, (String)object);
            jg.c.g(appCompatTextView);
            return;
        }
        int n9 = 99;
        String string2 = n8 > n9 ? "99+" : String.valueOf(n8);
        object2 = this.a.d;
        Intrinsics.g(object2, (String)object);
        jg.c.k((View)object2);
        this.a.d.setText(string2);
    }

    private final void g() {
        View view = this.a.e;
        Intrinsics.g(view, "vDownloadTips");
        jg.c.k(view);
        view = this.a.b;
        Intrinsics.g(view, "ivDownloadFail");
        jg.c.g(view);
        view = this.a.d;
        Intrinsics.g(view, "tvDownloadStatus");
        jg.c.g(view);
    }

    private final void h() {
        ImageView imageView = this.d;
        if (imageView == null) {
            return;
        }
        if (imageView != null) {
            imageView.cancelAnimation();
        }
        if ((imageView = this.d) != null) {
            jg.c.g(imageView);
        }
        imageView = this.a.c;
        Intrinsics.g(imageView, "ivDownloadIcon");
        jg.c.k(imageView);
    }

    private final void setAnima(boolean bl) {
        this.b = bl;
        if (bl) {
            this.c();
        } else {
            this.h();
        }
    }

    protected void onAttachedToWindow() {
        LottieAnimationView lottieAnimationView;
        super.onAttachedToWindow();
        boolean bl = this.b;
        if (bl && (lottieAnimationView = this.d) != null) {
            lottieAnimationView.resumeAnimation();
        }
    }

    protected void onDetachedFromWindow() {
        LottieAnimationView lottieAnimationView;
        super.onDetachedFromWindow();
        boolean bl = this.b;
        if (bl && (lottieAnimationView = this.d) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    public final void onDownloadStatusChange(int n8, int n9) {
        int n10 = 0;
        if (n8 != 0) {
            int n11 = 1;
            if (n8 != n11) {
                int n12 = 2;
                if (n8 != n12) {
                    n12 = 3;
                    if (n8 != n12) {
                        n12 = 4;
                        if (n8 != n12) {
                            n10 = 5;
                            if (n8 == n10) {
                                a$a a$a = lg.a.a;
                                int n13 = 4;
                                Object var8_12 = null;
                                String string2 = "DownloadStatus";
                                String string3 = "View onDownloadStatusChange, showStatus anima";
                                boolean bl = false;
                                a$a.f(a$a, string2, string3, false, n13, null);
                                this.setAnima(n11 != 0);
                                this.f(n9);
                            }
                        } else {
                            a$a a$a = lg.a.a;
                            int n14 = 4;
                            String string4 = "DownloadStatus";
                            String string5 = "View onDownloadStatusChange, showStatus";
                            boolean bl = false;
                            a$a.f(a$a, string4, string5, false, n14, null);
                            this.setAnima(false);
                            this.f(n9);
                        }
                    } else {
                        a$a a$a = lg.a.a;
                        int n15 = 4;
                        Object var8_13 = null;
                        String string6 = "DownloadStatus";
                        String string7 = "View onDownloadStatusChange, showFail anima";
                        boolean bl = false;
                        a$a.f(a$a, string6, string7, false, n15, null);
                        this.setAnima(n11 != 0);
                        this.e();
                    }
                } else {
                    a$a a$a = lg.a.a;
                    int n16 = 4;
                    String string8 = "DownloadStatus";
                    String string9 = "View onDownloadStatusChange, showFail";
                    boolean bl = false;
                    a$a.f(a$a, string8, string9, false, n16, null);
                    this.setAnima(false);
                    this.e();
                }
            } else {
                a$a a$a = lg.a.a;
                int n17 = 4;
                boolean bl = false;
                String string10 = "DownloadStatus";
                String string11 = "View onDownloadStatusChange, showTips";
                Object var10_20 = null;
                a$a.f(a$a, string10, string11, false, n17, null);
                this.setAnima(false);
                this.g();
            }
        } else {
            a$a a$a = lg.a.a;
            int n18 = 4;
            boolean bl = false;
            String string12 = "DownloadStatus";
            String string13 = "View onDownloadStatusChange, showDefault";
            Object var15_35 = null;
            a$a.f(a$a, string12, string13, false, n18, null);
            this.setAnima(false);
            this.d();
        }
    }

    public final void setDownloadIcon(int n8, boolean bl) {
        Object object;
        int n9;
        int n10 = androidx.compose.foundation.e.a(bl) + n8;
        if (n10 == (n9 = this.e)) {
            return;
        }
        this.e = n10;
        ImageView imageView = this.a.c;
        imageView.setImageResource(n8);
        object = bl ? "download_icon_status_anima_home.json" : ((n8 = (int)(((x)(object = x.a)).a() ? 1 : 0)) != 0 ? "download_icon_status_anima_home_fit_night.json" : "download_icon_status_anima_home_fit.json");
        this.c = object;
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation((String)object);
        }
        if ((n8 = (int)(this.b ? 1 : 0)) != 0) {
            this.c();
        } else {
            this.h();
        }
    }
}

