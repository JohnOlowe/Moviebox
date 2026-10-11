/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.a0;
import com.transsion.publish.adapter.c0;
import com.transsion.publish.adapter.x;
import com.transsion.publish.api.AudioEntity;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public final class b0
extends RecyclerView$Adapter {
    private List a;
    private FrameLayout.LayoutParams b;
    private x c;
    private int d;
    private AudioEntity e;

    public b0() {
        Object object = new ArrayList();
        this.a = object;
        int n8 = y.b();
        int n9 = com.blankj.utilcode.util.a0.a(3.0f) * 5;
        n9 = this.d = (n8 = (n8 - n9) / 4);
        this.b = object = new FrameLayout.LayoutParams(n9, n9);
    }

    public static /* synthetic */ void g(b0 b02, AudioEntity audioEntity, View view) {
        b0.m(b02, audioEntity, view);
    }

    private static final void m(b0 object, AudioEntity object2, View object3) {
        boolean bl;
        object3 = null;
        boolean bl2 = true;
        long l8 = ((AudioEntity)object2).getSize();
        boolean n8 = ((b0)object).k(l8);
        if (n8) {
            object = uh.b.a;
            object2 = ((Context)Utils.a()).getResources();
            int n9 = R$string.add_media_max_size_tips;
            Integer n10 = 50;
            Object[] objectArray = new Object[bl2];
            objectArray[0] = n10;
            object2 = ((Resources)object2).getString(n9, objectArray);
            ((b$a)object).e((CharSequence)object2);
            return;
        }
        boolean bl3 = ((AudioEntity)object2).getEnableSelect();
        if (bl3) {
            boolean bl4;
            Iterator iterator = ((Iterable)((b0)object).a).iterator();
            while (bl4 = iterator.hasNext()) {
                AudioEntity audioEntity = (AudioEntity)iterator.next();
                audioEntity.setEnableSelect(false);
            }
            ((AudioEntity)object2).setPlay(false);
            ((b0)object).e = null;
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
            return;
        }
        Iterator iterator = ((Iterable)((b0)object).a).iterator();
        while (bl = iterator.hasNext()) {
            AudioEntity audioEntity = (AudioEntity)iterator.next();
            audioEntity.setEnableSelect(false);
        }
        ((AudioEntity)object2).setPlay(bl2);
        ((AudioEntity)object2).setEnableSelect(bl2);
        ((b0)object).e = object2;
        object3 = ((b0)object).c;
        if (object3 != null) {
            object3.a((AudioEntity)object2);
        }
        ((RecyclerView$Adapter)object).notifyDataSetChanged();
    }

    public final void addData(List list2) {
        Intrinsics.h(list2, "data");
        int n8 = this.a.size();
        List list3 = this.a;
        Collection collection = list2;
        collection = list2;
        list3.addAll(collection);
        int n9 = list2.size();
        this.notifyItemRangeInserted(n8, n9);
    }

    public int getItemCount() {
        return this.a.size();
    }

    public final List h() {
        return this.a;
    }

    public final AudioEntity i() {
        return this.e;
    }

    public final String j(long l8) {
        double d9;
        Object object = String.valueOf(l8);
        BigDecimal bigDecimal = new BigDecimal((String)object);
        CharSequence charSequence = "1024";
        object = new BigDecimal((String)charSequence);
        int n8 = 1;
        double d10 = (bigDecimal = bigDecimal.divide((BigDecimal)object, n8, n8)).doubleValue();
        double d11 = d10 - (d9 = 1024.0);
        double d12 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
        if (d12 < 0) {
            object = new StringBuilder();
            ((StringBuilder)object).append(d10);
            ((StringBuilder)object).append("KB");
            return ((StringBuilder)object).toString();
        }
        BigDecimal bigDecimal2 = new BigDecimal(d10);
        object = bigDecimal2.divide((BigDecimal)object, n8, n8).toString();
        Intrinsics.g(object, "toString(...)");
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append("MB");
        return ((StringBuilder)charSequence).toString();
    }

    public final boolean k(long l8) {
        int n8 = 1024;
        long l9 = n8;
        long l10 = 1024L;
        long l11 = (l8 /= l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 < 0) {
            return false;
        }
        long l13 = (l8 /= l9) - (l9 = (long)50);
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        return l14 >= 0;
    }

    public void l(c0 object, int n8) {
        Intrinsics.h(object, "holder");
        Object object2 = (AudioEntity)this.a.get(n8);
        View view = ((c0)object).i();
        Object object3 = ((AudioEntity)object2).getImageTitle();
        ((TextView)view).setText((CharSequence)object3);
        view = ((c0)object).g();
        long l8 = ((AudioEntity)object2).getSize();
        object3 = this.j(l8);
        Object object4 = ((AudioEntity)object2).getDuration();
        long l9 = object4 != null ? (Long)object4 : 0L;
        int n9 = 1000;
        long l10 = n9;
        object4 = TimeUtilKt.o(l9 /= l10);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" ");
        stringBuilder.append((String)object4);
        object3 = stringBuilder.toString();
        ((TextView)view).setText((CharSequence)object3);
        view = ((RecyclerView$b0)object).itemView;
        object3 = new a0(this, (AudioEntity)object2);
        view.setOnClickListener((View.OnClickListener)object3);
        boolean n10 = ((AudioEntity)object2).getEnableSelect();
        int n11 = 8;
        object4 = null;
        if (n10) {
            view = ((c0)object).h();
            view.setVisibility(0);
        } else {
            view = ((c0)object).h();
            view.setVisibility(n11);
        }
        boolean bl = ((AudioEntity)object2).getPlay();
        if (bl) {
            view = ((c0)object).f();
            int n12 = R$drawable.ic_audio_pause;
            ((ImageView)view).setImageResource(n12);
        } else {
            view = ((c0)object).f();
            int n13 = R$drawable.ic_audio_play;
            ((ImageView)view).setImageResource(n13);
        }
        long l11 = ((AudioEntity)object2).getSize();
        n8 = this.k(l11) ? 1 : 0;
        if (n8 != 0) {
            object2 = ((c0)object).j().getBackground().mutate();
            int n14 = 178;
            ((Drawable)object2).setAlpha(n14);
            object = ((c0)object).j();
            ((View)object).setVisibility(0);
        } else {
            object = ((c0)object).j();
            ((View)object).setVisibility(n11);
        }
    }

    public c0 n(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        Object object = LayoutInflater.from(view.getContext());
        int n9 = R$layout.item_select_music;
        view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
        Intrinsics.e(view);
        object = new c0(view);
        return object;
    }

    public final void o() {
        Object object = this.a;
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                AudioEntity audioEntity = (AudioEntity)object.next();
                boolean bl2 = audioEntity.getPlay();
                if (!bl2) continue;
                bl2 = false;
                audioEntity.setPlay(false);
            }
        }
        this.notifyDataSetChanged();
    }

    public final void p(x x8) {
        Intrinsics.h(x8, "selectItemClickListener");
        this.c = x8;
    }
}

