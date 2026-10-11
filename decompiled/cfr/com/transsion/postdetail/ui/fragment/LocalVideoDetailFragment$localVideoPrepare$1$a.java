/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class LocalVideoDetailFragment$localVideoPrepare$1$a
implements c {
    final /* synthetic */ LocalVideoDetailFragment a;
    final /* synthetic */ String b;

    LocalVideoDetailFragment$localVideoPrepare$1$a(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        this.a = localVideoDetailFragment;
        this.b = string2;
    }

    public final Object a(Triple triple, Continuation object) {
        a$a a$a = lg.a.a;
        String string2 = LocalVideoDetailFragment.e1(this.a);
        object = triple.getFirst();
        Object object2 = triple.getSecond();
        Object object3 = triple.getThird();
        boolean bl = LocalVideoDetailFragment.P0(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Prepare success width = ");
        stringBuilder.append(object);
        stringBuilder.append("\uff0c height = ");
        stringBuilder.append(object2);
        stringBuilder.append(" ,duration = ");
        stringBuilder.append(object3);
        stringBuilder.append(",completed = ");
        stringBuilder.append(bl);
        object2 = stringBuilder.toString();
        a$a.v(a$a, string2, (String)object2, false, 4, null);
        object = this.a;
        long l8 = ((Number)triple.getThird()).longValue();
        LocalVideoDetailFragment.B1((LocalVideoDetailFragment)object, l8);
        object = this.a;
        int n8 = ((Number)triple.getFirst()).intValue();
        LocalVideoDetailFragment.U1((LocalVideoDetailFragment)object, n8);
        object = this.a;
        n8 = ((Number)triple.getSecond()).intValue();
        LocalVideoDetailFragment.T1((LocalVideoDetailFragment)object, n8);
        object = this.a;
        n8 = ((Number)triple.getFirst()).intValue();
        int n9 = ((Number)triple.getSecond()).intValue();
        string2 = this.b;
        LocalVideoDetailFragment.r1((LocalVideoDetailFragment)object, n8, n9, string2);
        return Unit.a;
    }
}

