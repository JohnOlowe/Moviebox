/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.hashtag.HashTagViewModel;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class HashTagViewModel$loadHashTagList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Set $currentSelectedTags;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $page;
    final /* synthetic */ String $tabSort;
    int label;
    final /* synthetic */ HashTagViewModel this$0;

    HashTagViewModel$loadHashTagList$1(HashTagViewModel hashTagViewModel, String string2, int n8, Set set, boolean bl, Continuation continuation) {
        this.this$0 = hashTagViewModel;
        this.$tabSort = string2;
        this.$page = n8;
        this.$currentSelectedTags = set;
        this.$isRefresh = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HashTagViewModel hashTagViewModel = this.this$0;
        String string2 = this.$tabSort;
        int n8 = this.$page;
        Set set = this.$currentSelectedTags;
        boolean bl = this.$isRefresh;
        object = new HashTagViewModel$loadHashTagList$1(hashTagViewModel, string2, n8, set, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HashTagViewModel$loadHashTagList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HashTagViewModel$loadHashTagList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Exception exception2;
        Object object3;
        Object object4;
        Object object5;
        boolean bl;
        Object object6;
        block9: {
            block8: {
                block7: {
                    object6 = IntrinsicsKt.f();
                    boolean bl2 = this.label;
                    bl = true;
                    if (bl2) {
                        if (bl2 != bl) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block7;
                    }
                    ResultKt.b(object);
                    try {
                        object = this.this$0;
                        object5 = this.$tabSort;
                        int n8 = this.$page;
                        object4 = this.$currentSelectedTags;
                        object = HashTagViewModel.c((HashTagViewModel)object, (String)object5, n8, (Set)object4);
                        if (object == null) break block8;
                        object5 = this.this$0;
                        object5 = HashTagViewModel.e((HashTagViewModel)object5);
                        object3 = a.a;
                        object3 = ((vg.a$a)object3).a();
                        this.label = bl;
                        if ((object = object5.a((String)object3, (RequestBody)object, this)) != object6) break block7;
                        return object6;
                    }
                    catch (Exception exception2) {}
                }
                object2 = object;
                object2 = (BaseDto)object;
                object3 = this.this$0;
                object4 = this.$tabSort;
                int n9 = this.$page;
                Set set = this.$currentSelectedTags;
                boolean bl3 = this.$isRefresh;
                HashTagViewModel.g((HashTagViewModel)object3, (String)object4, n9, set, bl3, (BaseDto)object2);
                return Unit.a;
                break block9;
            }
            HashTagViewModel hashTagViewModel = this.this$0;
            object4 = this.$tabSort;
            Set set = this.$currentSelectedTags;
            boolean bl4 = this.$isRefresh;
            String string2 = "Request body create failed";
            String string3 = "-1";
            HashTagViewModel.f(hashTagViewModel, (String)object4, set, bl4, string2, string3);
            return Unit.a;
        }
        exception2.printStackTrace();
        object6 = lg.a.a;
        object5 = exception2.getMessage();
        object3 = this.$tabSort;
        int n10 = this.$page;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("loadHashTagList exception: ");
        charSequence.append((String)object5);
        charSequence.append(", tabSort=");
        charSequence.append((String)object3);
        charSequence.append(", page=");
        charSequence.append(n10);
        object5 = charSequence.toString();
        object3 = "HashTagViewModel";
        ((a$a)object6).i((String)object3, (String)object5, bl);
        object4 = this.this$0;
        charSequence = this.$tabSort;
        Set set = this.$currentSelectedTags;
        boolean bl5 = this.$isRefresh;
        String string4 = exception2.getMessage();
        if (string4 == null) {
            string4 = "";
        }
        object2 = string4;
        String string5 = "-1";
        HashTagViewModel.f((HashTagViewModel)object4, (String)charSequence, set, bl5, string4, string5);
        return Unit.a;
    }
}

