/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import com.transsion.ugcvideodetail.hepler.e;
import com.transsion.user.action.sync.event.CommentEvent;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ e a;

    public /* synthetic */ d(e e9) {
        this.a = e9;
    }

    public final Object invoke(Object object) {
        e e9 = this.a;
        object = (CommentEvent)object;
        return e.a(e9, (CommentEvent)object);
    }
}

