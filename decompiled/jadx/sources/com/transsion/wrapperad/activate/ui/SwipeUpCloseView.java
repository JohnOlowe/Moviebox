package com.transsion.wrapperad.activate.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import ej.f;
import hj.i;
import ii.b;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ti.e;
import yx.a;
import zx.k;
import zx.l;
import zx.m;
import zx.n;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b'\u0010\u0018J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b(\u0010\u0018R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u00108¨\u0006:"}, d2 = {"Lcom/transsion/wrapperad/activate/ui/SwipeUpCloseView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getClassTag", "()Ljava/lang/String;", "widthPX", "", "l", "(I)V", "", "reuse", "f", "(Z)V", "Landroid/app/Activity;", "activity", "h", "(Landroid/app/Activity;)V", "moduleName", "activityName", "packageName", "isOpenSuccess", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onActivityResume", "onActivityPause", "Landroid/view/View;", "a", "Landroid/view/View;", "activateAdView", "Lcom/transsion/ad/ps/activate/PsActivateBean;", "b", "Lcom/transsion/ad/ps/activate/PsActivateBean;", "activateAd", "", "c", "F", "downY", "d", "I", "closeThreshold", "Landroid/app/Activity;", "mActivity", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SwipeUpCloseView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private View f70266a;

    /* renamed from: b  reason: collision with root package name */
    private PsActivateBean f70267b;

    /* renamed from: c  reason: collision with root package name */
    private float f70268c;

    /* renamed from: d  reason: collision with root package name */
    private final int f70269d;

    /* renamed from: e  reason: collision with root package name */
    private Activity f70270e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwipeUpCloseView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void e(String str, String str2, String str3, Boolean bool) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "ad_active_vip");
        hashMap.put("module_name", str);
        hashMap.put("activity_name", str2);
        if (str3 == null) {
            str3 = "";
        }
        hashMap.put("package_name", str3);
        hashMap.put("is_open_success", String.valueOf(bool));
        i.f61672a.s("SwipeUpCloseView", "click", hashMap);
    }

    private final void f(boolean z10) {
        setVisibility(8);
        this.f70267b = null;
        b.f61994a.e("MemberActivateTip", true);
        a.f77567a.d(z10);
    }

    /* access modifiers changed from: private */
    public static final Unit g(SwipeUpCloseView swipeUpCloseView) {
        swipeUpCloseView.setVisibility(8);
        b.f61994a.e("MemberActivateTip", true);
        return Unit.f74408a;
    }

    private final String getClassTag() {
        String simpleName = SwipeUpCloseView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final void h(Activity activity) {
        TextView textView;
        Object obj;
        String str;
        ShapeableImageView shapeableImageView;
        ImageView imageView;
        TextView textView2;
        String str2;
        String str3 = null;
        if (this.f70266a == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.base_ui_activate_ad_view_layout, (ViewGroup) null);
            this.f70266a = inflate;
            addView(inflate);
            View view = this.f70266a;
            if (!(view == null || (textView2 = (TextView) view.findViewById(R$id.tvBtn)) == null)) {
                PsActivateBean psActivateBean = this.f70267b;
                if (psActivateBean != null) {
                    str2 = psActivateBean.getButtonText();
                } else {
                    str2 = null;
                }
                textView2.setText(str2);
                textView2.setOnClickListener(new l(this, activity));
            }
            View view2 = this.f70266a;
            if (!(view2 == null || (imageView = (ImageView) view2.findViewById(R$id.ivClose)) == null)) {
                imageView.setOnClickListener(new m(this, activity));
            }
        }
        View view3 = this.f70266a;
        if (!(view3 == null || (shapeableImageView = (ShapeableImageView) view3.findViewById(R$id.ivIcon)) == null)) {
            f.a aVar = f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            PsActivateBean psActivateBean2 = this.f70267b;
            if (psActivateBean2 != null) {
                str3 = psActivateBean2.getIconUrl();
            }
            m11.g(str3).d(shapeableImageView);
        }
        View view4 = this.f70266a;
        if (view4 != null && (textView = (TextView) view4.findViewById(R$id.tvTitle)) != null) {
            try {
                Result.Companion companion = Result.Companion;
                a aVar2 = a.f77567a;
                Context context2 = getContext();
                Intrinsics.g(context2, "getContext(...)");
                PsActivateBean psActivateBean3 = this.f70267b;
                if (psActivateBean3 != null) {
                    str = psActivateBean3.getAppName();
                    if (str == null) {
                    }
                    textView.setText(aVar2.a(context2, str));
                    obj = Result.m1constructorimpl(Unit.f74408a);
                    Result.m0boximpl(obj);
                }
                str = "";
                textView.setText(aVar2.a(context2, str));
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void i(SwipeUpCloseView swipeUpCloseView, Activity activity, View view) {
        String str;
        e eVar = e.f63655a;
        Context context = swipeUpCloseView.getContext();
        PsActivateBean psActivateBean = swipeUpCloseView.f70267b;
        String str2 = null;
        if (psActivateBean != null) {
            str = psActivateBean.getPackageName();
        } else {
            str = null;
        }
        boolean b11 = eVar.b(context, str);
        if (b11) {
            yx.f.f77573a.n(new n(swipeUpCloseView));
        } else {
            a.C0299a.g(lg.a.f27369a, swipeUpCloseView.getClassTag() + " --> showView() --> 打开应用失败 --> 关闭实效广告", false, 2, (Object) null);
        }
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        PsActivateBean psActivateBean2 = swipeUpCloseView.f70267b;
        if (psActivateBean2 != null) {
            str2 = psActivateBean2.getPackageName();
        }
        swipeUpCloseView.e(MRAIDPresenter.OPEN, simpleName, str2, Boolean.valueOf(b11));
        swipeUpCloseView.f(false);
    }

    /* access modifiers changed from: private */
    public static final Unit j(SwipeUpCloseView swipeUpCloseView, boolean z10) {
        if (z10) {
            a.C0299a aVar = lg.a.f27369a;
            String classTag = swipeUpCloseView.getClassTag();
            a.C0299a.g(aVar, classTag + " --> showView() --> 激活成功", false, 2, (Object) null);
        } else {
            a.C0299a aVar2 = lg.a.f27369a;
            String classTag2 = swipeUpCloseView.getClassTag();
            a.C0299a.g(aVar2, classTag2 + " --> showView() --> 激活失败", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void k(SwipeUpCloseView swipeUpCloseView, Activity activity, View view) {
        String str;
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        PsActivateBean psActivateBean = swipeUpCloseView.f70267b;
        if (psActivateBean != null) {
            str = psActivateBean.getPackageName();
        } else {
            str = null;
        }
        swipeUpCloseView.e("close", simpleName, str, Boolean.FALSE);
        swipeUpCloseView.f(true);
    }

    private final void l(int i11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i11;
            setLayoutParams(layoutParams);
        }
    }

    public final void onActivityPause(Activity activity) {
        boolean z10;
        Intrinsics.h(activity, "activity");
        if (Build.VERSION.SDK_INT >= 24 && activity.isInPictureInPictureMode()) {
            if (getVisibility() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            setVisibility(8);
            b.f61994a.e("MemberActivateTip", z10);
            a.C0299a.g(lg.a.f27369a, getClassTag() + " --> onActivityPause() --> 画中画模式 --> 关闭实效广告", false, 2, (Object) null);
        }
    }

    public final void onActivityResume(Activity activity) {
        Intrinsics.h(activity, "activity");
        setVisibility(8);
        b bVar = b.f61994a;
        if (bVar.a("MemberActivateTip")) {
            PsActivateBean e11 = yx.a.f77567a.e(activity);
            if (!Intrinsics.c(e11, this.f70267b) && e11 != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_name", "ad_active_vip");
                hashMap.put("activity_name", activity.getClass().getSimpleName());
                String packageName = e11.getPackageName();
                if (packageName == null) {
                    packageName = "";
                }
                hashMap.put("package_name", packageName);
                i.f61672a.s("LongVodActivateDialog", "dialog_show", hashMap);
            }
            this.f70270e = activity;
            this.f70267b = e11;
            if (e11 == null) {
                b.d(bVar, "MemberActivateTip", false, 2, (Object) null);
                setVisibility(8);
            } else if (!bVar.a("MemberActivateTip")) {
                setVisibility(8);
            } else {
                setVisibility(0);
                bVar.f("MemberActivateTip", new k(this));
                h(activity);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        int i11 = configuration.orientation;
        if (i11 == 1) {
            a.C0299a aVar = lg.a.f27369a;
            String classTag = getClassTag();
            a.C0299a.g(aVar, classTag + " --> onConfigurationChanged() --> 竖屏 模式", false, 2, (Object) null);
            l(y.e() - (a0.a(12.0f) * 2));
        } else if (i11 == 2) {
            a.C0299a aVar2 = lg.a.f27369a;
            String classTag2 = getClassTag();
            a.C0299a.g(aVar2, classTag2 + " --> onConfigurationChanged() --> 横屏 模式", false, 2, (Object) null);
            l(a0.a(336.0f));
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f70268c - motionEvent.getY() > ((float) this.f70269d)) {
                Activity activity = this.f70270e;
                if (activity != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    Intrinsics.g(simpleName, "getSimpleName(...)");
                    PsActivateBean psActivateBean = this.f70267b;
                    if (psActivateBean != null) {
                        str = psActivateBean.getPackageName();
                    } else {
                        str = null;
                    }
                    e("close_swipe", simpleName, str, Boolean.FALSE);
                }
                f(true);
            }
            return super.onTouchEvent(motionEvent);
        }
        this.f70268c = motionEvent.getY();
        return true;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwipeUpCloseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SwipeUpCloseView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwipeUpCloseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f70269d = 100;
    }
}
