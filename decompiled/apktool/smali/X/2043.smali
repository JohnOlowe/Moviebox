.class public final synthetic LX/2043;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic f$0:Landroid/content/SharedPreferences;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x22

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/SharedPreferences;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2043;->f$0:Landroid/content/SharedPreferences;

    return-void
.end method

.method public static native cssc(Ljava/lang/Object;Ljava/lang/Object;Z)V
.end method


# virtual methods
.method public final native onCheckedChanged(Landroid/widget/CompoundButton;Z)V
.end method
