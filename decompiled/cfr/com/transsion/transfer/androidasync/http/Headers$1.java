/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.util.TaggedList;
import java.util.List;

class Headers$1
extends Multimap {
    final /* synthetic */ Headers this$0;

    Headers$1(Headers headers) {
        this.this$0 = headers;
    }

    protected List newList() {
        TaggedList taggedList = new TaggedList();
        return taggedList;
    }
}

