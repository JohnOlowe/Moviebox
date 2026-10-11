/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$a;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$b;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$d$a;
import com.transsion.home.hashtag.model.HashTagTab;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.List;

public final class UGCHashTagFragment$d
extends FragmentStateAdapter {
    final /* synthetic */ UGCHashTagFragment a;
    final /* synthetic */ List b;

    UGCHashTagFragment$d(UGCHashTagFragment uGCHashTagFragment, List list2) {
        this.a = uGCHashTagFragment;
        this.b = list2;
        super(uGCHashTagFragment);
    }

    public HashTagPageFragment g(int n8) {
        Object object = HashTagPageFragment.o;
        Object object2 = ((HashTagTab)this.b.get(n8)).getId();
        Object object3 = UGCHashTagFragment.b0(this.a);
        Object object4 = UGCHashTagFragment.d0(this.a);
        if (object4 == null || (object4 = ((UGCVideoHashTag)object4).getTitle()) == null) {
            object4 = "";
        }
        String string2 = UGCHashTagFragment.e0(this.a);
        object2 = ((HashTagPageFragment$a)object).a((String)object2, (String)object3, (String)object4, string2);
        object = this.b;
        object3 = this.a;
        object4 = new UGCHashTagFragment$d$a((List)object, (UGCHashTagFragment)object3);
        ((HashTagPageFragment)object2).F0((HashTagPageFragment$b)object4);
        return object2;
    }

    public int getItemCount() {
        return this.b.size();
    }
}

