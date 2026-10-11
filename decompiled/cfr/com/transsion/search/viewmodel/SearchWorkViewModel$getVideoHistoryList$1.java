/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.b0;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.search.viewmodel.SearchWorkViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SearchWorkViewModel$getVideoHistoryList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefreshAll;
    int label;
    final /* synthetic */ SearchWorkViewModel this$0;

    SearchWorkViewModel$getVideoHistoryList$1(boolean bl, SearchWorkViewModel searchWorkViewModel, Continuation continuation) {
        this.$isRefreshAll = bl;
        this.this$0 = searchWorkViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefreshAll;
        SearchWorkViewModel searchWorkViewModel = this.this$0;
        object = new SearchWorkViewModel$getVideoHistoryList$1(bl, searchWorkViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchWorkViewModel$getVideoHistoryList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchWorkViewModel$getVideoHistoryList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        ArrayList<StringBuilder> arrayList;
        Object object2 = IntrinsicsKt.f();
        int n9 = this.label;
        boolean bl = false;
        StringBuilder stringBuilder = null;
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            boolean bl2 = this.$isRefreshAll;
            if (bl2) {
                this.this$0.m(0);
                SearchWorkViewModel.f(this.this$0, n10 != 0);
                object = SearchWorkViewModel.c(this.this$0);
                object.clear();
            }
            object = SearchWorkViewModel.e(this.this$0);
            arrayList = this.this$0;
            n9 = ((SearchWorkViewModel)((Object)arrayList)).i();
            SearchWorkViewModel searchWorkViewModel = this.this$0;
            int n11 = SearchWorkViewModel.d(searchWorkViewModel);
            this.label = n10;
            if ((object = object.d(n9, n11, this)) == object2) {
                return object2;
            }
        }
        object2 = object = (List)object;
        object2 = (Collection)object;
        if (object2 == null || (n8 = object2.isEmpty()) != 0 || (n8 = object.size()) < (n9 = SearchWorkViewModel.d((SearchWorkViewModel)((Object)(arrayList = this.this$0))))) {
            object2 = this.this$0;
            SearchWorkViewModel.f((SearchWorkViewModel)object2, false);
        }
        n8 = 0;
        object2 = null;
        if (object != null) {
            object = (Iterable)object;
            arrayList = new ArrayList<StringBuilder>();
            object = object.iterator();
            while (bl = object.hasNext()) {
                StringBuilder stringBuilder2 = stringBuilder = object.next();
                String string2 = ((VideoDetailPlayBean)((Object)stringBuilder)).getId();
                n10 = TextUtils.isDigitsOnly(string2) ? 1 : 0;
                if (n10 == 0) continue;
                arrayList.add(stringBuilder);
            }
        } else {
            n9 = 0;
            arrayList = null;
        }
        if (arrayList != null) {
            int n12 = arrayList.size();
            object2 = Boxing.d(n12);
        }
        boolean bl3 = this.this$0.g();
        stringBuilder = new StringBuilder();
        String string3 = "\u83b7\u53d6\u89c6\u9891\u64ad\u653e\u8bb0\u5f55 \u6570\u91cf\uff1a ";
        stringBuilder.append(string3);
        stringBuilder.append(object2);
        stringBuilder.append("\uff0chasMore:");
        stringBuilder.append(bl3);
        object = stringBuilder.toString();
        object2 = "SearchWork";
        Log.e((String)object2, (String)object);
        if (arrayList == null) {
            return Unit.a;
        }
        SearchWorkViewModel.c(this.this$0).addAll(arrayList);
        object = this.this$0;
        n8 = ((SearchWorkViewModel)object).i();
        n9 = arrayList.size();
        ((SearchWorkViewModel)object).m(n8 += n9);
        object = this.this$0.h();
        object2 = CollectionsKt.U0(SearchWorkViewModel.c(this.this$0));
        ((b0)object).n(object2);
        return Unit.a;
    }
}

