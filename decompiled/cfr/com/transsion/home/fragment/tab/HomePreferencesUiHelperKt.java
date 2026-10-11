/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesRefreshType;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$a;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$applyHomePreferencesInsertToList$$inlined$sortedBy$1;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$applyPreferencesInsertWithBlocksForUgc$$inlined$sortedBy$1;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$b;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$observeHomePreferencesInsertInstructions$lambda$12$$inlined$sortedBy$1;
import com.transsion.home.fragment.tab.b;
import com.transsion.home.fragment.tab.c;
import com.transsion.home.fragment.tab.d;
import com.transsion.home.fragment.tab.e;
import com.transsion.home.fragment.tab.f;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.moviedetailapi.bean.PostItemType;
import el.a;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Function;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt;
import lg.a$a;

public abstract class HomePreferencesUiHelperKt {
    public static /* synthetic */ Unit a(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2, BaseProviderMultiAdapter baseProviderMultiAdapter, HomePreferencesConfig homePreferencesConfig) {
        return HomePreferencesUiHelperKt.l(homePreferencesViewModel, n8, string2, baseProviderMultiAdapter, homePreferencesConfig);
    }

    public static /* synthetic */ Unit b(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2, HomePreferencesConfig homePreferencesConfig) {
        return HomePreferencesUiHelperKt.m(homePreferencesViewModel, n8, string2, homePreferencesConfig);
    }

    public static /* synthetic */ Unit c(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2, HomePreferencesConfig homePreferencesConfig, List list2, String string3) {
        return HomePreferencesUiHelperKt.k(homePreferencesViewModel, n8, string2, homePreferencesConfig, list2, string3);
    }

    public static /* synthetic */ Unit d(BaseHomeSubFragment baseHomeSubFragment, BaseProviderMultiAdapter baseProviderMultiAdapter, Pair pair) {
        return HomePreferencesUiHelperKt.p(baseHomeSubFragment, baseProviderMultiAdapter, pair);
    }

    public static /* synthetic */ Unit e(BaseHomeSubFragment baseHomeSubFragment, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, Ref$IntRef ref$IntRef, Function0 function0, Pair pair) {
        return HomePreferencesUiHelperKt.i(baseHomeSubFragment, ref$BooleanRef, ref$ObjectRef, ref$IntRef, function0, pair);
    }

    public static final void f(String string2, HomePreferencesViewModel homePreferencesViewModel, List list2) {
        Iterator iterator = string2;
        Object object = homePreferencesViewModel;
        List list3 = list2;
        Intrinsics.h(homePreferencesViewModel, "viewModel");
        String string3 = "baseList";
        Intrinsics.h(list2, string3);
        if (string2 == null) {
            return;
        }
        int n8 = list2.isEmpty();
        if (n8 != 0) {
            return;
        }
        homePreferencesViewModel.E(string2, list2);
        iterator = homePreferencesViewModel.t(string2, list2);
        boolean bl = iterator.isEmpty();
        if (bl) {
            return;
        }
        iterator = (Iterable)((Object)iterator);
        object = new HomePreferencesUiHelperKt$applyHomePreferencesInsertToList$$inlined$sortedBy$1();
        iterator = ((Iterable)CollectionsKt.I0((Iterable)((Object)iterator), (Comparator)object)).iterator();
        while (bl = iterator.hasNext()) {
            object = (a)iterator.next();
            n8 = ((a)object).b();
            int n9 = list2.size();
            n8 = RangesKt.m(n8, 0, n9);
            String string4 = PostItemType.PREFERENCES.getValue();
            int n10 = 0x7FFFFFFD;
            n9 = 0;
            OperateItem operateItem = new OperateItem(null, string4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n10, null);
            object = ((a)object).a();
            operateItem.setHomePreferencesConfig((HomePreferencesConfig)object);
            object = Unit.a;
            list3.add(n8, operateItem);
        }
    }

