/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.widget.TextView;
import androidx.viewpager.widget.ViewPager$k;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

public final class ImagePreviewActivity$d
extends ViewPager$k {
    final /* synthetic */ ImagePreviewActivity a;
    final /* synthetic */ TextView b;

    ImagePreviewActivity$d(ImagePreviewActivity imagePreviewActivity, TextView textView) {
        this.a = imagePreviewActivity;
        this.b = textView;
    }

    public void onPageSelected(int n8) {
        int n9 = 2;
        ImagePreviewActivity.access$setCurrentItem$p(this.a, n8);
        TextView textView = this.b;
        Object object = StringCompanionObject.a;
        int n10 = ImagePreviewActivity.access$getCurrentItem$p(this.a);
        int n11 = 1;
        object = n10 += n11;
        Object object2 = ImagePreviewActivity.access$getImageInfoList$p(this.a);
        if (object2 == null) {
            Intrinsics.z("imageInfoList");
            object2 = null;
        }
        object2 = object2.size();
        Object[] objectArray = new Object[n9];
        objectArray[0] = object;
        objectArray[n11] = object2;
        Object object3 = Arrays.copyOf(objectArray, n9);
        object3 = String.format("%d/%d", object3);
        Intrinsics.g(object3, "format(...)");
        textView.setText((CharSequence)object3);
    }
}

