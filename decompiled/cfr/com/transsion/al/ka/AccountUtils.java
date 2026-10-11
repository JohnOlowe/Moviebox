/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import com.transsion.al.R$string;
import com.transsion.al.ka.c;
import java.util.concurrent.TimeUnit;

public class AccountUtils {
    public static final String ACCOUNT_TYPE = "com.community.oneroom.accounttype";
    public static final String AUTHORITIES = "com.community.oneroom.account.sync";

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void autoSyncStart(Context object) {
        Throwable throwable2;
        Object object2;
        CharSequence charSequence;
        block3: {
            Account account;
            charSequence = AUTHORITIES;
            object2 = "account";
            try {
                object2 = ((Context)object).getSystemService((String)object2);
                object2 = (AccountManager)object2;
                object = ((Context)object).getResources();
                int n8 = R$string.app_name;
                object = ((Resources)object).getString(n8);
                String string2 = ACCOUNT_TYPE;
                account = new Account((String)object, string2);
                int n9 = 0;
                object = null;
                n9 = ((AccountManager)object2).addAccountExplicitly(account, null, null);
                if (n9 == 0) return;
                n9 = 1;
                ContentResolver.setIsSyncable(account, (String)charSequence, n9);
                ContentResolver.setSyncAutomatically(account, (String)charSequence, n9 != 0);
                ContentResolver.setMasterSyncAutomatically(n9 != 0);
                n9 = Build.VERSION.SDK_INT;
                int n10 = 24;
                if (n9 >= n10) {
                    object = new Bundle();
                    object2 = TimeUnit.MINUTES;
                    long l8 = 15;
                    l8 = ((TimeUnit)((Object)object2)).toSeconds(l8);
                    ContentResolver.addPeriodicSync(account, (String)charSequence, (Bundle)object, l8);
                    return;
                }
            }
            catch (Throwable throwable2) {
                break block3;
            }
            object = new Bundle();
            object2 = TimeUnit.MINUTES;
            long l9 = 60;
            l9 = ((TimeUnit)((Object)object2)).toSeconds(l9);
            ContentResolver.addPeriodicSync(account, (String)charSequence, (Bundle)object, l9);
            return;
        }
        charSequence = new StringBuilder();
        object2 = "autoSyncStart exception:";
        ((StringBuilder)charSequence).append((String)object2);
        String string3 = throwable2.getMessage();
        ((StringBuilder)charSequence).append(string3);
        string3 = ((StringBuilder)charSequence).toString();
        charSequence = "KaManager";
        c.b((String)charSequence, string3);
    }
}

