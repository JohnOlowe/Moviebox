package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qv.o;
import sv.t;
import sv.u;
import sv.v;
import sv.w;
import sv.x;
import sv.y;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002XD¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\"¨\u0006&"}, d2 = {"Lcom/transsion/ugcvideodetail/widget/UGCVideoDetailAboutCourseView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "u", "()V", "n", "w", "v", "y", "x", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "setData", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "", "a", "Ljava/lang/String;", "TAG", "Lqv/o;", "b", "Lqv/o;", "viewBinding", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "c", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "descImage", "d", "collectionDescImage", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCVideoDetailAboutCourseView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f68667a;

    /* renamed from: b  reason: collision with root package name */
    private final o f68668b;

    /* renamed from: c  reason: collision with root package name */
    private UGCVideoDescImage f68669c;

    /* renamed from: d  reason: collision with root package name */
    private UGCVideoDescImage f68670d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailAboutCourseView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void n() {
        this.f68668b.f76892d.setOnClickListener(new t(this));
        this.f68668b.f76897i.setOnClickListener(new u(this));
        this.f68668b.f76894f.setOnClickListener(new v(this));
        this.f68668b.f76893e.setOnClickListener(new w(this));
        this.f68668b.f76898j.setOnClickListener(new x(this));
        this.f68668b.f76895g.setOnClickListener(new y(this));
    }

    /* access modifiers changed from: private */
    public static final void o(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.y();
    }

    /* access modifiers changed from: private */
    public static final void p(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.y();
    }

    /* access modifiers changed from: private */
    public static final void q(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.y();
    }

    /* access modifiers changed from: private */
    public static final void r(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.x();
    }

    /* access modifiers changed from: private */
    public static final void s(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.x();
    }

    /* access modifiers changed from: private */
    public static final void t(UGCVideoDetailAboutCourseView uGCVideoDetailAboutCourseView, View view) {
        uGCVideoDetailAboutCourseView.x();
    }

    private final void u() {
        setVisibility(8);
    }

    private final void v() {
        Cover previewImage;
        String url;
        UGCVideoDescImage uGCVideoDescImage = this.f68670d;
        if (uGCVideoDescImage != null && (previewImage = uGCVideoDescImage.getPreviewImage()) != null && (url = previewImage.getUrl()) != null) {
            this.f68668b.f76891c.setVisibility(0);
            f.a aVar = f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b i11 = aVar.m(context).g(url).i(R$color.module_01);
            String thumbnail = previewImage.getThumbnail();
            if (thumbnail == null) {
                thumbnail = "";
            }
            f.b l11 = i11.l(thumbnail);
            TopCropShapeableImageView topCropShapeableImageView = this.f68668b.f76893e;
            Intrinsics.g(topCropShapeableImageView, "ivPreviewImageCollection");
            l11.d(topCropShapeableImageView);
        }
    }

    private final void w() {
        Cover previewImage;
        String url;
        UGCVideoDescImage uGCVideoDescImage = this.f68669c;
        if (uGCVideoDescImage != null && (previewImage = uGCVideoDescImage.getPreviewImage()) != null && (url = previewImage.getUrl()) != null) {
            f.a aVar = f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b i11 = aVar.m(context).g(url).i(R$color.module_01);
            String thumbnail = previewImage.getThumbnail();
            if (thumbnail == null) {
                thumbnail = "";
            }
            f.b l11 = i11.l(thumbnail);
            TopCropShapeableImageView topCropShapeableImageView = this.f68668b.f76892d;
            Intrinsics.g(topCropShapeableImageView, "ivPreviewImage");
            l11.d(topCropShapeableImageView);
        }
    }

    private final void x() {
        Cover cover;
        UGCVideoDescImage uGCVideoDescImage = this.f68670d;
        if (uGCVideoDescImage == null || (cover = uGCVideoDescImage.getOriginalImage()) == null) {
            UGCVideoDescImage uGCVideoDescImage2 = this.f68670d;
            if (uGCVideoDescImage2 != null) {
                cover = uGCVideoDescImage2.getPreviewImage();
            } else {
                cover = null;
            }
            if (cover == null) {
                return;
            }
        }
        String url = cover.getUrl();
        if (url != null) {
            Image image = r4;
            Image image2 = new Image((Integer) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, (GifBean) null, (String) null, (String) null, 0.0f, 0.0f, 0, 0, 0, 16383, (DefaultConstructorMarker) null);
            image.setWidth(cover.getWidth());
            image.setHeight(cover.getHeight());
            image.setSize(cover.getSize());
            image.setUrl(url);
            image.setFormat(cover.getFormat());
            image.setThumbnail(cover.getThumbnail());
            image.setGifBean(cover.getGifBean());
            image.setAverageHueLight(cover.getAverageHueLight());
            image.setAverageHueDark(cover.getAverageHueDark());
            List q11 = CollectionsKt.q(image);
            GifImagePreviewActivity.a aVar = GifImagePreviewActivity.Companion;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.a(context, 0, q11);
        }
    }

    private final void y() {
        Cover cover;
        UGCVideoDescImage uGCVideoDescImage = this.f68669c;
        if (uGCVideoDescImage == null || (cover = uGCVideoDescImage.getOriginalImage()) == null) {
            UGCVideoDescImage uGCVideoDescImage2 = this.f68669c;
            if (uGCVideoDescImage2 != null) {
                cover = uGCVideoDescImage2.getPreviewImage();
            } else {
                cover = null;
            }
            if (cover == null) {
                return;
            }
        }
        String url = cover.getUrl();
        if (url != null) {
            Image image = r4;
            Image image2 = new Image((Integer) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, (GifBean) null, (String) null, (String) null, 0.0f, 0.0f, 0, 0, 0, 16383, (DefaultConstructorMarker) null);
            image.setWidth(cover.getWidth());
            image.setHeight(cover.getHeight());
            image.setSize(cover.getSize());
            image.setUrl(url);
            image.setFormat(cover.getFormat());
            image.setThumbnail(cover.getThumbnail());
            image.setGifBean(cover.getGifBean());
            image.setAverageHueLight(cover.getAverageHueLight());
            image.setAverageHueDark(cover.getAverageHueDark());
            List q11 = CollectionsKt.q(image);
            GifImagePreviewActivity.a aVar = GifImagePreviewActivity.Companion;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.a(context, 0, q11);
        }
    }

    public final void setData(UGCVideo uGCVideo) {
        UGCVideoDescImage uGCVideoDescImage;
        UGCVideoDescImage uGCVideoDescImage2;
        String str;
        boolean z10;
        Cover previewImage;
        Cover previewImage2;
        UGCVideoBelongToCollection belongToCollection;
        String str2 = null;
        if (uGCVideo != null) {
            uGCVideoDescImage = uGCVideo.getDescImage();
        } else {
            uGCVideoDescImage = null;
        }
        this.f68669c = uGCVideoDescImage;
        if (uGCVideo == null || (belongToCollection = uGCVideo.getBelongToCollection()) == null) {
            uGCVideoDescImage2 = null;
        } else {
            uGCVideoDescImage2 = belongToCollection.getDescImage();
        }
        this.f68670d = uGCVideoDescImage2;
        UGCVideoDescImage uGCVideoDescImage3 = this.f68669c;
        if (uGCVideoDescImage3 == null || (previewImage2 = uGCVideoDescImage3.getPreviewImage()) == null) {
            str = null;
        } else {
            str = previewImage2.getUrl();
        }
        boolean z11 = true;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        UGCVideoDescImage uGCVideoDescImage4 = this.f68670d;
        if (!(uGCVideoDescImage4 == null || (previewImage = uGCVideoDescImage4.getPreviewImage()) == null)) {
            str2 = previewImage.getUrl();
        }
        if (!(str2 == null || str2.length() == 0)) {
            z11 = false;
        }
        if (!z10 || !z11) {
            setVisibility(0);
            if (!z10) {
                w();
                this.f68668b.f76890b.setVisibility(0);
            } else {
                this.f68668b.f76890b.setVisibility(8);
            }
            if (!z11) {
                v();
            } else {
                this.f68668b.f76891c.setVisibility(8);
            }
        } else {
            setVisibility(8);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailAboutCourseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailAboutCourseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f68667a = "UGCVideoDetailAboutCourseView";
        View.inflate(context, R$layout.layout_ugc_video_detail_about_course, this);
        o a11 = o.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f68668b = a11;
        u();
        n();
    }
}
