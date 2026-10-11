package com.transsion.ad.web;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.R$anim;
import com.transsion.ad.R$id;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;
import ti.i;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/transsion/ad/web/AdWebActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "a", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdWebActivity extends AppCompatActivity {

    /* renamed from: a  reason: collision with root package name */
    public static final a f51798a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {

        /* renamed from: com.transsion.ad.web.AdWebActivity$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public /* synthetic */ class C0660a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f51799a;

            static {
                int[] iArr = new int[AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum.values().length];
                try {
                    iArr[AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum.OVERRIDE_PENDING_TRANSITION_1.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f51799a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(String str, AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum adOverridePendingTransitionEnum, String str2) {
            int i11;
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 != null) {
                Intent intent = new Intent(b11, AdWebActivity.class);
                intent.putExtra("url", str);
                intent.putExtra("web_activity_extra_log_tag_key", str2);
                intent.addFlags(ASTNode.DEOP);
                Utils.a().startActivity(intent);
                if (adOverridePendingTransitionEnum == null) {
                    i11 = -1;
                } else {
                    i11 = C0660a.f51799a[adOverridePendingTransitionEnum.ordinal()];
                }
                if (i11 == 1) {
                    b11.overridePendingTransition(R$anim.slide_in_from_top, R$anim.no_anim);
                }
            }
        }

        private a() {
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        ji.a c11 = ji.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        setContentView((View) c11.getRoot());
        AdWebFragment adWebFragment = new AdWebFragment();
        Bundle bundle2 = new Bundle();
        Intent intent = getIntent();
        String str3 = null;
        if (intent != null) {
            str = intent.getStringExtra("url");
        } else {
            str = null;
        }
        bundle2.putString("url", str);
        Intent intent2 = getIntent();
        if (intent2 != null) {
            str3 = intent2.getStringExtra("web_activity_extra_log_tag_key");
        }
        bundle2.putString("web_activity_extra_log_tag_key", str3);
        adWebFragment.setArguments(bundle2);
        i iVar = i.f63661a;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        i.b(iVar, supportFragmentManager, R$id.flContain, adWebFragment, false, (String) null, 24, (Object) null);
        oi.a aVar = oi.a.f62864a;
        Intent intent3 = getIntent();
        if (intent3 == null || (str2 = intent3.getStringExtra("web_activity_extra_log_tag_key")) == null) {
            str2 = "ad_";
        }
        oi.a.o(aVar, str2, "AdWebActivity --> onCreate() --> 内置WebView处理广告落地页", 0, false, 12, (Object) null);
    }
}
