# Third party licenses

Copyright, license and authorship notices of the Java sources in this project.
## Notice

```
Created by covers1624 on 17/9/24.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/api/StorageType.java`

## Notice

```
Created by covers1624 on 29/10/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/block/BlockEnderChest.java`
- `src/main/java/velrondevs/endersolutions/block/BlockEnderTank.java`
- `src/main/java/velrondevs/endersolutions/init/EnderStorageModContent.java`

## Notice

```
Created by covers1624 on 4/11/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/block/BlockEnderStorage.java`

## Notice

```
Created by covers1624 on 15/12/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/client/render/entity/TankLayerRenderer.java`

## Notice

```
Created by covers1624 on 4/27/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/client/render/item/EnderChestItemRender.java`
- `src/main/java/velrondevs/endersolutions/client/render/item/EnderTankItemRender.java`

## Notice

```
Created by covers1624 on 4/12/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/client/render/tile/RenderTileEnderChest.java`

## Notice

```
Created by covers1624 on 6/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/client/Shaders.java`

## Notice

```
* Created by covers1624 on 23/01/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/command/help/ColourHelp.java`

## Notice

```
Created by covers1624 on 28/10/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/config/EnderStorageConfig.java`
- `src/main/java/velrondevs/endersolutions/network/EnderStorageNetwork.java`

## Notice

```
Created by covers1624 on 4/25/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/init/DataGenerators.java`

## Notice

```
* Created by covers1624 on 8/07/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/plugin/jei/ESCraftingRecipeWrapper.java`
- `src/main/java/velrondevs/endersolutions/plugin/jei/EnderStorageJEIPlugin.java`

## Notice

```
Created by covers1624 on 1/11/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/recipe/CreateRecipe.java`

## Notice

```
Created by covers1624 on 8/07/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/recipe/ReColourRecipe.java`
## Notice

```
Defines a component that only stores data for data generators.
<p>
There is no automatic discovery mechanism for these, you must manually register your {@link ModularBlock} instances
to each {@link DataProvider}
<p>
You can either add each block manually via {@link #addToProvider(ModularBlock, DataProvider)}. Or you
can register your entire {@link DeferredRegister <Block>} via {@link #addAllToProvider(DeferredRegister, DataProvider)}
<p>
Created by covers1624 on 22/7/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/component/data/DataGenComponent.java`

## Notice

```
a data generator component for defining Localizations.
<p>
Created by covers1624 on 29/8/22.

@see DataGenComponent
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/component/data/LangComponent.java`

## Notice

```
An {@link ModularBlock.Component} for loot table data generation.
<p>
Created by covers1624 on 4/9/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/component/data/LootTableComponent.java`

## Notice

```
A data generator component for defining Block tags.
<p>
Created by covers1624 on 22/7/22.

@see DataGenComponent
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/component/data/TagComponent.java`

## Notice

```
Created by covers1624 on 22/7/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/component/DirectionComponent.java`
- `src/main/java/velrondevs/endersolutions/lib/block/component/PropertyComponent.java`
- `src/main/java/velrondevs/endersolutions/lib/block/component/StateAwareComponent.java`

## Notice

```
A component containing a sequence of item slots.
<p>
Created by covers1624 on 24/7/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/component/tile/InventoryComponent.java`

## Notice

```
An abstract {@link Block} implementation providing lazy
addition of {@link BlockState} {@link Property Properties}
from any point during the {@link Block} constructor.
<p>
Created by covers1624 on 18/7/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/LazyStateBlock.java`

## Notice

```
A block whose functionality can be extended via modular 'components'.
<p>
Created by covers1624 on 17/7/22.
@see Component
@see DataGenComponent
@see StateAwareComponent
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/ModularBlock.java`

## Notice

```
Created by covers1624 on 19/7/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/ModularBlockEntity.java`

## Notice

```
Created by covers1624 on 18/7/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/block/ModularTileBlock.java`

## Notice

```
A simple cache for capabilities as viewed from a specific world position.
<p>
Provides a cleaner api to the Neo provided {@link BlockCapabilityCache}. The Neo cache requires you know, up-front,
what capabilities you wish to receive, this is not always the case and not always easily computable.
<p>
For Support of API's that notify you when your host was moved, you should call {@link #setLevelPos}
to ensure the capability cache
<p>
It is also possible to create {@link CapabilityCache} without a world and position. Doing so, will
cause all getters to return 'empty' until one is assigned.
<p>
Created by covers1624 on 4/19/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/capability/CapabilityCache.java`

## Notice

```
Created by covers1624 on 12/10/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/CodeChickenLib.java`

## Notice

```
Created by covers1624 on 16/09/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/colour/EnumColour.java`

## Notice

```
Created by covers1624 on 17/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/AbstractConfigTag.java`
- `src/main/java/velrondevs/endersolutions/lib/config/ConfigCategory.java`
- `src/main/java/velrondevs/endersolutions/lib/config/ConfigCategoryImpl.java`
- `src/main/java/velrondevs/endersolutions/lib/config/ConfigTag.java`
- `src/main/java/velrondevs/endersolutions/lib/config/ValueType.java`

## Notice

```
Created by covers1624 on 2/5/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ConfigCallback.java`

## Notice

```
Builder to parse a Config.
<p>
Each config begins with a root {@link ConfigCategory} which can then have nested
{@link ConfigCategory}'s, {@link ConfigValue}'s and {@link ConfigValueList}'s.
<p>
Created by covers1624 on 27/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ConfigFile.java`

## Notice

```
Created by covers1624 on 19/5/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ConfigSyncManager.java`
- `src/main/java/velrondevs/endersolutions/lib/config/parser/TomlConfigSerializer.java`
- `src/test/java/velrondevs/endersolutions/lib/config/JsonConfigSerializerTests.java`
- `src/test/java/velrondevs/endersolutions/lib/config/TomlConfigSerializerTests.java`

## Notice

```
Represents a {@link ConfigTag} with a value
of a specific type.
<p>
Created by covers1624 on 17/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ConfigValue.java`

## Notice

```
TODO do we want to explode if someone tires to set a value when it is set from the network?
<p>
Created by covers1624 on 18/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ConfigValueImpl.java`

## Notice

```
Created by covers1624 on 18/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ConfigValueList.java`
- `src/test/java/velrondevs/endersolutions/lib/config/ConfigV3Tests.java`

## Notice

```
TODO do we want to explode if someone tires to set a value when it is set from the network?
Created by covers1624 on 19/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ConfigValueListImpl.java`

## Notice

```
Represents a restriction that can be applied to a {@link ConfigValueList}.
<p>
Created by covers1624 on 19/5/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/ListRestriction.java`

## Notice

```
Created by covers1624 on 18/07/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/parser/ConfigParseException.java`

## Notice

```
Represents a serializer capable of reading the provided file into
a tag tree.
<p>
Created by covers1624 on 18/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/parser/ConfigSerializer.java`

## Notice

```
Created by covers1624 on 20/5/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/parser/JsonConfigSerializer.java`

## Notice

```
{@link ConfigSerializer} for the legacy ConfigV2 format.
<p>
Created by covers1624 on 18/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/parser/LegacyConfigSerializer.java`

## Notice

```
Represents a restriction that can be applied to a {@link ConfigValue}.
<p>
Created by covers1624 on 17/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/config/Restriction.java`

## Notice

```
Created by covers1624 on 4/15/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/data/DataUtils.java`

## Notice

```
An {@link MCDataOutput} implementation that
provides a byte array of the data received.
<p>
Created by covers1624 on 4/16/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/data/MCByteStream.java`

## Notice

```
An {@link MCDataInput} and {@link MCDataOutput} implementation,
delegating to the provided {@link ByteBuf}.
<p>
Created by covers1624 on 4/16/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/data/MCDataByteBuf.java`

## Notice

```
Provides the ability to read various datas from some sort of data stream.
See {@link MCDataInputStream} to wrap an {@link InputStream} to this.
See {@link MCByteStream} to wrap an {@link ByteBuf} to this.
<p>
Created by covers1624 on 4/15/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/data/MCDataInput.java`

## Notice

```
An {@link MCDataInput} implementation, reading
its data from either a {@link InputStream} or
{@link DataInput} stream.
<p>
Created by covers1624 on 4/16/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/data/MCDataInputStream.java`

## Notice

```
Provides the ability to write various datas to some sort of data stream.
See {@link MCDataOutputStream} to wrap an {@link OutputStream} to this.
See {@link MCByteStream} to wrap an {@link ByteBuf} to this.
<p>
Created by covers1624 on 4/15/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/data/MCDataOutput.java`

## Notice

```
An {@link MCDataOutput} implementation writing all
its data to either a {@link OutputStream} or
{@link DataOutput} stream.
<p>
Created by covers1624 on 4/15/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/data/MCDataOutputStream.java`

## Notice

```
Created by covers1624 on 1/21/25.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/ClassModelLoaderBuilder.java`

## Notice

```
* Created by covers1624 on 24/9/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/ConditionalIngredient.java`

## Notice

```
This provider can be used to create a data generator that can generate various textures programmatically.
The primary function is to convert dynamically resized textures into new fixed size textures.
<p>
Created by brandon3055 on 07/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/DynamicTextureProvider.java`

## Notice

```
Created by covers1624 on 15/10/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/ItemModelProvider.java`

## Notice

```
Created by covers1624 on 12/7/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/LanguageProvider.java`

## Notice

```
Created by covers1624 on 16/9/24.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/NoValidationBLockLootSubProvider.java`

## Notice

