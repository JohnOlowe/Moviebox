.class public final synthetic LX/2054;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:Landroid/app/Activity;

.field public final synthetic f$1:Landroid/graphics/Typeface;

.field public final synthetic f$2:Landroid/graphics/Typeface;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x2c

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/app/Activity;Landroid/graphics/Typeface;Landroid/graphics/Typeface;)V
    .locals 51

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2054;->f$0:Landroid/app/Activity;

    iput-object v2, v0, LX/2054;->f$1:Landroid/graphics/Typeface;

    iput-object v3, v0, LX/2054;->f$2:Landroid/graphics/Typeface;

    return-void
.end method

.method public static native ocss(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
.end method


# virtual methods
.method public final native onClick(Landroid/view/View;)V
.end method