    public static final void g(List list2, List list3, List list4) {
        List list5 = list2;
        List list6 = list3;
        Object object = list4;
        Intrinsics.h(list2, "data");
        Intrinsics.h(list3, "blockList");
        Object object2 = "instructions";
        Intrinsics.h(list4, (String)object2);
        boolean bl = list2.isEmpty();
        if (!(bl || (bl = list3.isEmpty()) || (bl = list4.isEmpty()))) {
            boolean bl2;
            int n8;
            Object object3;
            Object object4;
            Object object5;
            int n9;
            object2 = list2;
            object2 = CollectionsKt.U0(list2);
            LinkedHashSet<Object> linkedHashSet = new LinkedHashSet<Object>();
            Object object6 = list2;
            object6 = ((Iterable)list2).iterator();
            while ((n9 = object6.hasNext()) != 0) {
                object5 = (OperateItem)object6.next();
                object4 = ((OperateItem)object5).getType();
                n8 = Intrinsics.c(object4, object3 = PostItemType.PREFERENCES.getValue());
                if (n8 == 0 || (object5 = ((OperateItem)object5).getHomePreferencesConfig()) == null || (object5 = ((HomePreferencesConfig)object5).getLabelId()) == null) continue;
                linkedHashSet.add(object5);
            }
            object = (Iterable)object;
            object6 = new HomePreferencesUiHelperKt$applyPreferencesInsertWithBlocksForUgc$$inlined$sortedBy$1();
            object = ((Iterable)CollectionsKt.I0((Iterable)object, (Comparator)object6)).iterator();
            while (bl2 = object.hasNext()) {
                Object object7;
                String string2;
                Object object8;
                object6 = (a)object.next();
                n9 = ((a)object6).b();
                n8 = 2;
                int n10 = list3.size();
                n9 = RangesKt.m(n9, n8, n10);
                object4 = ((a)object6).a();
                object3 = ((HomePreferencesConfig)object4).getLabelId();
                n10 = linkedHashSet.contains(object3) ? 1 : 0;
                if (n10 != 0) continue;
                n10 = list3.size();
                int n11 = 0;
                if (n9 >= n10) {
                    n9 = object2.size();
                } else {
                    boolean bl3;
                    int n12;
                    object5 = (OperateItem)list6.get(n9);
                    object3 = ((OperateItem)object5).getType();
                    object8 = PostItemType.UGC_PORTRAIT_GRID.getValue();
                    n10 = Intrinsics.c(object3, object8) ? 1 : 0;
                    int n13 = -1;
                    if (n10 != 0) {
                        block18: {
                            object3 = object2.iterator();
                            n12 = 0;
                            string2 = null;
                            while (bl3 = object3.hasNext()) {
                                object7 = (OperateItem)object3.next();
                                if (object7 == object5) {
                                    n9 = n12;
                                    break block18;
                                }
                                ++n12;
                            }
                            n9 = n13;
                        }
                        if (n9 < 0) {
                            n9 = object2.size();
                        }
                    } else {
                        block19: {
                            object3 = ((OperateItem)object5).getOriginalOperateItem();
                            string2 = ((OperateItem)object5).getType();
                            n12 = Intrinsics.c(string2, object7 = PostItemType.FEEDS_TITLE.getValue());
                            if (n12 != 0) {
                                n9 = object2.indexOf(object5);
                            } else if (object3 != null) {
                                object5 = object2.iterator();
                                n12 = 0;
                                string2 = null;
                                while (bl3 = object5.hasNext()) {
                                    object7 = ((OperateItem)object5.next()).getOriginalOperateItem();
                                    if (object7 == object3) {
                                        n9 = n12;
                                        break block19;
                                    }
                                    ++n12;
                                }
                                n9 = n13;
                            } else {
                                n9 = object2.indexOf(object5);
                            }
                        }
                        if (n9 < 0) {
                            n9 = object2.size();
                        }
                    }
                }
                if ((n9 += -1) >= 0) {
                    n11 = n9;
                }
                object8 = lg.a.a;
                object5 = new StringBuilder();
                ((StringBuilder)object5).append("applyPreferencesInsertWithBlocksForUgc, \u63d2\u5165\u8fd0\u8425\u4f4d targetPos:");
                ((StringBuilder)object5).append(n11);
                object7 = ((StringBuilder)object5).toString();
                int n14 = 4;
                string2 = "HomePreferences";
                a$a.f((a$a)object8, string2, (String)object7, false, n14, null);
                object3 = PostItemType.PREFERENCES;
                String string3 = ((PostItemType)((Object)object3)).getValue();
                int n15 = 0x7FFFFFFD;
                object5 = new OperateItem(null, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n15, null);
                object6 = ((a)object6).a();
                ((OperateItem)object5).setHomePreferencesConfig((HomePreferencesConfig)object6);
                object6 = Unit.a;
                object2.add(n11, object5);
                object6 = ((HomePreferencesConfig)object4).getLabelId();
                linkedHashSet.add(object6);
            }
            list2.clear();
            object2 = (Collection)object2;
            list5.addAll(object2);
        }
    }

