/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.helper.a;
import java.util.HashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import lg.a$a;

public final class RoomProvider$c
implements sj.a {
    final /* synthetic */ RoomProvider$PostAdapter a;
    final /* synthetic */ RoomProvider b;

    RoomProvider$c(RoomProvider$PostAdapter roomProvider$PostAdapter, RoomProvider roomProvider) {
        this.a = roomProvider$PostAdapter;
        this.b = roomProvider;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View view) {
        Throwable throwable2;
        Object object;
        block4: {
            block2: {
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                block3: {
                    object = this.a;
                    object5 = this.b;
                    try {
                        boolean bl;
                        object4 = Result.Companion;
                        object3 = lg.a.a;
                        String string2 = RoomProvider.I();
                        object4 = new StringBuilder();
                        String string3 = "2-------post report, position:";
                        ((StringBuilder)object4).append(string3);
                        ((StringBuilder)object4).append(n8);
                        string3 = ", duration:";
                        ((StringBuilder)object4).append(string3);
                        ((StringBuilder)object4).append(l8);
                        string3 = ((StringBuilder)object4).toString();
                        int n9 = 4;
                        a$a.f((a$a)object3, string2, string3, false, n9, null);
                        object2 = object = ((BaseQuickAdapter)object).f0(n8);
                        object2 = (PostSubjectItem)object;
                        if (object2 == null || (bl = CollectionsKt.b0((Iterable)(object = RoomProvider.D((RoomProvider)object5)), object4 = ((PostSubjectItem)object2).getPostId()))) break block2;
                        object = ((PostSubjectItem)object2).getPostId();
                        if (object == null) break block3;
                        object4 = RoomProvider.D((RoomProvider)object5);
                        ((HashSet)object4).add(object);
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object = com.transsion.postdetail.helper.a.a;
                object5 = RoomProvider.G((RoomProvider)object5);
                object4 = RoomProvider.F();
                object3 = "";
                int n10 = 64;
                com.transsion.postdetail.helper.a.x((a)object, (String)object5, (String)object4, (String)object3, n8, l8, (PostSubjectItem)object2, null, n10, null);
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        object = Result.Companion;
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
    }
}

