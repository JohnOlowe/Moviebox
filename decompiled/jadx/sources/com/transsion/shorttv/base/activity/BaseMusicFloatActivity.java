package com.transsion.shorttv.base.activity;

import android.view.MotionEvent;
import g4.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import lr.c;
import qs.j;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000b8DX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/transsion/shorttv/base/activity/BaseMusicFloatActivity;", "Lg4/a;", "T", "Lcom/transsion/shorttv/base/activity/BaseCommonActivity;", "<init>", "()V", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lqs/j;", "c", "Lkotlin/Lazy;", "()Lqs/j;", "shortMusicAudioProvider", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseMusicFloatActivity<T extends a> extends BaseCommonActivity<T> {

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f64954c = LazyKt.b(new c());

    /* access modifiers changed from: private */
    public static final j U() {
        rs.a c11 = c.f75639a.c();
        if (c11 != null) {
            return c11.g();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public final j T() {
        return (j) this.f64954c.getValue();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer num;
        j T;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (!(num == null || num.intValue() != 0 || (T = T()) == null)) {
            T.c(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
