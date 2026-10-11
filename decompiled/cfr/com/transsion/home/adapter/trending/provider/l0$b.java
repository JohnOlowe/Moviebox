/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Subject;
import hj.i;
import java.util.HashMap;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import lg.a$a;
import rl.j;
import sj.a;

public final class l0$b
implements a {
    final /* synthetic */ NewStyleRankContentAdapter a;
    final /* synthetic */ l0 b;
    final /* synthetic */ OperateItem c;
    final /* synthetic */ j d;

    l0$b(NewStyleRankContentAdapter newStyleRankContentAdapter, l0 l02, OperateItem operateItem, j j8) {
        this.a = newStyleRankContentAdapter;
        this.b = l02;
        this.c = operateItem;
        this.d = j8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Throwable throwable2;
        block7: {
            Object object2;
            block4: {
                int n9;
                HashMap hashMap;
                Object object3;
                l0 l02;
                block6: {
                    Object object4;
                    Object object5;
                    Object object6;
                    block5: {
                        object = this.a;
                        l02 = this.b;
                        object6 = this.c;
                        object5 = this.d;
                        try {
                            Object object7 = Result.Companion;
                            object4 = lg.a.a;
                            String string2 = "StateAwareRankListProvider";
                            object7 = new StringBuilder();
                            String[] stringArray = "content item exposure, position:";
                            ((StringBuilder)object7).append((String)stringArray);
                            ((StringBuilder)object7).append(n8);
                            stringArray = ", duration:";
                            ((StringBuilder)object7).append((String)stringArray);
                            ((StringBuilder)object7).append(l8);
                            object3 = ((StringBuilder)object7).toString();
                            stringArray = new String[]{object3};
                            int n10 = 4;
                            a$a.r((a$a)object4, string2, stringArray, false, n10, null);
                            object3 = ((BaseQuickAdapter)object).f0(n8);
                            object3 = (Subject)object3;
                            if (object3 == null) break block4;
                            hashMap = l0.B(l02, (OperateItem)object6);
                            n9 = ((BaseQuickAdapter)object).getItemViewType(n8);
                            int n11 = 100;
                            object4 = "sequence";
                            if (n9 != n11) break block5;
                            object2 = String.valueOf(n8);
                            hashMap.put(object4, object2);
                            object2 = "deepkLink";
                            object3 = l0.C(l02, (OperateItem)object6, (j)object5);
                            hashMap.put(object2, object3);
                            object2 = "module_name";
                            object3 = "more";
                            hashMap.put(object2, object3);
                            break block6;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                    }
                    object = "subject_id";
                    object6 = ((Subject)object3).getSubjectId();
                    object5 = "";
                    if (object6 == null) {
                        object6 = object5;
                    }
                    hashMap.put(object, object6);
                    object2 = String.valueOf(n8);
                    hashMap.put(object4, object2);
                    object2 = "subject_type";
                    object = ((Subject)object3).getSubjectType();
                    if (object != null && (object = ((Integer)object).toString()) != null) {
                        object5 = object;
                    }
                    hashMap.put(object2, object5);
                    object2 = "has_resource";
                    object3 = ((Subject)object3).getHasResource();
                    object3 = String.valueOf(object3);
                    hashMap.put(object2, object3);
                }
                object2 = i.a;
                object3 = SubTabFragment.u;
                n9 = l0.D(l02);
                object3 = ((SubTabFragment$a)object3).a(n9);
                ((i)object2).D((String)object3, hashMap);
            }
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object8 = ResultKt.a(throwable2);
        Result.constructor-impl(object8);
    }
}

