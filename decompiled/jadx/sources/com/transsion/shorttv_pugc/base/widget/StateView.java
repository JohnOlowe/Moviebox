package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.noober.background.view.BLTextView;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$styleable;
import ct.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.q;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 02\u00020\u0001:\u0001$B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\bJ7\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b \u0010\u001bJ\u0017\u0010\"\u001a\u00020\r2\b\b\u0001\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u000fR$\u0010*\u001a\u0004\u0018\u00010#8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010/\u001a\u00020\t8\u0014@\u0014X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u000f¨\u00061"}, d2 = {"Lcom/transsion/shorttv_pugc/base/widget/StateView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "screenType", "", "setDefaultImageMargin", "(I)V", "b", "dataType", "", "isShowTitleLayout", "", "title", "desc", "showData", "(IIZLjava/lang/String;Ljava/lang/String;)V", "txt", "upDateEmptyDescText", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onClick", "retry", "(Lkotlin/jvm/functions/Function0;)V", "setReTryTxt", "newResId", "updateNoContentResId", "Lms/q;", "a", "Lms/q;", "getMViewBinding", "()Lms/q;", "setMViewBinding", "(Lms/q;)V", "mViewBinding", "I", "getNoContentResId", "()I", "setNoContentResId", "noContentResId", "Companion", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class StateView extends FrameLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int LOCATION_LABEL_FLOATING_LAYER = 3;
    public static final int LOCATION_LABEL_FULL_SCREEN = 1;
    public static final int LOCATION_LABEL_HALF_SCREEN = 2;
    public static final int LOCATION_LABEL_HALF_SCREEN_NONE = 5;
    public static final int LOCATION_LABEL_HALF_SCREEN_NONE_SMALL = 6;
    public static final int LOCATION_LABEL__FULL_SCREEN_WITH_STATUS_BAR = 4;
    public static final int STATE_TYPE_ERROR_DATA = 3;
    public static final int STATE_TYPE_NO_DATA = 2;
    public static final int STATE_TYPE_NO_DATA_WITH_RETRY = 4;
    public static final int STATE_TYPE_NO_NETWORK = 1;

    /* renamed from: a  reason: collision with root package name */
    private q f66053a;

    /* renamed from: b  reason: collision with root package name */
    private int f66054b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public StateView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void c(Function0 function0, View view) {
        function0.invoke();
    }

    private final void setDefaultImageMargin(int i11) {
        LinearLayoutCompat.a aVar;
        q qVar = this.f66053a;
        if (qVar != null) {
            ViewGroup.LayoutParams layoutParams = qVar.f75896b.getLayoutParams();
            if (layoutParams instanceof LinearLayoutCompat.a) {
                aVar = (LinearLayoutCompat.a) layoutParams;
            } else {
                aVar = null;
            }
            switch (i11) {
                case 1:
                    if (aVar != null) {
                        aVar.topMargin = a0.a(128.0f);
                        return;
                    }
                    return;
                case 2:
                    if (aVar != null) {
                        aVar.topMargin = a0.a(72.0f);
                        return;
                    }
                    return;
                case 3:
                    if (aVar != null) {
                        aVar.topMargin = a0.a(48.0f);
                        return;
                    }
                    return;
                case 4:
                    if (aVar != null) {
                        aVar.topMargin = a0.a(172.0f) + d.c();
                        return;
                    }
                    return;
                case 5:
                    if (aVar != null) {
                        aVar.topMargin = 0;
                        return;
                    }
                    return;
                case 6:
                    if (aVar != null) {
                        aVar.topMargin = 0;
                    }
                    if (aVar != null) {
                        aVar.width = a0.a(200.0f);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public static /* synthetic */ void showData$default(StateView stateView, int i11, int i12, boolean z10, String str, String str2, int i13, Object obj) {
        if (obj == null) {
            if ((i13 & 16) != 0) {
                str2 = "";
            }
            stateView.showData(i11, i12, z10, str, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showData");
    }

    /* access modifiers changed from: protected */
    public void b(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StateView);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        setDefaultImageMargin(obtainStyledAttributes.getInt(R$styleable.StateView_screen_type, 0));
        obtainStyledAttributes.recycle();
    }

    /* access modifiers changed from: protected */
    public final q getMViewBinding() {
        return this.f66053a;
    }

    /* access modifiers changed from: protected */
    public int getNoContentResId() {
        return this.f66054b;
    }

    public final void retry(Function0<Unit> function0) {
        BLTextView bLTextView;
        Intrinsics.h(function0, "onClick");
        q qVar = this.f66053a;
        if (qVar != null && (bLTextView = qVar.f75899e) != null) {
            bLTextView.setOnClickListener(new l(function0));
        }
    }

    /* access modifiers changed from: protected */
    public final void setMViewBinding(q qVar) {
        this.f66053a = qVar;
    }

    /* access modifiers changed from: protected */
    public void setNoContentResId(int i11) {
        this.f66054b = i11;
    }

    public final void setReTryTxt(String str) {
        BLTextView bLTextView;
        Intrinsics.h(str, "txt");
        q qVar = this.f66053a;
        if (qVar != null && (bLTextView = qVar.f75899e) != null) {
            bLTextView.setText(str);
        }
    }

    public final void showData(int i11, int i12, boolean z10, String str, String str2) {
        BLTextView bLTextView;
        BLTextView bLTextView2;
        BLTextView bLTextView3;
        BLTextView bLTextView4;
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str2, CampaignEx.JSON_KEY_DESC);
        q qVar = this.f66053a;
        if (qVar != null) {
            setDefaultImageMargin(i12);
            AppCompatImageView appCompatImageView = qVar.f75896b;
            if (i11 == 1) {
                appCompatImageView.setImageResource(R$mipmap.short_tv_ic_no_network);
                TextView textView = qVar.f75898d;
                if (TextUtils.isEmpty(str2)) {
                    str2 = appCompatImageView.getResources().getString(R$string.short_tv_no_network_toast);
                }
                textView.setText(str2);
                q qVar2 = this.f66053a;
                if (qVar2 != null && (bLTextView = qVar2.f75899e) != null) {
                    b.d(bLTextView);
                }
            } else if (i11 == 2) {
                appCompatImageView.setImageResource(getNoContentResId());
                TextView textView2 = qVar.f75898d;
                if (TextUtils.isEmpty(str2)) {
                    str2 = appCompatImageView.getResources().getString(R$string.short_tv_no_content);
                }
                textView2.setText(str2);
                q qVar3 = this.f66053a;
                if (qVar3 != null && (bLTextView2 = qVar3.f75899e) != null) {
                    b.b(bLTextView2);
                }
            } else if (i11 == 3) {
                appCompatImageView.setImageResource(R$mipmap.short_tv_ic_no_error);
                TextView textView3 = qVar.f75898d;
                if (TextUtils.isEmpty(str2)) {
                    str2 = appCompatImageView.getResources().getString(R$string.short_tv_no_network_toast);
                }
                textView3.setText(str2);
                q qVar4 = this.f66053a;
                if (qVar4 != null && (bLTextView3 = qVar4.f75899e) != null) {
                    b.d(bLTextView3);
                }
            } else if (i11 == 4) {
                appCompatImageView.setImageResource(getNoContentResId());
                TextView textView4 = qVar.f75898d;
                if (TextUtils.isEmpty(str2)) {
                    str2 = appCompatImageView.getResources().getString(R$string.short_tv_no_content);
                }
                textView4.setText(str2);
                q qVar5 = this.f66053a;
                if (qVar5 != null && (bLTextView4 = qVar5.f75899e) != null) {
                    b.d(bLTextView4);
                }
            }
        }
    }

    public final void upDateEmptyDescText(String str) {
        TextView textView;
        Intrinsics.h(str, "txt");
        q qVar = this.f66053a;
        if (qVar != null && (textView = qVar.f75898d) != null) {
            textView.setText(str);
        }
    }

    public final void updateNoContentResId(int i11) {
        setNoContentResId(i11);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public StateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StateView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f66053a = q.a((LinearLayoutCompat) LayoutInflater.from(getContext()).inflate(R$layout.short_tv_default_state_view_layout, this).findViewById(R$id.stateRoot));
        this.f66054b = R$mipmap.short_tv_ic_no_content;
        b(context, attributeSet);
    }
}