    public static final void h(BaseHomeSubFragment baseHomeSubFragment, RecyclerView recyclerView, RecyclerView$m recyclerView$m, HomePreferencesViewModel homePreferencesViewModel, Function0 function0) {
        f f9;
        Intrinsics.h(baseHomeSubFragment, "<this>");
        Intrinsics.h(recyclerView, "recyclerView");
        Intrinsics.h(recyclerView$m, "layoutManager");
        Intrinsics.h(homePreferencesViewModel, "viewModel");
        Intrinsics.h(function0, "currentListSize");
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1 >>> 1;
        Object object = homePreferencesViewModel.v();
        u u8 = baseHomeSubFragment.getViewLifecycleOwner();
        Object object2 = f9;
        f9 = new f(baseHomeSubFragment, ref$BooleanRef, ref$ObjectRef, ref$IntRef, function0);
        object2 = new HomePreferencesUiHelperKt$b(f9);
        ((LiveData)object).j(u8, (c0)object2);
        object2 = object;
        object = new HomePreferencesUiHelperKt$a(ref$BooleanRef, recyclerView$m, ref$ObjectRef, baseHomeSubFragment, homePreferencesViewModel, ref$IntRef);
        recyclerView.addOnScrollListener((RecyclerView$r)object);
    }

    private static final Unit i(BaseHomeSubFragment object, Ref$BooleanRef object2, Ref$ObjectRef ref$ObjectRef, Ref$IntRef ref$IntRef, Function0 function0, Pair object3) {
        String string2 = (String)((Pair)object3).component1();
        object3 = (HomePreferencesConfig)((Pair)object3).component2();
        int n8 = Intrinsics.c(string2, object = ((BaseHomeSubFragment)object).d0());
        if (n8 == 0) {
            return Unit.a;
        }
        n8 = ((Ref$BooleanRef)object2).element;
        if (n8 == 0 && (object = ref$ObjectRef.element) == null) {
            object = ((HomePreferencesConfig)object3).getRefreshType();
            object2 = HomePreferencesRefreshType.NO_REFRESH.getValue();
            n8 = Intrinsics.c(object, object2);
            object2 = null;
            if (n8 != 0) {
                ref$ObjectRef.element = object3;
                object = ((HomePreferencesConfig)object3).getPos();
                if (object != null) {
                    n8 = (Integer)object;
                } else {
                    object = (Number)function0.invoke();
                    n8 = ((Number)object).intValue();
                }
                int n9 = ((Number)function0.invoke()).intValue();
                ref$IntRef.element = n8 = RangesKt.m(n8, 0, n9);
                return Unit.a;
            }
            ref$ObjectRef.element = object3;
            object = ((HomePreferencesConfig)object3).getPos();
            if (object != null) {
                n8 = (Integer)object;
            } else {
                object = (Number)function0.invoke();
                n8 = ((Number)object).intValue();
            }
            int n10 = ((Number)function0.invoke()).intValue();
            ref$IntRef.element = n8 = RangesKt.m(n8, 0, n10);
            return Unit.a;
        }
        return Unit.a;
    }

    public static final void j(com.transsion.home.adapter.trending.provider.e e9, HomePreferencesViewModel homePreferencesViewModel, BaseProviderMultiAdapter object, int n8, String string2) {
        Intrinsics.h(e9, "provider");
        Intrinsics.h(homePreferencesViewModel, "viewModel");
        Intrinsics.h(object, "adapter");
        Intrinsics.h(string2, "tabCode");
        Function function = new b(homePreferencesViewModel, n8, string2);
        e9.L((Function3)function);
        function = new c(homePreferencesViewModel, n8, string2, (BaseProviderMultiAdapter)object);
        e9.J((Function1)function);
        object = new d(homePreferencesViewModel, n8, string2);
        e9.K((Function1)object);
    }

