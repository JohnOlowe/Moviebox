/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.content.Context;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

public final class RoomSimplePagerTitleView
extends SimplePagerTitleView {
    public static final int $stable = 8;

    public RoomSimplePagerTitleView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
        int n8 = R$color.text_02;
        n8 = androidx.core.content.b.getColor(context, n8);
        this.setNormalColor(n8);
        n8 = R$color.text_01;
        int n9 = androidx.core.content.b.getColor(context, n8);
        this.setSelectedColor(n9);
        this.setTextSize(14.0f);
        this.setGravity(0x800003);
    }

    public void onDeselected(int n8, int n9) {
        super.onDeselected(n8, n9);
        this.getPaint().setFakeBoldText(false);
    }

    public void onSelected(int n8, int n9) {
        super.onSelected(n8, n9);
        this.getPaint().setFakeBoldText(true);
    }
}

