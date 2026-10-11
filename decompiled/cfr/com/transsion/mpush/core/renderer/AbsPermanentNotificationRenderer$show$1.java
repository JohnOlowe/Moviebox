/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class AbsPermanentNotificationRenderer$show$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PermanentConfig $config;
    final /* synthetic */ Context $context;
    final /* synthetic */ List $messages;
    int label;
    final /* synthetic */ AbsPermanentNotificationRenderer this$0;

    AbsPermanentNotificationRenderer$show$1(List list2, AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, PermanentConfig permanentConfig, Continuation continuation) {
        this.$messages = list2;
        this.this$0 = absPermanentNotificationRenderer;
        this.$context = context;
        this.$config = permanentConfig;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$messages;
        AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this.this$0;
        Context context = this.$context;
        PermanentConfig permanentConfig = this.$config;
        object = new AbsPermanentNotificationRenderer$show$1(list2, absPermanentNotificationRenderer, context, permanentConfig, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsPermanentNotificationRenderer$show$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsPermanentNotificationRenderer$show$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        int n8;
        String[] stringArray;
        int n9;
        int n10;
        ArrayList<PermanentPushMessage> arrayList;
        int n11;
        Object object2;
        ArrayList<Object> arrayList2 = IntrinsicsKt.f();
        int n12 = this.label;
        int n13 = 1;
        if (n12 != 0) {
            if (n12 != n13) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object2 = a.a;
            n11 = this.$messages.size();
            arrayList = new ArrayList<PermanentPushMessage>();
            ((StringBuilder)((Object)arrayList)).append("\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u5f00\u59cb\u52a0\u8f7d ");
            ((StringBuilder)((Object)arrayList)).append(n11);
            ((StringBuilder)((Object)arrayList)).append(" \u5f20\u56fe\u7247");
            object = ((StringBuilder)((Object)arrayList)).toString();
            String[] stringArray2 = new String[]{object};
            n10 = 4;
            n9 = 0;
            stringArray = "M_PUSH_SDK";
            n8 = 0;
            Object var13_16 = null;
            a$a.r((a$a)object2, (String)stringArray, stringArray2, false, n10, null);
            object = this.this$0;
            arrayList = this.$context;
            object2 = this.$messages;
            this.label = n13;
            object = ((AbsPermanentNotificationRenderer)object).G((Context)((Object)arrayList), (List)object2, this);
            if (object == arrayList2) {
                return arrayList2;
            }
        }
        object = (List)object;
        arrayList2 = this.$messages;
        object = (Iterable)object;
        object = CollectionsKt.Z0(arrayList2, (Iterable)object);
        arrayList2 = new ArrayList<Object>();
        arrayList = object.iterator();
        while ((n13 = (int)(arrayList.hasNext() ? 1 : 0)) != 0) {
            Object e9 = arrayList.next();
            object2 = e9;
            object2 = ((Pair)e9).getSecond();
            if (object2 == null) continue;
            arrayList2.add(e9);
        }
        arrayList = new ArrayList<PermanentPushMessage>();
        object = object.iterator();
        while ((n13 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            Object t8 = object.next();
            object2 = t8;
            object2 = ((Pair)t8).getSecond();
            if (object2 != null) continue;
            arrayList.add((PermanentPushMessage)t8);
        }
        stringArray = a.a;
        n11 = arrayList2.size();
        n13 = arrayList.size();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u56fe\u7247\u52a0\u8f7d\u5b8c\u6210\uff0c\u6210\u529f\uff1a");
        ((StringBuilder)object2).append(n11);
        ((StringBuilder)object2).append("\uff0c\u5931\u8d25\uff1a");
        ((StringBuilder)object2).append(n13);
        object = ((StringBuilder)object2).toString();
        String[] stringArray3 = new String[]{object};
        n9 = 4;
        String string2 = "M_PUSH_SDK";
        n10 = 0;
        a$a.r((a$a)stringArray, string2, stringArray3, false, n9, null);
        n11 = arrayList2.size();
        n13 = 10;
        if (n11 >= n13) {
            object = CollectionsKt.K0(arrayList2, n13);
        } else {
            object = this.this$0;
            long l8 = 0L;
            AbsPermanentNotificationRenderer.r((AbsPermanentNotificationRenderer)object, l8);
            object = CollectionsKt.B0(arrayList2, arrayList);
            int n14 = 5;
            object = CollectionsKt.K0((Iterable)object, n14);
        }
        object = (Iterable)object;
        n12 = CollectionsKt.v((Iterable)object, n13);
        arrayList2 = new ArrayList<Object>(n12);
        arrayList = object.iterator();
        while (bl = arrayList.hasNext()) {
            object2 = (Bitmap)((Pair)arrayList.next()).getSecond();
            arrayList2.add(object2);
        }
        n13 = CollectionsKt.v((Iterable)object, n13);
        arrayList = new ArrayList<PermanentPushMessage>(n13);
        object = object.iterator();
        while ((n13 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            PermanentPushMessage permanentPushMessage = (PermanentPushMessage)((Pair)object.next()).getFirst();
            arrayList.add(permanentPushMessage);
        }
        n11 = arrayList.isEmpty() ? 1 : 0;
        if (n11 == 0) {
            a$a a$a = a.a;
            n11 = arrayList.size();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u51c6\u5907\u6e32\u67d3 ");
            ((StringBuilder)object2).append(n11);
            ((StringBuilder)object2).append(" \u6761\u6d88\u606f");
            object = ((StringBuilder)object2).toString();
            stringArray = new String[]{object};
            n8 = 4;
            n10 = 0;
            Object var8_10 = null;
            a$a.r(a$a, "M_PUSH_SDK", stringArray, false, n8, null);
            object = this.this$0;
            Context context = this.$context;
            object2 = this.$config;
            AbsPermanentNotificationRenderer.q((AbsPermanentNotificationRenderer)object, context, arrayList, arrayList2, (PermanentConfig)object2);
            return Unit.a;
        }
        stringArray = a.a;
        n9 = 4;
        String string3 = "M_PUSH_SDK";
        String string4 = "\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u6ca1\u6709\u6709\u6548\u6d88\u606f\u53ef\u5c55\u793a";
        n10 = 0;
        a$a.f((a$a)stringArray, string3, string4, false, n9, null);
        return Unit.a;
    }
}

