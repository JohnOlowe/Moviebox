/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.adapter;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.message.adapter.a$a;
import com.transsion.usercenter.message.bean.MessageEntity;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import rw.b;
import rw.b$a;

public final class a
extends BaseQuickAdapter
implements i {
    public static final a$a H;
    public static final String I = "SYSTEM";
    public static final String J = "COMMENT";
    public static final String K = "REPLY_COMMENT";
    private final String F;
    private final String G;

    static {
        a$a a$a;
        H = a$a = new a$a(null);
    }

    public a() {
        this(0, 1, null);
    }

    public a(int n8) {
        super(n8, null, 2, null);
        this.F = "LIKE";
        this.G = "LIKE_COMMENT";
    }

    public /* synthetic */ a(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_message_comment;
        }
        this(n8);
    }

    private final void B1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        int n8 = R$id.tvContent;
        String string2 = messageEntity.getContent();
        baseViewHolder.setText(n8, string2);
        this.I1(baseViewHolder, messageEntity);
        this.C1(baseViewHolder, messageEntity);
    }

    private final void C1(BaseViewHolder baseViewHolder, MessageEntity object) {
        int n8 = R$id.tvContent;
        if ((object = ((MessageEntity)object).getContent()) != null) {
            rw.a$a a$a = rw.a.a;
            int n9 = h.a(R$color.color_ff999999);
            String string2 = "";
            object = a$a.a(string2, (String)object, n9);
        } else {
            object = null;
        }
        baseViewHolder.setText(n8, (CharSequence)object);
    }

    private final void D1(BaseViewHolder baseViewHolder, MessageEntity object) {
        int n8 = R$id.imAvatar;
        View view = baseViewHolder.getView(n8);
        Intrinsics.f(view, "null cannot be cast to non-null type com.google.android.material.imageview.ShapeableImageView");
        view = (ShapeableImageView)view;
        int n9 = R$id.tvNickName;
        Object object2 = ((MessageEntity)object).getNickname();
        baseViewHolder.setText(n9, (CharSequence)object2);
        n9 = R$id.tvTime;
        object2 = b.a;
        long l8 = Long.parseLong(((MessageEntity)object).getCreatedAt());
        object2 = ((b$a)object2).b(l8);
        baseViewHolder.setText(n9, (CharSequence)object2);
        n9 = R$id.view_red_blank;
        boolean bl = Intrinsics.c(((MessageEntity)object).getStatus(), "UNREAD");
        baseViewHolder.setVisible(n9, bl);
        int n10 = a0.a(48.0f);
        Object object3 = f.a;
        object2 = this.getContext();
        object3 = ((f$a)object3).m((Context)object2);
        object = ((MessageEntity)object).getAvator();
        ((f$b)object3).g((String)object).m(n10).c(n10).d((ImageView)view);
    }

    private final void G1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        int n8 = R$id.tvContent;
        String string2 = messageEntity.getContent();
        baseViewHolder.setText(n8, string2);
        this.I1(baseViewHolder, messageEntity);
    }

    private final void H1(BaseViewHolder baseViewHolder, MessageEntity object) {
        int n8 = R$id.tvContent;
        if ((object = ((MessageEntity)object).getContent()) != null) {
            rw.a$a a$a = rw.a.a;
            int n9 = h.a(R$color.color_ff999999);
            String string2 = "";
            object = a$a.a(string2, (String)object, n9);
        } else {
            object = null;
        }
        baseViewHolder.setText(n8, (CharSequence)object);
    }

    private final void I1(BaseViewHolder object, MessageEntity object2) {
        int n8 = R$id.imCover;
        object = ((BaseViewHolder)object).getView(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type android.widget.ImageView");
        object = (ImageView)object;
        n8 = a0.a(56.0f);
        object2 = ((MessageEntity)object2).getPicture();
        f$a f$a = f.a;
        Context context = this.getContext();
        object2 = f$a.m(context).g((String)object2);
        int n9 = h.a(R$color.color_ff999999);
        object2 = ((f$b)object2).i(n9).m(n8).c(n8);
        Context context2 = this.getContext();
        n8 = (int)this.F1(context2, 2.0f);
        ((f$b)object2).j(n8).d((ImageView)object);
    }

    private final void J1(BaseViewHolder baseViewHolder, MessageEntity object) {
        int n8 = R$id.tvContent;
        object = ((MessageEntity)object).getContent();
        baseViewHolder.setText(n8, (CharSequence)object);
    }

    /*
     * Unable to fully structure code
     */
    private final void K1(BaseViewHolder var1_1, MessageEntity var2_2) {
        block4: {
            block2: {
                block3: {
                    var3_3 = var2_2.getType();
                    var4_4 = var3_3.hashCode();
                    if (var4_4 == (var5_5 = -1833998801)) break block2;
                    var5_5 = 32166346;
                    if (var4_4 == var5_5) break block3;
                    var5_5 = 1668381247;
                    if (var4_4 != var5_5 || (var7_7 = (int)var3_3.equals(var6_6 = "COMMENT")) == 0) ** GOTO lbl-1000
                    this.C1(var1_1, var2_2);
                    break block4;
                }
                var6_6 = "REPLY_COMMENT";
                var7_7 = (int)var3_3.equals(var6_6);
                if (var7_7 == 0) ** GOTO lbl-1000
                this.H1(var1_1, var2_2);
                break block4;
            }
            var6_6 = "SYSTEM";
            var7_7 = var3_3.equals(var6_6);
            if (var7_7 == 0) lbl-1000:
            // 3 sources

            {
                var7_7 = R$id.tvContent;
                var6_6 = var2_2.getContent();
                var1_1.setText(var7_7, var6_6);
            } else {
                var7_7 = R$id.tvContent;
                var6_6 = var2_2.getTitle();
                var1_1.setText(var7_7, var6_6);
            }
        }
        this.I1(var1_1, var2_2);
    }

    protected void E1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(messageEntity, "item");
        this.D1(baseViewHolder, messageEntity);
        this.K1(baseViewHolder, messageEntity);
    }

    public final float F1(Context object, float f9) {
        Intrinsics.h(object, "context");
        object = ((Context)object).getApplicationContext().getResources().getDisplayMetrics();
        return TypedValue.applyDimension(1, f9, (DisplayMetrics)object);
    }
}

