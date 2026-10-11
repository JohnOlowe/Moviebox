/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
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
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager$h;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.baseui.util.d;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.R$string;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.preview.ImagePreviewActivity$a;
import com.transsion.ninegridview.preview.ImagePreviewActivity$b;
import com.transsion.ninegridview.preview.ImagePreviewActivity$c;
import com.transsion.ninegridview.preview.ImagePreviewActivity$d;
import com.transsion.ninegridview.preview.ImagePreviewActivity$e;
import com.transsion.ninegridview.preview.f;
import com.transsion.ninegridview.preview.g;
import com.transsion.ninegridview.preview.h;
import com.transsion.ninegridview.preview.i;
import com.transsion.ninegridview.preview.j;
import com.transsion.ninegridview.preview.k;
import com.transsion.ninegridview.preview.l;
import com.transsion.ninegridview.preview.m;
import com.transsion.ninegridview.preview.q;
import com.transsion.web.share.ImageShareDialog;
import com.transsion.web.share.ImageShareDialog$a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oh.c;
import oh.c$a;
import on.b;
import uh.b$a;

public final class ImagePreviewActivity
extends BaseActivity
implements ViewTreeObserver.OnPreDrawListener,
TRDialogListener {
    public static final int ANIMATE_DURATION = 200;
    public static final String CURRENT_ITEM = "CURRENT_ITEM";
    public static final ImagePreviewActivity$a Companion;
    public static final String IMAGE_INFO = "IMAGE_INFO";
    private final String PAGE_NAME;
    private int currentItem;
    private int imageHeight;
    private List imageInfoList;
    private q imagePreviewAdapter;
    private int imageWidth;
    private String pageFrom;
    private ConstraintLayout rootView;
    private int screenHeight;
    private int screenWidth;

    static {
        ImagePreviewActivity$a imagePreviewActivity$a;
        Companion = imagePreviewActivity$a = new ImagePreviewActivity$a(null);
    }

    public ImagePreviewActivity() {
        this.PAGE_NAME = "image_preview";
    }

    public static final /* synthetic */ int access$getCurrentItem$p(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.currentItem;
    }

    public static final /* synthetic */ List access$getImageInfoList$p(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.imageInfoList;
    }

    public static final /* synthetic */ ConstraintLayout access$getRootView$p(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.rootView;
    }

    public static final /* synthetic */ void access$setCurrentItem$p(ImagePreviewActivity imagePreviewActivity, int n8) {
        imagePreviewActivity.currentItem = n8;
    }

    private final void addIntoListener(ValueAnimator valueAnimator) {
        ImagePreviewActivity$b imagePreviewActivity$b = new ImagePreviewActivity$b(this);
        valueAnimator.addListener(imagePreviewActivity$b);
    }

    private final void computeImageWidthAndHeight(ImageView imageView) {
        Drawable drawable2 = imageView.getDrawable();
        int n8 = imageView.getHeight();
        int n9 = imageView.getWidth();
        if (drawable2 != null) {
            n8 = drawable2.getIntrinsicHeight();
            n9 = drawable2.getIntrinsicWidth();
        }
        int n10 = this.screenHeight;
        float f9 = n10;
        float f10 = 1.0f;
        f9 *= f10;
        float f11 = n8;
        int n11 = this.screenWidth;
        float f12 = (float)n11 * f10;
        float f13 = n9;
        float f14 = (f9 /= f11) - (f12 /= f13);
        float f15 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
        if (f15 > 0) {
            f9 = f12;
        }
        this.imageHeight = n8 = (int)(f11 * f9);
        this.imageWidth = n9 = (int)(f13 * f9);
    }

    private final void downloadImage() {
        k k8 = new k();
        this.saveToAlbum(k8);
    }

    private static final Unit downloadImage$lambda$7(boolean bl, File file) {
        if (bl) {
            b$a b$a = uh.b.a;
            int n8 = R$string.has_been_saved;
            b$a.d(n8);
        } else {
            b$a b$a = uh.b.a;
            int n9 = R$string.image_save_success;
            b$a.d(n9);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit e0(ImagePreviewActivity imagePreviewActivity) {
        return ImagePreviewActivity.onCreate$lambda$4$lambda$3(imagePreviewActivity);
    }

    private final int evaluateArgb(float f9, int n8, int n9) {
        int n10 = n8 >> 24 & 0xFF;
        int n11 = n8 >> 16 & 0xFF;
        int n12 = n8 >> 8 & 0xFF;
        n8 &= 0xFF;
        int n13 = n9 >> 24 & 0xFF;
        int n14 = n9 >> 16 & 0xFF;
        int n15 = n9 >> 8 & 0xFF;
        n9 &= 0xFF;
        n13 = (int)((float)(n13 - n10) * f9);
        n10 = n10 + n13 << 24;
        n13 = (int)((float)(n14 - n11) * f9);
        n11 = n11 + n13 << 16;
        n10 |= n11;
        n11 = (int)((float)(n15 - n12) * f9);
        n11 = n12 + n11 << 8;
        float f10 = n9 - n8;
        int n16 = (int)(f9 * f10);
        return (n10 |= n11) | (n8 += n16);
    }

    private final float evaluateFloat(float f9, Number number, Number number2) {
        float f10 = number.floatValue();
        float f11 = number2.floatValue() - f10;
        return f10 + (f9 *= f11);
    }

    private final int evaluateInt(float f9, int n8, int n9) {
        float f10 = n8;
        float f11 = n9 - n8;
        return (int)(f10 + (f9 *= f11));
    }

    public static /* synthetic */ Unit f0(ImagePreviewActivity imagePreviewActivity) {
        return ImagePreviewActivity.onCreate$lambda$2$lambda$1(imagePreviewActivity);
    }

    public static /* synthetic */ void g0(ImagePreviewActivity imagePreviewActivity, View view) {
        ImagePreviewActivity.onCreate$lambda$0(imagePreviewActivity, view);
    }

    private final String getCurImgUrl() {
        int n8;
        int n9 = this.currentItem;
        List list2 = this.imageInfoList;
        String string2 = "imageInfoList";
        Object object = null;
        if (list2 == null) {
            Intrinsics.z(string2);
            n8 = 0;
            list2 = null;
        }
        if (n9 < (n8 = list2.size()) && (n9 = this.currentItem) >= 0) {
            Object object2 = this.imageInfoList;
            if (object2 == null) {
                Intrinsics.z(string2);
            } else {
                object = object2;
            }
            n9 = this.currentItem;
            object2 = (ImageInfo)object.get(n9);
            object = ((ImageInfo)object2).bigImageUrl;
        }
        return object;
    }

    public static /* synthetic */ void h0(ImagePreviewActivity imagePreviewActivity, View view) {
        ImagePreviewActivity.onCreate$lambda$2(imagePreviewActivity, view);
    }

    public static /* synthetic */ void i0(View view, ImagePreviewActivity imagePreviewActivity, ImageInfo imageInfo, ImageView imageView, float f9, float f10, ValueAnimator valueAnimator) {
        ImagePreviewActivity.onPreDraw$lambda$6(view, imagePreviewActivity, imageInfo, imageView, f9, f10, valueAnimator);
    }

    private final void imageShareClick() {
        ((b)this.getMViewBinding()).c.setEnabled(false);
        long l8 = System.currentTimeMillis();
        f f9 = new f(this, l8);
        this.saveToAlbum(f9);
    }

    private static final Unit imageShareClick$lambda$5(ImagePreviewActivity serializable, long l8, boolean bl, File file) {
        if (file != null) {
            Object object = ((Context)((Activity)((Object)serializable)).getApplication()).getPackageName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(".download.fileprovider");
            object = stringBuilder.toString();
            object = FileProvider.getUriForFile((Context)((Object)serializable), (String)object, file);
            Intrinsics.e(object);
            super.shareImage((Uri)object);
        } else {
            com.tn.lib.widget.toast.core.h h9 = com.tn.lib.widget.toast.core.h.a;
            int n8 = com.transsion.web.R$string.share_failed_tips;
            h9.k(n8);
        }
        ((b)((BaseCommonActivity)((Object)serializable)).getMViewBinding()).c.setEnabled(true);
        long l9 = System.currentTimeMillis() - l8;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("share: \u8017\u65f6=");
        ((StringBuilder)serializable).append(l9);
        return Unit.a;
    }

    public static /* synthetic */ Unit j0(boolean bl, File file) {
        return ImagePreviewActivity.downloadImage$lambda$7(bl, file);
    }

    public static /* synthetic */ void k0(ImagePreviewActivity imagePreviewActivity, View view) {
        ImagePreviewActivity.onCreate$lambda$4(imagePreviewActivity, view);
    }

    public static /* synthetic */ Unit l0(ImagePreviewActivity imagePreviewActivity, long l8, boolean bl, File file) {
        return ImagePreviewActivity.imageShareClick$lambda$5(imagePreviewActivity, l8, bl, file);
    }

    private static final void onCreate$lambda$0(ImagePreviewActivity imagePreviewActivity, View view) {
        imagePreviewActivity.finishActivityAnim();
    }

    private static final void onCreate$lambda$2(ImagePreviewActivity imagePreviewActivity, View object) {
        object = new l(imagePreviewActivity);
        d.b(0L, (Function0)object, 1, null);
    }

    private static final Unit onCreate$lambda$2$lambda$1(ImagePreviewActivity imagePreviewActivity) {
        Object object = TuplesKt.a("module_name", "save_picture");
        Object object2 = imagePreviewActivity.pageFrom;
        object2 = TuplesKt.a("page_from", object2);
        Object object3 = new Pair[]{object, object2};
        object = MapsKt.l(object3);
        object2 = hj.i.a;
        object3 = imagePreviewActivity.PAGE_NAME;
        ((hj.i)object2).p((String)object3, (Map)object);
        imagePreviewActivity.downloadImage();
        return Unit.a;
    }

    private static final void onCreate$lambda$4(ImagePreviewActivity imagePreviewActivity, View object) {
        Intrinsics.h(object, "v");
        object = new g(imagePreviewActivity);
        d.b(0L, (Function0)object, 1, null);
    }

    private static final Unit onCreate$lambda$4$lambda$3(ImagePreviewActivity imagePreviewActivity) {
        a a9 = a.a;
        String string2 = imagePreviewActivity.PAGE_NAME;
        a.j(a9, string2, "share", null, null, null, null, 60, null);
        imagePreviewActivity.imageShareClick();
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void onPreDraw$lambda$6(View object, ImagePreviewActivity serializable, ImageInfo object2, ImageView object3, float f9, float f10, ValueAnimator valueAnimator) {
        Exception exception2;
        block12: {
            float f11;
            float f12;
            float f13;
            String string2 = "animation";
            Intrinsics.h(valueAnimator, string2);
            long l8 = valueAnimator.getDuration();
            long l9 = valueAnimator.getCurrentPlayTime();
            long l10 = 0L;
            long l11 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1);
            int n8 = 1065353216;
            float f14 = 1.0f;
            if (l11 > 0) {
                f13 = l9;
                f12 = l8;
                f13 /= f12;
            } else {
                l11 = n8;
                f13 = f14;
            }
            float f15 = f13 == f14 ? 0 : (f13 > f14 ? 1 : -1);
            if (f15 <= 0) {
                f14 = f13;
            }
            try {
                l11 = ((ImageInfo)object2).imageViewX;
                f12 = ((ImageInfo)object2).imageViewWidth;
            }
            catch (Exception exception2) {
                break block12;
            }
            f15 = (int)f12;
            {
                l11 += (f15 /= 2);
                f15 = ((View)object3).getWidth();
                l11 -= (f15 /= 2);
            }
            f15 = 0.0f;
            f12 = 0.0f;
            string2 = null;
            {
                l11 = super.evaluateInt(f14, (int)l11, 0);
            }
            f13 = l11;
            {
                ((View)object).setTranslationX(f13);
                l11 = ((ImageInfo)object2).imageViewY;
                f11 = ((ImageInfo)object2).imageViewHeight;
            }
            int n9 = (int)f11;
            {
                l11 += (n9 /= 2);
                n9 = ((View)object3).getHeight();
            }
            {
                n9 = super.evaluateInt(f14, (int)(l11 -= (n9 /= 2)), 0);
            }
            f11 = n9;
            ((View)object).setTranslationY(f11);
            object2 = Float.valueOf(f9);
            int n10 = 1;
            Integer n11 = n10;
            f11 = super.evaluateFloat(f14, (Number)object2, n11);
            ((View)object).setScaleX(f11);
            object2 = Float.valueOf(f10);
            object3 = n10;
            f11 = super.evaluateFloat(f14, (Number)object2, (Number)object3);
            ((View)object).setScaleY(f11);
            ((View)object).setAlpha(f14);
            object = ((ImagePreviewActivity)serializable).rootView;
            if (object == null) {
                object = "rootView";
                Intrinsics.z((String)object);
                object = null;
            }
            n9 = -16777216;
            f11 = -1.7014118E38f;
            int n12 = super.evaluateArgb(f14, 0, n9);
            ((View)object).setBackgroundColor(n12);
            return;
        }
        String string3 = Log.getStackTraceString(exception2);
        serializable = new StringBuilder();
        object2 = "onAnimationUpdate: e = ";
        ((StringBuilder)serializable).append((String)object2);
        ((StringBuilder)serializable).append(string3);
    }

    private final void saveToAlbum(Function2 function2) {
        FileHelper fileHelper = FileHelper.a;
        Object object = c.a;
        Object object2 = this.imagePreviewAdapter;
        if (object2 == null) {
            Intrinsics.z("imagePreviewAdapter");
            object2 = null;
        }
        object2 = ((q)object2).e();
        Intrinsics.g(object2, "gePhotoView(...)");
        object = ((c$a)object).a((ImageView)object2);
        object2 = this.getCurImgUrl();
        object2 = fileHelper.j((String)object2);
        fileHelper.r(this, (Bitmap)object, (String)object2, function2);
    }

    private final void shareImage(Uri object) {
        Object object2;
        String string2;
        block8: {
            string2 = "ImageShareDialog";
            object2 = this.getSupportFragmentManager();
            object2 = ((FragmentManager)object2).k0(string2);
            if (object2 == null) break block8;
            return;
        }
        object2 = ImageShareDialog.f;
        object = ((ImageShareDialog$a)object2).a((Uri)object);
        object2 = this.getSupportFragmentManager();
        String string3 = "getSupportFragmentManager(...)";
        Intrinsics.g(object2, string3);
        try {
            ((BaseDialogFragment)object).show((FragmentManager)object2, string2);
        }
        catch (Exception exception) {
            object = com.tn.lib.widget.toast.core.h.a;
            int n8 = com.transsion.web.R$string.share_failed_tips;
            ((com.tn.lib.widget.toast.core.h)object).k(n8);
        }
    }

    private final void showSettingDialog() {
        Object object = Utils.a();
        int n8 = R$string.system_settings;
        object = ((Context)object).getString(n8);
        Object object2 = new StringBuilder();
        Object object3 = "\"";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append((String)object3);
        object = ((StringBuilder)object2).toString();
        object2 = Utils.a();
        int n9 = com.transsion.baseui.R$string.base_app_name;
        object2 = ((Context)object2).getString(n9);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object3);
        object2 = stringBuilder.toString();
        object3 = Utils.a();
        n9 = R$string.permission_deny_down_tip;
        Object[] objectArray = new Object[]{object2, object};
        object = ((Context)object3).getString(n9, objectArray);
        object2 = "getString(...)";
        Intrinsics.g(object, (String)object2);
        object3 = new TRDialog$a();
        object = ((TRDialog$a)object3).g((String)object);
        object3 = Utils.a();
        n9 = R$string.cancel;
        object3 = ((Context)object3).getString(n9);
        Intrinsics.g(object3, (String)object2);
        object = ((TRDialog$a)object).e((String)object3);
        object3 = Utils.a();
        n9 = R$string.system_settings;
        object3 = ((Context)object3).getString(n9);
        Intrinsics.g(object3, (String)object2);
        object = ((TRDialog$a)object).j((String)object3).f(this).a();
        object2 = this.getSupportFragmentManager();
        ((DialogFragment)object).show((FragmentManager)object2, "settings");
    }

    private final void startEnterTheAnimation() {
        float f9 = 1.0f;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, f9);
        long l8 = 500L;
        alphaAnimation.setDuration(l8);
        Object object = new ImagePreviewActivity$e(this);
        alphaAnimation.setAnimationListener((Animation.AnimationListener)object);
        boolean bl = true;
        alphaAnimation.setFillAfter(bl);
        object = this.rootView;
        if (object == null) {
            Intrinsics.z("rootView");
            bl = false;
            object = null;
        }
        ((View)object).startAnimation(alphaAnimation);
    }

    public final void finishActivityAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        long l8 = 500L;
        alphaAnimation.setDuration(l8);
        Object object = new ImagePreviewActivity$c(this);
        alphaAnimation.setAnimationListener((Animation.AnimationListener)object);
        boolean bl = true;
        alphaAnimation.setFillAfter(bl);
        object = this.rootView;
        if (object == null) {
            Intrinsics.z("rootView");
            bl = false;
            object = null;
        }
        ((View)object).startAnimation(alphaAnimation);
    }

    public b getViewBinding() {
        b b9 = b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public boolean isAttach() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("image_preview", false, 2, null);
        return b9;
    }

    public void onBackPressed() {
        this.finishActivityAnim();
    }

    public void onConnected() {
    }

    protected void onCreate(Bundle object) {
        Object object2;
        int n8;
        int n9;
        int n10 = 2;
        super.onCreate((Bundle)object);
        int n11 = Build.VERSION.SDK_INT;
        int n12 = 26;
        int n13 = 1;
        if (n11 != n12) {
            this.setRequestedOrientation(n13);
        }
        object = hj.i.a.i();
        this.pageFrom = object;
        object = ((b)this.getMViewBinding()).j;
        Intrinsics.g(object, "viewPager");
        TextView textView = ((b)this.getMViewBinding()).h;
        Intrinsics.g(textView, "tvPager");
        Object object3 = ((b)this.getMViewBinding()).e;
        this.rootView = object3;
        object3 = new DisplayMetrics();
        this.getWindowManager().getDefaultDisplay().getMetrics((DisplayMetrics)object3);
        this.screenWidth = n9 = ((DisplayMetrics)object3).widthPixels;
        this.screenHeight = n8 = ((DisplayMetrics)object3).heightPixels;
        object3 = this.getIntent();
        Object[] objectArray = ((Intent)object3).getSerializableExtra(IMAGE_INFO);
        boolean bl = objectArray instanceof List;
        Object object4 = null;
        if (bl) {
            objectArray = (List)objectArray;
        } else {
            n9 = 0;
            objectArray = null;
        }
        if (objectArray == null) {
            objectArray = new ArrayList();
        }
        this.imageInfoList = objectArray;
        this.currentItem = n8 = ((Intent)object3).getIntExtra(CURRENT_ITEM, 0);
        objectArray = this.imageInfoList;
        String string2 = "imageInfoList";
        if (objectArray == null) {
            Intrinsics.z(string2);
            n9 = 0;
            objectArray = null;
        }
        this.imagePreviewAdapter = object3 = new q(this, (List)objectArray);
        object.setAdapter((PagerAdapter)object3);
        n8 = this.currentItem;
        object.setCurrentItem(n8);
        this.startEnterTheAnimation();
        object3 = new ImagePreviewActivity$d(this, textView);
        object.addOnPageChangeListener((ViewPager$h)object3);
        object = this.imageInfoList;
        if (object == null) {
            Intrinsics.z(string2);
            n11 = 0;
            object = null;
        }
        if ((n11 = object.size()) < n10) {
            n11 = 8;
            textView.setVisibility(n11);
        } else {
            textView.setVisibility(0);
            object = StringCompanionObject.a;
            n11 = this.currentItem + n13;
            object = n11;
            object3 = this.imageInfoList;
            if (object3 == null) {
                Intrinsics.z(string2);
            } else {
                object4 = object3;
            }
            n8 = object4.size();
            object3 = n8;
            objectArray = new Object[n10];
            objectArray[0] = object;
            objectArray[n13] = object3;
            object = Arrays.copyOf(objectArray, n10);
            object = String.format("%d/%d", object);
            object2 = "format(...)";
            Intrinsics.g(object, (String)object2);
            textView.setText((CharSequence)object);
        }
        object = ((b)this.getMViewBinding()).d;
        object2 = new h(this);
        object.setOnClickListener((View.OnClickListener)object2);
        object = ((b)this.getMViewBinding()).b;
        object2 = new i(this);
        object.setOnClickListener((View.OnClickListener)object2);
        object = ((b)this.getMViewBinding()).c;
        object2 = new j(this);
        object.setOnClickListener((View.OnClickListener)object2);
        object = ((b)this.getMViewBinding()).f.getLayoutParams();
        object.height = n10 = com.blankj.utilcode.util.d.c();
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public boolean onPreDraw() {
        float f9;
        int n8;
        ((b)this.getMViewBinding()).e.getViewTreeObserver().removeOnPreDrawListener(this);
        Object object = this.imagePreviewAdapter;
        Object object2 = "imagePreviewAdapter";
        float f10 = 0.0f;
        Object object3 = null;
        if (object == null) {
            Intrinsics.z((String)object2);
            n8 = 0;
            object = null;
            f9 = 0.0f;
        }
        View view = ((q)object).g();
        object = this.imagePreviewAdapter;
        if (object == null) {
            Intrinsics.z((String)object2);
            n8 = 0;
            object = null;
            f9 = 0.0f;
        }
        ImageView imageView = ((q)object).f();
        Intrinsics.e(imageView);
        this.computeImageWidthAndHeight(imageView);
        object = this.imageInfoList;
        if (object == null) {
            object = "imageInfoList";
            Intrinsics.z((String)object);
        } else {
            object3 = object;
        }
        n8 = this.currentItem;
        Object object4 = object = object3.get(n8);
        object4 = (ImageInfo)object;
        f9 = ((ImageInfo)object4).imageViewWidth;
        float f11 = 1.0f;
        f10 = this.imageWidth;
        float f12 = (f9 *= f11) / f10;
        f9 = ((ImageInfo)object4).imageViewHeight * f11;
        f11 = this.imageHeight;
        float f13 = f9 / f11;
        Object object5 = object = (Object)new float[2];
        object5[0] = 0.0f;
        object5[1] = 1.0f;
        object = ValueAnimator.ofFloat((float[])object);
        object2 = new m(view, this, (ImageInfo)object4, imageView, f12, f13);
        ((ValueAnimator)object).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object2);
        Intrinsics.e(object);
        this.addIntoListener((ValueAnimator)object);
        ((ValueAnimator)object).setDuration(200L);
        ((ValueAnimator)object).start();
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onRequestPermissionsResult(int n8, String[] object, int[] nArray) {
        String string2;
        Intrinsics.h(object, "permissions");
        String string3 = "grantResults";
        Intrinsics.h(nArray, string3);
        super.onRequestPermissionsResult(n8, (String[])object, nArray);
        object = FileHelper.a;
        int n9 = ((FileHelper)object).l();
        if (n8 != n9) return;
        n8 = nArray.length;
        n9 = 1;
        if (n8 > n9) {
            string2 = null;
            n8 = nArray[0];
            if (n8 == 0 && (n8 = nArray[n9]) == 0) {
                this.downloadImage();
                return;
            }
        }
        if ((n8 = (int)(ActivityCompat.j(this, string2 = "android.permission.WRITE_EXTERNAL_STORAGE") ? 1 : 0)) != 0) return;
        this.showSettingDialog();
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        com.transsion.ninegridview.helper.b.a.a(this, 101);
    }
}

