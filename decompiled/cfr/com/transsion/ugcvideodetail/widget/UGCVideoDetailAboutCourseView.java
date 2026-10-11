/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$a;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qv.o;
import sv.t;
import sv.u;
import sv.v;
import sv.w;
import sv.x;
import sv.y;

public final class UGCVideoDetailAboutCourseView
extends ConstraintLayout {
    private final String a;
    private final o b;
    private UGCVideoDescImage c;
    private UGCVideoDescImage d;

    public UGCVideoDetailAboutCourseView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public UGCVideoDetailAboutCourseView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public UGCVideoDetailAboutCourseView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = "UGCVideoDetailAboutCourseView";
        int n9 = R$layout.layout_ugc_video_detail_about_course;
        View.inflate((Context)object, n9, this);
        object = o.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
        this.u();
        this.n();
    }

    public static /* synthetic */ void h(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        UGCVideoDetailAboutCourseView.s(uGCVideoDetailAboutCourseView, view);
    }

    public static /* synthetic */ void i(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        UGCVideoDetailAboutCourseView.q(uGCVideoDetailAboutCourseView, view);
    }

    public static /* synthetic */ void j(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        UGCVideoDetailAboutCourseView.r(uGCVideoDetailAboutCourseView, view);
    }

    public static /* synthetic */ void k(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        UGCVideoDetailAboutCourseView.t(uGCVideoDetailAboutCourseView, view);
    }

    public static /* synthetic */ void l(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        UGCVideoDetailAboutCourseView.p(uGCVideoDetailAboutCourseView, view);
    }

    public static /* synthetic */ void m(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        UGCVideoDetailAboutCourseView.o(uGCVideoDetailAboutCourseView, view);
    }

    private final void n() {
        View view = this.b.d;
        View.OnClickListener onClickListener = new t(this);
        view.setOnClickListener(onClickListener);
        view = this.b.i;
        onClickListener = new u(this);
        view.setOnClickListener(onClickListener);
        view = this.b.f;
        onClickListener = new v(this);
        view.setOnClickListener(onClickListener);
        view = this.b.e;
        onClickListener = new w(this);
        view.setOnClickListener(onClickListener);
        view = this.b.j;
        onClickListener = new x(this);
        view.setOnClickListener(onClickListener);
        view = this.b.g;
        onClickListener = new y(this);
        view.setOnClickListener(onClickListener);
    }

    private static final void o(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.y();
    }

    private static final void p(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.y();
    }

    private static final void q(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.y();
    }

    private static final void r(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.x();
    }

    private static final void s(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.x();
    }

    private static final void t(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.x();
    }

    private final void u() {
        this.setVisibility(8);
    }

    private final void v() {
        Object object = this.d;
        if (object != null && (object = ((UGCVideoDescImage)object).getPreviewImage()) != null) {
            Object object2 = ((Cover)object).getUrl();
            if (object2 == null) {
                return;
            }
            this.b.c.setVisibility(0);
            Object object3 = f.a;
            Context context = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            object3 = ((f$a)object3).m(context);
            object2 = ((f$b)object3).g((String)object2);
            int n8 = R$color.module_01;
            object2 = ((f$b)object2).i(n8);
            object = ((Cover)object).getThumbnail();
            if (object == null) {
                object = "";
            }
            object = ((f$b)object2).l((String)object);
            object2 = this.b.e;
            object3 = "ivPreviewImageCollection";
            Intrinsics.g(object2, (String)object3);
            ((f$b)object).d((ImageView)object2);
        }
    }

    private final void w() {
        Object object = this.c;
        if (object != null && (object = ((UGCVideoDescImage)object).getPreviewImage()) != null) {
            Object object2 = ((Cover)object).getUrl();
            if (object2 == null) {
                return;
            }
            Object object3 = f.a;
            Context context = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            object3 = ((f$a)object3).m(context);
            object2 = ((f$b)object3).g((String)object2);
            int n8 = R$color.module_01;
            object2 = ((f$b)object2).i(n8);
            object = ((Cover)object).getThumbnail();
            if (object == null) {
                object = "";
            }
            object = ((f$b)object2).l((String)object);
            object2 = this.b.d;
            object3 = "ivPreviewImage";
            Intrinsics.g(object2, (String)object3);
            ((f$b)object).d((ImageView)object2);
        }
    }

    private final void x() {
        Image image;
        UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView = this;
        Object object = this.d;
        if ((object == null || (object = ((UGCVideoDescImage)object).getOriginalImage()) == null) && (object = (object = uGCVideoDetailAboutCourseView.d) != null ? ((UGCVideoDescImage)object).getPreviewImage() : null) == null) {
            return;
        }
        Object object2 = ((Cover)object).getUrl();
        if (object2 == null) {
            return;
        }
        Object object3 = image;
        Object object4 = image;
        image = new Image(null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, 0, 0, 16383, null);
        object3 = ((Cover)object).getWidth();
        image.setWidth((Integer)object3);
        object3 = ((Cover)object).getHeight();
        image.setHeight((Integer)object3);
        object3 = ((Cover)object).getSize();
        image.setSize((Integer)object3);
        image.setUrl((String)object2);
        object2 = ((Cover)object).getFormat();
        image.setFormat((String)object2);
        object2 = ((Cover)object).getThumbnail();
        image.setThumbnail((String)object2);
        object2 = ((Cover)object).getGifBean();
        image.setGifBean((GifBean)object2);
        object2 = ((Cover)object).getAverageHueLight();
        image.setAverageHueLight((String)object2);
        object = ((Cover)object).getAverageHueDark();
        image.setAverageHueDark((String)object);
        object = new Image[]{image};
        object4 = CollectionsKt.q((Object[])object);
        object = GifImagePreviewActivity.Companion;
        object3 = this.getContext();
        Intrinsics.g(object3, "getContext(...)");
        ((GifImagePreviewActivity$a)object).a((Context)object3, 0, (List)object4);
    }

    private final void y() {
        Image image;
        UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView = this;
        Object object = this.c;
        if ((object == null || (object = ((UGCVideoDescImage)object).getOriginalImage()) == null) && (object = (object = uGCVideoDetailAboutCourseView.c) != null ? ((UGCVideoDescImage)object).getPreviewImage() : null) == null) {
            return;
        }
        Object object2 = ((Cover)object).getUrl();
        if (object2 == null) {
            return;
        }
        Object object3 = image;
        Object object4 = image;
        image = new Image(null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, 0, 0, 16383, null);
        object3 = ((Cover)object).getWidth();
        image.setWidth((Integer)object3);
        object3 = ((Cover)object).getHeight();
        image.setHeight((Integer)object3);
        object3 = ((Cover)object).getSize();
        image.setSize((Integer)object3);
        image.setUrl((String)object2);
        object2 = ((Cover)object).getFormat();
        image.setFormat((String)object2);
        object2 = ((Cover)object).getThumbnail();
        image.setThumbnail((String)object2);
        object2 = ((Cover)object).getGifBean();
        image.setGifBean((GifBean)object2);
        object2 = ((Cover)object).getAverageHueLight();
        image.setAverageHueLight((String)object2);
        object = ((Cover)object).getAverageHueDark();
        image.setAverageHueDark((String)object);
        object = new Image[]{image};
        object4 = CollectionsKt.q((Object[])object);
        object = GifImagePreviewActivity.Companion;
        object3 = this.getContext();
        Intrinsics.g(object3, "getContext(...)");
        ((GifImagePreviewActivity$a)object).a((Context)object3, 0, (List)object4);
    }

    public final void setData(UGCVideo object) {
        int n8;
        int n9;
        UGCVideoDescImage uGCVideoDescImage;
        int n10 = 0;
        CharSequence charSequence = null;
        if (object != null) {
            uGCVideoDescImage = ((UGCVideo)object).getDescImage();
        } else {
            n9 = 0;
            uGCVideoDescImage = null;
        }
        this.c = uGCVideoDescImage;
        if (object != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
            object = ((UGCVideoBelongToCollection)object).getDescImage();
        } else {
            n8 = 0;
            object = null;
        }
        this.d = object;
        object = this.c;
        if (object != null && (object = ((UGCVideoDescImage)object).getPreviewImage()) != null) {
            object = ((Cover)object).getUrl();
        } else {
            n8 = 0;
            object = null;
        }
        n9 = 1;
        if (object != null && (n8 = object.length()) != 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = n9;
        }
        Serializable serializable = this.d;
        if (serializable != null && (serializable = ((UGCVideoDescImage)serializable).getPreviewImage()) != null) {
            charSequence = ((Cover)serializable).getUrl();
        }
        if (charSequence != null && (n10 = charSequence.length()) != 0) {
            n9 = 0;
            uGCVideoDescImage = null;
        }
        n10 = 8;
        if (n8 != 0 && n9 != 0) {
            this.setVisibility(n10);
            return;
        }
        this.setVisibility(0);
        if (n8 == 0) {
            this.w();
            object = this.b.b;
            ((Group)object).setVisibility(0);
        } else {
            object = this.b.b;
            ((Group)object).setVisibility(n10);
        }
        if (n9 == 0) {
            this.v();
        } else {
            object = this.b.c;
            ((Group)object).setVisibility(n10);
        }
    }
}

