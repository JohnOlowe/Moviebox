.class public final Lcom/transsion/member/premium/PremiumProvider$b;
.super Lsg/a;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/member/premium/PremiumProvider;->g(Lzm/j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:Lzm/j;

.field final synthetic e:Lcom/transsion/member/premium/PremiumProvider;


# direct methods
.method constructor <init>(Lzm/j;Lcom/transsion/member/premium/PremiumProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/member/premium/PremiumProvider$b;->d:Lzm/j;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/member/premium/PremiumProvider$b;->e:Lcom/transsion/member/premium/PremiumProvider;

    .line 4
    .line 5
    invoke-direct {p0}, Lsg/a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Fetch member detail failed "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, ", "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v4, 0x4

    .line 29
    const/4 v5, 0x0

    .line 30
    const-string v1, "premium_api"

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static/range {v0 .. v5}, Llg/a$a;->l(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/transsion/member/premium/PremiumProvider$b;->d:Lzm/j;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-interface {v0, p1, p2}, Lzm/j;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/transsion/memberapi/MemberDetail;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/transsion/member/premium/PremiumProvider$b;->e(Lcom/transsion/memberapi/MemberDetail;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Lcom/transsion/memberapi/MemberDetail;)V
    .locals 14

    .line 1
    invoke-super {p0, p1}, Lsg/a;->c(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_3

    .line 5
    .line 6
    iget-object v0, p0, Lcom/transsion/member/premium/PremiumProvider$b;->e:Lcom/transsion/member/premium/PremiumProvider;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/transsion/member/premium/PremiumProvider;->D(Lcom/transsion/member/premium/PremiumProvider;Lcom/transsion/memberapi/MemberDetail;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/transsion/member/c0;->a:Lcom/transsion/member/c0;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/transsion/member/c0;->b()Lcom/tencent/mmkv/MMKV;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/transsion/member/premium/PremiumProvider$b;->e:Lcom/transsion/member/premium/PremiumProvider;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/transsion/member/premium/PremiumProvider;->C(Lcom/transsion/member/premium/PremiumProvider;)Lcom/transsion/memberapi/MemberDetail;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Lcom/blankj/utilcode/util/o;->j(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "a81j4vNmh4ta13ST"

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Lcom/tencent/mmkv/MMKV;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/transsion/memberapi/MemberDetail;->getMemberInfo()Lcom/transsion/memberapi/MemberInfo;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    sget-object v1, Lyg/b;->a:Lyg/b$a;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/transsion/memberapi/MemberInfo;->getVipLevel()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const-string v3, "X-PM-Level"

    .line 49
    .line 50
    invoke-virtual {v1, v3, v2}, Lyg/b$a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/transsion/memberapi/MemberInfo;->isActive()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v2, "X-PM-Active"

    .line 62
    .line 63
    invoke-virtual {v1, v2, v0}, Lyg/b$a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-virtual {p1}, Lcom/transsion/memberapi/MemberDetail;->getEntitlements()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/4 v1, 0x0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    check-cast v0, Ljava/lang/Iterable;

    .line 74
    .line 75
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_2

    .line 84
    .line 85
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Lcom/transsion/memberapi/EntitlementsBean;

    .line 90
    .line 91
    invoke-virtual {v2}, Lcom/transsion/memberapi/EntitlementsBean;->getEntitlementKey()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    const-string v3, "subject_ad_free"

    .line 96
    .line 97
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_1

    .line 102
    .line 103
    const/4 v1, 0x1

    .line 104
    goto :goto_0

    .line 105
    :cond_2
    sget-object v0, Lhi/b;->a:Lhi/b;

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Lhi/b;->c(Z)V

    .line 108
    .line 109
    .line 110
    sget-object v2, Llg/a;->a:Llg/a$a;

    .line 111
    .line 112
    iget-object v0, p0, Lcom/transsion/member/premium/PremiumProvider$b;->e:Lcom/transsion/member/premium/PremiumProvider;

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/transsion/member/premium/PremiumProvider;->c()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iget-object v1, p0, Lcom/transsion/member/premium/PremiumProvider$b;->e:Lcom/transsion/member/premium/PremiumProvider;

    .line 119
    .line 120
    invoke-virtual {v1}, Lcom/transsion/member/premium/PremiumProvider;->f()I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    iget-object v3, p0, Lcom/transsion/member/premium/PremiumProvider$b;->e:Lcom/transsion/member/premium/PremiumProvider;

    .line 125
    .line 126
    invoke-virtual {v3}, Lcom/transsion/member/premium/PremiumProvider;->i()I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    iget-object v4, p0, Lcom/transsion/member/premium/PremiumProvider$b;->e:Lcom/transsion/member/premium/PremiumProvider;

    .line 131
    .line 132
    invoke-virtual {v4}, Lcom/transsion/member/premium/PremiumProvider;->t()I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    new-instance v5, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    const-string v6, "Fetch member detail succeed --> isActive = "

    .line 142
    .line 143
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v0, " --> FreeDownloadTimes = "

    .line 150
    .line 151
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v0, " --> OnceDownloadLimit = "

    .line 158
    .line 159
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v0, " --> VipResolutionRatio = "

    .line 166
    .line 167
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    const/4 v6, 0x4

    .line 178
    const/4 v7, 0x0

    .line 179
    const-string v3, "premium_api"

    .line 180
    .line 181
    const/4 v5, 0x0

    .line 182
    invoke-static/range {v2 .. v7}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_3
    sget-object v8, Llg/a;->a:Llg/a$a;

    .line 187
    .line 188
    const/4 v12, 0x4

    .line 189
    const/4 v13, 0x0

    .line 190
    const-string v9, "premium_api"

    .line 191
    .line 192
    const-string v10, "Fetch member detail failed"

    .line 193
    .line 194
    const/4 v11, 0x0

    .line 195
    invoke-static/range {v8 .. v13}, Llg/a$a;->l(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :goto_1
    iget-object v0, p0, Lcom/transsion/member/premium/PremiumProvider$b;->d:Lzm/j;

    .line 199
    .line 200
    if-eqz v0, :cond_4

    .line 201
    .line 202
    invoke-interface {v0, p1}, Lzm/j;->b(Lcom/transsion/memberapi/MemberDetail;)V

    .line 203
    .line 204
    .line 205
    :cond_4
    return-void
.end method
