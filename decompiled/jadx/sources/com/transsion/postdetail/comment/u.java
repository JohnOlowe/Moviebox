package com.transsion.postdetail.comment;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import dk.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class u extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private final int f57668a = a.b(1);

    /* renamed from: b  reason: collision with root package name */
    private final int f57669b = a.b(52);

    /* renamed from: c  reason: collision with root package name */
    private Paint f57670c;

    private final Paint d(Context context) {
        if (this.f57670c == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(b.getColor(context, R$color.line_01));
            this.f57670c = paint;
        }
        Paint paint2 = this.f57670c;
        Intrinsics.e(paint2);
        return paint2;
    }

    private final boolean e(n6.a aVar, n6.a aVar2) {
        int itemType = aVar.getItemType();
        if (aVar2.getItemType() != 0) {
            return false;
        }
        if (itemType == 0 || itemType == 1 || itemType == 2) {
            return true;
        }
        return false;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
        n nVar;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(yVar, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != -1) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter instanceof n) {
                nVar = (n) adapter;
            } else {
                nVar = null;
            }
            if (nVar != null) {
                try {
                    n6.a aVar = (n6.a) nVar.getItem(childAdapterPosition);
                    if (aVar != null && aVar.getItemType() == 0 && childAdapterPosition > 0) {
                        n6.a aVar2 = (n6.a) nVar.getItem(childAdapterPosition - 1);
                        if (aVar2 != null && e(aVar2, aVar)) {
                            rect.top = this.f57668a;
                        }
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
        n nVar;
        Intrinsics.h(canvas, "c");
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(yVar, "state");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof n) {
            nVar = (n) adapter;
        } else {
            nVar = null;
        }
        if (nVar != null) {
            int childCount = recyclerView.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = recyclerView.getChildAt(i11);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                if (!(childAdapterPosition == -1 || childAdapterPosition == 0)) {
                    try {
                        n6.a aVar = (n6.a) nVar.getItem(childAdapterPosition);
                        if (aVar != null && aVar.getItemType() == 0) {
                            n6.a aVar2 = (n6.a) nVar.getItem(childAdapterPosition - 1);
                            if (aVar2 != null && e(aVar2, aVar)) {
                                int i12 = this.f57669b;
                                int width = recyclerView.getWidth();
                                float top = (float) childAt.getTop();
                                float f11 = top + ((float) this.f57668a);
                                Context context = recyclerView.getContext();
                                Intrinsics.g(context, "getContext(...)");
                                canvas.drawRect((float) i12, top, (float) width, f11, d(context));
                            }
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
            }
        }
    }
}