```
Created by covers1624 on 28/12/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/AbstractItemStackRecipeBuilder.java`
- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/AbstractRecipeBuilder.java`
- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/FurnaceRecipeBuilder.java`
- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/ShapedRecipeBuilder.java`
- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/ShapelessRecipeBuilder.java`

## Notice

```
Created by covers1624 on 27/12/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/RecipeBuilder.java`
- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/RecipeProvider.java`

## Notice

```
Created by covers1624 on 25/3/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/datagen/recipe/SpecialCraftingRecipeBuilder.java`

## Notice

```
Created by brandon3055 on 28/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiButton.java`
- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiTexture.java`
- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/Borders.java`

## Notice

```
Created by brandon3055 on 17/11/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiColourPicker.java`

## Notice

```
Context menus get added to the root element when they are created so as long as no new elements are added after the menu is opened,
the menu will always be on top.
It will also automatically close when an option is selected, or when the user clicks outside the context menu.
<p>
Created by brandon3055 on 21/11/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiContextMenu.java`

## Notice

```
This class is designed to assist with the easy creation of a number of standard dialog windows.
<p>
Created by brandon3055 on 14/12/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiDialog.java`

## Notice

```
Just for fun!
Created by brandon3055 on 10/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiDVD.java`

## Notice

```
This is the Base class for all gui elements in Modular Gui Version 3.
<p>
In v2 this vas a massive monolithic class that had way too much crammed into it.
The primary goals of v3 are the following:
<tr>- Build a new, Extremely flexible system for handling element geometry, including relative positions, anchoring, etc.
This was archived using the new Geometry system. For details see {@link GuiParent} and {@link ConstrainedGeometry}
<tr>- Implement a system to properly handle element z offsets.
This was archived by giving all elements a 'depth' property which defines an elements size on the z axis.
This is then used to properly layer elements and child elements when they are rendered.
<tr>- Switch everything over to the new RenderType system. (This is mostly handled behind the scenes. You don't need to mess with it when creating a GUI)
<tr>- Consolidate all the various rendering helper methods into one convenient utility class.
The new {@link GuiGraphics} system showed me a good way to implement this.
<tr>- Reduce the amount of ambiguity when building GUIs. (Whether I succeeded here is up for debate xD)
<tr>- Cut out a lot of random bloat that was never used in v2.
<p>
<p>
Created by brandon3055 on 04/07/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiElement.java`

## Notice

```
Created by brandon3055 on 10/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiEnergyBar.java`

## Notice

```
Created by brandon3055 on 15/11/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiEntityRenderer.java`
- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiEventProvider.java`

## Notice

```
When implementing this tank, you must specify the tank capacity in mb,
And then you have two options for specifying the tank contents.
You can set the fluid and the amount stored,
Or you can provide a {@link FluidStack}
<p>
Created by brandon3055 on 11/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiFluidTank.java`

## Notice

```
A simple gui element that renders an item stack.
This width and height of this element should be constrained to the same value,
The stack size is based on the element size.
constrain size to 16x16 for the standard gui stack size.
<p>
Created by brandon3055 on 03/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiItemStack.java`

## Notice

```
GuiList, as the name suggests allows you to display a list of objects.
The list type can be whatever you want, and you can install a converter to
map list objects to elements for display.
<p>
The default converter simply displays the toString() value of the object.
<p>
Element width will be fixed to the width of the GuiList, element height can be whatever you want.
<p>
Note on adding child elements to this:
If any child elements extend beyond the bounds of this element, that part will be culled.
Also, child elements will always end up bellow the list items when the list is updated.
<p>
Created by brandon3055 on 21/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiList.java`

## Notice

```
This element can be used to create movable/resizable guis of gui elements.
This is achieved via a "contentElement" to which all child elements should eb attached.
Initially the bounds of the content element will match the parent {@link GuiManipulable} element.
However, depending on which features are enabled, it is possible for the user to resize the
content element by clicking and dragging the edges, or move the element by clicking and dragging
a specified "dragArea".
<p>
It should be noted that the constraints on the underlying {@link GuiManipulable} should be fairly rigid.
Things like dynamic constraint changes will not translate through to the contentElement,
<p>
If a UI resize occurs the content element's bounds will be reset to default.
You can also trigger a manual reset by calling {@link #resetBounds()}
<p>
Created by brandon3055 on 13/11/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiManipulable.java`

## Notice

```
This can be used to create a simple progress indicator like those used in machines like furnaces.
<p>
The background texture (if one is used) and the animated texture must be the same shape and size,
They must be designed so that the animated texture can be rendered directly on top of the background texture with no offset.
The animated texture should not have any empty space on ether end as the entire width of the texture is used in the animation.
<p>
Texture must be designed for left to right animation,
<p>
Created by brandon3055 on 04/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiProgressIcon.java`

## Notice

```
Used to draw a simple rectangle on the screen.
Can specify separate (or no) border colours and fill colours.
Can also render using the "shadedRectangle" render type.
<p>
Created by brandon3055 on 28/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiRectangle.java`

## Notice

```
So the logic behind this element is as follows.
This element contains a base "Content Element" that holds all the scrollable content.
The content element's position is controlled by the {@link GuiScrolling}
But its {@link GeoParam#WIDTH} and {@link GeoParam#HEIGHT} constraints can be set by the user,
Or they can be set to dynamically adjust to the child elements added to it.
<p>
The bounds of the {@link GuiScrolling} represent the "view window"
When scrolling up/down, left/right the Content Element is effectively just moving around behind the view window
and everything outside the view window is scissored off.
Any events that occur outside the view window are not propagated to scroll element.
Calls to {@link #isMouseOver()} from an area of an element that is outside the view window will return false.
<p>
Elements that are completely outside the view window will not be rendered at all for efficiency.
<p>
Created by brandon3055 on 01/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiScrolling.java`

## Notice

```
This can be used as the base for anything that requires the linear movement of an element between two position.
e.g. Scroll bars, Slide controls and slide indicators.
<p>
Implementation is simple, Simply install a "Slide Element", this will be the moving element,
The movement of this element is confined to the bounds og the {@link GuiSlider}
<p>
The position of the slider is managed via the installed {@link SliderState}
<p>
Created by brandon3055 on 02/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiSlider.java`

## Notice

```
This element is used to manage and render a grid of inventory slots in a GUI.
The width and height of this element are automatically constrained based on the slot configuration.
However, you can override those constraints, The slot grid will always render in the center of the element nomater the element size.
<p>
This can be used to render all slots in a {@link SlotGroup} or a sub-set of slots within a group.
<p>
Created by brandon3055 on 08/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiSlots.java`

## Notice

```
Created by brandon3055 on 31/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiText.java`
- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/Align.java`

## Notice

```
TODO, Re write this, Its currently mostly pulled from the TextField in Gui v2
<p>
Created by brandon3055 on 03/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiTextField.java`

## Notice

```
Created by brandon3055 on 10/10/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/elements/GuiTextList.java`

## Notice

```
Allows a Gui Elements to render content behind child elements.
This is the default render mode for the majority of elements.
<p>
Created by brandon3055 on 07/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/BackgroundRender.java`

## Notice

```
Created by brandon3055 on 19/11/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/ColourState.java`

## Notice

```
This class contains a bunch of static helper methods that can be used to quickly apply common constraints.
The plan is to keep adding common constraints to this class as they pop up.
<p>
Created by brandon3055 on 28/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/Constraints.java`

## Notice

```
Created by brandon3055 on 08/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/container/ContainerGuiProvider.java`

## Notice

```
Used by {@link ContainerGuiProvider}
Provides access to the ContainerMenu as well as some essential functions.
<p>
Created by brandon3055 on 08/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/container/ContainerScreenAccess.java`

## Notice

```
This class provides a convenient way to synchronize server side data with a client side screen via the ContainerMenu
<p>
Created by brandon3055 on 09/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/container/DataSync.java`

## Notice

```
Used to configure slots a set of slots in a ContainerMenu.
The SlotGroup can then be passed to ModularGui elements such as {@link GuiSlots} in order to give the gui control over slot positioning and rendering.
<p>
Ideally you should use a separate SlotGroup for each 'group' of slots, Meaning the players main inventory and hot bar should be separate ranges.
That said, if you have multiple slots spread out across something like a machine gui, You can add them all to one SlotGroup then
pass each individual slot from that range to a {@link GuiSlots#singleSlot(GuiParent, ContainerScreenAccess, SlotGroup, int)}
<p>
Created by brandon3055 on 08/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/container/SlotGroup.java`

## Notice

```
Implemented by elements that have a separate child element to which content should be added.
e.g. scroll element, manipulable element etc...
Created by brandon3055 on 13/11/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/ContentElement.java`

## Notice

```
Created by brandon3055 on 11/5/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/CursorHelper.java`

## Notice

```
Designed for use with DynamicTextureProvider
<p>
Created by brandon3055 on 07/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/DynamicTextures.java`

## Notice

```
This class defines the default implementation for all Screen events.
Input events in Modular GUI v2 work similar to v2, events are passed to all elements recursively in a top-down order,
and if any element 'consumes' the event, it will not be passed any further down the chain.
However, this approach had issues in v2, because there are certain situations where an element needs to receive an event even if it has been consumed.
To deal with that we now have two methods for each event, the main handler method that will always get called, and uses a 'consumed' flag to track whether the event has been consumed,
as well as a simpler convenience method that will only get called if the event has not already been canceled, and does not require you to call super.
<p>
Created by brandon3055 on 09/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/ElementEvents.java`

## Notice

```
Allows a Gui Elements to render content in front of child elements.
Note: Most elements should use {@link BackgroundRender} to render their content.
<p>
Created by brandon3055 on 07/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/ForegroundRender.java`

## Notice

```
Created by brandon3055 on 02/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/Axis.java`

## Notice

```
This is the base class used to define the size and position of a GuiElement.
<p>
The geometry system is designed to be very user-friendly, yet very powerful, with the ability to do all sorts of fun and interesting things.
But if all you want is the ability to set simple size and position values, then there is no need to read any further.
Just use the basic setters setXPos, setYPos, setWidth, setHeight and everything should just work.
If you want to dive deeper, read on.
<p>
The geometry system is based around 6 core parameters: xMin, xMax, xSize, yMin, yMax and ySize. See: {@link GeoParam}<br>
These parameters are defined using 'Constraints' See: {@link Constraint}<br>
When properly constrained, it will be possible to request values for any of these 6 parameters.<br>
For each axis (x and y) there are 3 constraints: min, max and size.<br>
In order for an axis to be properly defined 2 of these constraints need to be set.<br>
e.g. (xMin and xSize) or (xMin and xMax) or (xMax and xSize)<br>
Using any of these combinations the position and size of an axis can be computed.
<p>
Look at {@link AxisConfig} for details on the values that get returned when too few constraints are set.<br>
TLDR: We will always try to return "reasonable" default values. e.g. if only size is constrained, xMin will default
to 0 and xMax will default to 0 + xSize.<br>
If all three constraints are set then the size constraint will be ignored.<br>
You can use {@link #strictMode(boolean)} to change this behavior.
<p>
There are a number of different types of constraints that can be used, including completely custom constraints.<br>
Take a look at the {@link Constraint} class for a detailed list with explanations.
<p>
Note:
All position and size values in ModularGui use doubles. This is because floating point position and size values
can be very useful at times. But they can also cause a lot of ugly visual artifacts when not used properly.
So by default, all the builtin constraints will cast their outputs to an integer value.
If you need floating point precision, you can enable it by calling .precise() on any of the builtin constraints.
<p>
Created by brandon3055 on 29/06/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/ConstrainedGeometry.java`

## Notice

```
Constraints are used to define an elements position and shape by constraining the elements geometry parameters. {@link GeoParam}
Constraints can be as simple as literal values representing an elements exact position and / or size in screen space,
They can be relative coordinates, (Relative to another element's Geometry)
Or they can be used to supply completely custom dynamic values.
<p>
All the built-in constraints are implemented and documented in this class.
<p>
Created by brandon3055 on 30/06/2023

@see ConstrainedGeometry
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/Constraint.java`

## Notice

```
Created by brandon3055 on 04/07/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/ConstraintImpl.java`

## Notice

```
Created by brandon3055 on 04/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/Direction.java`

## Notice

```
Used to define the 6 core parameters that make up an elements geometry
These are named Left, Right, Width, Top, Bottom, Height.
These names were chosen for ease of use, and to make it clear what they represent.
Internally they are known as xMin, xMax, xSize, yMin, yMax, ySize.
<p>
Created by brandon3055 on 30/06/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/GeoParam.java`

## Notice

```
Used to access one of the 6 core parameters that make up an element's geometry.
<p>
The primary purpose of this class is to provide a convenient way to reference a geometry
parameter when defining constraints.
It also helps make the code more debuggable.
I could just make literally everything a lambda, but that makes debugging kinda painful when things break.
<p>
Created by brandon3055 on 30/06/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/GeoRef.java`

## Notice

```
This is the base interface that allows an element or screen to define its basic geometry.
As well as defining the primary methods for handling child elements.
<p>
It also provides a way to access some common minecraft fields.
<p>
Created by brandon3055 on 29/06/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/GuiParent.java`

## Notice

```
Created by brandon3055 on 24/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/Position.java`

## Notice

```
Created by brandon3055 on 14/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/geometry/Rectangle.java`

## Notice

```
This interface is used to build modular gui Screens.
For modular gui container screens use {@link ContainerGuiProvider}

Created by brandon3055 on 19/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/GuiProvider.java`

## Notice

```
This class primarily based on GuiHelper from BrandonsCore
But its implementation is heavily inspired by the new GuiGraphics system in 1.20+
<p>
The purpose of this class is to provide most of the basic rendering functions required to render various GUI geometry.
This includes things like simple rectangles, textures, strings, etc.
<p>
Created by brandon3055 on 29/06/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/GuiRender.java`

## Notice

```
Created by brandon3055 on 29/06/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/ScissorHandler.java`

## Notice

```
The primary interface for managing getting and setting the position of slider elements.
<p>
Created by brandon3055 on 01/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/SliderState.java`

## Notice

```
The primary interface for managing getting and setting the text in a {@link GuiTextField}
<p>
Created by brandon3055 on 03/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/TextState.java`

## Notice

```
Created by brandon3055 on 01/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/lib/TooltipHandler.java`

## Notice

```
The modular gui system is built around "Gui Elements" but those elements need to be rendered by a base parent element. That's what this class is.
This class is essentially just a container for the root gui element.
<p>
Created by brandon3055 on 18/08/2023

@see GuiProvider
@see ContainerGuiProvider
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/ModularGui.java`

## Notice

```
Container screen implementation for {@link ModularGui}.

<p>
Created by brandon3055 on 08/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/ModularGuiContainer.java`

## Notice

```
A simple ModularGui screen implementation.
This is simply a wrapper for a {@link ModularGui} that takes a {@link GuiProvider}
This should be suitable for most basic gui screens.
<p>
Created by brandon3055 on 19/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/ModularGuiScreen.java`

## Notice

```
Gui texture handler implementation.
This sets up a custom atlas that will be populated with all textures in "modid:textures/gui/"
<p>
Created by brandon3055 on 21/10/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/sprite/GuiTextures.java`

## Notice

```
This is similar to Minecraft's {@link net.minecraft.client.resources.model.Material}
This contains the essential data required to render an atlas sprite.
<p>
The primary purpose of this class is to make porting between MC versions easier.
It also allows for loading sprites from a custom texture atlas. Minecraft's material class can only load from vanilla atlases.
<p>
Created by brandon3055 on 20/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/sprite/Material.java`

## Notice

```
Created by brandon3055 on 20/08/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/gui/modular/sprite/ModAtlasHolder.java`

## Notice

```
Created by covers1624 on 8/9/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/ClientInit.java`

## Notice

```
Created by covers1624 on 27/11/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/command/admin/CountCommand.java`
- `src/main/java/velrondevs/endersolutions/lib/internal/command/admin/MiscCommands.java`

## Notice

```
Created by covers1624 on 17/9/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/command/ESCommands.java`
- `src/main/java/velrondevs/endersolutions/lib/internal/command/admin/KillAllCommand.java`

## Notice

```
Created by covers1624 on 25/3/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/command/client/HighlightCommand.java`

## Notice

```
Created by covers1624 on 2/9/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/command/client/ItemInfoCommand.java`

## Notice

```
Created by covers1624 on 27/2/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/command/client/RenderItemToFileCommand.java`
- `src/main/java/velrondevs/endersolutions/lib/internal/mixin/MinecraftMixin.java`

## Notice

```
Created by covers1624 on 11/12/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/command/dev/DevCommands.java`

## Notice

```
Created by brandon3055 on 31/12/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/compat/JEIPlugin.java`

## Notice

```
Created by covers1624 on 13/12/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/DataGenerators.java`
- `src/main/java/velrondevs/endersolutions/lib/util/ESTags.java`

## Notice

```
Created by covers1624 on 25/07/18.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/ExceptionMessageEventHandler.java`

## Notice

```
Created by covers1624 on 9/06/18.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/HighlightHandler.java`

## Notice

```
Mostly internal, intended for developer use.
<p>
May change at any time.
<p>
Created by covers1624 on 27/2/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/ItemFileRenderer.java`

## Notice

```
Created by covers1624 on 13/11/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/mixin/ESMixinPlugin.java`
- `src/main/java/velrondevs/endersolutions/lib/internal/mixin/dev/GameNarratorMixin.java`
- `src/main/java/velrondevs/endersolutions/lib/model/ClassModelLoader.java`

## Notice

```
Created by covers1624 on 2/7/25.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/mixin/compat/EmbeddiumCCLMixin.java`

## Notice

```
@author covers1624
@reason Its broken and CCL ships its own.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/mixin/compat/EmbeddiumCCLMixin.java`

## Notice

```
{@link IItemRenderer} model extension mixin.
<p>
Created by covers1624 on 9/8/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/mixin/ItemRendererMixin.java`

## Notice

```
Created by covers1624 on 9/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/mixin/ShaderInstanceMixin.java`

## Notice

```
Created by covers1624 on 28/10/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/network/ESNetwork.java`

## Notice

```
Created by covers1624 on 5/3/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/network/ClientConfigurationPacketHandler.java`

## Notice

```
Created by covers1624 on 14/07/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/internal/network/ClientPacketHandler.java`
- `src/main/java/velrondevs/endersolutions/lib/internal/network/ServerPacketHandler.java`

## Notice

```
CCL sugared {@link MenuType}.
<p>
Created by covers1624 on 28/10/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/inventory/container/ESMenuType.java`

## Notice

```
The base class of a simple general purpose serializable data system.
<p>
Created by brandon3055 on 08/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/AbstractDataStore.java`

## Notice

```
Created by brandon3055 on 09/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/BooleanData.java`
- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/ByteData.java`
- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/DoubleData.java`
- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/FloatData.java`
- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/FluidData.java`
- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/IntData.java`
- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/LongData.java`
- `src/main/java/velrondevs/endersolutions/lib/inventory/container/data/ShortData.java`

## Notice

```
The base abstract ContainerMenu for all modular gui containers.
<p>
Created by brandon3055 on 08/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/inventory/container/modular/ModularGuiContainerMenu.java`

## Notice

```
A fully configurable inventory slot.
If there is anything this slot can not do... Let me know.
<p>
Created by brandon3055 on 10/09/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/inventory/container/modular/ModularSlot.java`

## Notice

```
This file is part of CodeChickenLib.
Copyright (c) 2018, covers1624, All rights reserved.

CodeChickenLib is free software: you can redistribute it and/or modify
it under the terms of the GNU Lesser General Public License as published by
the Free Software Foundation, either version 2.1 of the License, or
(at your option) any later version.

CodeChickenLib is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU Lesser General Public License for more details.

You should have received a copy of the GNU Lesser General Public License
along with CodeChickenLib. If not, see <http://www.gnu.org/licenses/lgpl>.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/math/InterpHelper.java`
- `src/main/java/velrondevs/endersolutions/lib/model/CachedFormat.java`
- `src/main/java/velrondevs/endersolutions/lib/model/IVertexConsumer.java`
- `src/main/java/velrondevs/endersolutions/lib/model/Quad.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/BakedPipeline.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/IPipelineConsumer.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/IPipelineElementFactory.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/QuadTransformer.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadAlphaOverride.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadClamper.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadCornerKicker.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadFaceStripper.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadReInterpolator.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadTinter.java`

## Notice

```
@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/math/InterpHelper.java`
- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/IPipelineElementFactory.java`

## Notice

```
Created by covers1624 on 1/02/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/bakedmodels/AbstractBakedPropertiesModel.java`

## Notice

```
Created by covers1624 on 19/11/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/bakedmodels/ModelProperties.java`
- `src/main/java/velrondevs/endersolutions/lib/model/bakedmodels/PerspectiveAwareLayeredModel.java`

## Notice

```
Created by covers1624 on 21/02/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/bakedmodels/ModelProperties.java`

## Notice

```
Created by covers1624 on 29/06/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/bakedmodels/OverrideListModel.java`

## Notice

```
Created by covers1624 on 25/11/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/bakedmodels/PerspectiveAwareBakedModel.java`

## Notice

```
A simple wrapper item model.
Created by covers1624 on 5/07/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/bakedmodels/WrappedItemModel.java`

## Notice

```
A simple VertexFormat cache.
This caches the existence of attributes and their indexes.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/CachedFormat.java`

## Notice

```
Similar to Forge's {@link CompositeModel}, with support for children to have overrides.
<p>
Created by covers1624 on 8/9/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/CompositeItemModel.java`

## Notice

```
Simple dummy model.
Created by covers1624 on 7/25/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/DummyBakedModel.java`

## Notice

```
Created by covers1624 on 13/02/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/ItemQuadBakery.java`

## Notice

```
A simple {@link BakedModel} implementation, with automatic handling of
{@link PerspectiveModelState}s.
<p>
Created by covers1624 on 9/7/22.

@see TransformUtils
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/PerspectiveModel.java`

## Notice

```
A simple {@link ModelState} implementation which
is composed of multiple {@link Transformation}s.
<p>
Created by covers1624 on 9/7/22.
@see TransformUtils
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/PerspectiveModelState.java`

## Notice

```
The BakedPipeline!
Basically this allows us to efficiently transform a BakedQuad,
the Pipeline has Elements, each element has a name, state and a transformer,
you can enable and disable elements easily, you can also grab the underlying
transformer for the element if you need to set its state before rendering.
<p>
The BakedPipeline is final once created, you cannot add or remove elements,
you should not need to add or remove them runtime, enable and disable exist.
<p>
You must use the Builder class to construct a BakedPipeline, see {@link #builder}
<p>
Transformers run on a mutable state inside each transformer, allowing for easy reuse.
It is recommended to store your pipeline inside a ThreadLocal because 'minecraft'.
<p>
Each Transformer should be smart enough to expand itself for each newly sized VertexFormat it comes across,
meaning that the internal states for the transformers can be safely shared across VertexFormats, this reduces
array creations, and generally makes the system as efficient as it is.
<p>
To use the system:
Grab any elements you need to set state data on first, using {@link #getElement(String, Class)}
transformers should NOT clear their state on pipeline Reset's so set any global data on elements now.
Assuming you are looping over a set of quads to transform, next you need to {@link #reset} the pipeline,
Now you should disable / enable any optional elements that are needed, NOTE: Element states are reset when resetting
the pipeline.
Now you will need to call {@link #prepare(IVertexConsumer)} on the pipeline, here you will pass your collector,
usually {@link Quad}.
Now final step, simply pipe the quad you want to transform INTO the pipeline 'quad.pipe(pipeline)'
And that's it! hell, Pipe a pipeline into each other for all i care, the system is efficient enough that there
would be no performance penalty for doing so.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/BakedPipeline.java`

## Notice

```
Anything implementing this may be used in the BakedPipeline.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/IPipelineConsumer.java`

## Notice

```
Base class for a simple QuadTransformer.
Operates on BakedQuads.
QuadTransformers can be piped into each other at no performance penalty.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/QuadTransformer.java`

## Notice

```
This transformer simply overrides the alpha of the quad.
Only operates if the format has color.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadAlphaOverride.java`

## Notice

```
This transformer simply clamps the vertices inside the provided box.
You probably want to Re-Interpolate the UV's, Color, and Lmap, see {@link QuadReInterpolator}

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadClamper.java`

## Notice

```
This transformer is a little complicated.
Basically a Facade / Cover can use this to 'kick' the edges
in of quads to fix z-Fighting in the corners.
Use it by specifying the side of the block you are on,
the bitmask for where the other Facades / Cover's are,
the bounding box of the facade, NOT the hole piece,
and the thickness of your Facade / Cover, this is used
as the kick amount.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadCornerKicker.java`

## Notice

```
This transformer strips quads that are on faces.
Simply set the bounds for the faces, and the strip mask.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadFaceStripper.java`

## Notice

```
This transformer Re-Interpolates the Color, UV's and LightMaps.
Use this after all transformations that translate vertices in the pipeline.
<p>
This Transformation can only be used in the BakedPipeline.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadReInterpolator.java`

## Notice

```
This transformer tints quads..
Feed it the output of BlockColors.colorMultiplier.
Color format: 0000 RRRR GGGG BBBB

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/pipeline/transformers/QuadTinter.java`

## Notice

```
A simple easy to manipulate quad format. Can be reset and then used on a different format.

@author covers1624
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/model/Quad.java`

## Notice

```
Created by covers1624 on 2/03/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/packet/ICustomPacketHandler.java`

## Notice

```
Created by covers1624 on 3/7/24.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/packet/PacketCustomChannel.java`
- `src/main/java/velrondevs/endersolutions/lib/packet/package-info.java`

## Notice

```
Created by covers1624 on 17/9/24.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/packet/PacketSender.java`

## Notice

```
Created by covers1624 on 21/5/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/packet/SimpleClientPacketHandler.java`
- `src/main/java/velrondevs/endersolutions/lib/packet/SimpleServerPacketHandler.java`

## Notice

```
A VoxelShape implementation, produces a {@link VoxelShapeBlockHitResult} when ray traced.
{@link IndexedVoxelShape#data} will be passed through to {@link VoxelShapeBlockHitResult#hitInfo} and
to {@link VoxelShapeBlockHitResult#subHit} if it's an integer.
<p>
Created by covers1624 on 5/12/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/raytracer/IndexedVoxelShape.java`

## Notice

```
A VoxelShape implementation, produces a {@link VoxelShapeBlockHitResult} when ray traced.
Whilst similar to {@link IndexedVoxelShape}, will ray trace each sub-component provided, returning the closest.
<p>
The sub-component will have its outline automatically rendered appropriately.
<p>
Created by covers1624 on 5/12/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/raytracer/MultiIndexedVoxelShape.java`

## Notice

```
Represents a RayTraceResult generated by a {@link IndexedVoxelShape} or {@link MultiIndexedVoxelShape}.
<p>
Provides easy access to the distance, as well as the {@link IndexedVoxelShape} which the ray hit.
<p>
Created by covers1624 on 8/9/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/raytracer/VoxelShapeBlockHitResult.java`

## Notice

```
Created by covers1624 on 3/10/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/raytracer/VoxelShapeCache.java`

## Notice

```
Created by covers1624 on 12/5/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/BakedVertexSource.java`

## Notice

```
Registry for {@link ICCBlockRenderer} instances.
<p>
Created by covers1624 on 8/09/2016.

@see ICCBlockRenderer
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/block/BlockRenderingRegistry.java`

## Notice

```
Created by covers1624 on 8/09/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/block/ESBlockRendererDispatcher.java`

## Notice

```
Capable of rendering Blocks and Fluids directly to the chunk buffer.
<p>
Created by covers1624 on 8/09/2016.

@see BlockRenderingRegistry
@deprecated Unfortunately, this has become a maintenance and compatability burden. Mods like Sodium
are in every single modpack, and we can't realistically tell people not to use it. It's possible
a Neo api may pop up that allows features similar to this API. But I'm not going to hold my breath.
If someone still requires the functionality that this system provides, they should implement mixins
themselves, or Sodium/Embeddium compatability.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/block/IESBlockRenderer.java`

## Notice

```
Created by covers1624 on 29/3/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/buffer/AlphaOverrideVertexConsumer.java`

## Notice

```
A {@link VertexConsumer} implementation to build {@link BakedQuad}s.
<p>
Created by covers1624 on 4/23/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/buffer/BakedQuadVertexBuilder.java`

## Notice

```
Created by covers1624 on 25/5/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/buffer/DelegateRenderType.java`

## Notice

```
A simple {@link VertexConsumer} implementation which forwards to a delegate.
<p>
Created by covers1624 on 29/3/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/buffer/DelegatingVertexConsumer.java`

## Notice

```
Created by covers1624 on 4/23/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/buffer/ISpriteAwareVertexConsumer.java`

## Notice

```
Created by covers1624 on 4/24/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/buffer/TransformingVertexConsumer.java`

## Notice

```
A RenderType that is backed by a VertexBufferObject used for Cached rendering.
<p>
Created by covers1624 on 25/5/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/buffer/VBORenderType.java`

## Notice

```
Used to handle rendering FirstPerson items the same as a map.
<p>
Created by covers1624 on 15/02/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/item/map/IMapRenderer.java`

## Notice

```
Created by covers1624 on 15/02/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/item/map/MapRenderRegistry.java`

## Notice

```
Material Template Library.
<p>
Created by covers1624 on 11/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/model/MatLib.java`

## Notice

```
Created by covers1624 on 11/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/model/ModelMaterial.java`
- `src/main/java/velrondevs/endersolutions/lib/render/model/OBJParser.java`

## Notice

```
TODO, Unit tests and MTL writing.

Created by covers1624 on 16/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/model/OBJWriter.java`

## Notice

```
Created by covers1624 on 21/11/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/particle/CustomParticleHandler.java`

## Notice

```
Trait like interface for adding CustomParticle support to any block, Simply implement :D
<p>
Created by covers1624 on 31/10/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/particle/ICustomParticleBlock.java`

## Notice

```
Created by covers1624 on 12/07/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/particle/IModelParticleProvider.java`

## Notice

```
Represents a Key for abstract data storage on an {@link IVertexSource}

@see VertexAttribute
@see IVertexSource#getAttribute
Created by covers1624 on 10/10/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/pipeline/attribute/AttributeKey.java`

## Notice

```
Created by covers1624 on 10/10/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/pipeline/IVertexSource.java`
- `src/main/java/velrondevs/endersolutions/lib/render/pipeline/attribute/LightingAttribute.java`

## Notice

```
Created by covers1624 on 24/5/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/AbstractShaderObject.java`
- `src/main/java/velrondevs/endersolutions/lib/render/shader/AssetShaderObject.java`
- `src/main/java/velrondevs/endersolutions/lib/render/shader/ShaderObject.java`
- `src/main/java/velrondevs/endersolutions/lib/render/shader/ShaderProgramBuilder.java`
- `src/main/java/velrondevs/endersolutions/lib/render/shader/SimpleShaderObject.java`
- `src/main/java/velrondevs/endersolutions/lib/render/shader/UniformPair.java`
- `src/main/java/velrondevs/endersolutions/lib/render/shader/UniformType.java`

## Notice

```
Allows using pre-compiled shader binaries with {@link ShaderProgram}.
<p>
Created by KitsuneAlex on 18/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/BinaryShaderObject.java`

## Notice

```
All currently supported shader binary types.
<p>
Created by KitsuneAlex on 19/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/BinaryType.java`

## Notice

```
A Slightly extended ShaderInstance supporting:
- Better Uniform caching.
- All OpenGL Uniform types.
- Global Uniform callbacks.
- Better import/includes in shaders.
<p>
Created by covers1624 on 8/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/ESShaderInstance.java`

## Notice

```
Created by covers1624 on 8/4/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/ESUniform.java`
- `src/main/java/velrondevs/endersolutions/lib/render/shader/IESUniform.java`

## Notice

```
Provides methods to mutate specilization constants
before the shader is specialized.
<p>
Created by KitsuneAlex on 19/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/ConstantCache.java`

## Notice

```
Similar to Mojang's own {@link GlslPreprocessor}.
However, more suited to a modded environment.
<p>
Created by covers1624 on 22/3/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/GlslProcessor.java`

## Notice

```
Created by covers1624 on 9/3/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/NamedShaderObject.java`

## Notice

```
Created by KitsuneAlex on 19/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/ShaderConstantCache.java`

## Notice

```
A ShaderProgram.
<p>
As of 1.18.2, you will probably want to use {@link CCShaderInstance} instead as an extension
to Vanilla's {@link ShaderInstance}.
<p>
You probably want {@link ShaderProgramBuilder} to construct a ShaderProgram.
it should be noted, that a ShaderProgram is a {@link ResourceManagerReloadListener},
its recommended that you ensure this is registered to {@link ReloadableResourceManager}
to ensure {@link ShaderObject}s are re loaded properly when Resources are reloaded.
<p>
Created by covers1624 on 24/5/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/ShaderProgram.java`

## Notice

```
Created by covers1624 on 24/5/20.
Edited by KitsuneAlex on 18/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/ShaderProgramBuilder.java`

## Notice

```
Created by KitsuneAlex on 18/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/render/shader/ShaderProgramBuilder.java`

## Notice

```
Created by covers1624 on 3/27/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/ArrayUtils.java`

## Notice

```
Created by brandon3055 on 31/10/2023
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/FormatUtil.java`

## Notice

```
Created by covers1624 on 6/30/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/ItemUtils.java`

## Notice

```
Created by covers1624 on 11/07/2017.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/ResourceUtils.java`

## Notice

```
Contains a bunch of stuff to do with rotation.
Created by covers1624 on 6/30/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/RotationUtils.java`

## Notice

```
Created by covers1624 on 22/10/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/ServerUtils.java`

## Notice

```
Created by covers1624 on 5/16/2016.
This is mostly just extracted from the ForgeBlockStateV1 in 1.10.
Credits to Fry.
<p>
If you have an idea for another transform just make a pull request.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/TransformUtils.java`

## Notice

```
Created by covers1624 on 4/10/2016.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/VectorUtils.java`

## Notice

```
Created by covers1624 on 9/7/22.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/util/VertexUtils.java`

## Notice

```
Created by covers1624 on 5/5/22.
```

Applies to:

- `src/test/java/velrondevs/endersolutions/lib/config/ConfigFileTests.java`

## Notice

```
Created by covers1624 on 22/5/22.
```

Applies to:

- `src/test/java/velrondevs/endersolutions/lib/config/ConfigRoundTripTest.java`

## Notice

```
Created by covers1624 on 21/4/22.
```

Applies to:

- `src/test/java/velrondevs/endersolutions/lib/config/LegacyConfigSerializerTest.java`

## Notice

```
Created by covers1624 on 1/1/22.
```

Applies to:

- `src/test/java/velrondevs/endersolutions/lib/render/BakedVertexSourceTests.java`

## Notice

```
Created by covers1624 on 14/4/22.
```

Applies to:

- `src/test/java/velrondevs/endersolutions/lib/render/model/MatLibTests.java`
- `src/test/java/velrondevs/endersolutions/lib/render/model/OBJParserTests.java`

## Notice

```
Simple singleton {@link ResourceProvider} instance for unit tests.
<p>
Created by covers1624 on 14/4/22.
```

Applies to:

- `src/test/java/velrondevs/endersolutions/lib/test/TestResourceProvider.java`
## Notice

```
This file is part of Quack and is Licensed under the MIT License.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/NonNullApi.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/ReplaceWith.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/ReplaceWithExpr.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/Requires.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/collection/AbstractIterator.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/collection/ColUtils.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/collection/FastStream.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/collection/ForEachAbort.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/collection/StreamableIterable.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/gson/JsonUtils.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/io/ConsumingOutputStream.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/io/IOUtils.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/io/IndentPrintWriter.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/io/NullOutputStream.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/platform/OperatingSystem.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/util/Copyable.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/util/CrashLock.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/util/LazyValue.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/util/SneakyUtils.java`

## Notice

```
Created by covers1624 on 11/9/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/NonNullApi.java`

## Notice

```
Intended for use with {@link Deprecated} annotations, to denote
the intended replacement of a method, field, or class.
<p>
This annotation does not currently enforce a contract for the format of
this annotation's value. However, Javadoc rules should apply:
<pre>
    java.lang.String                     // Class
    java.lang.String#toString            // Method without param bound, or field.
    java.lang.String#substring(int, int) // Method with class and param bound.
    #substring(int, int)                 // Method with only a param bound. Assumes the current class.
    #substring                           // Method without a param bound. Assumes the current class.
</pre>
<p>
Created by covers1624 on 5/9/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/ReplaceWith.java`

## Notice

```
Intended for use with {@link Deprecated} annotations, to denote
the intended replacement of a method, field, or class with the given expression pattern.
<p>
The pattern is in no known format, and intended for a developer to read and understand manually.
<p>
Created by covers1624 on 5/9/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/ReplaceWithExpr.java`

## Notice

```
Specifies what Maven Dependencies something requires,
Used as Human readable markers for denoting what Things
in Quack require what maven dependencies.
<p>
Created by covers1624 on 13/1/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/annotation/Requires.java`

## Notice

```
Created by covers1624 on 19/1/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/collection/AbstractIterator.java`

## Notice

```
Various Collection Utilities for Iterables and Arrays.
<p>
Created by covers1624 on 5/08/18.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/collection/ColUtils.java`

## Notice

```
An iterable capable of stream-like operations.
<p>
Whist the {@link Stream} API is nice for some operations. There
are some uses cases where a simpler approach would be faster and
more efficient. This API aims to solve this.
<p>
{@link FastStream} supports multiple evaluation, however, it is undefined what will happen
if the backing collections/Iterables change between evaluations. Specific operations
may perform internal caching, others may not.
<p>
This Iterable implements both a fast path, and the regular iteration path.
<p>
The fast path exists via the use of {@link Iterable#forEach}. Which
is recommended if you intend on consuming the entire stream. This path
is much faster than regular
<p>
Created by covers1624 on 19/1/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/collection/FastStream.java`

## Notice

```
Created by covers1624 on 30/1/23.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/collection/ForEachAbort.java`

## Notice

```
An iterable capable of stream-like operations.
<p>
Whilst the {@link Stream} API is nice for some operations. There
are some use cases where a simpler wrapped Iterable approach would
be faster and more memory efficient, that's what this class aims to solve.
<p>
Created by covers1624 on 1/10/21.

@deprecated Deprecated in favour of {@link FastStream}. {@link FastStream} should be a drop-in replacement for
{@link StreamableIterable}, however, it is recommended to switch to using {@link Iterable#forEach} where possible.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/collection/StreamableIterable.java`

## Notice

```
Contains utilities for reading/writing and interacting with Json.
<p>
Many of the parse/write methods will take a {@link Type} object instead of a {@link Class} object.
This is to allow deserializing objects which have direct generic parameters through
the use of {@link TypeToken}. You can use {@link TypeToken} as follows:
<code>private static final Type STRING_LIST_TYPE = new com.google.gson.reflect.TypeToken&lt;List&lt;String&gt;&gt;(){ }.getType();</code>.
<p>
Created by covers1624 on 11/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/gson/JsonUtils.java`

## Notice

```
Borrowed from: http://www.java2s.com/Code/Java/2D-Graphics-GUI/AnimatedGifEncoder.htm
Modifications:
- Made NeuQuant and LZWEncoder, private static inner classes.
- Actually throw IOExceptions instead of returning a boolean.
- Reformatted file.
<p>
Class AnimatedGifEncoder - Encodes a GIF file consisting of one or more
frames.

<pre>
 Example:
    AnimatedGifEncoder e = new AnimatedGifEncoder();
    e.start(outputFileName);
    e.setDelay(1000);   // 1 frame per sec
    e.addFrame(image1);
    e.addFrame(image2);
    e.finish();
</pre>
<p>
No copyright asserted on the source code of this class. May be used for any
purpose, however, refer to the Unisys LZW patent for restrictions on use of
the associated LZWEncoder class. Please forward any corrections to
kweiner@fmsware.com.

@author Kevin Weiner, FM Software
@version 1.03 November 2003
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/image/AnimatedGifEncoder.java`

## Notice

```
NeuQuant Neural-Net Quantization Algorithm
------------------------------------------

Copyright (c) 1994 Anthony Dekker

NEUQUANT Neural-Net quantization algorithm by Anthony Dekker, 1994. See
"Kohonen neural networks for optimal colour quantization" in "Network:
Computation in Neural Systems" Vol. 5 (1994) pp 351-367. for a discussion of
the algorithm.

Any party obtaining a copy of these files from the author, directly or
indirectly, is granted, free of charge, a full and unrestricted irrevocable,
world-wide, paid up, royalty-free, nonexclusive right and license to deal in
this software and documentation files (the "Software"), including without
limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to permit persons who
receive copies from any such party to do so, with the only requirement being
that this copyright notice remain intact.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/image/AnimatedGifEncoder.java`

## Notice

```
A simple OutputStream treating all input as Text,
delegating each line of text to the provided consumer.
<p>
This consumer does not support Mac OS classic CR line endings.
<p>
Created by covers1624 on 1/4/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/ConsumingOutputStream.java`

## Notice

```
Created by covers1624 on 3/4/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/IndentPrintWriter.java`

## Notice

```
Various utilities for IO interaction with bytes, streams, files, etc.
<p>
Created by covers1624 on 14/1/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/IOUtils.java`

## Notice

```
Creates a new {@link FileSystem} for the given jar path.
<p>
If a FS was not created by this method due to it already existing, this method
will guard the returned {@link FileSystem} from being closed via {@link FileSystem#close()}.
This means it's safe to use try-with-resources when you don't explicitly own the {@link FileSystem}.

@param path   The file to open the jar for.
@param create If the file system should attempt to be created if it does not exist.
@return The {@link FileSystem}.
@throws IOException If the {@link FileSystem} could not be created.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/IOUtils.java`

## Notice

```
Creates a new {@link FileSystem} for the given uri path.
<p>
If a FS was not created by this method due to it already existing, this method
will guard the returned {@link FileSystem} from being closed via {@link FileSystem#close()}.
This means it's safe to use try-with-resources when you don't explicitly own the {@link FileSystem}.

@param path   The uri to open the jar for.
@param create If the file system should attempt to be created if it does not exist.
@return The {@link FileSystem}.
@throws IOException If the {@link FileSystem} could not be created.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/IOUtils.java`

## Notice

```
Attempts to get or create a {@link FileSystem} for the given uri, with additional arguments for FS creation.
<p>
If a FS was not created by this method due to it already existing, this method
will guard the returned {@link FileSystem} from being closed via {@link FileSystem#close()}.
This means it's safe to use try-with-resources when you don't explicitly own the {@link FileSystem}.

@param uri The uri to open the jar for.
@param env Any additional arguments to provide when creating the {@link FileSystem}.
@return The {@link FileSystem}.
@throws IOException If the {@link FileSystem} could not be created.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/IOUtils.java`

## Notice

```
An {@link OutputStream} implementation, that does literally nothing
with any data piped in. This class is a singleton, {@link #INSTANCE}.
<p>
Created by covers1624 on 19/11/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/NullOutputStream.java`

## Notice

```
Represents an OperatingSystem.
<p>
Contains functions for Operating System lookup, and platform specific actions.
<p>
Created by covers1624 on 11/11/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/platform/OperatingSystem.java`

## Notice

```
Minecraft Forge
Copyright (c) 2016-2018.

This library is free software; you can redistribute it and/or
modify it under the terms of the GNU Lesser General Public
License as published by the Free Software Foundation version 2.1
of the License.

This library is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
Lesser General Public License for more details.

You should have received a copy of the GNU Lesser General Public
License along with this library; if not, write to the Free Software
Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301  USA
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/sort/TopologicalSort.java`

## Notice

```
A simple crash lock.
<p>
Created by covers1624 on 13/10/20.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/util/CrashLock.java`

## Notice

```
A simple Holder object to lazily compute some value.
<p>
This class is synchronized, meaning multi-thread access causing the value to
be resolved is properly handled.
<p>
This class is also explicitly NonNull.
<p>
Created by covers1624 on 15/4/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/util/LazyValue.java`

## Notice

```
Contains some utilities for ignoring compiler warnings in specific cases, or
completely ignoring exceptions, Plus other random lambda based utilities.
<p>
Created by covers1624 on 13/1/21.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/util/SneakyUtils.java`

## CodeChickenLib

The sources under `src/main/java/velrondevs/endersolutions/lib/` come from CodeChickenLib by covers1624 and ChickenBones. Full license:

```
GNU LESSER GENERAL PUBLIC LICENSE
                       Version 2.1, February 1999

 Copyright (C) 1991, 1999 Free Software Foundation, Inc.
 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301  USA
 Everyone is permitted to copy and distribute verbatim copies
 of this license document, but changing it is not allowed.

[This is the first released version of the Lesser GPL.  It also counts
 as the successor of the GNU Library Public License, version 2, hence
 the version number 2.1.]

                            Preamble

  The licenses for most software are designed to take away your
freedom to share and change it.  By contrast, the GNU General Public
Licenses are intended to guarantee your freedom to share and change
free software--to make sure the software is free for all its users.

  This license, the Lesser General Public License, applies to some
specially designated software packages--typically libraries--of the
Free Software Foundation and other authors who decide to use it.  You
can use it too, but we suggest you first think carefully about whether
this license or the ordinary General Public License is the better
strategy to use in any particular case, based on the explanations below.

  When we speak of free software, we are referring to freedom of use,
not price.  Our General Public Licenses are designed to make sure that
you have the freedom to distribute copies of free software (and charge
for this service if you wish); that you receive source code or can get
it if you want it; that you can change the software and use pieces of
it in new free programs; and that you are informed that you can do
these things.

  To protect your rights, we need to make restrictions that forbid
distributors to deny you these rights or to ask you to surrender these
rights.  These restrictions translate to certain responsibilities for
you if you distribute copies of the library or if you modify it.

  For example, if you distribute copies of the library, whether gratis
or for a fee, you must give the recipients all the rights that we gave
you.  You must make sure that they, too, receive or can get the source
code.  If you link other code with the library, you must provide
complete object files to the recipients, so that they can relink them
with the library after making changes to the library and recompiling
it.  And you must show them these terms so they know their rights.

  We protect your rights with a two-step method: (1) we copyright the
library, and (2) we offer you this license, which gives you legal
permission to copy, distribute and/or modify the library.

  To protect each distributor, we want to make it very clear that
there is no warranty for the free library.  Also, if the library is
modified by someone else and passed on, the recipients should know
that what they have is not the original version, so that the original
author's reputation will not be affected by problems that might be
introduced by others.

  Finally, software patents pose a constant threat to the existence of
any free program.  We wish to make sure that a company cannot
effectively restrict the users of a free program by obtaining a
restrictive license from a patent holder.  Therefore, we insist that
any patent license obtained for a version of the library must be
consistent with the full freedom of use specified in this license.

  Most GNU software, including some libraries, is covered by the
ordinary GNU General Public License.  This license, the GNU Lesser
General Public License, applies to certain designated libraries, and
is quite different from the ordinary General Public License.  We use
this license for certain libraries in order to permit linking those
libraries into non-free programs.

  When a program is linked with a library, whether statically or using
a shared library, the combination of the two is legally speaking a
combined work, a derivative of the original library.  The ordinary
General Public License therefore permits such linking only if the
entire combination fits its criteria of freedom.  The Lesser General
Public License permits more lax criteria for linking other code with
the library.

  We call this license the "Lesser" General Public License because it
does Less to protect the user's freedom than the ordinary General
Public License.  It also provides other free software developers Less
of an advantage over competing non-free programs.  These disadvantages
are the reason we use the ordinary General Public License for many
libraries.  However, the Lesser license provides advantages in certain
special circumstances.

  For example, on rare occasions, there may be a special need to
encourage the widest possible use of a certain library, so that it becomes
a de-facto standard.  To achieve this, non-free programs must be
allowed to use the library.  A more frequent case is that a free
library does the same job as widely used non-free libraries.  In this
case, there is little to gain by limiting the free library to free
software only, so we use the Lesser General Public License.

  In other cases, permission to use a particular library in non-free
programs enables a greater number of people to use a large body of
free software.  For example, permission to use the GNU C Library in
non-free programs enables many more people to use the whole GNU
operating system, as well as its variant, the GNU/Linux operating
system.

  Although the Lesser General Public License is Less protective of the
users' freedom, it does ensure that the user of a program that is
linked with the Library has the freedom and the wherewithal to run
that program using a modified version of the Library.

  The precise terms and conditions for copying, distribution and
modification follow.  Pay close attention to the difference between a
"work based on the library" and a "work that uses the library".  The
former contains code derived from the library, whereas the latter must
be combined with the library in order to run.

                  GNU LESSER GENERAL PUBLIC LICENSE
   TERMS AND CONDITIONS FOR COPYING, DISTRIBUTION AND MODIFICATION

  0. This License Agreement applies to any software library or other
program which contains a notice placed by the copyright holder or
other authorized party saying it may be distributed under the terms of
this Lesser General Public License (also called "this License").
Each licensee is addressed as "you".

  A "library" means a collection of software functions and/or data
prepared so as to be conveniently linked with application programs
(which use some of those functions and data) to form executables.

  The "Library", below, refers to any such software library or work
which has been distributed under these terms.  A "work based on the
Library" means either the Library or any derivative work under
copyright law: that is to say, a work containing the Library or a
portion of it, either verbatim or with modifications and/or translated
straightforwardly into another language.  (Hereinafter, translation is
included without limitation in the term "modification".)

  "Source code" for a work means the preferred form of the work for
making modifications to it.  For a library, complete source code means
all the source code for all modules it contains, plus any associated
interface definition files, plus the scripts used to control compilation
and installation of the library.

  Activities other than copying, distribution and modification are not
covered by this License; they are outside its scope.  The act of
running a program using the Library is not restricted, and output from
such a program is covered only if its contents constitute a work based
on the Library (independent of the use of the Library in a tool for
writing it).  Whether that is true depends on what the Library does
and what the program that uses the Library does.

  1. You may copy and distribute verbatim copies of the Library's
complete source code as you receive it, in any medium, provided that
you conspicuously and appropriately publish on each copy an
appropriate copyright notice and disclaimer of warranty; keep intact
all the notices that refer to this License and to the absence of any
warranty; and distribute a copy of this License along with the
Library.

  You may charge a fee for the physical act of transferring a copy,
and you may at your option offer warranty protection in exchange for a
fee.

  2. You may modify your copy or copies of the Library or any portion
of it, thus forming a work based on the Library, and copy and
distribute such modifications or work under the terms of Section 1
above, provided that you also meet all of these conditions:

    a) The modified work must itself be a software library.

    b) You must cause the files modified to carry prominent notices
    stating that you changed the files and the date of any change.

    c) You must cause the whole of the work to be licensed at no
    charge to all third parties under the terms of this License.

    d) If a facility in the modified Library refers to a function or a
    table of data to be supplied by an application program that uses
    the facility, other than as an argument passed when the facility
    is invoked, then you must make a good faith effort to ensure that,
    in the event an application does not supply such function or
    table, the facility still operates, and performs whatever part of
    its purpose remains meaningful.

    (For example, a function in a library to compute square roots has
    a purpose that is entirely well-defined independent of the
    application.  Therefore, Subsection 2d requires that any
    application-supplied function or table used by this function must
    be optional: if the application does not supply it, the square
    root function must still compute square roots.)

These requirements apply to the modified work as a whole.  If
identifiable sections of that work are not derived from the Library,
and can be reasonably considered independent and separate works in
themselves, then this License, and its terms, do not apply to those
sections when you distribute them as separate works.  But when you
distribute the same sections as part of a whole which is a work based
on the Library, the distribution of the whole must be on the terms of
this License, whose permissions for other licensees extend to the
entire whole, and thus to each and every part regardless of who wrote
it.

Thus, it is not the intent of this section to claim rights or contest
your rights to work written entirely by you; rather, the intent is to
exercise the right to control the distribution of derivative or
collective works based on the Library.

In addition, mere aggregation of another work not based on the Library
with the Library (or with a work based on the Library) on a volume of
a storage or distribution medium does not bring the other work under
the scope of this License.

  3. You may opt to apply the terms of the ordinary GNU General Public
License instead of this License to a given copy of the Library.  To do
this, you must alter all the notices that refer to this License, so
that they refer to the ordinary GNU General Public License, version 2,
instead of to this License.  (If a newer version than version 2 of the
ordinary GNU General Public License has appeared, then you can specify
that version instead if you wish.)  Do not make any other change in
these notices.

  Once this change is made in a given copy, it is irreversible for
that copy, so the ordinary GNU General Public License applies to all
subsequent copies and derivative works made from that copy.

  This option is useful when you wish to copy part of the code of
the Library into a program that is not a library.

  4. You may copy and distribute the Library (or a portion or
derivative of it, under Section 2) in object code or executable form
under the terms of Sections 1 and 2 above provided that you accompany
it with the complete corresponding machine-readable source code, which
must be distributed under the terms of Sections 1 and 2 above on a
medium customarily used for software interchange.

  If distribution of object code is made by offering access to copy
from a designated place, then offering equivalent access to copy the
source code from the same place satisfies the requirement to
distribute the source code, even though third parties are not
compelled to copy the source along with the object code.

  5. A program that contains no derivative of any portion of the
Library, but is designed to work with the Library by being compiled or
linked with it, is called a "work that uses the Library".  Such a
work, in isolation, is not a derivative work of the Library, and
therefore falls outside the scope of this License.

  However, linking a "work that uses the Library" with the Library
creates an executable that is a derivative of the Library (because it
contains portions of the Library), rather than a "work that uses the
library".  The executable is therefore covered by this License.
Section 6 states terms for distribution of such executables.

  When a "work that uses the Library" uses material from a header file
that is part of the Library, the object code for the work may be a
derivative work of the Library even though the source code is not.
Whether this is true is especially significant if the work can be
linked without the Library, or if the work is itself a library.  The
threshold for this to be true is not precisely defined by law.

  If such an object file uses only numerical parameters, data
structure layouts and accessors, and small macros and small inline
functions (ten lines or less in length), then the use of the object
file is unrestricted, regardless of whether it is legally a derivative
work.  (Executables containing this object code plus portions of the
Library will still fall under Section 6.)

  Otherwise, if the work is a derivative of the Library, you may
distribute the object code for the work under the terms of Section 6.
Any executables containing that work also fall under Section 6,
whether or not they are linked directly with the Library itself.

  6. As an exception to the Sections above, you may also combine or
link a "work that uses the Library" with the Library to produce a
work containing portions of the Library, and distribute that work
under terms of your choice, provided that the terms permit
modification of the work for the customer's own use and reverse
engineering for debugging such modifications.

  You must give prominent notice with each copy of the work that the
Library is used in it and that the Library and its use are covered by
this License.  You must supply a copy of this License.  If the work
during execution displays copyright notices, you must include the
copyright notice for the Library among them, as well as a reference
directing the user to the copy of this License.  Also, you must do one
of these things:

    a) Accompany the work with the complete corresponding
    machine-readable source code for the Library including whatever
    changes were used in the work (which must be distributed under
    Sections 1 and 2 above); and, if the work is an executable linked
    with the Library, with the complete machine-readable "work that
    uses the Library", as object code and/or source code, so that the
    user can modify the Library and then relink to produce a modified
    executable containing the modified Library.  (It is understood
    that the user who changes the contents of definitions files in the
    Library will not necessarily be able to recompile the application
    to use the modified definitions.)

    b) Use a suitable shared library mechanism for linking with the
    Library.  A suitable mechanism is one that (1) uses at run time a
    copy of the library already present on the user's computer system,
    rather than copying library functions into the executable, and (2)
    will operate properly with a modified version of the library, if
    the user installs one, as long as the modified version is
    interface-compatible with the version that the work was made with.

    c) Accompany the work with a written offer, valid for at
    least three years, to give the same user the materials
    specified in Subsection 6a, above, for a charge no more
    than the cost of performing this distribution.

    d) If distribution of the work is made by offering access to copy
    from a designated place, offer equivalent access to copy the above
    specified materials from the same place.

    e) Verify that the user has already received a copy of these
    materials or that you have already sent this user a copy.

  For an executable, the required form of the "work that uses the
Library" must include any data and utility programs needed for
reproducing the executable from it.  However, as a special exception,
the materials to be distributed need not include anything that is
normally distributed (in either source or binary form) with the major
components (compiler, kernel, and so on) of the operating system on
which the executable runs, unless that component itself accompanies
the executable.

  It may happen that this requirement contradicts the license
restrictions of other proprietary libraries that do not normally
accompany the operating system.  Such a contradiction means you cannot
use both them and the Library together in an executable that you
distribute.

  7. You may place library facilities that are a work based on the
Library side-by-side in a single library together with other library
facilities not covered by this License, and distribute such a combined
library, provided that the separate distribution of the work based on
the Library and of the other library facilities is otherwise
permitted, and provided that you do these two things:

    a) Accompany the combined library with a copy of the same work
    based on the Library, uncombined with any other library
    facilities.  This must be distributed under the terms of the
    Sections above.

    b) Give prominent notice with the combined library of the fact
    that part of it is a work based on the Library, and explaining
    where to find the accompanying uncombined form of the same work.

  8. You may not copy, modify, sublicense, link with, or distribute
the Library except as expressly provided under this License.  Any
attempt otherwise to copy, modify, sublicense, link with, or
distribute the Library is void, and will automatically terminate your
rights under this License.  However, parties who have received copies,
or rights, from you under this License will not have their licenses
terminated so long as such parties remain in full compliance.

  9. You are not required to accept this License, since you have not
signed it.  However, nothing else grants you permission to modify or
distribute the Library or its derivative works.  These actions are
prohibited by law if you do not accept this License.  Therefore, by
modifying or distributing the Library (or any work based on the
Library), you indicate your acceptance of this License to do so, and
all its terms and conditions for copying, distributing or modifying
the Library or works based on it.

  10. Each time you redistribute the Library (or any work based on the
Library), the recipient automatically receives a license from the
original licensor to copy, distribute, link with or modify the Library
subject to these terms and conditions.  You may not impose any further
restrictions on the recipients' exercise of the rights granted herein.
You are not responsible for enforcing compliance by third parties with
this License.

  11. If, as a consequence of a court judgment or allegation of patent
infringement or for any other reason (not limited to patent issues),
conditions are imposed on you (whether by court order, agreement or
otherwise) that contradict the conditions of this License, they do not
excuse you from the conditions of this License.  If you cannot
distribute so as to satisfy simultaneously your obligations under this
License and any other pertinent obligations, then as a consequence you
may not distribute the Library at all.  For example, if a patent
license would not permit royalty-free redistribution of the Library by
all those who receive copies directly or indirectly through you, then
the only way you could satisfy both it and this License would be to
refrain entirely from distribution of the Library.

If any portion of this section is held invalid or unenforceable under any
particular circumstance, the balance of the section is intended to apply,
and the section as a whole is intended to apply in other circumstances.

It is not the purpose of this section to induce you to infringe any
patents or other property right claims or to contest validity of any
such claims; this section has the sole purpose of protecting the
integrity of the free software distribution system which is
implemented by public license practices.  Many people have made
generous contributions to the wide range of software distributed
through that system in reliance on consistent application of that
system; it is up to the author/donor to decide if he or she is willing
to distribute software through any other system and a licensee cannot
impose that choice.

This section is intended to make thoroughly clear what is believed to
be a consequence of the rest of this License.

  12. If the distribution and/or use of the Library is restricted in
certain countries either by patents or by copyrighted interfaces, the
original copyright holder who places the Library under this License may add
an explicit geographical distribution limitation excluding those countries,
so that distribution is permitted only in or among countries not thus
excluded.  In such case, this License incorporates the limitation as if
written in the body of this License.

  13. The Free Software Foundation may publish revised and/or new
versions of the Lesser General Public License from time to time.
Such new versions will be similar in spirit to the present version,
but may differ in detail to address new problems or concerns.

Each version is given a distinguishing version number.  If the Library
specifies a version number of this License which applies to it and
"any later version", you have the option of following the terms and
conditions either of that version or of any later version published by
the Free Software Foundation.  If the Library does not specify a
license version number, you may choose any version ever published by
the Free Software Foundation.

  14. If you wish to incorporate parts of the Library into other free
programs whose distribution conditions are incompatible with these,
write to the author to ask for permission.  For software which is
copyrighted by the Free Software Foundation, write to the Free
Software Foundation; we sometimes make exceptions for this.  Our
decision will be guided by the two goals of preserving the free status
of all derivatives of our free software and of promoting the sharing
and reuse of software generally.

                            NO WARRANTY

  15. BECAUSE THE LIBRARY IS LICENSED FREE OF CHARGE, THERE IS NO
WARRANTY FOR THE LIBRARY, TO THE EXTENT PERMITTED BY APPLICABLE LAW.
EXCEPT WHEN OTHERWISE STATED IN WRITING THE COPYRIGHT HOLDERS AND/OR
OTHER PARTIES PROVIDE THE LIBRARY "AS IS" WITHOUT WARRANTY OF ANY
KIND, EITHER EXPRESSED OR IMPLIED, INCLUDING, BUT NOT LIMITED TO, THE
IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR
PURPOSE.  THE ENTIRE RISK AS TO THE QUALITY AND PERFORMANCE OF THE
LIBRARY IS WITH YOU.  SHOULD THE LIBRARY PROVE DEFECTIVE, YOU ASSUME
THE COST OF ALL NECESSARY SERVICING, REPAIR OR CORRECTION.

  16. IN NO EVENT UNLESS REQUIRED BY APPLICABLE LAW OR AGREED TO IN
WRITING WILL ANY COPYRIGHT HOLDER, OR ANY OTHER PARTY WHO MAY MODIFY
AND/OR REDISTRIBUTE THE LIBRARY AS PERMITTED ABOVE, BE LIABLE TO YOU
FOR DAMAGES, INCLUDING ANY GENERAL, SPECIAL, INCIDENTAL OR
CONSEQUENTIAL DAMAGES ARISING OUT OF THE USE OR INABILITY TO USE THE
LIBRARY (INCLUDING BUT NOT LIMITED TO LOSS OF DATA OR DATA BEING
RENDERED INACCURATE OR LOSSES SUSTAINED BY YOU OR THIRD PARTIES OR A
FAILURE OF THE LIBRARY TO OPERATE WITH ANY OTHER SOFTWARE), EVEN IF
SUCH HOLDER OR OTHER PARTY HAS BEEN ADVISED OF THE POSSIBILITY OF SUCH
DAMAGES.

                     END OF TERMS AND CONDITIONS

           How to Apply These Terms to Your New Libraries

  If you develop a new library, and you want it to be of the greatest
possible use to the public, we recommend making it free software that
everyone can redistribute and change.  You can do so by permitting
redistribution under these terms (or, alternatively, under the terms of the
ordinary General Public License).

  To apply these terms, attach the following notices to the library.  It is
safest to attach them to the start of each source file to most effectively
convey the exclusion of warranty; and each file should have at least the
"copyright" line and a pointer to where the full notice is found.

    
    Copyright (C) 2013  Chicken-Bones

    This library is free software; you can redistribute it and/or
    modify it under the terms of the GNU Lesser General Public
    License as published by the Free Software Foundation; either
    version 2.1 of the License, or (at your option) any later version.

    This library is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
    Lesser General Public License for more details.

    You should have received a copy of the GNU Lesser General Public
    License along with this library; if not, write to the Free Software
    Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301  USA

Also add information on how to contact you by electronic and paper mail.

You should also get your employer (if you work as a programmer) or your
school, if any, to sign a "copyright disclaimer" for the library, if
necessary.  Here is a sample; alter the names:

  Yoyodyne, Inc., hereby disclaims all copyright interest in the
  library `Frob' (a library for tweaking knobs) written by James Random Hacker.

  {signature of Ty Coon}, 1 April 1990
  Ty Coon, President of Vice

That's all there is to it!

```
## Notice

```
This file is part of Quack and is Licensed under the MIT License.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/CopyingFileVisitor.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/io/DelegateFileSystem.java`

## Notice

```
A {@link FileVisitor} for Path's that copies from a to b.
Example: <code>Files.walkFileTree(src, new CopyingFileVisitor(src, dest));</code>
<p>
Created by covers1624 on 14/6/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/CopyingFileVisitor.java`

## Notice

```
A {@link FileSystem} that delegates to the provided {@link FileSystem}.
<p>
Created by covers1624 on 19/05/19.
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/io/DelegateFileSystem.java`

## Notice

```
Minecraft Forge
Copyright (c) 2016-2018.

This library is free software; you can redistribute it and/or
modify it under the terms of the GNU Lesser General Public
License as published by the Free Software Foundation version 2.1
of the License.

This library is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
Lesser General Public License for more details.

You should have received a copy of the GNU Lesser General Public
License along with this library; if not, write to the Free Software
Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301  USA
```

Applies to:

- `src/main/java/velrondevs/endersolutions/lib/quack/sort/CyclePresentException.java`
- `src/main/java/velrondevs/endersolutions/lib/quack/sort/StronglyConnectedComponentDetector.java`

## Quack

The sources under `src/main/java/velrondevs/endersolutions/lib/quack/` come from Quack by covers1624, MIT License.
