/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PostItemType$a {
    private PostItemType$a() {
    }

    public /* synthetic */ PostItemType$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PostItemType a(String string2) {
        PostItemType postItemType2;
        block2: {
            Intrinsics.h(string2, "value");
            for (PostItemType postItemType2 : PostItemType.values()) {
                String string3 = postItemType2.getValue();
                boolean bl = Intrinsics.c(string3, string2);
                if (!bl) {
                    continue;
                }
                break block2;
            }
            postItemType2 = null;
        }
        return postItemType2;
    }
}

