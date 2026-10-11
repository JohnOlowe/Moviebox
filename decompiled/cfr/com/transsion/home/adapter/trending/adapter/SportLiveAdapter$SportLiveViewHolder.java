/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.home.R$id;
import com.transsion.home.R$mipmap;
import com.transsion.home.R$string;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter$SportLiveViewHolder$startCutDown$1;
import com.transsion.home.bean.LiveListItem;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;

public final class SportLiveAdapter$SportLiveViewHolder
extends BaseViewHolder {
    private final View a;
    private t1 b;
    private LiveListItem c;

    public SportLiveAdapter$SportLiveViewHolder(View view) {
        Intrinsics.h(view, "rootView");
        super(view);
        this.a = view;
    }

    public static final /* synthetic */ LiveListItem f(SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder) {
        return sportLiveAdapter$SportLiveViewHolder.c;
    }

    private final String g(long l8) {
        int n8 = 1;
        int n9 = TimeUtilKt.p(l8);
        if (n9 == 0) {
            long l9 = System.currentTimeMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(" \u00b7 HH:mm:ss");
            TimeZone timeZone = TimeZone.getTimeZone("GMT+0:00");
            simpleDateFormat.setTimeZone(timeZone);
            this.i();
            Object object = l8 -= l9;
            object = simpleDateFormat.format(object);
            Intrinsics.g(object, "format(...)");
            return object;
        }
        if (n9 < 0) {
            return "";
        }
        Object object = this.a.getContext().getResources();
        int n10 = n9 == n8 ? com.transsion.usercenter.R$string.user_day_left : com.transsion.usercenter.R$string.user_days_left;
        Integer n11 = n9;
        Object[] objectArray = new Object[n8];
        objectArray[0] = n11;
        object = ((Resources)object).getString(n10, objectArray);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" \u00b7 ");
        stringBuilder.append((String)object);
        return stringBuilder.toString();
    }

    public final void h() {
        t1 t12 = this.b;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.b = null;
    }

    public final void i() {
        Object object = this.c;
        if (object != null) {
            boolean bl;
            if (object != null) {
                object = ((LiveListItem)object).getStatus();
            } else {
                bl = false;
                object = null;
            }
            Object object2 = "MatchIng";
            bl = Intrinsics.c(object, object2);
            if (!bl) {
                int n8;
                object = this.b;
                if (object != null) {
                    n8 = 1;
                    t1$a.b((t1)object, null, n8, null);
                }
                if ((n8 = (object = this.itemView.getContext()) instanceof u) != 0) {
                    object = (u)object;
                } else {
                    bl = false;
                    object = null;
                }
                if (object == null) {
                    return;
                }
                object2 = v.a((u)object);
                SportLiveAdapter$SportLiveViewHolder$startCutDown$1 sportLiveAdapter$SportLiveViewHolder$startCutDown$1 = new SportLiveAdapter$SportLiveViewHolder$startCutDown$1((u)object, this, null);
                int n9 = 3;
                this.b = object = i.d((n0)object2, null, null, sportLiveAdapter$SportLiveViewHolder$startCutDown$1, n9, null);
            }
        }
    }

    public final void j(LiveListItem object) {
        long l8;
        if (object == null) {
            return;
        }
        this.c = object;
        Object object2 = ((LiveListItem)object).getStartTime();
        long l9 = 0L;
        long l10 = object2 != null ? (Long)object2 : l9;
        int n8 = R$id.main_op_sport_live_status_text;
        object2 = (TextView)this.getView(n8);
        jg.c.k((View)object2);
        long l11 = System.currentTimeMillis();
        l11 = l10 - l11;
        Long l12 = ((LiveListItem)object).getStartTime();
        String string2 = "MatchNotStart";
        String string3 = "MatchIng";
        if (l12 != null && (l8 = l11 == l9 ? 0 : (l11 < l9 ? -1 : 1)) <= 0) {
            ((LiveListItem)object).setStatus(string3);
        } else {
            ((LiveListItem)object).setStatus(string2);
        }
        object = ((LiveListItem)object).getStatus();
        l8 = (long)Intrinsics.c(object, string2);
        if (l8 != false) {
            object = this.a.getContext();
            l8 = R$string.sport_live_upcoming;
            object = ((Context)object).getString((int)l8);
            String string4 = this.g(l10);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(string4);
            object = stringBuilder.toString();
            ((TextView)object2).setText((CharSequence)object);
            int n9 = R$drawable.bg_corner_tips_rectangle_2;
            ((View)object2).setBackgroundResource(n9);
        } else {
            int n10 = Intrinsics.c(object, string3);
            if (n10 != 0) {
                object = "";
                ((TextView)object2).setText((CharSequence)object);
                n10 = R$mipmap.ic_op_sport_live_status;
                ((View)object2).setBackgroundResource(n10);
            } else {
                jg.c.h((View)object2);
            }
        }
    }
}

