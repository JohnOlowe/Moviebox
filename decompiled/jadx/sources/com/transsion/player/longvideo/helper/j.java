package com.transsion.player.longvideo.helper;

import android.util.Log;
import android.view.ViewGroup;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.transsion.player.longvideo.ui.LongVodUiType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j {

    /* renamed from: e  reason: collision with root package name */
    public static final a f56887e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final ho.j f56888a;

    /* renamed from: b  reason: collision with root package name */
    private int f56889b = y.c();

    /* renamed from: c  reason: collision with root package name */
    private int f56890c;

    /* renamed from: d  reason: collision with root package name */
    private int f56891d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(ho.j jVar) {
        Intrinsics.h(jVar, "viewBinding");
        this.f56888a = jVar;
        int e11 = y.e();
        this.f56890c = e11;
        int i11 = this.f56889b;
        if (e11 < i11) {
            this.f56890c = i11;
            this.f56889b = e11;
        }
        int a11 = d.a();
        if (a11 > 10) {
            this.f56890c -= a11;
        }
    }

    public final int a() {
        return this.f56891d;
    }

    public final void b(int i11, int i12) {
        d.c();
    }

    public final void c() {
        this.f56891d = 0;
    }

    public final void d(LongVodUiType longVodUiType, int i11) {
        int i12;
        Intrinsics.h(longVodUiType, "uiType");
        if (this.f56891d == 0) {
            this.f56891d = d.c();
        }
        LongVodUiType longVodUiType2 = LongVodUiType.LAND;
        int i13 = 0;
        if (longVodUiType == longVodUiType2 && i11 == 1) {
            i12 = this.f56891d;
        } else {
            i12 = 0;
        }
        if (longVodUiType == longVodUiType2 && i11 == 3) {
            i13 = this.f56891d;
        }
        Log.e("LongVodLandSpace", "setSpace  uiType:" + longVodUiType + "  rotation:" + i11 + "  spaceLeft:" + i12 + "  spaceRight:" + i13);
        ViewGroup.LayoutParams layoutParams = this.f56888a.f61787j.f61776i.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.f56888a.f61785h.C.getLayoutParams();
        layoutParams.width = i12;
        layoutParams2.width = i12;
        this.f56888a.f61787j.f61776i.setLayoutParams(layoutParams);
        this.f56888a.f61785h.C.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.f56888a.f61787j.f61775h.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = this.f56888a.f61785h.B.getLayoutParams();
        layoutParams3.width = i13;
        layoutParams4.width = i13;
        this.f56888a.f61787j.f61775h.setLayoutParams(layoutParams3);
        this.f56888a.f61785h.B.setLayoutParams(layoutParams4);
    }
}
