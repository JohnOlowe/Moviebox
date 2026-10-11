/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.util.n;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class a$a
extends BaseItemProvider {
    private final int e;
    private final int f;
    private final int g;

    public a$a() {
        int n8;
        this.e = n8 = a0.a(32.0f);
        this.f = n8 = a0.a(51.0f);
        this.g = n8 = a0.a(34.0f);
    }

    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.item_my_comment_list_layout;
    }

    public void y(BaseViewHolder object, CommentBean serializable) {
        int n8 = 1;
        int n9 = 0;
        Intrinsics.h(object, "helper");
        Intrinsics.h(serializable, "item");
        int n10 = R$id.avatarIV;
        Object object2 = (ImageView)((BaseViewHolder)object).getView(n10);
        Object object3 = ej.f.a;
        Object object4 = this.k();
        object4 = ((f$a)object3).m((Context)object4);
        Object object5 = ((CommentBean)serializable).getAvatarUrl();
        Object object6 = "";
        if (object5 == null) {
            object5 = object6;
        }
        object4 = ((f$b)object4).g((String)object5);
        int n11 = this.e;
        object4 = ((f$b)object4).m(n11);
        n11 = this.e;
        ((f$b)object4).c(n11).d((ImageView)object2);
        n10 = R$id.contentIV;
        object2 = (ImageView)((BaseViewHolder)object).getView(n10);
        ((ImageView)object2).setImageResource(0);
        object4 = ((CommentBean)serializable).getImageList();
        if (object4 != null && (object4 = (Cover)CollectionsKt.k0((List)object4)) != null) {
            object5 = this.k();
            object3 = ((f$a)object3).m((Context)object5);
            object5 = ((Cover)object4).getUrl();
            if (object5 == null) {
                object5 = object6;
            }
            object3 = ((f$b)object3).g((String)object5);
            n11 = this.f;
            object3 = ((f$b)object3).m(n11);
            n11 = this.g;
            object3 = ((f$b)object3).c(n11);
            if ((object4 = ((Cover)object4).getThumbnail()) != null) {
                object6 = object4;
            }
            object3 = ((f$b)object3).l((String)object6);
            ((f$b)object3).d((ImageView)object2);
        }
        n10 = R$id.nameTV;
        object3 = ((CommentBean)serializable).getNickName();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object3);
        n10 = R$id.commentTV;
        object3 = ((CommentBean)serializable).getContent();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object3);
        n10 = R$id.timeTV;
        object = (TextView)((BaseViewHolder)object).getView(n10);
        serializable = ((CommentBean)serializable).getCreatedAt();
        if (serializable != null) {
            object2 = this.k();
            int n12 = R$string.comment_post_time;
            long l8 = (Long)serializable;
            object4 = n.b(l8);
            object5 = new Object[n8];
            object5[0] = object4;
            object2 = ((Context)object2).getString(n12, object5);
            ((TextView)object).setText((CharSequence)object2);
        }
        if (serializable == null) {
            n8 = 0;
        }
        if (n8 == 0) {
            n9 = 8;
        }
        ((View)object).setVisibility(n9);
    }
}

