/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.audio.R$drawable;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$string;
import com.transsion.audio.adapter.a;
import com.transsion.audio.adapter.b;
import com.transsion.audio.adapter.c$a;
import com.transsion.baselib.db.audio.AudioBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class c
extends BaseQuickAdapter
implements i {
    private c$a F;

    public c(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.adapter_item_bottom_dialog;
        super(n8, list2);
    }

    public static /* synthetic */ void B1(AudioBean audioBean, ImageView imageView, c c9, View view) {
        c.H1(audioBean, imageView, c9, view);
    }

    public static /* synthetic */ void C1(c c9, AudioBean audioBean, View view) {
        c.L1(c9, audioBean, view);
    }

    private final void G1(BaseViewHolder object, AudioBean audioBean) {
        StringBuilder stringBuilder;
        int n8;
        Object object2;
        int n9 = R$id.tv_process;
        Object object3 = (TextView)((BaseViewHolder)object).getView(n9);
        Object object4 = audioBean.getReadProcess();
        long l8 = 0L;
        long l9 = object4 != null ? (Long)object4 : l8;
        object4 = audioBean.getDuration();
        long l10 = 1L;
        long l11 = object4 != null ? (Long)object4 : l10;
        long l12 = l11 - l8;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 > 0) {
            l10 = l11;
        }
        float f9 = (float)l9 * 1.0f;
        float f10 = l10;
        f9 /= f10;
        int n10 = 100;
        f10 = n10;
        l13 = (int)(f9 *= f10);
        if (l13 >= 0) {
            n10 = 101;
            f10 = 1.42E-43f;
            if (l13 < n10) {
                object2 = this.getContext();
                n8 = R$string.listened;
                object2 = ((Context)object2).getString(n8);
                stringBuilder = new StringBuilder();
                stringBuilder.append((int)l13);
                stringBuilder.append((String)object2);
                object2 = stringBuilder.toString();
                ((TextView)object3).setText((CharSequence)object2);
            }
        }
        n10 = R$id.pb_subject;
        object2 = (ProgressBar)((BaseViewHolder)object).getView(n10);
        n8 = R$id.iv_subject;
        object = (ImageView)((BaseViewHolder)object).getView(n8);
        n8 = 0;
        stringBuilder = null;
        ((ImageView)object).setVisibility(0);
        int n11 = 8;
        ((View)object2).setVisibility(n11);
        int n12 = R$drawable.play_progress_bg;
        ((ImageView)object).setImageResource(n12);
        n12 = audioBean.getStatus();
        int n13 = 1;
        String string2 = "getString(...)";
        if (n12 != n13) {
            n13 = 6;
            if (n12 != n13) {
                n13 = 7;
                if (n12 != n13) {
                    ((View)object2).setVisibility(0);
                    n9 = audioBean.getStatus();
                    n8 = 3;
                    if (n9 == n8) {
                        n9 = R$drawable.playing_progress_bg;
                        ((ImageView)object).setImageResource(n9);
                    } else {
                        n9 = R$drawable.play_progress_bg;
                        ((ImageView)object).setImageResource(n9);
                    }
                    ((ProgressBar)object2).setProgress((int)l13);
                } else {
                    object4 = this.getContext();
                    n12 = R$string.error;
                    object4 = ((Context)object4).getString(n12);
                    Intrinsics.g(object4, string2);
                    ((TextView)object3).setText((CharSequence)object4);
                    ((View)object2).setVisibility(n11);
                    ((ImageView)object).setVisibility(0);
                }
            } else {
                object4 = this.getContext();
                n12 = R$string.finished;
                object4 = ((Context)object4).getString(n12);
                Intrinsics.g(object4, string2);
                ((TextView)object3).setText((CharSequence)object4);
                ((View)object2).setVisibility(n11);
                ((ImageView)object).setVisibility(0);
            }
        } else {
            object4 = this.getContext();
            n12 = R$string.not_open;
            object4 = ((Context)object4).getString(n12);
            Intrinsics.g(object4, string2);
            ((TextView)object3).setText((CharSequence)object4);
            ((View)object2).setVisibility(n11);
            ((ImageView)object).setVisibility(0);
        }
        object3 = new b(audioBean, (ImageView)object, this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
    }

    private static final void H1(AudioBean audioBean, ImageView object, c c9, View view) {
        int n8;
        int n9 = audioBean.getStatus();
        if (n9 == (n8 = 3)) {
            n9 = R$drawable.play_progress_bg;
            ((ImageView)object).setImageResource(n9);
        } else {
            n9 = R$drawable.playing_progress_bg;
            ((ImageView)object).setImageResource(n9);
        }
        object = c9.F;
        if (object != null) {
            object.b(audioBean);
        }
    }

    private final void K1(BaseViewHolder object, AudioBean audioBean) {
        Object object2 = audioBean.getTitle();
        int n8 = TextUtils.isEmpty((CharSequence)object2);
        if (n8 != 0) {
            object2 = audioBean.getDesc();
        }
        n8 = R$id.tv_name;
        ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
        int n9 = R$id.tv_size;
        Object object3 = audioBean.getSize();
        if (object3 != null) {
            long l8 = ((Number)object3).longValue();
            int n10 = 1;
            object3 = oh.b.a(l8, n10);
        } else {
            n8 = 0;
            object3 = null;
        }
        ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
        n9 = R$id.iv_del;
        object = ((BaseViewHolder)object).getView(n9);
        object2 = new a(this, audioBean);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void L1(c object, AudioBean audioBean, View view) {
        object = ((c)object).F;
        if (object != null) {
            object.a(audioBean);
        }
    }

    protected void D1(BaseViewHolder baseViewHolder, AudioBean audioBean) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(audioBean, "item");
        this.K1(baseViewHolder, audioBean);
        this.G1(baseViewHolder, audioBean);
    }

    protected void E1(BaseViewHolder baseViewHolder, AudioBean audioBean, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(audioBean, "item");
        Intrinsics.h(list2, "payloads");
        super.G(baseViewHolder, audioBean, list2);
        this.G1(baseViewHolder, audioBean);
    }

    public final c$a F1() {
        return this.F;
    }

    public final void I1(c$a c$a) {
        Intrinsics.h(c$a, "listener");
        this.F = c$a;
    }

    public final void J1(c$a c$a) {
        this.F = c$a;
    }
}

