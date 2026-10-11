/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.HotWord;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class e
extends BaseQuickAdapter
implements i {
    public e() {
        this(0, 1, null);
    }

    public e(int n8) {
        super(n8, null, 2, null);
    }

    public /* synthetic */ e(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_search_keyword_group;
        }
        this(n8);
    }

    protected void B1(BaseViewHolder baseViewHolder, HotWord object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        String string2 = ((HotWord)object).getTopicType();
        CharSequence charSequence = "HASH_TAG";
        int n8 = Intrinsics.c(string2, charSequence);
        if (n8 != 0) {
            n8 = R$id.tv_keyword;
            object = (object = ((HotWord)object).getHashTag()) != null ? ((UGCVideoHashTag)object).getTitle() : null;
            charSequence = new StringBuilder();
            String string3 = "#";
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append((String)object);
            object = ((StringBuilder)charSequence).toString();
            baseViewHolder.setText(n8, (CharSequence)object);
        } else {
            n8 = R$id.tv_keyword;
            object = ((HotWord)object).getWord();
            baseViewHolder.setText(n8, (CharSequence)object);
        }
    }
}

