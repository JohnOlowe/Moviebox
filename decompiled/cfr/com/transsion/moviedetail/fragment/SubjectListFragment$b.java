/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetail.adapter.j;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.helper.a;
import java.util.HashSet;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

public final class SubjectListFragment$b
implements sj.a {
    final /* synthetic */ SubjectListFragment a;

    SubjectListFragment$b(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View view) {
        Throwable throwable2;
        block7: {
            Object object;
            block4: {
                boolean bl;
                Object object2;
                Object object3;
                Object object4;
                block5: {
                    block6: {
                        object = this.a;
                        try {
                            object4 = Result.Companion;
                            object4 = SubjectListFragment.access$getMAdapter$p((SubjectListFragment)object);
                            if (object4 == null) break block4;
                            object3 = object4 = ((BaseQuickAdapter)object4).getItem(n8);
                            object3 = (PostSubjectItem)object4;
                            if (object3 == null) break block4;
                            object4 = "";
                            object2 = SubjectListFragment.access$getMAdapter$p((SubjectListFragment)object);
                            if (object2 == null) break block5;
                            object4 = SubjectListFragment.access$getMAdapter$p((SubjectListFragment)object);
                            if (object4 == null || (object4 = ((j)object4).S1()) == null || (object4 = ((AbsSubjectListViewModel)object4).A()) == null) break block6;
                            object4 = ((Enum)object4).name();
                            break block5;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                    }
                    bl = false;
                    object4 = null;
                }
                Object object5 = object4;
                object4 = SubjectListFragment.access$getMExposureList((SubjectListFragment)object);
                bl = CollectionsKt.b0((Iterable)object4, object2 = ((PostSubjectItem)object3).getPostId());
                if (!bl) {
                    object4 = ((PostSubjectItem)object3).getPostId();
                    if (object4 != null) {
                        object2 = SubjectListFragment.access$getMExposureList((SubjectListFragment)object);
                        ((HashSet)object2).add(object4);
                    }
                    object2 = com.transsion.postdetail.helper.a.a;
                    String string2 = SubjectListFragment.access$pageName((SubjectListFragment)object);
                    String string3 = SubjectListFragment.access$subpageName((SubjectListFragment)object);
                    int n9 = 64;
                    com.transsion.postdetail.helper.a.x((a)object2, (String)object5, string2, string3, n8, l8, (PostSubjectItem)object3, null, n9, null);
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }
}

