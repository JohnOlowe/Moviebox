/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.content.Context;
import android.graphics.Bitmap;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.push.feature.sport.ServerMatchListItemData;
import com.transsion.push.feature.sport.SportsNotificationRenderer;
import com.transsion.push.feature.sport.SportsNotificationRenderer$show$1$deferredList$1$1;
import com.transsion.push.feature.sport.TeamInfoMatch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class SportsNotificationRenderer$show$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ ServerMatchListItemData $matchData;
    final /* synthetic */ LocalPushMessage $message;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportsNotificationRenderer this$0;

    SportsNotificationRenderer$show$1(ServerMatchListItemData serverMatchListItemData, SportsNotificationRenderer sportsNotificationRenderer, Context context, LocalPushMessage localPushMessage, Continuation continuation) {
        this.$matchData = serverMatchListItemData;
        this.this$0 = sportsNotificationRenderer;
        this.$context = context;
        this.$message = localPushMessage;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ServerMatchListItemData serverMatchListItemData = this.$matchData;
        SportsNotificationRenderer sportsNotificationRenderer = this.this$0;
        Context context = this.$context;
        LocalPushMessage localPushMessage = this.$message;
        SportsNotificationRenderer$show$1 sportsNotificationRenderer$show$1 = new SportsNotificationRenderer$show$1(serverMatchListItemData, sportsNotificationRenderer, context, localPushMessage, continuation);
        sportsNotificationRenderer$show$1.L$0 = object;
        return sportsNotificationRenderer$show$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportsNotificationRenderer$show$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportsNotificationRenderer$show$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Iterator iterator;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            int n10;
            ResultKt.b(object);
            object = (n0)this.L$0;
            iterator = this.$matchData.getTeam1();
            if (iterator != null) {
                iterator = ((TeamInfoMatch)((Object)iterator)).getAvatar();
            } else {
                n8 = 0;
                iterator = null;
            }
            Object object3 = this.$matchData.getTeam2();
            if (object3 != null) {
                object3 = ((TeamInfoMatch)object3).getAvatar();
            } else {
                n10 = 0;
                object3 = null;
            }
            iterator = CollectionsKt.o(iterator, object3);
            SportsNotificationRenderer sportsNotificationRenderer = this.this$0;
            Context context = this.$context;
            n10 = CollectionsKt.v((Iterable)((Object)iterator), 10);
            ArrayList<Object> arrayList = new ArrayList<Object>(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object3 = (String)iterator.next();
                SportsNotificationRenderer$show$1$deferredList$1$1 sportsNotificationRenderer$show$1$deferredList$1$1 = new SportsNotificationRenderer$show$1$deferredList$1$1((String)object3, sportsNotificationRenderer, context, null);
                int n11 = 3;
                object3 = object;
                object3 = i.b((n0)object, null, null, sportsNotificationRenderer$show$1$deferredList$1$1, n11, null);
                arrayList.add(object3);
            }
            this.label = n9;
            object = f.a(arrayList, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (List)object;
        object2 = (Bitmap)object.get(0);
        object = (Bitmap)object.get(n9);
        ServerMatchListItemData serverMatchListItemData = this.$matchData;
        iterator = new Iterator(serverMatchListItemData, (Bitmap)object2, (Bitmap)object);
        object = this.this$0;
        object2 = this.$context;
        LocalPushMessage localPushMessage = this.$message;
        ((AbsNotificationRenderer)object).z((Context)object2, localPushMessage, null, iterator);
        return Unit.a;
    }
}

