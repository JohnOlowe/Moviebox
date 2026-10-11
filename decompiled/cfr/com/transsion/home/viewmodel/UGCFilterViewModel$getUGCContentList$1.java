/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.viewmodel.UGCFilterViewModel;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import vg.a;

final class UGCFilterViewModel$getUGCContentList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Integer $categoryLve2;
    final /* synthetic */ Integer $categoryLve3;
    final /* synthetic */ Integer $categoryLve4;
    final /* synthetic */ String $finallyCateGory;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $selectGrade;
    final /* synthetic */ String $sort;
    int label;
    final /* synthetic */ UGCFilterViewModel this$0;

    UGCFilterViewModel$getUGCContentList$1(String string2, int n8, String string3, Integer n9, Integer n10, Integer n11, boolean bl, UGCFilterViewModel uGCFilterViewModel, int n12, String string4, Continuation continuation) {
        this.$finallyCateGory = string2;
        this.$page = n8;
        this.$sort = string3;
        this.$categoryLve2 = n9;
        this.$categoryLve3 = n10;
        this.$categoryLve4 = n11;
        this.$isRefresh = bl;
        this.this$0 = uGCFilterViewModel;
        this.$perPage = n12;
        this.$selectGrade = string4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$finallyCateGory;
        int n8 = this.$page;
        String string3 = this.$sort;
        Integer n9 = this.$categoryLve2;
        Integer n10 = this.$categoryLve3;
        Integer n11 = this.$categoryLve4;
        boolean bl = this.$isRefresh;
        UGCFilterViewModel uGCFilterViewModel = this.this$0;
        int n12 = this.$perPage;
        String string4 = this.$selectGrade;
        object = new UGCFilterViewModel$getUGCContentList$1(string2, n8, string3, n9, n10, n11, bl, uGCFilterViewModel, n12, string4, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCFilterViewModel$getUGCContentList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCFilterViewModel$getUGCContentList$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        CharSequence charSequence;
        Object object6;
        String string3;
        String string4;
        UGCFilterViewModel$getUGCContentList$1 uGCFilterViewModel$getUGCContentList$1;
        block16: {
            boolean bl;
            Object object7;
            Object object8;
            int n8;
            int n9;
            Object object9;
            block15: {
                Integer n10;
                int n11;
                int n12;
                Object object10;
                uGCFilterViewModel$getUGCContentList$1 = this;
                object9 = IntrinsicsKt.f();
                n9 = this.label;
                string4 = ", page=";
                int n13 = 0;
                string3 = null;
                Object object11 = ", sort=";
                CharSequence charSequence2 = "UGCFilterViewModel";
                int n14 = 1;
                if (n9 != 0) {
                    if (n9 != n14) {
                        object9 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object9;
                    }
                    try {
                        ResultKt.b(object);
                        object6 = object;
                        string3 = charSequence2;
                        charSequence = object11;
                        break block15;
                    }
                    catch (Exception exception) {
                        string3 = charSequence2;
                        charSequence = object11;
                        break block16;
                    }
                }
                ResultKt.b(object);
                {
                    object6 = lg.a.a;
                    object5 = this.$finallyCateGory;
                    n8 = this.$page;
                    object4 = this.$sort;
                    object3 = this.$categoryLve2;
                    object8 = this.$categoryLve3;
                    object7 = this.$categoryLve4;
                    bl = this.$isRefresh;
                    charSequence = new StringBuilder();
                    object10 = "getUGCContentList: category=";
                    ((StringBuilder)charSequence).append((String)object10);
                    ((StringBuilder)charSequence).append((String)object5);
                    ((StringBuilder)charSequence).append(string4);
                    ((StringBuilder)charSequence).append(n8);
                    ((StringBuilder)charSequence).append((String)object11);
                    ((StringBuilder)charSequence).append((String)object4);
                    object5 = ", lv2=";
                    ((StringBuilder)charSequence).append((String)object5);
                    ((StringBuilder)charSequence).append(object3);
                    object5 = ", lv3=";
                    ((StringBuilder)charSequence).append((String)object5);
                    ((StringBuilder)charSequence).append(object8);
                    object5 = ", lv4=";
                    ((StringBuilder)charSequence).append((String)object5);
                    ((StringBuilder)charSequence).append(object7);
                    object5 = ", isRefresh=";
                    ((StringBuilder)charSequence).append((String)object5);
                    ((StringBuilder)charSequence).append(bl);
                    object5 = ((StringBuilder)charSequence).toString();
                    ((a$a)object6).c((String)charSequence2, (String)object5, false);
                    object6 = this.this$0;
                    object6 = UGCFilterViewModel.f((UGCFilterViewModel)object6);
                    object5 = a.a;
                    object5 = ((vg.a$a)object5).a();
                    object2 = this.$finallyCateGory;
                    n12 = this.$page;
                    n11 = this.$perPage;
                    object8 = this.$sort;
                    object7 = this.$categoryLve2;
                    n10 = this.$categoryLve3;
                    object10 = this.$categoryLve4;
                    charSequence = this.$selectGrade;
                    this.label = n13 = 1;
                    string3 = charSequence2;
                    charSequence2 = charSequence;
                    charSequence = object11;
                    object11 = this;
                }
                try {
                    object6 = object6.d((String)object5, (String)object2, n12, n11, (String)object8, (Integer)object7, n10, (Integer)object10, (String)charSequence2, this);
                    if (object6 == object9) {
                        return object9;
                    }
                }
                catch (Exception exception) {
                    break block16;
                }
            }
            object6 = (BaseDto)object6;
            object3 = object9 = ((BaseDto)object6).getData();
            object3 = (UGCContentList)object9;
            if (object3 != null) {
                object9 = ((UGCContentList)object3).getItems();
                if (object9 != null) {
                    object9 = (Iterable)object9;
                    object5 = new ArrayList();
                    object9 = object9.iterator();
                    while ((n8 = (int)(object9.hasNext() ? 1 : 0)) != 0) {
                        object4 = object2 = object9.next();
                        object4 = (UGCContent)object2;
                        object8 = ((UGCContent)object4).getTopicType();
                        boolean bl2 = Intrinsics.c(object8, object7 = "UGC_VIDEO");
                        if (!bl2 || (object4 = ((UGCContent)object4).getVideo()) == null) continue;
                        object5.add(object2);
                    }
                    object9 = CollectionsKt.U0((Collection)object5);
                } else {
                    object9 = null;
                }
                ((UGCContentList)object3).setItems((List)object9);
            }
            object5 = ((BaseDto)object6).getMsg();
            object2 = "";
            object4 = object5 == null ? object2 : object5;
            object5 = ((BaseDto)object6).getCode();
            object8 = object5 == null ? object2 : object5;
            object5 = ((BaseDto)object6).getReason();
            object7 = object5 == null ? object2 : object5;
            bl = uGCFilterViewModel$getUGCContentList$1.$isRefresh;
            object5 = object9;
            object2 = object4;
            object4 = object8;
            object8 = object7;
            object9 = new RefreshBaseDto((String)object2, (String)object4, object3, (String)object7, bl);
            object5 = uGCFilterViewModel$getUGCContentList$1.this$0;
            object5 = ((UGCFilterViewModel)object5).o();
            ((b0)object5).n(object9);
            object9 = lg.a.a;
            int n15 = uGCFilterViewModel$getUGCContentList$1.$page;
            object2 = uGCFilterViewModel$getUGCContentList$1.$sort;
            object6 = ((BaseDto)object6).getData();
            object6 = (UGCContentList)object6;
            if (object6 != null && (object6 = ((UGCContentList)object6).getItems()) != null) {
                n9 = object6.size();
            } else {
                n9 = 0;
                object6 = null;
            }
            object4 = new StringBuilder();
            object3 = "getUGCContentList success: page=";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(n15);
            ((StringBuilder)object4).append((String)charSequence);
            ((StringBuilder)object4).append((String)object2);
            object5 = ", size=";
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(n9);
            object6 = ((StringBuilder)object4).toString();
            n15 = 0;
            object5 = null;
            ((a$a)object9).c(string3, (String)object6, false);
            return Unit.a;
        }
        ((Throwable)((Object)string2)).printStackTrace();
        object6 = uGCFilterViewModel$getUGCContentList$1.this$0.o();
        object5 = null;
        ((b0)object6).n(null);
        object6 = lg.a.a;
        string2 = ((Throwable)((Object)string2)).getMessage();
        boolean bl = uGCFilterViewModel$getUGCContentList$1.$page;
        object2 = uGCFilterViewModel$getUGCContentList$1.$sort;
        object4 = new StringBuilder();
        object3 = "getUGCContentList error: ";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(string4);
        ((StringBuilder)object4).append(bl ? 1 : 0);
        ((StringBuilder)object4).append((String)charSequence);
        ((StringBuilder)object4).append((String)object2);
        string2 = ((StringBuilder)object4).toString();
        bl = true;
        ((a$a)object6).i(string3, string2, bl);
        return Unit.a;
    }
}