    private static final Unit k(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2, HomePreferencesConfig homePreferencesConfig, List list2, String string3) {
        Intrinsics.h(homePreferencesConfig, "config");
        Intrinsics.h(list2, "selectOptions");
        Intrinsics.h(string3, "scene");
        homePreferencesViewModel.M(homePreferencesConfig, list2, string3);
        rl.c.a.r(n8, string2, homePreferencesConfig, list2);
        return Unit.a;
    }

    private static final Unit l(HomePreferencesViewModel object, int n8, String object2, BaseProviderMultiAdapter baseProviderMultiAdapter, HomePreferencesConfig homePreferencesConfig) {
        block6: {
            boolean bl;
            String string2 = "config";
            Intrinsics.h(homePreferencesConfig, string2);
            ((HomePreferencesViewModel)object).C(homePreferencesConfig);
            rl.c.a.p(n8, (String)object2, homePreferencesConfig);
            object = baseProviderMultiAdapter.getData().iterator();
            n8 = 0;
            while (bl = object.hasNext()) {
                String string3;
                object2 = (OperateItem)object.next();
                string2 = ((OperateItem)object2).getType();
                boolean bl2 = Intrinsics.c(string2, string3 = PostItemType.PREFERENCES.getValue());
                if (bl2) {
                    if ((object2 = ((OperateItem)object2).getHomePreferencesConfig()) != null) {
                        object2 = ((HomePreferencesConfig)object2).getLabelId();
                    } else {
                        bl = false;
                        object2 = null;
                    }
                    string2 = homePreferencesConfig.getLabelId();
                    bl = Intrinsics.c(object2, string2);
                    if (bl) break block6;
                }
                ++n8;
            }
            n8 = -1;
        }
        if (n8 >= 0) {
            baseProviderMultiAdapter.C0(n8);
        }
        return Unit.a;
    }

    private static final Unit m(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2, HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, "config");
        homePreferencesViewModel.D(homePreferencesConfig);
        rl.c.a.q(n8, string2, homePreferencesConfig);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final List n(List list2) {
        LinkedHashSet<OperateItem> linkedHashSet = "flatList";
        Intrinsics.h(list2, (String)((Object)linkedHashSet));
        boolean bl = list2.isEmpty();
        if (bl) {
            return CollectionsKt.l();
        }
        linkedHashSet = new LinkedHashSet<OperateItem>();
        ArrayList<OperateItem> arrayList = new ArrayList<OperateItem>();
        int n8 = 0;
        while (true) {
            block10: {
                int n9;
                Object object;
                OperateItem operateItem;
                block11: {
                    OperateItem operateItem2;
                    Object object2;
                    block12: {
                        boolean bl2;
                        block9: {
                            OperateItem operateItem3;
                            Object object3;
                            int n10;
                            if (n8 >= (n10 = list2.size())) {
                                return arrayList;
                            }
                            operateItem = (OperateItem)list2.get(n8);
                            object = operateItem.getType();
                            n9 = Intrinsics.c(object, object3 = PostItemType.TRENDING_MARGIN.getValue());
                            if (n9 != 0) break block10;
                            object = operateItem.getType();
                            n9 = Intrinsics.c(object, object3 = PostItemType.FEEDS_TITLE.getValue());
                            if (n9 == 0) break block11;
                            n9 = n8 + 1;
                            int n11 = list2.size();
                            object3 = ((Iterable)list2.subList(n9, n11)).iterator();
                            do {
                                bl2 = object3.hasNext();
                                operateItem2 = null;
                                if (!bl2) break block9;
                                object2 = object3.next();
                                Object e9 = object2;
                            } while ((operateItem3 = ((OperateItem)object2).getOriginalOperateItem()) == null);
                            break block12;
                        }
                        bl2 = false;
                        object2 = null;
                    }
                    object2 = (OperateItem)object2;
                    if (object2 != null) {
                        operateItem2 = ((OperateItem)object2).getOriginalOperateItem();
                    }
                    if (operateItem2 != null) {
                        n8 = ((AbstractCollection)linkedHashSet).add(operateItem2) ? 1 : 0;
                        if (n8 != 0) {
                            arrayList.add(operateItem);
                        }
                        n8 = n9;
                        continue;
                    }
                }
                if ((object = operateItem.getOriginalOperateItem()) == null) {
                    object = operateItem;
                }
                if ((n9 = (int)(((AbstractCollection)linkedHashSet).add((OperateItem)object) ? 1 : 0)) != 0) {
                    arrayList.add(operateItem);
                }
            }
            ++n8;
        }
    }

