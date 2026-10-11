package com.transsion.ad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0002\u0014#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/transsion/ad/view/ScrollDetectFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/transsion/ad/view/ScrollDetectFrameLayout$a;", "listener", "", "setOnScrollListener", "(Lcom/transsion/ad/view/ScrollDetectFrameLayout$a;)V", "Landroid/view/MotionEvent;", "event", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "a", "Lcom/transsion/ad/view/ScrollDetectFrameLayout$a;", "scrollListener", "", "b", "F", "lastX", "c", "lastY", "d", "Z", "isScrolling", "e", "I", "defaultMinMovie", "ScrollDirection", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ScrollDetectFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private a f51753a;

    /* renamed from: b  reason: collision with root package name */
    private float f51754b;

    /* renamed from: c  reason: collision with root package name */
    private float f51755c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f51756d;

    /* renamed from: e  reason: collision with root package name */
    private final int f51757e;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/transsion/ad/view/ScrollDetectFrameLayout$ScrollDirection;", "", "<init>", "(Ljava/lang/String;I)V", "UP", "DOWN", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum ScrollDirection {
        UP,
        DOWN;

        static {
            ScrollDirection[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<ScrollDirection> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public interface a {
        void a();

        void b();

        void c(float f11, float f12, ScrollDirection scrollDirection);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollDetectFrameLayout(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer num;
        a aVar;
        ScrollDirection scrollDirection;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            this.f51754b = motionEvent.getX();
            this.f51755c = motionEvent.getY();
            this.f51756d = false;
        } else if (num != null && num.intValue() == 2) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            float f11 = x10 - this.f51754b;
            float f12 = y10 - this.f51755c;
            if (!this.f51756d && Math.abs(f12) > ((float) this.f51757e)) {
                this.f51756d = true;
                a aVar2 = this.f51753a;
                if (aVar2 != null) {
                    aVar2.b();
                }
            }
            if (this.f51756d) {
                if (f12 > 0.0f) {
                    scrollDirection = ScrollDirection.DOWN;
                } else {
                    scrollDirection = ScrollDirection.UP;
                }
                a aVar3 = this.f51753a;
                if (aVar3 != null) {
                    aVar3.c(f11, f12, scrollDirection);
                }
            }
            this.f51754b = x10;
            this.f51755c = y10;
        } else if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 3)) {
            if (this.f51756d && (aVar = this.f51753a) != null) {
                aVar.a();
            }
            this.f51756d = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setOnScrollListener(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f51753a = aVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollDetectFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScrollDetectFrameLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollDetectFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f51757e = 10;
    }
}
