package com.transsion.ninegridview.preview;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.R$string;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.photoview.PhotoView;
import com.transsion.web.api.WebConstants;
import com.transsion.web.share.ImageShareDialog;
import hj.i;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oh.c;

@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 _2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001`B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006JI\u0010*\u001a\u00020\u000728\u0010)\u001a4\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00070\"H\u0002¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u000102H\u0015¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020#H\u0016¢\u0006\u0004\b9\u0010:J-\u0010@\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00182\f\u0010=\u001a\b\u0012\u0004\u0012\u00020,0<2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020#H\u0016¢\u0006\u0004\bB\u0010:J\u000f\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020#H\u0016¢\u0006\u0004\bD\u0010:J\r\u0010E\u001a\u00020\u0007¢\u0006\u0004\bE\u0010\u0006J\u0017\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00072\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u00020\u0007H\u0016¢\u0006\u0004\bK\u0010\u0006R\u0016\u0010M\u001a\u00020L8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0016\u0010Y\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u0010Z\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010WR\u0016\u0010[\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010WR\u0014\u0010\\\u001a\u00020,8\u0002XD¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010]¨\u0006a"}, d2 = {"Lcom/transsion/ninegridview/preview/ImagePreviewActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lon/b;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "imageShareClick", "Landroid/net/Uri;", "imageUri", "shareImage", "(Landroid/net/Uri;)V", "showSettingDialog", "Landroid/widget/ImageView;", "imageView", "computeImageWidthAndHeight", "(Landroid/widget/ImageView;)V", "Landroid/animation/ValueAnimator;", "valueAnimator", "addIntoListener", "(Landroid/animation/ValueAnimator;)V", "", "fraction", "", "startValue", "endValue", "evaluateInt", "(FII)I", "", "evaluateFloat", "(FLjava/lang/Number;Ljava/lang/Number;)F", "evaluateArgb", "downloadImage", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "exit", "Ljava/io/File;", "imgFile", "callback", "saveToAlbum", "(Lkotlin/jvm/functions/Function2;)V", "", "getCurImgUrl", "()Ljava/lang/String;", "startEnterTheAnimation", "getViewBinding", "()Lon/b;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isTranslucent", "()Z", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "isAttach", "onBackPressed", "onPreDraw", "finishActivityAnim", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "onConnected", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/transsion/ninegridview/preview/q;", "imagePreviewAdapter", "Lcom/transsion/ninegridview/preview/q;", "", "Lcom/transsion/ninegridview/ImageInfo;", "imageInfoList", "Ljava/util/List;", "currentItem", "I", "imageHeight", "imageWidth", "screenWidth", "screenHeight", "PAGE_NAME", "Ljava/lang/String;", "pageFrom", "Companion", "a", "NineGridView_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ImagePreviewActivity extends BaseActivity<on.b> implements ViewTreeObserver.OnPreDrawListener, TRDialogListener {
    public static final int ANIMATE_DURATION = 200;
    public static final String CURRENT_ITEM = "CURRENT_ITEM";
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String IMAGE_INFO = "IMAGE_INFO";
    private final String PAGE_NAME = "image_preview";
    /* access modifiers changed from: private */
    public int currentItem;
    private int imageHeight;
    /* access modifiers changed from: private */
    public List<? extends ImageInfo> imageInfoList;
    private q imagePreviewAdapter;
    private int imageWidth;
    private String pageFrom;
    /* access modifiers changed from: private */
    public ConstraintLayout rootView;
    private int screenHeight;
    private int screenWidth;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, int i11, List list) {
            Intrinsics.h(context, "context");
            Intent intent = new Intent(context, ImagePreviewActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable(ImagePreviewActivity.IMAGE_INFO, (Serializable) list);
            bundle.putInt("CURRENT_ITEM", i11);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImagePreviewActivity f56594a;

        b(ImagePreviewActivity imagePreviewActivity) {
            this.f56594a = imagePreviewActivity;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationRepeat(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            Intrinsics.h(animator, "animation");
            ConstraintLayout access$getRootView$p = this.f56594a.rootView;
            if (access$getRootView$p == null) {
                Intrinsics.z("rootView");
                access$getRootView$p = null;
            }
            access$getRootView$p.setBackgroundColor(0);
        }
    }

    /* compiled from: source */
    public static final class c implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImagePreviewActivity f56595a;

        c(ImagePreviewActivity imagePreviewActivity) {
            this.f56595a = imagePreviewActivity;
        }

        public void onAnimationEnd(Animation animation) {
            Intrinsics.h(animation, "animation");
            this.f56595a.finish();
        }

        public void onAnimationRepeat(Animation animation) {
            Intrinsics.h(animation, "animation");
        }

        public void onAnimationStart(Animation animation) {
            Intrinsics.h(animation, "animation");
        }
    }

    /* compiled from: source */
    public static final class d extends ViewPager.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImagePreviewActivity f56596a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f56597b;

        d(ImagePreviewActivity imagePreviewActivity, TextView textView) {
            this.f56596a = imagePreviewActivity;
            this.f56597b = textView;
        }

        public void onPageSelected(int i11) {
            this.f56596a.currentItem = i11;
            TextView textView = this.f56597b;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            Integer valueOf = Integer.valueOf(this.f56596a.currentItem + 1);
            List access$getImageInfoList$p = this.f56596a.imageInfoList;
            if (access$getImageInfoList$p == null) {
                Intrinsics.z("imageInfoList");
                access$getImageInfoList$p = null;
            }
            String format = String.format("%d/%d", Arrays.copyOf(new Object[]{valueOf, Integer.valueOf(access$getImageInfoList$p.size())}, 2));
            Intrinsics.g(format, "format(...)");
            textView.setText(format);
        }
    }

    /* compiled from: source */
    public static final class e implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImagePreviewActivity f56598a;

        e(ImagePreviewActivity imagePreviewActivity) {
            this.f56598a = imagePreviewActivity;
        }

        public void onAnimationEnd(Animation animation) {
            Intrinsics.h(animation, "animation");
            ConstraintLayout access$getRootView$p = this.f56598a.rootView;
            if (access$getRootView$p == null) {
                Intrinsics.z("rootView");
                access$getRootView$p = null;
            }
            access$getRootView$p.setVisibility(0);
        }

        public void onAnimationRepeat(Animation animation) {
            Intrinsics.h(animation, "animation");
        }

        public void onAnimationStart(Animation animation) {
            Intrinsics.h(animation, "animation");
        }
    }

    private final void addIntoListener(ValueAnimator valueAnimator) {
        valueAnimator.addListener(new b(this));
    }

    private final void computeImageWidthAndHeight(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int height = imageView.getHeight();
        int width = imageView.getWidth();
        if (drawable != null) {
            height = drawable.getIntrinsicHeight();
            width = drawable.getIntrinsicWidth();
        }
        float f11 = (float) height;
        float f12 = (((float) this.screenHeight) * 1.0f) / f11;
        float f13 = (float) width;
        float f14 = (((float) this.screenWidth) * 1.0f) / f13;
        if (f12 > f14) {
            f12 = f14;
        }
        this.imageHeight = (int) (f11 * f12);
        this.imageWidth = (int) (f13 * f12);
    }

    private final void downloadImage() {
        saveToAlbum(new k());
    }

    /* access modifiers changed from: private */
    public static final Unit downloadImage$lambda$7(boolean z10, File file) {
        if (z10) {
            uh.b.f35468a.d(R$string.has_been_saved);
        } else {
            uh.b.f35468a.d(R$string.image_save_success);
        }
        return Unit.f74408a;
    }

    private final int evaluateArgb(float f11, int i11, int i12) {
        int i13 = (i11 >> 24) & 255;
        int i14 = (i11 >> 16) & 255;
        int i15 = (i11 >> 8) & 255;
        int i16 = i11 & 255;
        return ((i13 + ((int) (((float) (((i12 >> 24) & 255) - i13)) * f11))) << 24) | ((i14 + ((int) (((float) (((i12 >> 16) & 255) - i14)) * f11))) << 16) | ((i15 + ((int) (((float) (((i12 >> 8) & 255) - i15)) * f11))) << 8) | (i16 + ((int) (f11 * ((float) ((i12 & 255) - i16)))));
    }

    private final float evaluateFloat(float f11, Number number, Number number2) {
        float floatValue = number.floatValue();
        return floatValue + (f11 * (number2.floatValue() - floatValue));
    }

    private final int evaluateInt(float f11, int i11, int i12) {
        return (int) (((float) i11) + (f11 * ((float) (i12 - i11))));
    }

    private final String getCurImgUrl() {
        int i11 = this.currentItem;
        List<? extends ImageInfo> list = this.imageInfoList;
        List<? extends ImageInfo> list2 = null;
        if (list == null) {
            Intrinsics.z("imageInfoList");
            list = null;
        }
        if (i11 >= list.size() || this.currentItem < 0) {
            return null;
        }
        List<? extends ImageInfo> list3 = this.imageInfoList;
        if (list3 == null) {
            Intrinsics.z("imageInfoList");
        } else {
            list2 = list3;
        }
        return ((ImageInfo) list2.get(this.currentItem)).bigImageUrl;
    }

    private final void imageShareClick() {
        ((on.b) getMViewBinding()).f62890c.setEnabled(false);
        saveToAlbum(new f(this, System.currentTimeMillis()));
    }

    /* access modifiers changed from: private */
    public static final Unit imageShareClick$lambda$5(ImagePreviewActivity imagePreviewActivity, long j11, boolean z10, File file) {
        if (file != null) {
            String packageName = imagePreviewActivity.getApplication().getPackageName();
            Uri uriForFile = FileProvider.getUriForFile(imagePreviewActivity, packageName + ".download.fileprovider", file);
            Intrinsics.e(uriForFile);
            imagePreviewActivity.shareImage(uriForFile);
        } else {
            h.f33286a.k(com.transsion.web.R$string.share_failed_tips);
        }
        ((on.b) imagePreviewActivity.getMViewBinding()).f62890c.setEnabled(true);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("share: 耗时=");
        sb2.append(System.currentTimeMillis() - j11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(ImagePreviewActivity imagePreviewActivity, View view) {
        imagePreviewActivity.finishActivityAnim();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$2(ImagePreviewActivity imagePreviewActivity, View view) {
        com.transsion.baseui.util.d.b(0, new l(imagePreviewActivity), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit onCreate$lambda$2$lambda$1(ImagePreviewActivity imagePreviewActivity) {
        i.f61672a.p(imagePreviewActivity.PAGE_NAME, MapsKt.l(TuplesKt.a("module_name", "save_picture"), TuplesKt.a(WebConstants.PAGE_FROM, imagePreviewActivity.pageFrom)));
        imagePreviewActivity.downloadImage();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$4(ImagePreviewActivity imagePreviewActivity, View view) {
        Intrinsics.h(view, "v");
        com.transsion.baseui.util.d.b(0, new g(imagePreviewActivity), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3(ImagePreviewActivity imagePreviewActivity) {
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, imagePreviewActivity.PAGE_NAME, "share", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        imagePreviewActivity.imageShareClick();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void onPreDraw$lambda$6(View view, ImagePreviewActivity imagePreviewActivity, ImageInfo imageInfo, ImageView imageView, float f11, float f12, ValueAnimator valueAnimator) {
        float f13;
        Intrinsics.h(valueAnimator, "animation");
        long duration = valueAnimator.getDuration();
        long currentPlayTime = valueAnimator.getCurrentPlayTime();
        float f14 = 1.0f;
        if (duration > 0) {
            f13 = ((float) currentPlayTime) / ((float) duration);
        } else {
            f13 = 1.0f;
        }
        if (f13 <= 1.0f) {
            f14 = f13;
        }
        try {
            view.setTranslationX((float) imagePreviewActivity.evaluateInt(f14, (imageInfo.imageViewX + (((int) imageInfo.imageViewWidth) / 2)) - (imageView.getWidth() / 2), 0));
            view.setTranslationY((float) imagePreviewActivity.evaluateInt(f14, (imageInfo.imageViewY + (((int) imageInfo.imageViewHeight) / 2)) - (imageView.getHeight() / 2), 0));
            view.setScaleX(imagePreviewActivity.evaluateFloat(f14, Float.valueOf(f11), 1));
            view.setScaleY(imagePreviewActivity.evaluateFloat(f14, Float.valueOf(f12), 1));
            view.setAlpha(f14);
            ConstraintLayout constraintLayout = imagePreviewActivity.rootView;
            if (constraintLayout == null) {
                Intrinsics.z("rootView");
                constraintLayout = null;
            }
            constraintLayout.setBackgroundColor(imagePreviewActivity.evaluateArgb(f14, 0, ViewCompat.MEASURED_STATE_MASK));
        } catch (Exception e11) {
            String stackTraceString = Log.getStackTraceString(e11);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onAnimationUpdate: e = ");
            sb2.append(stackTraceString);
        }
    }

    private final void saveToAlbum(Function2<? super Boolean, ? super File, Unit> function2) {
        FileHelper fileHelper = FileHelper.f56571a;
        c.a aVar = oh.c.f34725a;
        q qVar = this.imagePreviewAdapter;
        if (qVar == null) {
            Intrinsics.z("imagePreviewAdapter");
            qVar = null;
        }
        PhotoView e11 = qVar.e();
        Intrinsics.g(e11, "gePhotoView(...)");
        fileHelper.r(this, aVar.a(e11), fileHelper.j(getCurImgUrl()), function2);
    }

    private final void shareImage(Uri uri) {
        try {
            if (getSupportFragmentManager().k0("ImageShareDialog") == null) {
                ImageShareDialog a11 = ImageShareDialog.f70200f.a(uri);
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                a11.show(supportFragmentManager, "ImageShareDialog");
            }
        } catch (Exception unused) {
            h.f33286a.k(com.transsion.web.R$string.share_failed_tips);
        }
    }

    private final void showSettingDialog() {
        String str = "\"" + Utils.a().getString(com.transsion.baseui.R$string.base_app_name) + "\"";
        String string = Utils.a().getString(R$string.permission_deny_down_tip, new Object[]{str, "\"" + Utils.a().getString(R$string.system_settings) + "\""});
        Intrinsics.g(string, "getString(...)");
        TRDialog.a g11 = new TRDialog.a().g(string);
        String string2 = Utils.a().getString(R$string.cancel);
        Intrinsics.g(string2, "getString(...)");
        TRDialog.a e11 = g11.e(string2);
        String string3 = Utils.a().getString(R$string.system_settings);
        Intrinsics.g(string3, "getString(...)");
        e11.j(string3).f(this).a().show(getSupportFragmentManager(), "settings");
    }

    private final void startEnterTheAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500);
        alphaAnimation.setAnimationListener(new e(this));
        alphaAnimation.setFillAfter(true);
        ConstraintLayout constraintLayout = this.rootView;
        if (constraintLayout == null) {
            Intrinsics.z("rootView");
            constraintLayout = null;
        }
        constraintLayout.startAnimation(alphaAnimation);
    }

    public final void finishActivityAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500);
        alphaAnimation.setAnimationListener(new c(this));
        alphaAnimation.setFillAfter(true);
        ConstraintLayout constraintLayout = this.rootView;
        if (constraintLayout == null) {
            Intrinsics.z("rootView");
            constraintLayout = null;
        }
        constraintLayout.startAnimation(alphaAnimation);
    }

    public boolean isAttach() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("image_preview", false, 2, (DefaultConstructorMarker) null);
    }

    public void onBackPressed() {
        finishActivityAnim();
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"DefaultLocale"})
    public void onCreate(Bundle bundle) {
        List<? extends ImageInfo> list;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        this.pageFrom = i.f61672a.i();
        HackyViewPager hackyViewPager = ((on.b) getMViewBinding()).f62897j;
        Intrinsics.g(hackyViewPager, "viewPager");
        TextView textView = ((on.b) getMViewBinding()).f62895h;
        Intrinsics.g(textView, "tvPager");
        this.rootView = ((on.b) getMViewBinding()).f62892e;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.screenWidth = displayMetrics.widthPixels;
        this.screenHeight = displayMetrics.heightPixels;
        Intent intent = getIntent();
        Serializable serializableExtra = intent.getSerializableExtra(IMAGE_INFO);
        List<? extends ImageInfo> list2 = null;
        if (serializableExtra instanceof List) {
            list = (List) serializableExtra;
        } else {
            list = null;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        this.imageInfoList = list;
        this.currentItem = intent.getIntExtra("CURRENT_ITEM", 0);
        List<? extends ImageInfo> list3 = this.imageInfoList;
        if (list3 == null) {
            Intrinsics.z("imageInfoList");
            list3 = null;
        }
        q qVar = new q(this, list3);
        this.imagePreviewAdapter = qVar;
        hackyViewPager.setAdapter(qVar);
        hackyViewPager.setCurrentItem(this.currentItem);
        startEnterTheAnimation();
        hackyViewPager.addOnPageChangeListener(new d(this, textView));
        List<? extends ImageInfo> list4 = this.imageInfoList;
        if (list4 == null) {
            Intrinsics.z("imageInfoList");
            list4 = null;
        }
        if (list4.size() < 2) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            Integer valueOf = Integer.valueOf(this.currentItem + 1);
            List<? extends ImageInfo> list5 = this.imageInfoList;
            if (list5 == null) {
                Intrinsics.z("imageInfoList");
            } else {
                list2 = list5;
            }
            String format = String.format("%d/%d", Arrays.copyOf(new Object[]{valueOf, Integer.valueOf(list2.size())}, 2));
            Intrinsics.g(format, "format(...)");
            textView.setText(format);
        }
        ((on.b) getMViewBinding()).f62891d.setOnClickListener(new h(this));
        ((on.b) getMViewBinding()).f62889b.setOnClickListener(new i(this));
        ((on.b) getMViewBinding()).f62890c.setOnClickListener(new j(this));
        ((on.b) getMViewBinding()).f62893f.getLayoutParams().height = com.blankj.utilcode.util.d.c();
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public boolean onPreDraw() {
        ((on.b) getMViewBinding()).f62892e.getViewTreeObserver().removeOnPreDrawListener(this);
        q qVar = this.imagePreviewAdapter;
        List<? extends ImageInfo> list = null;
        if (qVar == null) {
            Intrinsics.z("imagePreviewAdapter");
            qVar = null;
        }
        View g11 = qVar.g();
        q qVar2 = this.imagePreviewAdapter;
        if (qVar2 == null) {
            Intrinsics.z("imagePreviewAdapter");
            qVar2 = null;
        }
        ImageView f11 = qVar2.f();
        Intrinsics.e(f11);
        computeImageWidthAndHeight(f11);
        List<? extends ImageInfo> list2 = this.imageInfoList;
        if (list2 == null) {
            Intrinsics.z("imageInfoList");
        } else {
            list = list2;
        }
        ImageInfo imageInfo = (ImageInfo) list.get(this.currentItem);
        float f12 = (imageInfo.imageViewWidth * 1.0f) / ((float) this.imageWidth);
        float f13 = (imageInfo.imageViewHeight * 1.0f) / ((float) this.imageHeight);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new m(g11, this, imageInfo, f11, f12, f13));
        Intrinsics.e(ofFloat);
        addIntoListener(ofFloat);
        ofFloat.setDuration(200);
        ofFloat.start();
        return true;
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != FileHelper.f56571a.l()) {
            return;
        }
        if (iArr.length > 1 && iArr[0] == 0 && iArr[1] == 0) {
            downloadImage();
        } else if (!ActivityCompat.j(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            showSettingDialog();
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        com.transsion.ninegridview.helper.b.f56580a.a(this, 101);
    }

    public on.b getViewBinding() {
        on.b c11 = on.b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onConnected() {
    }
}