    public static final void o(BaseHomeSubFragment object, HomePreferencesViewModel object2, BaseProviderMultiAdapter baseProviderMultiAdapter) {
        Intrinsics.h(object, "fragment");
        Intrinsics.h(object2, "viewModel");
        Intrinsics.h(baseProviderMultiAdapter, "adapter");
        object2 = ((HomePreferencesViewModel)object2).u();
        u u8 = ((Fragment)object).getViewLifecycleOwner();
        e e9 = new e((BaseHomeSubFragment)object, baseProviderMultiAdapter);
        object = new HomePreferencesUiHelperKt$b(e9);
        ((LiveData)object2).j(u8, (c0)object);
    }

    private static final Unit p(BaseHomeSubFragment baseHomeSubFragment, BaseProviderMultiAdapter baseProviderMultiAdapter, Pair pair) {
        Collection collection = (String)pair.component1();
        Object object = (List)pair.component2();
        Object object2 = baseHomeSubFragment.d0();
        boolean bl = Intrinsics.c(collection, object2);
        if (bl) {
            collection = object;
            collection = (Collection)object;
            if (collection != null && !(bl = collection.isEmpty())) {
                int n8;
                Object object3;
                Object object4;
                Object object5;
                boolean bl2;
                collection = baseProviderMultiAdapter.getData();
                object2 = new ArrayList();
                collection = collection.iterator();
                while (bl2 = collection.hasNext()) {
                    object5 = collection.next();
                    object4 = object5;
                    object4 = ((OperateItem)object5).getType();
                    n8 = Intrinsics.c(object4, object3 = PostItemType.PREFERENCES.getValue());
                    if (n8 == 0) continue;
                    object2.add(object5);
                }
                collection = new ArrayList();
                object2 = object2.iterator();
                while (bl2 = object2.hasNext()) {
                    object5 = ((OperateItem)object2.next()).getHomePreferencesConfig();
                    if (object5 != null) {
                        object5 = ((HomePreferencesConfig)object5).getLabelId();
                    } else {
                        bl2 = false;
                        object5 = null;
                    }
                    if (object5 == null) continue;
                    collection.add(object5);
                }
                collection = CollectionsKt.P0(collection);
                object = (Iterable)object;
                object2 = new HomePreferencesUiHelperKt$observeHomePreferencesInsertInstructions$lambda$12$$inlined$sortedBy$1();
                object = ((Iterable)CollectionsKt.I0((Iterable)object, (Comparator)object2)).iterator();
                int n9 = 0;
                object2 = null;
                while (bl2 = object.hasNext()) {
                    object5 = (a)object.next();
                    object4 = ((a)object5).a().getLabelId();
                    int n10 = ((HashSet)collection).contains(object4);
                    if (n10 == 0) {
                        ((HashSet)collection).add(object4);
                        n8 = ((a)object5).b() + -1 + n9;
                        n10 = baseProviderMultiAdapter.getData().size();
                        n8 = RangesKt.m(n8, 4, n10);
                        String string2 = PostItemType.PREFERENCES.getValue();
                        int n11 = 0x7FFFFFFD;
                        object3 = new OperateItem(null, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n11, null);
                        object5 = ((a)object5).a();
                        ((OperateItem)object3).setHomePreferencesConfig((HomePreferencesConfig)object5);
                        object5 = Unit.a;
                        object5 = baseProviderMultiAdapter;
                        baseProviderMultiAdapter.n(n8, object3);
                        ++n9;
                        continue;
                    }
                    object5 = baseProviderMultiAdapter;
                }
                return Unit.a;
            }
        }
        return Unit.a;
    }
}

