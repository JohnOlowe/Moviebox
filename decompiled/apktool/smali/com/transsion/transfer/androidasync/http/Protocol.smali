.class public enum Lcom/transsion/transfer/androidasync/http/Protocol;
.super Ljava/lang/Enum;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/transsion/transfer/androidasync/http/Protocol;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/transsion/transfer/androidasync/http/Protocol;

.field public static final enum HTTP_1_0:Lcom/transsion/transfer/androidasync/http/Protocol;

.field public static final enum HTTP_1_1:Lcom/transsion/transfer/androidasync/http/Protocol;

.field public static final enum HTTP_2:Lcom/transsion/transfer/androidasync/http/Protocol;

.field public static final enum SPDY_3:Lcom/transsion/transfer/androidasync/http/Protocol;

.field private static final protocols:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Ljava/lang/String;",
            "Lcom/transsion/transfer/androidasync/http/Protocol;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final protocol:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/transsion/transfer/androidasync/http/Protocol;
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 3
    .line 4
    sget-object v1, Lcom/transsion/transfer/androidasync/http/Protocol;->HTTP_1_0:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lcom/transsion/transfer/androidasync/http/Protocol;->HTTP_1_1:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lcom/transsion/transfer/androidasync/http/Protocol;->SPDY_3:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, Lcom/transsion/transfer/androidasync/http/Protocol;->HTTP_2:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    return-object v0
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
.end method

.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "http/1.0"

    .line 5
    .line 6
    const-string v3, "HTTP_1_0"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/transsion/transfer/androidasync/http/Protocol;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/transsion/transfer/androidasync/http/Protocol;->HTTP_1_0:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 12
    .line 13
    new-instance v1, Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const-string v3, "http/1.1"

    .line 17
    .line 18
    const-string v4, "HTTP_1_1"

    .line 19
    .line 20
    invoke-direct {v1, v4, v2, v3}, Lcom/transsion/transfer/androidasync/http/Protocol;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/transsion/transfer/androidasync/http/Protocol;->HTTP_1_1:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 24
    .line 25
    new-instance v2, Lcom/transsion/transfer/androidasync/http/Protocol$1;

    .line 26
    .line 27
    const-string v3, "SPDY_3"

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    const-string v5, "spdy/3.1"

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    invoke-direct {v2, v3, v4, v5, v6}, Lcom/transsion/transfer/androidasync/http/Protocol$1;-><init>(Ljava/lang/String;ILjava/lang/String;Lcom/transsion/transfer/androidasync/http/x;)V

    .line 34
    .line 35
    .line 36
    sput-object v2, Lcom/transsion/transfer/androidasync/http/Protocol;->SPDY_3:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 37
    .line 38
    new-instance v3, Lcom/transsion/transfer/androidasync/http/Protocol$2;

    .line 39
    .line 40
    const/4 v4, 0x3

    .line 41
    const-string v5, "h2-13"

    .line 42
    .line 43
    const-string v7, "HTTP_2"

    .line 44
    .line 45
    invoke-direct {v3, v7, v4, v5, v6}, Lcom/transsion/transfer/androidasync/http/Protocol$2;-><init>(Ljava/lang/String;ILjava/lang/String;Lcom/transsion/transfer/androidasync/http/x;)V

    .line 46
    .line 47
    .line 48
    sput-object v3, Lcom/transsion/transfer/androidasync/http/Protocol;->HTTP_2:Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 49
    .line 50
    invoke-static {}, Lcom/transsion/transfer/androidasync/http/Protocol;->$values()[Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    sput-object v4, Lcom/transsion/transfer/androidasync/http/Protocol;->$VALUES:[Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 55
    .line 56
    new-instance v4, Ljava/util/Hashtable;

    .line 57
    .line 58
    invoke-direct {v4}, Ljava/util/Hashtable;-><init>()V

    .line 59
    .line 60
    .line 61
    sput-object v4, Lcom/transsion/transfer/androidasync/http/Protocol;->protocols:Ljava/util/Hashtable;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/transsion/transfer/androidasync/http/Protocol;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v4, v5, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/transsion/transfer/androidasync/http/Protocol;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v4, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/transsion/transfer/androidasync/http/Protocol;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v4, v0, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, Lcom/transsion/transfer/androidasync/http/Protocol;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v4, v0, v3}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    return-void
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 3
    iput-object p3, p0, Lcom/transsion/transfer/androidasync/http/Protocol;->protocol:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;Lcom/transsion/transfer/androidasync/http/x;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/transsion/transfer/androidasync/http/Protocol;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method public static get(Ljava/lang/String;)Lcom/transsion/transfer/androidasync/http/Protocol;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    sget-object v0, Lcom/transsion/transfer/androidasync/http/Protocol;->protocols:Ljava/util/Hashtable;

    .line 6
    .line 7
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, p0}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 18
    .line 19
    return-object p0
    .line 20
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/transsion/transfer/androidasync/http/Protocol;
    .locals 1

    .line 1
    const-class v0, Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 8
    .line 9
    return-object p0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public static values()[Lcom/transsion/transfer/androidasync/http/Protocol;
    .locals 1

    .line 1
    sget-object v0, Lcom/transsion/transfer/androidasync/http/Protocol;->$VALUES:[Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/transsion/transfer/androidasync/http/Protocol;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 8
    .line 9
    return-object v0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method


# virtual methods
.method public needsSpdyConnection()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/http/Protocol;->protocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method
