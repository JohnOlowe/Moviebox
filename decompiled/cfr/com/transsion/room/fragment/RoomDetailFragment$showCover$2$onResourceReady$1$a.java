/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import bq.n;
import com.blankj.utilcode.util.a0;
import com.transsion.room.fragment.RoomDetailFragment;
import jg.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

final class RoomDetailFragment$showCover$2$onResourceReady$1$a
implements kotlinx.coroutines.flow.c {
    final /* synthetic */ RoomDetailFragment a;
    final /* synthetic */ Bitmap b;

    RoomDetailFragment$showCover$2$onResourceReady$1$a(RoomDetailFragment roomDetailFragment, Bitmap bitmap2) {
        this.a = roomDetailFragment;
        this.b = bitmap2;
    }

    public final Object a(Bitmap object, Continuation object2) {
        boolean bl;
        boolean bl2;
        object2 = this.a;
        boolean n8 = ((Fragment)object2).isAdded();
        if (n8 && !(bl2 = ((Fragment)(object2 = this.a)).isRemoving()) && !(bl = ((Fragment)(object2 = this.a)).isDetached())) {
            float f9;
            int n9;
            int n10;
            object2 = (n)this.a.getMViewBinding();
            if (object2 != null) {
                Object object3 = this.a;
                ConstraintLayout constraintLayout = ((n)object2).d;
                object3 = ((Fragment)object3).getResources();
                BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources)object3, (Bitmap)object);
                constraintLayout.setBackground(bitmapDrawable);
                object3 = ((n)object2).c.getLayoutParams();
                if (object3 != null) {
                    int n11;
                    constraintLayout = ((n)object2).d;
                    ((ViewGroup.LayoutParams)object3).height = n11 = constraintLayout.getMeasuredHeight();
                }
                object2 = ((n)object2).c;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
            }
            if ((n10 = ((Bitmap)(object2 = this.b)).getHeight()) < (n9 = a0.a(f9 = 56.0f))) {
                object2 = (n)this.a.getMViewBinding();
                if (object2 != null && (object2 = ((n)object2).i) != null) {
                    ((AppCompatImageView)object2).setImageBitmap((Bitmap)object);
                }
                if ((object = (n)this.a.getMViewBinding()) != null && (object = ((n)object).i) != null) {
                    c.k((View)object);
                }
            } else {
                object = (n)this.a.getMViewBinding();
                if (object != null && (object = ((n)object).i) != null) {
                    c.g((View)object);
                }
            }
            return Unit.a;
        }
        return Unit.a;
    }
}

