package com.transsion.ninegridview.preview;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$string;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001g\u0018\u0000 j2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001kB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J#\u0010\u000f\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0005J/\u00102\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u000e\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0.2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020(H\u0016¢\u0006\u0004\b4\u0010*J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J\u000f\u00108\u001a\u00020\u0006H\u0014¢\u0006\u0004\b8\u0010\u0005J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b=\u0010<J%\u0010B\u001a\u00020,2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020,2\u0006\u0010A\u001a\u00020,¢\u0006\u0004\bB\u0010CJ%\u0010E\u001a\u00020>2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020D2\u0006\u0010A\u001a\u00020D¢\u0006\u0004\bE\u0010FJ%\u0010G\u001a\u00020,2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020,2\u0006\u0010A\u001a\u00020,¢\u0006\u0004\bG\u0010CJ\u000f\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020,8\u0002XD¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001e\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010LR\u0016\u0010W\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010LR\u0016\u0010X\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010LR\u0016\u0010Y\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010LR\u0016\u0010Z\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010LR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010eR\u0014\u0010h\u001a\u00020g8\u0002X\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/transsion/ninegridview/preview/GifImagePreviewActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lon/a;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "initView", "startEnterTheAnimation", "downloadImage", "showPageIndex", "Ljava/io/File;", "file", "", "url", "saveToAlbum", "(Ljava/io/File;Ljava/lang/String;)V", "getNameFromUrl", "(Ljava/lang/String;)Ljava/lang/String;", "requestPermission", "showSettingDialog", "initPlayer", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Landroid/widget/ImageView;", "imageView", "computeImageWidthAndHeight", "(Landroid/widget/ImageView;)V", "Landroid/animation/ValueAnimator;", "valueAnimator", "addIntoListener", "(Landroid/animation/ValueAnimator;)V", "addOutListener", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "getViewBinding", "()Lon/a;", "", "isTranslucent", "()Z", "finishActivityAnim", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "isAttach", "onBackPressed", "onResume", "onPause", "onDestroy", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "", "fraction", "startValue", "endValue", "evaluateInt", "(FII)I", "", "evaluateFloat", "(FLjava/lang/Number;Ljava/lang/Number;)F", "evaluateArgb", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "REQUEST_PERMISSION_STORAGE", "I", "Lcom/transsion/ninegridview/preview/c;", "imagePreviewAdapter", "Lcom/transsion/ninegridview/preview/c;", "", "Lcom/transsion/moviedetailapi/bean/Image;", "imageList", "Ljava/util/List;", "isBuiltInApp", "Ljava/lang/Boolean;", "currentItemIndex", "imageHeight", "imageWidth", "screenWidth", "screenHeight", "Lcom/transsion/player/orplayer/g;", "mPlayer", "Lcom/transsion/player/orplayer/g;", "Lcom/transsion/ninegridview/preview/r;", "mPageChange", "Lcom/transsion/ninegridview/preview/r;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "pageFrom", "Ljava/lang/String;", "postId", "com/transsion/ninegridview/preview/GifImagePreviewActivity$g", "mOnPageChangeCallback", "Lcom/transsion/ninegridview/preview/GifImagePreviewActivity$g;", "Companion", "a", "NineGridView_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class GifImagePreviewActivity extends BaseActivity<on.a> implements TRDialogListener {
    public static final int ANIMATE_DURATION = 200;
    public static final String CURRENT_ITEM = "CURRENT_ITEM";
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String IMAGE_LIST = "image_list";
    public static final String IS_BUILTIN = "IS_BUILTIN";
    private static final String PAGE_NAME = "gif_image_preview";
    public static final String PICTURE_SAVE = "oneroom";
    public static final int PLAY_GIF_AGAIN = 102;
    public static final String POST_ID = "POST_ID";
    public static final int REQUEST_PERMISSION_SETTING = 101;
    private final int REQUEST_PERMISSION_STORAGE = 100;
    /* access modifiers changed from: private */
    public int currentItemIndex;
    /* access modifiers changed from: private */
    public final Handler handler = new Handler(Looper.getMainLooper());
    private int imageHeight;
    /* access modifiers changed from: private */
    public List<Image> imageList;
    private c imagePreviewAdapter;
    private int imageWidth;
    private Boolean isBuiltInApp = Boolean.FALSE;
    private final g mOnPageChangeCallback = new g(this);
    /* access modifiers changed from: private */
    public r mPageChange;
    private com.transsion.player.orplayer.g mPlayer;
    private String pageFrom;
    private String postId;
    private int screenHeight;
    private int screenWidth;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, int i11, List list) {
            Intrinsics.h(context, "context");
            Intent intent = new Intent(context, GifImagePreviewActivity.class);
            Bundle bundle = new Bundle();
            Intrinsics.f(list, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable(GifImagePreviewActivity.IMAGE_LIST, (Serializable) list);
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
        final /* synthetic */ GifImagePreviewActivity f56581a;

        b(GifImagePreviewActivity gifImagePreviewActivity) {
            this.f56581a = gifImagePreviewActivity;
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
            ((on.a) this.f56581a.getMViewBinding()).f62884d.setBackgroundColor(0);
        }
    }

    /* compiled from: source */
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GifImagePreviewActivity f56582a;

        c(GifImagePreviewActivity gifImagePreviewActivity) {
            this.f56582a = gifImagePreviewActivity;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f56582a.finish();
            this.f56582a.overridePendingTransition(0, 0);
        }

        public void onAnimationRepeat(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            Intrinsics.h(animator, "animation");
            ((on.a) this.f56582a.getMViewBinding()).f62884d.setBackgroundColor(0);
        }
    }

    /* compiled from: source */
    public static final class d implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GifImagePreviewActivity f56583a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Image f56584b;

        d(GifImagePreviewActivity gifImagePreviewActivity, Image image) {
            this.f56583a = gifImagePreviewActivity;
            this.f56584b = image;
        }

        /* renamed from: a */
        public boolean onResourceReady(File file, Object obj, Target target, DataSource dataSource, boolean z10) {
            String str;
            Intrinsics.h(file, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(target, "target");
            Intrinsics.h(dataSource, "dataSource");
            GifImagePreviewActivity gifImagePreviewActivity = this.f56583a;
            Image image = this.f56584b;
            if (image != null) {
                str = image.getUrl();
            } else {
                str = null;
            }
            gifImagePreviewActivity.saveToAlbum(file, str);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            Intrinsics.h(target, "target");
            uh.b.f35468a.d(R$string.download_failed);
            return false;
        }
    }

    /* compiled from: source */
    public static final class e implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GifImagePreviewActivity f56585a;

        e(GifImagePreviewActivity gifImagePreviewActivity) {
            this.f56585a = gifImagePreviewActivity;
        }

        public void onAnimationEnd(Animation animation) {
            Intrinsics.h(animation, "animation");
            this.f56585a.finish();
        }

        public void onAnimationRepeat(Animation animation) {
            Intrinsics.h(animation, "animation");
        }

        public void onAnimationStart(Animation animation) {
            Intrinsics.h(animation, "animation");
        }
    }

    /* compiled from: source */
    public static final class f implements com.transsion.player.orplayer.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GifImagePreviewActivity f56586a;

        f(GifImagePreviewActivity gifImagePreviewActivity) {
            this.f56586a = gifImagePreviewActivity;
        }

        public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
            f.a.a(this, z10, i11, i12, dVar);
        }

        public void initPlayer() {
            f.a.b(this);
        }

        public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
            f.a.c(this, eVar);
        }

        public void onBufferedPosition(long j11, ao.e eVar) {
            f.a.d(this, j11, eVar);
        }

        public void onCompletion(ao.e eVar) {
            f.a.e(this, eVar);
        }

        public void onFocusChange(boolean z10) {
            f.a.g(this, z10);
        }

        public void onIsPlayingChanged(boolean z10) {
            f.a.h(this, z10);
        }

        public void onLoadingBegin(ao.e eVar) {
            f.a.i(this, eVar);
        }

        public void onLoadingEnd(ao.e eVar) {
            f.a.k(this, eVar);
        }

        public void onLoadingProgress(int i11, float f11, ao.e eVar) {
            f.a.m(this, i11, f11, eVar);
        }

        public void onLoopingStart() {
            f.a.o(this);
        }

        public void onMediaItemTransition(String str) {
            f.a.p(this, str);
        }

        public void onPlayError(PlayError playError, ao.e eVar) {
            f.a.q(this, playError, eVar);
        }

        public void onPlayerRelease(ao.e eVar) {
            f.a.t(this, eVar);
        }

        public void onPlayerReset() {
            f.a.v(this);
        }

        public void onPrepare(ao.e eVar) {
            f.a.w(this, eVar);
        }

        public void onProgress(long j11, ao.e eVar) {
            f.a.y(this, j11, eVar);
        }

        public void onRenderFirstFrame() {
            f.a.A(this);
            r access$getMPageChange$p = this.f56586a.mPageChange;
            if (access$getMPageChange$p != null) {
                access$getMPageChange$p.g();
            }
        }

        public void onSetDataSource() {
            f.a.B(this);
        }

        public void onTracksAudioBitrateChange(int i11) {
            f.a.C(this, i11);
        }

        public void onTracksChange(mo.c cVar) {
            f.a.D(this, cVar);
        }

        public void onTracksVideoBitrateChange(int i11) {
            f.a.E(this, i11);
        }

        public void onVideoPause(ao.e eVar) {
            f.a.F(this, eVar);
        }

        public void onVideoSizeChanged(int i11, int i12) {
            f.a.H(this, i11, i12);
        }

        public void onVideoStart(ao.e eVar) {
            f.a.I(this, eVar);
        }

        public void setOnSeekCompleteListener() {
            f.a.K(this);
        }
    }

    /* compiled from: source */
    public static final class g extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GifImagePreviewActivity f56587a;

        g(GifImagePreviewActivity gifImagePreviewActivity) {
            this.f56587a = gifImagePreviewActivity;
        }

        /* access modifiers changed from: private */
        public static final void b(Ref.ObjectRef objectRef, GifImagePreviewActivity gifImagePreviewActivity, int i11) {
            Image image;
            objectRef.element = gifImagePreviewActivity.getItemView();
            r access$getMPageChange$p = gifImagePreviewActivity.mPageChange;
            if (access$getMPageChange$p != null) {
                List access$getImageList$p = gifImagePreviewActivity.imageList;
                if (access$getImageList$p != null) {
                    image = (Image) access$getImageList$p.get(i11);
                } else {
                    image = null;
                }
                access$getMPageChange$p.f(i11, image, (View) objectRef.element);
            }
        }

        public void onPageSelected(int i11) {
            Image image;
            GifBean gifBean;
            String videoUrl;
            this.f56587a.currentItemIndex = i11;
            this.f56587a.showPageIndex();
            List access$getImageList$p = this.f56587a.imageList;
            Image image2 = null;
            if (access$getImageList$p != null) {
                image = (Image) access$getImageList$p.get(i11);
            } else {
                image = null;
            }
            if (image != null && (gifBean = image.getGifBean()) != null && (videoUrl = gifBean.getVideoUrl()) != null && videoUrl.length() > 0) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                T access$getItemView = this.f56587a.getItemView();
                objectRef.element = access$getItemView;
                if (access$getItemView == null) {
                    this.f56587a.handler.postDelayed(new b(objectRef, this.f56587a, i11), 200);
                    return;
                }
                r access$getMPageChange$p = this.f56587a.mPageChange;
                if (access$getMPageChange$p != null) {
                    List access$getImageList$p2 = this.f56587a.imageList;
                    if (access$getImageList$p2 != null) {
                        image2 = (Image) access$getImageList$p2.get(i11);
                    }
                    access$getMPageChange$p.f(i11, image2, (View) objectRef.element);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class h implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GifImagePreviewActivity f56588a;

        h(GifImagePreviewActivity gifImagePreviewActivity) {
            this.f56588a = gifImagePreviewActivity;
        }

        public void onAnimationEnd(Animation animation) {
            Intrinsics.h(animation, "animation");
            ConstraintLayout constraintLayout = ((on.a) this.f56588a.getMViewBinding()).f62884d;
            Intrinsics.g(constraintLayout, "rootView");
            jg.c.k(constraintLayout);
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

    private final void addOutListener(ValueAnimator valueAnimator) {
        valueAnimator.addListener(new c(this));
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
        int i11;
        Image image;
        List<Image> list = this.imageList;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        int i12 = this.currentItemIndex;
        if (i12 >= 0 && i12 < i11) {
            List<Image> list2 = this.imageList;
            String str = null;
            if (list2 != null) {
                image = list2.get(i12);
            } else {
                image = null;
            }
            RequestBuilder<File> downloadOnly = Glide.with((FragmentActivity) this).downloadOnly();
            if (image != null) {
                str = image.getUrl();
            }
            downloadOnly.load(str).listener(new d(this, image)).preload();
        }
    }

    /* access modifiers changed from: private */
    public final View getItemView() {
        View childAt = ((on.a) getMViewBinding()).f62887g.getChildAt(0);
        Intrinsics.f(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.m layoutManager = ((RecyclerView) childAt).getLayoutManager();
        if (layoutManager != null) {
            return layoutManager.findViewByPosition(this.currentItemIndex);
        }
        return null;
    }

    private final String getNameFromUrl(String str) {
        boolean z10;
        if (str == null) {
            return null;
        }
        boolean z11 = false;
        String[] strArr = (String[]) StringsKt.S0(str, new String[]{"[?]"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            String[] strArr2 = (String[]) StringsKt.S0(strArr[0], new String[]{"/"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr2.length == 0) {
                z11 = true;
            }
            if (!z11) {
                return strArr2[strArr2.length - 1];
            }
        }
        return null;
    }

    private final void initPlayer() {
        ORPlayerView oRPlayerView = new ORPlayerView(this, RenderType.TEXTURE_VIEW);
        com.transsion.player.orplayer.g a11 = new g.a(this).a();
        a11.setTextureView(oRPlayerView.getTextureView());
        a11.setScaleMode(ScaleMode.SCALE_ASPECT_FILL);
        this.mPageChange = new r(a11, oRPlayerView);
        a11.setPlayerListener(new f(this));
        this.mPlayer = a11;
    }

    private final void initView() {
        List<Image> list;
        HashMap g11;
        String str;
        this.screenWidth = y.e();
        this.screenHeight = y.c();
        Serializable serializableExtra = getIntent().getSerializableExtra(IMAGE_LIST);
        if (serializableExtra instanceof List) {
            list = (List) serializableExtra;
        } else {
            list = null;
        }
        this.imageList = list;
        if (list == null) {
            this.imageList = new ArrayList();
        }
        this.isBuiltInApp = Boolean.valueOf(getIntent().getBooleanExtra(IS_BUILTIN, false));
        this.postId = getIntent().getStringExtra(POST_ID);
        this.currentItemIndex = getIntent().getIntExtra("CURRENT_ITEM", 0);
        c cVar = new c(this);
        cVar.h(this.imageList);
        cVar.g(this.isBuiltInApp);
        this.imagePreviewAdapter = cVar;
        ViewPager2 viewPager2 = ((on.a) getMViewBinding()).f62887g;
        viewPager2.setAdapter(this.imagePreviewAdapter);
        viewPager2.registerOnPageChangeCallback(this.mOnPageChangeCallback);
        viewPager2.setCurrentItem(this.currentItemIndex, false);
        startEnterTheAnimation();
        showPageIndex();
        ((on.a) getMViewBinding()).f62882b.setOnClickListener(new a(this));
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null || (str = this.postId) == null)) {
            g11.put("post_id", str);
        }
        initPlayer();
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$3(GifImagePreviewActivity gifImagePreviewActivity, View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            gifImagePreviewActivity.downloadImage();
        } else if (androidx.core.content.b.checkSelfPermission(gifImagePreviewActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0 && androidx.core.content.b.checkSelfPermission(gifImagePreviewActivity, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            gifImagePreviewActivity.downloadImage();
        } else {
            gifImagePreviewActivity.requestPermission();
        }
        Map m11 = MapsKt.m(TuplesKt.a("module_name", "save_picture"), TuplesKt.a(WebConstants.PAGE_FROM, gifImagePreviewActivity.pageFrom));
        String str = gifImagePreviewActivity.postId;
        if (str != null) {
            m11.put("post_id", str);
        }
        i.f61672a.p(PAGE_NAME, m11);
    }

    private final void requestPermission() {
        ActivityCompat.g(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, this.REQUEST_PERMISSION_STORAGE);
    }

    /* access modifiers changed from: private */
    public final void saveToAlbum(File file, String str) {
        String nameFromUrl = getNameFromUrl(str);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        String str2 = File.separator;
        if (new File(externalStoragePublicDirectory, PICTURE_SAVE + str2 + nameFromUrl).exists()) {
            uh.b.f35468a.d(R$string.has_been_saved);
        } else if (file != null && nameFromUrl != null) {
            FileHelper.g(FileHelper.f56571a, file, this, nameFromUrl, PICTURE_SAVE, false, 16, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void showPageIndex() {
        Integer num;
        TextView textView = ((on.a) getMViewBinding()).f62885e;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        Integer valueOf = Integer.valueOf(this.currentItemIndex + 1);
        List<Image> list = this.imageList;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        String format = String.format("%d/%d", Arrays.copyOf(new Object[]{valueOf, num}, 2));
        Intrinsics.g(format, "format(...)");
        textView.setText(format);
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
        alphaAnimation.setAnimationListener(new h(this));
        alphaAnimation.setFillAfter(true);
        ((on.a) getMViewBinding()).f62884d.startAnimation(alphaAnimation);
    }

    public final int evaluateArgb(float f11, int i11, int i12) {
        int i13 = (i11 >> 24) & 255;
        int i14 = (i11 >> 16) & 255;
        int i15 = (i11 >> 8) & 255;
        int i16 = i11 & 255;
        return ((i13 + ((int) (((float) (((i12 >> 24) & 255) - i13)) * f11))) << 24) | ((i14 + ((int) (((float) (((i12 >> 16) & 255) - i14)) * f11))) << 16) | ((i15 + ((int) (((float) (((i12 >> 8) & 255) - i15)) * f11))) << 8) | (i16 + ((int) (f11 * ((float) ((i12 & 255) - i16)))));
    }

    public final float evaluateFloat(float f11, Number number, Number number2) {
        Intrinsics.h(number, "startValue");
        Intrinsics.h(number2, "endValue");
        float floatValue = number.floatValue();
        return floatValue + (f11 * (number2.floatValue() - floatValue));
    }

    public final int evaluateInt(float f11, int i11, int i12) {
        return (int) (((float) i11) + (f11 * ((float) (i12 - i11))));
    }

    public final void finishActivityAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500);
        alphaAnimation.setAnimationListener(new e(this));
        alphaAnimation.setFillAfter(true);
        ((on.a) getMViewBinding()).f62884d.startAnimation(alphaAnimation);
    }

    public boolean isAttach() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(PAGE_NAME, false, 2, (DefaultConstructorMarker) null);
    }

    public void onBackPressed() {
        super.onBackPressed();
        finishActivityAnim();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        this.pageFrom = i.f61672a.i();
        initView();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        ((on.a) getMViewBinding()).f62887g.unregisterOnPageChangeCallback(this.mOnPageChangeCallback);
        com.transsion.player.orplayer.g gVar = this.mPlayer;
        if (gVar != null) {
            gVar.release();
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        super.onPause();
        com.transsion.player.orplayer.g gVar = this.mPlayer;
        if (gVar != null) {
            gVar.pause();
        }
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != this.REQUEST_PERMISSION_STORAGE) {
            return;
        }
        if (iArr.length > 1 && iArr[0] == 0 && iArr[1] == 0) {
            downloadImage();
        } else if (!ActivityCompat.j(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            showSettingDialog();
        }
    }

    public void onResume() {
        super.onResume();
        com.transsion.player.orplayer.g gVar = this.mPlayer;
        if (gVar != null) {
            gVar.play();
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        com.transsion.ninegridview.helper.b.f56580a.a(this, 101);
    }

    public on.a getViewBinding() {
        on.a c11 = on.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
