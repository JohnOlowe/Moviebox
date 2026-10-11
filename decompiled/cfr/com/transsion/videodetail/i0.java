/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.view.View;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.videodetail.SubjectDetailHeaderFragment;

public final class i0
implements View.OnClickListener {
    public final /* synthetic */ SubjectDetailHeaderFragment a;
    public final /* synthetic */ ShapeableImageView b;

    public /* synthetic */ i0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, ShapeableImageView shapeableImageView) {
        this.a = subjectDetailHeaderFragment;
        this.b = shapeableImageView;
    }

    public final void onClick(View view) {
        SubjectDetailHeaderFragment subjectDetailHeaderFragment = this.a;
        ShapeableImageView shapeableImageView = this.b;
        SubjectDetailHeaderFragment.a0(subjectDetailHeaderFragment, shapeableImageView, view);
    }
}

