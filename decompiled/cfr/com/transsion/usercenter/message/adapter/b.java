/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.adapter;

import android.content.Context;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.message.UserMessageType;
import com.transsion.usercenter.message.bean.MessageEntity;
import ej.f;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class b
extends BaseQuickAdapter
implements i {
    public b() {
        this(0, 1, null);
    }

    public b(int n8) {
        super(n8, null, 2, null);
    }

    public /* synthetic */ b(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_room_message;
        }
        this(n8);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void B1(BaseViewHolder var1_1, MessageEntity var2_2) {
        var3_3 = R$id.iv_avatar;
        var4_4 = var1_1.getView(var3_3);
        Intrinsics.f(var4_4, "null cannot be cast to non-null type com.google.android.material.imageview.ShapeableImageView");
        var4_4 = (ShapeableImageView)var4_4;
        var5_5 = R$id.tv_avatar;
        var6_6 = var2_2.getNickname();
        var1_1.setText((int)var5_5, (CharSequence)var6_6);
        var5_5 = R$id.tv_date;
        var6_6 = rw.b.a;
        var7_7 = Long.parseLong(var2_2.getCreatedAt());
        var9_8 = var6_6.b(var7_7);
        var1_1.setText((int)var5_5, (CharSequence)var9_8);
        var10_9 = f.a;
        var9_8 = this.getContext();
        var9_8 = var10_9.m((Context)var9_8);
        var11_10 = var2_2.getAvator();
        var9_8.g(var11_10).d((ImageView)var4_4);
        var3_3 = R$id.tv_content;
        var4_4 = (AppCompatTextView)var1_1.getView(var3_3);
        var9_8 = var2_2.getContent();
        var12_11 = 8;
        if (var9_8 != null && (var13_12 = var9_8.length()) != 0) {
            var9_8 = var2_2.getContent();
            var4_4.setText((CharSequence)var9_8);
            var4_4.setVisibility(0);
        } else {
            var4_4.setVisibility(var12_11);
        }
        var3_3 = R$id.comment_cover;
        var4_4 = (ShapeableImageView)var1_1.getView(var3_3);
        var9_8 = var2_2.getCommentImages();
        var14_13 = "";
        if (var9_8 == null) ** GOTO lbl-1000
        var9_8 = (Collection)var9_8;
        var13_12 = (int)var9_8.isEmpty();
        var15_14 = 1;
        if ((var13_12 ^= var15_14) == var15_14) {
            var4_4.setVisibility(0);
            var9_8 = var4_4.getContext();
            Intrinsics.g(var9_8, "getContext(...)");
            var9_8 = var10_9.m((Context)var9_8);
            var16_15 = var2_2.getCommentImages();
            Intrinsics.e(var16_15);
            var16_15 = ((Image)var16_15.get(0)).getUrl();
            if (var16_15 == null) {
                var16_15 = var14_13;
            }
            var9_8 = var9_8.g((String)var16_15);
            var9_8.d((ImageView)var4_4);
        } else lbl-1000:
        // 2 sources

        {
            var4_4.setVisibility(var12_11);
        }
        var3_3 = R$id.tv_date;
        var9_8 = var2_2.getType();
        var9_8 = this.D1((String)var9_8);
        var17_16 = Long.parseLong(var2_2.getCreatedAt());
        var6_6 = var6_6.b(var17_16);
        var16_15 = new StringBuilder();
        var16_15.append((String)var9_8);
        var9_8 = " ";
        var16_15.append((String)var9_8);
        var16_15.append((String)var6_6);
        var6_6 = var16_15.toString();
        var1_1.setText(var3_3, (CharSequence)var6_6);
        var3_3 = R$id.iv_comment;
        var4_4 = (ShapeableImageView)var1_1.getView(var3_3);
        var6_6 = var2_2.getImage();
        if (var6_6 != null) {
            var6_6 = var6_6.getUrl();
        } else {
            var19_17 = 0;
            var6_6 = null;
        }
        if (var6_6 != null && (var19_17 = var6_6.length()) != 0) {
            var6_6 = this.getContext();
            var10_9 = var10_9.m((Context)var6_6);
            var6_6 = var2_2.getImage();
            if (var6_6 != null && (var6_6 = var6_6.getUrl()) != null) {
                var14_13 = var6_6;
            }
            var10_9 = var10_9.g((String)var14_13);
            var10_9.d((ImageView)var4_4);
            var4_4.setVisibility(0);
        } else {
            var4_4.setVisibility(var12_11);
        }
        var3_3 = R$id.view_red_blank;
        var10_9 = var2_2.getStatus();
        var6_6 = "UNREAD";
        var5_5 = Intrinsics.c(var10_9, var6_6);
        var1_1.setVisible(var3_3, var5_5);
        var2_2 = var2_2.getStatus();
        var20_18 = Intrinsics.c(var2_2, var6_6);
        if (var20_18 != 0) {
            var1_1 = var1_1.itemView;
            var2_2 = this.getContext();
            var3_3 = R$color.white_10;
            var20_18 = androidx.core.content.b.getColor((Context)var2_2, var3_3);
            var1_1.setBackgroundColor(var20_18);
        } else {
            var1_1 = var1_1.itemView;
            var1_1.setBackgroundColor(0);
        }
    }

    private final String D1(String object) {
        String string2 = UserMessageType.LIKE.getValue();
        int n8 = Intrinsics.c(object, string2);
        String string3 = "getString(...)";
        if (n8 != 0) {
            object = this.getContext();
            n8 = R$string.message_like_type;
            object = ((Context)object).getString(n8);
            Intrinsics.g(object, string3);
        } else {
            string2 = UserMessageType.LIKE_COMMENT.getValue();
            n8 = Intrinsics.c(object, string2) ? 1 : 0;
            if (n8 != 0) {
                object = this.getContext();
                n8 = R$string.message_like_comment_type;
                object = ((Context)object).getString(n8);
                Intrinsics.g(object, string3);
            } else {
                string2 = UserMessageType.COMMENT.getValue();
                n8 = Intrinsics.c(object, string2) ? 1 : 0;
                if (n8 != 0) {
                    object = this.getContext();
                    n8 = R$string.message_comment_type;
                    object = ((Context)object).getString(n8);
                    Intrinsics.g(object, string3);
                } else {
                    string2 = UserMessageType.REPLY_COMMENT.getValue();
                    boolean bl = Intrinsics.c(object, string2);
                    if (bl) {
                        object = this.getContext();
                        n8 = R$string.message_reply_comment_type;
                        object = ((Context)object).getString(n8);
                        Intrinsics.g(object, string3);
                    } else {
                        object = "";
                    }
                }
            }
        }
        return object;
    }

    protected void C1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(messageEntity, "item");
        this.B1(baseViewHolder, messageEntity);
    }
}

