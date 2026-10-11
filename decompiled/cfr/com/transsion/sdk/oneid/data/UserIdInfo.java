/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.Context;
import android.text.TextUtils;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import java.io.Serializable;
import n00.b;
import org.json.JSONObject;

public class UserIdInfo
extends OneBaseInfo
implements Serializable {
    public String account_id;
    public String account_type;
    public String tripartite_id;
    public String tripartite_type;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public UserIdInfo(Context object) {
        Object object2 = "";
        this.account_id = object2;
        this.account_type = object2;
        this.tripartite_id = object2;
        this.tripartite_type = object2;
        try {
            object = b.b((Context)object);
            object2 = "user_id";
            object = ((b)object).f((String)object2);
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            if (bl) return;
            object2 = new JSONObject((String)object);
            object = "account_type";
            this.account_type = object = ((JSONObject)object2).optString((String)object);
            object = "account_id";
            this.account_id = object = ((JSONObject)object2).optString((String)object);
            object = "tripartite_type";
            this.tripartite_type = object = ((JSONObject)object2).optString((String)object);
            object = "tripartite_id";
            this.tripartite_id = object = ((JSONObject)object2).optString((String)object);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void setAccount(String string2, String string3) {
        this.account_type = string2;
        this.account_id = string3;
    }

    public void setAccount_id(String string2) {
        this.account_id = string2;
    }

    public void setAccount_type(String string2) {
        this.account_type = string2;
    }

    public void setTripartite(String string2, String string3) {
        this.tripartite_type = string2;
        this.tripartite_id = string3;
    }

    public void setTripartite_id(String string2) {
        this.tripartite_id = string2;
    }

    public void setTripartite_type(String string2) {
        this.tripartite_type = string2;
    }
}

