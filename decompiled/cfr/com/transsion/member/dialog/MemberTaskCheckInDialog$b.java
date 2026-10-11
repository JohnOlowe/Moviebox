/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.member.R$id;
import com.transsion.member.R$mipmap;
import com.transsion.member.R$string;
import com.transsion.member.dialog.MemberTaskCheckInDialog;
import com.transsion.member.view.CheckInView;
import com.transsion.member.view.CheckInView$b;
import com.transsion.member.view.CheckInView$d;
import com.transsion.memberapi.MemberTaskCheckInInfo;
import com.transsion.memberapi.MemberTaskItemCheckInInfo;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskCheckInDialog$b
implements CheckInView$d {
    final /* synthetic */ MemberTaskCheckInDialog a;
    final /* synthetic */ CheckInView b;

    MemberTaskCheckInDialog$b(MemberTaskCheckInDialog memberTaskCheckInDialog, CheckInView checkInView) {
        this.a = memberTaskCheckInDialog;
        this.b = checkInView;
    }

    public void a(CheckInView$b object, int n8) {
        int n9 = 1;
        Intrinsics.h(object, "holder");
        Object object2 = ((RecyclerView$b0)object).itemView;
        int n10 = R$id.tag_iv;
        object2 = (ImageView)((View)object2).findViewById(n10);
        Object object3 = ((RecyclerView$b0)object).itemView;
        int n11 = R$id.member_point;
        object3 = (TextView)((View)object3).findViewById(n11);
        Object object4 = MemberTaskCheckInDialog.s0(this.a);
        if (object4 != null && (object4 = ((MemberTaskCheckInInfo)object4).getCheckInList()) != null && (object4 = (MemberTaskItemCheckInInfo)object4.get(n8)) != null) {
            int n12;
            if (object3 != null) {
                n12 = ((MemberTaskItemCheckInInfo)object4).getRewardAmount();
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "+";
                stringBuilder.append(string2);
                stringBuilder.append(n12);
                String string3 = stringBuilder.toString();
                ((TextView)object3).setText(string3);
            }
            if ((n10 = ((CheckInView$b)object).f()) == (n12 = 2) || (n10 = ((CheckInView$b)object).f()) == (n12 = 5)) {
                n10 = ((MemberTaskItemCheckInInfo)object4).isToday() ? 1 : 0;
                if (n10 != 0 && (n10 = (int)(MemberTaskCheckInDialog.t0((MemberTaskCheckInDialog)(object3 = this.a)) ? 1 : 0)) != 0) {
                    object3 = ((RecyclerView$b0)object).itemView;
                    n12 = R$id.member_check_in_tv;
                    if ((object3 = ((View)object3).findViewById(n12)) != null) {
                        c.g((View)object3);
                    }
                    object3 = ((RecyclerView$b0)object).itemView;
                    n12 = R$id.member_check_in_pb;
                    if ((object3 = ((View)object3).findViewById(n12)) != null) {
                        c.k((View)object3);
                    }
                } else {
                    object3 = ((RecyclerView$b0)object).itemView;
                    n12 = R$id.member_check_in_tv;
                    if ((object3 = ((View)object3).findViewById(n12)) != null) {
                        c.k((View)object3);
                    }
                    object3 = ((RecyclerView$b0)object).itemView;
                    n12 = R$id.member_check_in_pb;
                    if ((object3 = ((View)object3).findViewById(n12)) != null) {
                        c.g((View)object3);
                    }
                }
            }
            if (object2 != null) {
                n10 = ((MemberTaskItemCheckInInfo)object4).getRewardType();
                n10 = n10 == n9 ? R$mipmap.ic_member_small : R$mipmap.ic_member_points;
                ((ImageView)object2).setImageResource(n10);
            }
            object = ((RecyclerView$b0)object).itemView;
            int n13 = R$id.member_check_in;
            if ((object = (TextView)((View)object).findViewById(n13)) != null) {
                object2 = this.b.getContext();
                n10 = R$string.member_task_day_tip;
                Object object5 = n8 += n9;
                Object[] objectArray = new Object[n9];
                n11 = 0;
                object4 = null;
                objectArray[0] = object5;
                object5 = ((Context)object2).getString(n10, objectArray);
                ((TextView)object).setText((CharSequence)object5);
            }
        }
    }

    public int b(int n8) {
        Object object = MemberTaskCheckInDialog.s0(this.a);
        int n9 = 5;
        if (object != null && (object = ((MemberTaskCheckInInfo)object).getCheckInList()) != null && (object = (MemberTaskItemCheckInInfo)object.get(n8)) != null) {
            int n10;
            Object object2 = MemberTaskCheckInDialog.s0(this.a);
            int n11 = 0;
            if (object2 != null && (object2 = ((MemberTaskCheckInInfo)object2).getCheckInList()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            int n12 = 1;
            if (n8 == (n10 -= n12)) {
                n11 = n12;
            }
            if ((n8 = (int)(((MemberTaskItemCheckInInfo)object).getHasCheckIn() ? 1 : 0)) == 0) {
                n8 = ((MemberTaskItemCheckInInfo)object).isToday() ? 1 : 0;
                if (n8 != 0) {
                    if (n11 == 0) {
                        n9 = 2;
                    }
                } else {
                    n9 = n11 != 0 ? 6 : 3;
                }
            } else {
                n9 = n11 != 0 ? 4 : n12;
            }
        }
        return n9;
    }
}

