/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$string;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$a;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$b;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$c;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$d;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$e;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.home.fragment.hashtag.n;
import com.transsion.home.hashtag.HashTagViewModel;
import com.transsion.home.hashtag.model.HashTagTab;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import gl.p;
import hj.b;
import hj.i;
import j00.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

public final class UGCHashTagFragment
extends BaseFragment {
    public static final UGCHashTagFragment$a i;
    public static final int j;
    private UGCVideoHashTag a;
    private List b;
    private final Lazy c;
    private UGCHashTagFragment$b d;
    private String e;
    private String f;
    private int g;
    private boolean h;

    static {
        UGCHashTagFragment$a uGCHashTagFragment$a;
        i = uGCHashTagFragment$a = new UGCHashTagFragment$a(null);
        j = 8;
    }

    public UGCHashTagFragment() {
        Object object = Reflection.b(HashTagViewModel.class);
        UGCHashTagFragment$special$$inlined$activityViewModels$default$1 uGCHashTagFragment$special$$inlined$activityViewModels$default$1 = new UGCHashTagFragment$special$$inlined$activityViewModels$default$1(this);
        UGCHashTagFragment$special$$inlined$activityViewModels$default$2 uGCHashTagFragment$special$$inlined$activityViewModels$default$2 = new UGCHashTagFragment$special$$inlined$activityViewModels$default$2(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCHashTagFragment$special$$inlined$activityViewModels$default$1, uGCHashTagFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ void a0(UGCHashTagFragment uGCHashTagFragment) {
        UGCHashTagFragment.k0(uGCHashTagFragment);
    }

    public static final /* synthetic */ String b0(UGCHashTagFragment uGCHashTagFragment) {
        return uGCHashTagFragment.e;
    }

    public static final /* synthetic */ boolean c0(UGCHashTagFragment uGCHashTagFragment) {
        return uGCHashTagFragment.h;
    }

    public static final /* synthetic */ UGCVideoHashTag d0(UGCHashTagFragment uGCHashTagFragment) {
        return uGCHashTagFragment.a;
    }

    public static final /* synthetic */ String e0(UGCHashTagFragment uGCHashTagFragment) {
        return uGCHashTagFragment.f;
    }

    public static final /* synthetic */ HashTagViewModel f0(UGCHashTagFragment uGCHashTagFragment) {
        return uGCHashTagFragment.i0();
    }

    public static final /* synthetic */ void g0(UGCHashTagFragment uGCHashTagFragment, boolean bl) {
        uGCHashTagFragment.h = bl;
    }

    private final HashTagViewModel i0() {
        return (HashTagViewModel)this.c.getValue();
    }

    private final void j0(List object) {
        Object object2 = this.requireContext();
        CommonNavigator commonNavigator = new CommonNavigator((Context)object2);
        object2 = new UGCHashTagFragment$c((List)object, this);
        commonNavigator.setAdapter((a)object2);
        object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).c) != null) {
            ((MagicIndicator)object).setNavigator(commonNavigator);
        }
    }

    private static final void k0(UGCHashTagFragment object) {
        if ((object = (p)((BaseFragment)object).getMViewBinding()) != null && (object = ((p)object).c) != null) {
            ((MagicIndicator)object).onPageSelected(0);
        }
    }

    public p h0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = p.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void initView(View object, Bundle objectArray) {
        int n8;
        int n9;
        ArrayList<String> arrayList;
        int n10;
        int n11 = 1;
        Intrinsics.h(object, "view");
        object = this.getArguments();
        Object object2 = "hashtag";
        if (object != null) {
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            n10 = 0;
            object = null;
        }
        Object object3 = this.getArguments();
        Object object4 = "";
        if (object3 == null || (object3 = ((BaseBundle)object3).getString((String)((Object)(arrayList = "fromOptId")))) == null) {
            object3 = object4;
        }
        this.e = object3;
        object3 = this.getArguments();
        if (object3 != null) {
            arrayList = "UGCVideoId";
            object3 = ((BaseBundle)object3).getString((String)((Object)arrayList));
        } else {
            n9 = 0;
            object3 = null;
        }
        this.f = object3;
        object3 = this.getArguments();
        if (object3 != null) {
            arrayList = "tabId";
            n9 = ((BaseBundle)object3).getInt((String)((Object)arrayList), 0);
        } else {
            n9 = 0;
            object3 = null;
        }
        this.g = n9;
        if (object != null && (n9 = object.length()) != 0) {
            object = this.i0().y((String)object);
            this.a = object2 = (UGCVideoHashTag)((Pair)object).getFirst();
            this.b = object = (List)((Pair)object).getSecond();
        } else {
            object = this.getActivity();
            if (object == null || (object = ((Activity)object).getIntent()) == null || (object = ((Intent)object).getData()) == null || (object = ((Uri)object).getQueryParameter((String)object2)) == null) {
                object = this.getActivity();
                if (object != null && (object = ((Activity)object).getIntent()) != null) {
                    object = ((Intent)object).getStringExtra((String)object2);
                } else {
                    n10 = 0;
                    object = null;
                }
            }
            if (object != null && (n8 = object.length()) != 0) {
                object = this.i0().y((String)object);
                this.a = object2 = (UGCVideoHashTag)((Pair)object).getFirst();
                object = (List)((Pair)object).getSecond();
                this.b = object;
            } else {
                object = this.getArguments();
                if (object != null) {
                    object2 = "hash_tag";
                    object = (UGCVideoHashTag)((Bundle)object).getParcelable((String)object2);
                } else {
                    n10 = 0;
                    object = null;
                }
                this.a = object;
                object = this.getArguments();
                if (object != null) {
                    object2 = "hash_tags";
                    object = ((Bundle)object).getParcelableArrayList((String)object2);
                } else {
                    n10 = 0;
                    object = null;
                }
                this.b = object;
            }
        }
        object = this.getLogViewConfig();
        if (object != null && (object = ((b)object).g()) != null) {
            object2 = hj.i.a.i();
            ((HashMap)object).put("page_from", object2);
            object2 = "from_opt_id";
            object3 = this.e;
            ((HashMap)object).put(object2, object3);
        }
        object = lg.a.a;
        object2 = this.a;
        if (object2 != null) {
            object2 = ((UGCVideoHashTag)object2).getTitle();
        } else {
            n8 = 0;
            object2 = null;
        }
        object3 = this.b;
        if (object3 != null) {
            n9 = object3.size();
            object3 = n9;
        } else {
            n9 = 0;
            object3 = null;
        }
        arrayList = new ArrayList<String>();
        ((StringBuilder)((Object)arrayList)).append("initView: hashTag=");
        ((StringBuilder)((Object)arrayList)).append((String)object2);
        ((StringBuilder)((Object)arrayList)).append(", hashTags size=");
        ((StringBuilder)((Object)arrayList)).append(object3);
        String string2 = ((StringBuilder)((Object)arrayList)).toString();
        int n12 = 4;
        arrayList = object;
        a$a.f(object, "/home/hashtag", string2, false, n12, null);
        object2 = this.i0();
        object3 = this.a;
        arrayList = this.b;
        int n13 = this.g;
        string2 = this.f;
        ((HashTagViewModel)object2).r((UGCVideoHashTag)object3, arrayList, n13, string2);
        object2 = this.i0().m();
        n9 = object2.size();
        arrayList = new ArrayList<String>();
        ((StringBuilder)((Object)arrayList)).append("initView: filters size=");
        ((StringBuilder)((Object)arrayList)).append(n9);
        string2 = ((StringBuilder)((Object)arrayList)).toString();
        String string3 = "/home/hashtag";
        arrayList = object;
        a$a.f(object, string3, string2, false, n12, null);
        object = (p)this.getMViewBinding();
        if (object == null) return;
        object = ((p)object).d;
        if (object == null) {
            return;
        }
        object3 = new UGCHashTagFragment$d(this, (List)object2);
        ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object3);
        object3 = object2;
        object3 = (Iterable)object2;
        n13 = CollectionsKt.v((Iterable)object3, 10);
        arrayList = new ArrayList<String>(n13);
        object3 = object3.iterator();
        while ((n13 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
            string3 = ((HashTagTab)object3.next()).getName();
            arrayList.add(string3);
        }
        this.j0(arrayList);
        object3 = new UGCHashTagFragment$e((List)object2, this);
        ((ViewPager2)object).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object3);
        ((ViewPager2)object).setUserInputEnabled(n11 != 0);
        ((ViewPager2)object).setCurrentItem(0, false);
        object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).c) != null) {
            object2 = new n(this);
            ((View)object).post((Runnable)object2);
        }
        if ((object = this.a) != null && (object = ((UGCVideoHashTag)object).getTitle()) != null || (object = this.a) != null && (object = ((UGCVideoHashTag)object).getTag()) != null) {
            object4 = object;
        }
        if ((n10 = StringsKt.c0((CharSequence)object4, (CharSequence)(object = "#"), false, n8 = 2, null)) == 0) {
            n10 = R$string.ugc_hashtag_page_title;
            objectArray = new Object[n11];
            objectArray[0] = object4;
            object4 = this.getString(n10, objectArray);
            Intrinsics.e(object4);
        }
        object = this.d;
        if (object == null) return;
        object.l((String)object4);
    }

    public void lazyLoadData() {
    }

    public b newLogViewConfig() {
        b b9 = new b("/home/hashtag", false, 2, null);
        return b9;
    }

    public void onAttach(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super.onAttach((Context)object);
        object = this.getActivity();
        boolean bl = object instanceof UGCHashTagFragment$b;
        object = bl ? (UGCHashTagFragment$b)object : null;
        this.d = object;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        int n8 = 9;
        k.h(null, this, bl, null, n8, null);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public void onResume() {
        super.onResume();
        a$a a$a = lg.a.a;
        Object object = this.a;
        object = object != null ? ((UGCVideoHashTag)object).getTitle() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("resume hashtag: ");
        charSequence.append((String)object);
        charSequence = charSequence.toString();
        a$a.f(a$a, "/home/hashtag", (String)charSequence, false, 4, null);
    }
}

