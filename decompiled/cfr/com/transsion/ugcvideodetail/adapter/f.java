/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import dk.a;
import ej.f$a;
import ej.f$b;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import r6.i;

public final class f
extends BaseQuickAdapter
implements i {
    public f() {
        int n8 = R$layout.item_ugc_detail_for_you_list;
        super(n8, null, 2, null);
    }

    private final String C1(long l8) {
        Object object;
        int n8 = 1;
        int n9 = 3;
        int n10 = 2;
        Object object2 = TimeUnit.SECONDS;
        long l9 = object2.toHours(l8);
        long l10 = object2.toMinutes(l8);
        long l11 = 60;
        l10 %= l11;
        l8 %= l11;
        l11 = 0L;
        long l12 = l9 == l11 ? 0 : (l9 < l11 ? -1 : 1);
        String string2 = "format(...)";
        if (l12 > 0) {
            object2 = StringCompanionObject.a;
            object2 = l9;
            Long l13 = l10;
            object = l8;
            Object object3 = new Object[n9];
            object3[0] = object2;
            object3[n8] = l13;
            object3[n10] = object;
            object = Arrays.copyOf(object3, n9);
            object3 = "%d:%02d:%02d";
            object = String.format((String)object3, object);
            Intrinsics.g(object, string2);
        } else {
            Object object4 = StringCompanionObject.a;
            object4 = l10;
            object = Long.valueOf(l8);
            Object object5 = new Object[n10];
            object5[0] = object4;
            object5[n8] = object;
            object = Arrays.copyOf(object5, n10);
            object5 = "%02d:%02d";
            object = String.format((String)object5, object);
            Intrinsics.g(object, string2);
        }
        return object;
    }

    protected void B1(BaseViewHolder object, UGCVideo object2) {
        Context context;
        String string2;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object3 = ej.f.a;
        Object object4 = this.getContext();
        object3 = ((f$a)object3).m((Context)object4);
        int n8 = a.b(120);
        object3 = ((f$b)object3).m(n8);
        n8 = a.b(68);
        object3 = ((f$b)object3).c(n8);
        object4 = ((UGCVideo)object2).getCover();
        Object object5 = "";
        if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = object5;
        }
        object3 = ((f$b)object3).g((String)object4);
        object4 = ((UGCVideo)object2).getCover();
        if (object4 != null && (object4 = ((Cover)object4).getThumbnail()) != null) {
            object5 = object4;
        }
        object3 = ((f$b)object3).l((String)object5);
        n8 = R$id.ivVideoCover;
        object4 = (ImageView)((BaseViewHolder)object).getView(n8);
        ((f$b)object3).d((ImageView)object4);
        object3 = ((UGCVideo)object2).getDuration();
        long l8 = 0L;
        long l9 = object3 != null ? (Long)object3 : l8;
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 > 0) {
            l10 = R$id.vDurationBg;
            boolean bl = true;
            ((BaseViewHolder)object).setVisible((int)l10, bl);
            l10 = R$id.tvVideoDuration;
            string2 = this.C1(l9);
            ((BaseViewHolder)object).setText((int)l10, string2);
            l10 = R$id.ivTypeIcon;
            object3 = (ImageView)((BaseViewHolder)object).getView((int)l10);
            int n9 = 4;
            context = null;
            UGCVideoTypeKt.i((ImageView)object3, (UGCVideo)object2, null, n9, null);
        } else {
            l10 = R$id.vDurationBg;
            boolean bl = false;
            string2 = null;
            ((BaseViewHolder)object).setVisible((int)l10, false);
        }
        l10 = R$id.tvVideoTitle;
        string2 = ((UGCVideo)object2).getTitle();
        ((BaseViewHolder)object).setText((int)l10, string2);
        l10 = R$id.tvVideoViews;
        string2 = ((UGCVideo)object2).getWatchNum();
        context = this.getContext();
        string2 = j.c(string2, context);
        ((BaseViewHolder)object).setText((int)l10, string2);
        l10 = R$id.tvVideoTime;
        object = (TextView)((BaseViewHolder)object).getView((int)l10);
        object2 = ((UGCVideo)object2).getPublishTime();
        if (object2 != null) {
            l8 = (Long)object2;
        }
        object2 = TimeUtilKt.i(l8);
        ((TextView)object).setText((CharSequence)object2);
    }
}

