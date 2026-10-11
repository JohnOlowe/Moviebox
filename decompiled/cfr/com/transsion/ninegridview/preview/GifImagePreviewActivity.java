/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestListener;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$string;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.helper.b;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$a;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$b;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$c;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$d;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$e;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$f;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$g;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$h;
import com.transsion.ninegridview.preview.a;
import com.transsion.ninegridview.preview.c;
import com.transsion.ninegridview.preview.r;
import com.transsion.player.config.RenderType;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$a;
import com.transsion.player.ui.ORPlayerView;
import hj.i;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import uh.b$a;

public final class GifImagePreviewActivity
extends BaseActivity
implements TRDialogListener {
    public static final int ANIMATE_DURATION = 200;
    public static final String CURRENT_ITEM = "CURRENT_ITEM";
    public static final GifImagePreviewActivity$a Companion;
    public static final String IMAGE_LIST = "image_list";
    public static final String IS_BUILTIN = "IS_BUILTIN";
    private static final String PAGE_NAME = "gif_image_preview";
    public static final String PICTURE_SAVE = "oneroom";
    public static final int PLAY_GIF_AGAIN = 102;
    public static final String POST_ID = "POST_ID";
    public static final int REQUEST_PERMISSION_SETTING = 101;
    private final int REQUEST_PERMISSION_STORAGE;
    private int currentItemIndex;
    private final Handler handler;
    private int imageHeight;
    private List imageList;
    private c imagePreviewAdapter;
    private int imageWidth;
    private Boolean isBuiltInApp;
    private final GifImagePreviewActivity$g mOnPageChangeCallback;
    private r mPageChange;
    private g mPlayer;
    private String pageFrom;
    private String postId;
    private int screenHeight;
    private int screenWidth;

    static {
        GifImagePreviewActivity$a gifImagePreviewActivity$a;
        Companion = gifImagePreviewActivity$a = new GifImagePreviewActivity$a(null);
    }

    public GifImagePreviewActivity() {
        this.REQUEST_PERMISSION_STORAGE = 100;
        Object object = Boolean.FALSE;
        this.isBuiltInApp = object;
        Looper looper = Looper.getMainLooper();
        this.handler = object = new Handler(looper);
        this.mOnPageChangeCallback = object = new GifImagePreviewActivity$g(this);
    }

    public static final /* synthetic */ Handler access$getHandler$p(GifImagePreviewActivity gifImagePreviewActivity) {
        return gifImagePreviewActivity.handler;
    }

    public static final /* synthetic */ List access$getImageList$p(GifImagePreviewActivity gifImagePreviewActivity) {
        return gifImagePreviewActivity.imageList;
    }

    public static final /* synthetic */ View access$getItemView(GifImagePreviewActivity gifImagePreviewActivity) {
        return gifImagePreviewActivity.getItemView();
    }

    public static final /* synthetic */ r access$getMPageChange$p(GifImagePreviewActivity gifImagePreviewActivity) {
        return gifImagePreviewActivity.mPageChange;
    }

    public static final /* synthetic */ void access$saveToAlbum(GifImagePreviewActivity gifImagePreviewActivity, File file, String string2) {
        gifImagePreviewActivity.saveToAlbum(file, string2);
    }

    public static final /* synthetic */ void access$setCurrentItemIndex$p(GifImagePreviewActivity gifImagePreviewActivity, int n8) {
        gifImagePreviewActivity.currentItemIndex = n8;
    }

    public static final /* synthetic */ void access$showPageIndex(GifImagePreviewActivity gifImagePreviewActivity) {
        gifImagePreviewActivity.showPageIndex();
    }

    private final void addIntoListener(ValueAnimator valueAnimator) {
        GifImagePreviewActivity$b gifImagePreviewActivity$b = new GifImagePreviewActivity$b(this);
        valueAnimator.addListener(gifImagePreviewActivity$b);
    }

    private final void addOutListener(ValueAnimator valueAnimator) {
        GifImagePreviewActivity$c gifImagePreviewActivity$c = new GifImagePreviewActivity$c(this);
        valueAnimator.addListener(gifImagePreviewActivity$c);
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
        int n8;
        Object object = this.imageList;
        if (object != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = this.currentItemIndex;
        if (n9 >= 0 && n9 < n8) {
            object = this.imageList;
            Object object2 = null;
            if (object != null) {
                object = (Image)object.get(n9);
            } else {
                n8 = 0;
                object = null;
            }
            RequestBuilder requestBuilder = Glide.with(this).downloadOnly();
            if (object != null) {
                object2 = ((Image)object).getUrl();
            }
            requestBuilder = requestBuilder.load((String)object2);
            object2 = new GifImagePreviewActivity$d(this, (Image)object);
            object = requestBuilder.listener((RequestListener)object2);
            ((RequestBuilder)object).preload();
        }
    }

    public static /* synthetic */ void e0(GifImagePreviewActivity gifImagePreviewActivity, View view) {
        GifImagePreviewActivity.initView$lambda$3(gifImagePreviewActivity, view);
    }

    private final View getItemView() {
        Object object = ((on.a)this.getMViewBinding()).g;
        int n8 = 0;
        object = ((ViewGroup)object).getChildAt(0);
        String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView";
        Intrinsics.f(object, string2);
        object = ((RecyclerView)object).getLayoutManager();
        if (object != null) {
            n8 = this.currentItemIndex;
            object = ((RecyclerView$m)object).findViewByPosition(n8);
        } else {
            object = null;
        }
        return object;
    }

    private final String getNameFromUrl(String object) {
        int n8 = 0;
        if (object == null) {
            return null;
        }
        String[] stringArray = new String[]{"[?]"};
        int n9 = 6;
        String string2 = null;
        String[] stringArray2 = null;
        String[] stringArray3 = object;
        object = StringsKt.S0((CharSequence)object, stringArray, false, 0, n9, null);
        int n10 = 0;
        stringArray3 = new String[]{};
        object = object.toArray(stringArray3);
        int n11 = ((String[])object).length;
        int n12 = 1;
        if (n11 == 0) {
            n11 = n12;
        } else {
            n11 = 0;
            stringArray3 = null;
        }
        if (n11 == 0) {
            string2 = object[0];
            stringArray2 = new String[]{"/"};
            int n13 = 6;
            n9 = 0;
            object = StringsKt.S0(string2, stringArray2, false, 0, n13, null);
            stringArray3 = new String[0];
            n11 = ((Object)(object = object.toArray(stringArray3))).length;
            if (n11 == 0) {
                n10 = n12;
            }
            if (n10 == 0) {
                n8 = ((Object)object).length - n12;
                return object[n8];
            }
        }
        return null;
    }

    private final void initPlayer() {
        Object object = RenderType.TEXTURE_VIEW;
        Object object2 = new ORPlayerView((Context)this, (RenderType)((Object)object));
        object = new g$a(this);
        object = ((g$a)object).a();
        Object object3 = ((ORPlayerView)object2).getTextureView();
        object.setTextureView((TextureView)object3);
        object3 = ScaleMode.SCALE_ASPECT_FILL;
        object.setScaleMode((ScaleMode)((Object)object3));
        object3 = new r((g)object, (ORPlayerView)object2);
        this.mPageChange = object3;
        object2 = new GifImagePreviewActivity$f(this);
        object.setPlayerListener((f)object2);
        this.mPlayer = object;
    }

    private final void initView() {
        int n8;
        this.screenWidth = n8 = y.e();
        this.screenHeight = n8 = y.c();
        Object object = this.getIntent();
        Object object2 = IMAGE_LIST;
        int n9 = (object = ((Intent)object).getSerializableExtra((String)object2)) instanceof List;
        if (n9 != 0) {
            object = (List)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.imageList = object;
        if (object == null) {
            object = new ArrayList();
            this.imageList = object;
        }
        object = this.getIntent();
        String string2 = null;
        object = ((Intent)object).getBooleanExtra(IS_BUILTIN, false);
        this.isBuiltInApp = object;
        this.postId = object = this.getIntent().getStringExtra(POST_ID);
        this.currentItemIndex = n8 = this.getIntent().getIntExtra(CURRENT_ITEM, 0);
        object = new c(this);
        object2 = this.imageList;
        ((c)object).h((List)object2);
        object2 = this.isBuiltInApp;
        ((c)object).g((Boolean)object2);
        this.imagePreviewAdapter = object;
        object = ((on.a)this.getMViewBinding()).g;
        object2 = this.imagePreviewAdapter;
        ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object2);
        object2 = this.mOnPageChangeCallback;
        ((ViewPager2)object).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object2);
        n9 = this.currentItemIndex;
        ((ViewPager2)object).setCurrentItem(n9, false);
        this.startEnterTheAnimation();
        this.showPageIndex();
        object = ((on.a)this.getMViewBinding()).b;
        object2 = new a(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null && (object2 = this.postId) != null) {
            string2 = "post_id";
            ((HashMap)object).put(string2, object2);
        }
        this.initPlayer();
    }

    private static final void initView$lambda$3(GifImagePreviewActivity object, View object2) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            ((GifImagePreviewActivity)object).downloadImage();
        } else {
            object2 = "android.permission.WRITE_EXTERNAL_STORAGE";
            n8 = androidx.core.content.b.checkSelfPermission((Context)object, (String)object2);
            if (n8 == 0 && (n8 = androidx.core.content.b.checkSelfPermission((Context)object, (String)(object2 = "android.permission.READ_EXTERNAL_STORAGE"))) == 0) {
                ((GifImagePreviewActivity)object).downloadImage();
            } else {
                ((GifImagePreviewActivity)object).requestPermission();
            }
        }
        object2 = TuplesKt.a("module_name", "save_picture");
        Object object3 = ((GifImagePreviewActivity)object).pageFrom;
        object3 = TuplesKt.a("page_from", object3);
        int n10 = 2;
        Pair[] pairArray = new Pair[n10];
        pairArray[0] = object2;
        n8 = 1;
        pairArray[n8] = object3;
        object2 = MapsKt.m(pairArray);
        object = ((GifImagePreviewActivity)object).postId;
        if (object != null) {
            object3 = "post_id";
            object2.put(object3, object);
        }
        i.a.p(PAGE_NAME, (Map)object2);
    }

    private final void requestPermission() {
        String[] stringArray = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        int n8 = this.REQUEST_PERMISSION_STORAGE;
        ActivityCompat.g(this, stringArray, n8);
    }

    private final void saveToAlbum(File object, String object2) {
        String string2 = this.getNameFromUrl((String)object2);
        object2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        Object object3 = File.separator;
        Serializable serializable = new StringBuilder();
        String string3 = PICTURE_SAVE;
        serializable.append(string3);
        serializable.append((String)object3);
        serializable.append(string2);
        object3 = serializable.toString();
        Object object4 = new File((File)object2, (String)object3);
        boolean n8 = ((File)object4).exists();
        if (n8) {
            object = uh.b.a;
            int n9 = R$string.has_been_saved;
            ((b$a)object).d(n9);
            return;
        }
        if (object != null && string2 != null) {
            object4 = FileHelper.a;
            int n10 = 16;
            string3 = PICTURE_SAVE;
            object3 = object;
            serializable = this;
            FileHelper.g((FileHelper)object4, (File)object, this, string2, string3, false, n10, null);
        }
    }

    private final void showPageIndex() {
        int n8 = 2;
        TextView textView = ((on.a)this.getMViewBinding()).e;
        Object object = StringCompanionObject.a;
        int n9 = this.currentItemIndex;
        int n10 = 1;
        object = n9 += n10;
        Object object2 = this.imageList;
        if (object2 != null) {
            int n11 = object2.size();
            object2 = n11;
        } else {
            boolean bl = false;
            object2 = null;
        }
        Object[] objectArray = new Object[n8];
        objectArray[0] = object;
        objectArray[n10] = object2;
        Object object3 = Arrays.copyOf(objectArray, n8);
        object3 = String.format("%d/%d", object3);
        Intrinsics.g(object3, "format(...)");
        textView.setText((CharSequence)object3);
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
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        GifImagePreviewActivity$h gifImagePreviewActivity$h = new GifImagePreviewActivity$h(this);
        alphaAnimation.setAnimationListener(gifImagePreviewActivity$h);
        alphaAnimation.setFillAfter(true);
        ((on.a)this.getMViewBinding()).d.startAnimation(alphaAnimation);
    }

    public final int evaluateArgb(float f9, int n8, int n9) {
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

    public final float evaluateFloat(float f9, Number number, Number number2) {
        Intrinsics.h(number, "startValue");
        Intrinsics.h(number2, "endValue");
        float f10 = number.floatValue();
        float f11 = number2.floatValue() - f10;
        return f10 + (f9 *= f11);
    }

    public final int evaluateInt(float f9, int n8, int n9) {
        float f10 = n8;
        float f11 = n9 - n8;
        return (int)(f10 + (f9 *= f11));
    }

    public final void finishActivityAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        GifImagePreviewActivity$e gifImagePreviewActivity$e = new GifImagePreviewActivity$e(this);
        alphaAnimation.setAnimationListener(gifImagePreviewActivity$e);
        alphaAnimation.setFillAfter(true);
        ((on.a)this.getMViewBinding()).d.startAnimation(alphaAnimation);
    }

    public on.a getViewBinding() {
        on.a a9 = on.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public boolean isAttach() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b(PAGE_NAME, false, 2, null);
        return b9;
    }

    public void onBackPressed() {
        super.onBackPressed();
        this.finishActivityAnim();
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 != n9) {
            n8 = 1;
            this.setRequestedOrientation(n8);
        }
        this.pageFrom = object = i.a.i();
        this.initView();
    }

    protected void onDestroy() {
        super.onDestroy();
        Object object = ((on.a)this.getMViewBinding()).g;
        GifImagePreviewActivity$g gifImagePreviewActivity$g = this.mOnPageChangeCallback;
        ((ViewPager2)object).unregisterOnPageChangeCallback(gifImagePreviewActivity$g);
        object = this.mPlayer;
        if (object != null) {
            object.release();
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        super.onPause();
        g g9 = this.mPlayer;
        if (g9 != null) {
            g9.pause();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onRequestPermissionsResult(int n8, String[] stringArray, int[] nArray) {
        String string2;
        Intrinsics.h(stringArray, "permissions");
        String string3 = "grantResults";
        Intrinsics.h(nArray, string3);
        super.onRequestPermissionsResult(n8, stringArray, nArray);
        int n9 = this.REQUEST_PERMISSION_STORAGE;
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

    public void onResume() {
        super.onResume();
        g g9 = this.mPlayer;
        if (g9 != null) {
            g9.play();
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        b.a.a(this, 101);
    }
}

