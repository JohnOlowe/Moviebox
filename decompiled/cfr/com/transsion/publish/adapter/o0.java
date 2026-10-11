/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.Glide;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.view.ZoomImageView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class o0
extends PagerAdapter {
    private List a;
    private int b;

    public o0(List list2) {
        list2 = list2 != null ? CollectionsKt.U0(list2) : null;
        this.a = list2;
    }

    private final View a(Context context, int n8) {
        return LayoutInflater.from(context).inflate(n8, null, false);
    }

    private final void b(ZoomImageView zoomImageView, String string2) {
        Glide.with(zoomImageView).load(string2).into(zoomImageView);
    }

    public final void c(List list2) {
        int n8;
        this.a = list2;
        this.b = n8 = this.getCount();
        this.notifyDataSetChanged();
    }

    public void destroyItem(ViewGroup viewGroup, int n8, Object object) {
        Intrinsics.h(viewGroup, "container");
        Intrinsics.h(object, "object");
        object = (View)object;
        viewGroup.removeView((View)object);
    }

    public int getCount() {
        List list2 = this.a;
        Intrinsics.e(list2);
        return list2.size();
    }

    public int getItemPosition(Object object) {
        String string2 = "object";
        Intrinsics.h(object, string2);
        int n8 = this.b;
        if (n8 > 0) {
            this.b = n8 += -1;
            return -2;
        }
        return super.getItemPosition(object);
    }

    /*
     * Unable to fully structure code
     */
    public Object instantiateItem(ViewGroup var1_1, int var2_2) {
        Intrinsics.h(var1_1, "container");
        var3_3 = var1_1.getContext();
        var4_4 = null;
        if (var3_3 != null) {
            var5_5 = R$layout.item_travelga_image;
            var3_3 = this.a((Context)var3_3, var5_5);
        } else {
            var3_3 = null;
        }
        var6_6 = this.a;
        Intrinsics.e(var6_6);
        var7_7 = ((PhotoEntity)var6_6.get(var2_2)).getLocalPath();
        if (var3_3 != null) {
            var5_5 = R$id.src_pic;
            var6_6 = var3_3.findViewById(var5_5);
        } else {
            var5_5 = 0;
            var6_6 = null;
        }
        var8_8 = "null cannot be cast to non-null type com.transsion.publish.view.ZoomImageView";
        Intrinsics.f(var6_6, var8_8);
        var6_6 = (ZoomImageView)var6_6;
        if (var7_7 != null) {
            this.b((ZoomImageView)var6_6, (String)var7_7);
        }
        if (var3_3 != null) {
            var7_7 = var3_3.getParent();
        } else {
            var2_2 = 0;
            var7_7 = null;
        }
        if (var7_7 != null) {
            if (var3_3 != null) {
                var7_7 = var3_3.getParent();
            } else {
                var2_2 = 0;
                var7_7 = null;
            }
            var2_2 = var7_7 instanceof ViewGroup;
            if (var2_2 != 0) {
                if (var3_3 != null) {
                    var4_4 = var3_3.getParent();
                }
                var7_7 = "null cannot be cast to non-null type android.view.ViewGroup";
                Intrinsics.f(var4_4, (String)var7_7);
                var4_4 = (ViewGroup)var4_4;
                var4_4.removeView((View)var3_3);
            }
        }
lbl47:
        // 6 sources

        while (true) {
            var1_1.addView((View)var3_3);
            return var3_3;
        }
        catch (Exception v0) {
            ** continue;
        }
    }

    public boolean isViewFromObject(View view, Object object) {
        boolean bl;
        Intrinsics.h(view, "view");
        String string2 = "object";
        Intrinsics.h(object, string2);
        if (view == object) {
            bl = true;
        } else {
            bl = false;
            view = null;
        }
        return bl;
    }
}

