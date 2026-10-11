package com.transsion.shorttv.base.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.core.text.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class m extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private final float f65128a;

    /* renamed from: b  reason: collision with root package name */
    private final float f65129b;

    /* renamed from: c  reason: collision with root package name */
    private final float f65130c;

    public m() {
        this(0.0f, 0.0f, 0.0f, 7, (DefaultConstructorMarker) null);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(yVar, "state");
        super.getItemOffsets(rect, view, recyclerView, yVar);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != 0) {
            float f11 = this.f65128a;
            if (f11 > 0.0f) {
                rect.left = a0.a(f11);
            }
            float f12 = this.f65129b;
            if (f12 > 0.0f) {
                rect.top = a0.a(f12);
            }
        }
        int b11 = yVar.b() - 1;
        float f13 = this.f65130c;
        if (f13 > 0.0f && this.f65128a > 0.0f) {
            if (childAdapterPosition == 0) {
                rect.left = a0.a(f13);
            }
            if (childAdapterPosition == b11) {
                rect.right = a0.a(this.f65130c);
            }
        }
        float f14 = this.f65130c;
        if (f14 > 0.0f && this.f65129b > 0.0f) {
            if (childAdapterPosition == 0) {
                rect.top = a0.a(f14);
            }
            if (childAdapterPosition == b11) {
                rect.bottom = a0.a(this.f65130c);
            }
        }
        if (v.a(Locale.getDefault()) == 1) {
            int i11 = rect.left;
            rect.left = rect.right;
            rect.right = i11;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(float f11, float f12, float f13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0.0f : f11, (i11 & 2) != 0 ? 0.0f : f12, (i11 & 4) != 0 ? 0.0f : f13);
    }

    public m(float f11, float f12, float f13) {
        this.f65128a = f11;
        this.f65129b = f12;
        this.f65130c = f13;
    }
}
